package ma.formations.multiconnector.web.grpc;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import ma.formations.multiconnector.dto.BankAccountRequestDTO;
import ma.formations.multiconnector.dto.BankAccountResponseDTO;
import ma.formations.multiconnector.enums.AccountType;
import ma.formations.multiconnector.enums.Currency;
import ma.formations.multiconnector.service.BankAccountService;
import ma.formations.multiconnector.web.grpc.stub.AccountId;
import ma.formations.multiconnector.web.grpc.stub.AccountRequest;
import ma.formations.multiconnector.web.grpc.stub.AccountResponse;
import ma.formations.multiconnector.web.grpc.stub.AccountsList;
import ma.formations.multiconnector.web.grpc.stub.BankAccountServiceGrpc;
import ma.formations.multiconnector.web.grpc.stub.DeleteResponse;
import ma.formations.multiconnector.web.grpc.stub.Empty;
import ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class BankAccountGrpcService extends BankAccountServiceGrpc.BankAccountServiceImplBase {

    private final BankAccountService bankAccountService;

    @Override
    public void listAccounts(Empty request, StreamObserver<AccountsList> responseObserver) {
        AccountsList.Builder builder = AccountsList.newBuilder();
        bankAccountService.getAllAccounts()
                .forEach(dto -> builder.addAccounts(toAccountResponse(dto)));
        responseObserver.onNext(builder.build());
        responseObserver.onCompleted();
    }

    @Override
    public void getAccountById(AccountId request, StreamObserver<AccountResponse> responseObserver) {
        try {
            BankAccountResponseDTO dto = bankAccountService.getAccountById(request.getId());
            responseObserver.onNext(toAccountResponse(dto));
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void createAccount(AccountRequest request, StreamObserver<AccountResponse> responseObserver) {
        try {
            BankAccountResponseDTO dto = bankAccountService.createAccount(toRequestDTO(request));
            responseObserver.onNext(toAccountResponse(dto));
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void updateAccount(UpdateAccountRequest request, StreamObserver<AccountResponse> responseObserver) {
        try {
            BankAccountResponseDTO dto = bankAccountService.updateAccount(request.getId(), toRequestDTO(request.getAccount()));
            responseObserver.onNext(toAccountResponse(dto));
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void deleteAccount(AccountId request, StreamObserver<DeleteResponse> responseObserver) {
        try {
            bankAccountService.deleteAccount(request.getId());
            responseObserver.onNext(DeleteResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    private BankAccountRequestDTO toRequestDTO(AccountRequest request) {
        BankAccountRequestDTO dto = new BankAccountRequestDTO();
        dto.setBalance(request.getBalance());
        dto.setCurrency(Currency.valueOf(request.getCurrency()));
        dto.setType(AccountType.valueOf(request.getType()));
        dto.setCustomerId(request.getCustomerId());
        return dto;
    }

    private AccountResponse toAccountResponse(BankAccountResponseDTO dto) {
        AccountResponse.Builder builder = AccountResponse.newBuilder()
                .setId(dto.getId())
                .setBalance(dto.getBalance())
                .setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt().toString() : "")
                .setCurrency(dto.getCurrency().name())
                .setType(dto.getType().name());
        if (dto.getCustomer() != null) {
            builder.setCustomer(ma.formations.multiconnector.web.grpc.stub.Customer.newBuilder()
                    .setId(dto.getCustomer().getId())
                    .setName(dto.getCustomer().getName())
                    .setEmail(dto.getCustomer().getEmail())
                    .build());
        }
        return builder.build();
    }
}
