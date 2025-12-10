package ma.formations.multiconnector.web.grpc.stub;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.62.2)",
    comments = "Source: bankaccount.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class BankAccountServiceGrpc {

  private BankAccountServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "BankAccountService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.Empty,
      ma.formations.multiconnector.web.grpc.stub.AccountsList> getListAccountsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListAccounts",
      requestType = ma.formations.multiconnector.web.grpc.stub.Empty.class,
      responseType = ma.formations.multiconnector.web.grpc.stub.AccountsList.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.Empty,
      ma.formations.multiconnector.web.grpc.stub.AccountsList> getListAccountsMethod() {
    io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.Empty, ma.formations.multiconnector.web.grpc.stub.AccountsList> getListAccountsMethod;
    if ((getListAccountsMethod = BankAccountServiceGrpc.getListAccountsMethod) == null) {
      synchronized (BankAccountServiceGrpc.class) {
        if ((getListAccountsMethod = BankAccountServiceGrpc.getListAccountsMethod) == null) {
          BankAccountServiceGrpc.getListAccountsMethod = getListAccountsMethod =
              io.grpc.MethodDescriptor.<ma.formations.multiconnector.web.grpc.stub.Empty, ma.formations.multiconnector.web.grpc.stub.AccountsList>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListAccounts"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.Empty.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountsList.getDefaultInstance()))
              .setSchemaDescriptor(new BankAccountServiceMethodDescriptorSupplier("ListAccounts"))
              .build();
        }
      }
    }
    return getListAccountsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getGetAccountByIdMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetAccountById",
      requestType = ma.formations.multiconnector.web.grpc.stub.AccountId.class,
      responseType = ma.formations.multiconnector.web.grpc.stub.AccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getGetAccountByIdMethod() {
    io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId, ma.formations.multiconnector.web.grpc.stub.AccountResponse> getGetAccountByIdMethod;
    if ((getGetAccountByIdMethod = BankAccountServiceGrpc.getGetAccountByIdMethod) == null) {
      synchronized (BankAccountServiceGrpc.class) {
        if ((getGetAccountByIdMethod = BankAccountServiceGrpc.getGetAccountByIdMethod) == null) {
          BankAccountServiceGrpc.getGetAccountByIdMethod = getGetAccountByIdMethod =
              io.grpc.MethodDescriptor.<ma.formations.multiconnector.web.grpc.stub.AccountId, ma.formations.multiconnector.web.grpc.stub.AccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetAccountById"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BankAccountServiceMethodDescriptorSupplier("GetAccountById"))
              .build();
        }
      }
    }
    return getGetAccountByIdMethod;
  }

  private static volatile io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountRequest,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getCreateAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "CreateAccount",
      requestType = ma.formations.multiconnector.web.grpc.stub.AccountRequest.class,
      responseType = ma.formations.multiconnector.web.grpc.stub.AccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountRequest,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getCreateAccountMethod() {
    io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountRequest, ma.formations.multiconnector.web.grpc.stub.AccountResponse> getCreateAccountMethod;
    if ((getCreateAccountMethod = BankAccountServiceGrpc.getCreateAccountMethod) == null) {
      synchronized (BankAccountServiceGrpc.class) {
        if ((getCreateAccountMethod = BankAccountServiceGrpc.getCreateAccountMethod) == null) {
          BankAccountServiceGrpc.getCreateAccountMethod = getCreateAccountMethod =
              io.grpc.MethodDescriptor.<ma.formations.multiconnector.web.grpc.stub.AccountRequest, ma.formations.multiconnector.web.grpc.stub.AccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CreateAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BankAccountServiceMethodDescriptorSupplier("CreateAccount"))
              .build();
        }
      }
    }
    return getCreateAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getUpdateAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateAccount",
      requestType = ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest.class,
      responseType = ma.formations.multiconnector.web.grpc.stub.AccountResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest,
      ma.formations.multiconnector.web.grpc.stub.AccountResponse> getUpdateAccountMethod() {
    io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest, ma.formations.multiconnector.web.grpc.stub.AccountResponse> getUpdateAccountMethod;
    if ((getUpdateAccountMethod = BankAccountServiceGrpc.getUpdateAccountMethod) == null) {
      synchronized (BankAccountServiceGrpc.class) {
        if ((getUpdateAccountMethod = BankAccountServiceGrpc.getUpdateAccountMethod) == null) {
          BankAccountServiceGrpc.getUpdateAccountMethod = getUpdateAccountMethod =
              io.grpc.MethodDescriptor.<ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest, ma.formations.multiconnector.web.grpc.stub.AccountResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BankAccountServiceMethodDescriptorSupplier("UpdateAccount"))
              .build();
        }
      }
    }
    return getUpdateAccountMethod;
  }

  private static volatile io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId,
      ma.formations.multiconnector.web.grpc.stub.DeleteResponse> getDeleteAccountMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "DeleteAccount",
      requestType = ma.formations.multiconnector.web.grpc.stub.AccountId.class,
      responseType = ma.formations.multiconnector.web.grpc.stub.DeleteResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId,
      ma.formations.multiconnector.web.grpc.stub.DeleteResponse> getDeleteAccountMethod() {
    io.grpc.MethodDescriptor<ma.formations.multiconnector.web.grpc.stub.AccountId, ma.formations.multiconnector.web.grpc.stub.DeleteResponse> getDeleteAccountMethod;
    if ((getDeleteAccountMethod = BankAccountServiceGrpc.getDeleteAccountMethod) == null) {
      synchronized (BankAccountServiceGrpc.class) {
        if ((getDeleteAccountMethod = BankAccountServiceGrpc.getDeleteAccountMethod) == null) {
          BankAccountServiceGrpc.getDeleteAccountMethod = getDeleteAccountMethod =
              io.grpc.MethodDescriptor.<ma.formations.multiconnector.web.grpc.stub.AccountId, ma.formations.multiconnector.web.grpc.stub.DeleteResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteAccount"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.AccountId.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  ma.formations.multiconnector.web.grpc.stub.DeleteResponse.getDefaultInstance()))
              .setSchemaDescriptor(new BankAccountServiceMethodDescriptorSupplier("DeleteAccount"))
              .build();
        }
      }
    }
    return getDeleteAccountMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static BankAccountServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceStub>() {
        @java.lang.Override
        public BankAccountServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BankAccountServiceStub(channel, callOptions);
        }
      };
    return BankAccountServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static BankAccountServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceBlockingStub>() {
        @java.lang.Override
        public BankAccountServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BankAccountServiceBlockingStub(channel, callOptions);
        }
      };
    return BankAccountServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static BankAccountServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<BankAccountServiceFutureStub>() {
        @java.lang.Override
        public BankAccountServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new BankAccountServiceFutureStub(channel, callOptions);
        }
      };
    return BankAccountServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void listAccounts(ma.formations.multiconnector.web.grpc.stub.Empty request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountsList> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListAccountsMethod(), responseObserver);
    }

    /**
     */
    default void getAccountById(ma.formations.multiconnector.web.grpc.stub.AccountId request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetAccountByIdMethod(), responseObserver);
    }

    /**
     */
    default void createAccount(ma.formations.multiconnector.web.grpc.stub.AccountRequest request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCreateAccountMethod(), responseObserver);
    }

    /**
     */
    default void updateAccount(ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAccountMethod(), responseObserver);
    }

    /**
     */
    default void deleteAccount(ma.formations.multiconnector.web.grpc.stub.AccountId request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.DeleteResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteAccountMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service BankAccountService.
   */
  public static abstract class BankAccountServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return BankAccountServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service BankAccountService.
   */
  public static final class BankAccountServiceStub
      extends io.grpc.stub.AbstractAsyncStub<BankAccountServiceStub> {
    private BankAccountServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BankAccountServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BankAccountServiceStub(channel, callOptions);
    }

    /**
     */
    public void listAccounts(ma.formations.multiconnector.web.grpc.stub.Empty request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountsList> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListAccountsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getAccountById(ma.formations.multiconnector.web.grpc.stub.AccountId request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetAccountByIdMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void createAccount(ma.formations.multiconnector.web.grpc.stub.AccountRequest request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getCreateAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateAccount(ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAccountMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void deleteAccount(ma.formations.multiconnector.web.grpc.stub.AccountId request,
        io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.DeleteResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service BankAccountService.
   */
  public static final class BankAccountServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<BankAccountServiceBlockingStub> {
    private BankAccountServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BankAccountServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BankAccountServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public ma.formations.multiconnector.web.grpc.stub.AccountsList listAccounts(ma.formations.multiconnector.web.grpc.stub.Empty request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListAccountsMethod(), getCallOptions(), request);
    }

    /**
     */
    public ma.formations.multiconnector.web.grpc.stub.AccountResponse getAccountById(ma.formations.multiconnector.web.grpc.stub.AccountId request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetAccountByIdMethod(), getCallOptions(), request);
    }

    /**
     */
    public ma.formations.multiconnector.web.grpc.stub.AccountResponse createAccount(ma.formations.multiconnector.web.grpc.stub.AccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getCreateAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public ma.formations.multiconnector.web.grpc.stub.AccountResponse updateAccount(ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAccountMethod(), getCallOptions(), request);
    }

    /**
     */
    public ma.formations.multiconnector.web.grpc.stub.DeleteResponse deleteAccount(ma.formations.multiconnector.web.grpc.stub.AccountId request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getDeleteAccountMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service BankAccountService.
   */
  public static final class BankAccountServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<BankAccountServiceFutureStub> {
    private BankAccountServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected BankAccountServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new BankAccountServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ma.formations.multiconnector.web.grpc.stub.AccountsList> listAccounts(
        ma.formations.multiconnector.web.grpc.stub.Empty request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListAccountsMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ma.formations.multiconnector.web.grpc.stub.AccountResponse> getAccountById(
        ma.formations.multiconnector.web.grpc.stub.AccountId request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetAccountByIdMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ma.formations.multiconnector.web.grpc.stub.AccountResponse> createAccount(
        ma.formations.multiconnector.web.grpc.stub.AccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getCreateAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ma.formations.multiconnector.web.grpc.stub.AccountResponse> updateAccount(
        ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAccountMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<ma.formations.multiconnector.web.grpc.stub.DeleteResponse> deleteAccount(
        ma.formations.multiconnector.web.grpc.stub.AccountId request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getDeleteAccountMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_LIST_ACCOUNTS = 0;
  private static final int METHODID_GET_ACCOUNT_BY_ID = 1;
  private static final int METHODID_CREATE_ACCOUNT = 2;
  private static final int METHODID_UPDATE_ACCOUNT = 3;
  private static final int METHODID_DELETE_ACCOUNT = 4;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_LIST_ACCOUNTS:
          serviceImpl.listAccounts((ma.formations.multiconnector.web.grpc.stub.Empty) request,
              (io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountsList>) responseObserver);
          break;
        case METHODID_GET_ACCOUNT_BY_ID:
          serviceImpl.getAccountById((ma.formations.multiconnector.web.grpc.stub.AccountId) request,
              (io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse>) responseObserver);
          break;
        case METHODID_CREATE_ACCOUNT:
          serviceImpl.createAccount((ma.formations.multiconnector.web.grpc.stub.AccountRequest) request,
              (io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse>) responseObserver);
          break;
        case METHODID_UPDATE_ACCOUNT:
          serviceImpl.updateAccount((ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest) request,
              (io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.AccountResponse>) responseObserver);
          break;
        case METHODID_DELETE_ACCOUNT:
          serviceImpl.deleteAccount((ma.formations.multiconnector.web.grpc.stub.AccountId) request,
              (io.grpc.stub.StreamObserver<ma.formations.multiconnector.web.grpc.stub.DeleteResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getListAccountsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              ma.formations.multiconnector.web.grpc.stub.Empty,
              ma.formations.multiconnector.web.grpc.stub.AccountsList>(
                service, METHODID_LIST_ACCOUNTS)))
        .addMethod(
          getGetAccountByIdMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              ma.formations.multiconnector.web.grpc.stub.AccountId,
              ma.formations.multiconnector.web.grpc.stub.AccountResponse>(
                service, METHODID_GET_ACCOUNT_BY_ID)))
        .addMethod(
          getCreateAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              ma.formations.multiconnector.web.grpc.stub.AccountRequest,
              ma.formations.multiconnector.web.grpc.stub.AccountResponse>(
                service, METHODID_CREATE_ACCOUNT)))
        .addMethod(
          getUpdateAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              ma.formations.multiconnector.web.grpc.stub.UpdateAccountRequest,
              ma.formations.multiconnector.web.grpc.stub.AccountResponse>(
                service, METHODID_UPDATE_ACCOUNT)))
        .addMethod(
          getDeleteAccountMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              ma.formations.multiconnector.web.grpc.stub.AccountId,
              ma.formations.multiconnector.web.grpc.stub.DeleteResponse>(
                service, METHODID_DELETE_ACCOUNT)))
        .build();
  }

  private static abstract class BankAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    BankAccountServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return ma.formations.multiconnector.web.grpc.stub.BankAccountProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("BankAccountService");
    }
  }

  private static final class BankAccountServiceFileDescriptorSupplier
      extends BankAccountServiceBaseDescriptorSupplier {
    BankAccountServiceFileDescriptorSupplier() {}
  }

  private static final class BankAccountServiceMethodDescriptorSupplier
      extends BankAccountServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    BankAccountServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (BankAccountServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new BankAccountServiceFileDescriptorSupplier())
              .addMethod(getListAccountsMethod())
              .addMethod(getGetAccountByIdMethod())
              .addMethod(getCreateAccountMethod())
              .addMethod(getUpdateAccountMethod())
              .addMethod(getDeleteAccountMethod())
              .build();
        }
      }
    }
    return result;
  }
}
