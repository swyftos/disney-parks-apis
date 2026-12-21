package com.allegion.accesssdk.actions;

import com.allegion.accesshub.api.MAHAPIService;
import com.allegion.accesshub.models.CreateAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHResponse;
import com.allegion.accesshub.models.CreateConnectedAccountMAHWebRequest;
import com.allegion.accesshub.models.RegisterDeviceMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHWebRequest;
import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import com.allegion.accesshub.services.EnrollmentService;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.enums.AlSdkEnvironment;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.EnrollmentProvidable;
import com.allegion.accesssdk.models.ConnectedAccountCore;
import com.allegion.accesssdk.models.requests.CreateConnectedAccountRequest;
import com.allegion.accesssdk.models.requests.RetrieveConnectAccountRequest;
import com.allegion.accesssdk.models.responses.CreateConnectedAccountResponse;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import com.contentsquare.android.api.Currencies;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.KotlinExtensions;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/allegion/accesssdk/actions/EnrollmentProvider;", "Lcom/allegion/accesssdk/interfaces/EnrollmentProvidable;", "enrollmentService", "Lcom/allegion/accesshub/services/EnrollmentService;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "(Lcom/allegion/accesshub/services/EnrollmentService;Lcom/allegion/accesssdk/configuration/SDKConfiguration;)V", "createAccount", "Lcom/allegion/accesshub/models/CreateAccountMAHResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConnectedAccount", "Lcom/allegion/accesssdk/models/responses/CreateConnectedAccountResponse;", "request", "Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "(Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "errorMapping", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "errorCode", "", "registerDevice", "Lcom/allegion/accesshub/models/RegisterDeviceMAHResponse;", "registerDeviceRequest", "Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;", "(Lcom/allegion/accesshub/models/RegisterDeviceMAHWebRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveConnectedAccount", "Lcom/allegion/accesshub/models/RetrieveConnectedAccountMAHResponse;", "retrieveConnectAccountRequest", "Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;", "(Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EnrollmentProvider implements EnrollmentProvidable {

    @Nullable
    private EnrollmentService enrollmentService;

    @NotNull
    private SDKConfiguration sdkConfiguration;

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentProvider$createAccount$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentProvider", f = "EnrollmentProvider.kt", i = {0}, l = {99}, m = "createAccount", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentProvider.this.createAccount(this);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentProvider$createConnectedAccount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentProvider", f = "EnrollmentProvider.kt", i = {0}, l = {155}, m = "createConnectedAccount", n = {"this"}, s = {"L$0"})
    static final class C00571 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentProvider.this.createConnectedAccount(null, this);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentProvider$registerDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentProvider", f = "EnrollmentProvider.kt", i = {0}, l = {41}, m = "registerDevice", n = {"this"}, s = {"L$0"})
    static final class C00581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00581(Continuation<? super C00581> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentProvider.this.registerDevice(null, this);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentProvider$retrieveConnectedAccount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentProvider", f = "EnrollmentProvider.kt", i = {0}, l = {Currencies.DOP}, m = "retrieveConnectedAccount", n = {"this"}, s = {"L$0"})
    static final class C00591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00591(Continuation<? super C00591> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentProvider.this.retrieveConnectedAccount(null, this);
        }
    }

    public EnrollmentProvider(@Nullable EnrollmentService enrollmentService, @NotNull SDKConfiguration sDKConfiguration) {
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        this.enrollmentService = enrollmentService;
        this.sdkConfiguration = sDKConfiguration;
    }

    public /* synthetic */ EnrollmentProvider(EnrollmentService enrollmentService, SDKConfiguration sDKConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : enrollmentService, sDKConfiguration);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.allegion.accesssdk.interfaces.EnrollmentProvidable
    @Nullable
    public Object registerDevice(@NotNull RegisterDeviceMAHWebRequest registerDeviceMAHWebRequest, @NotNull Continuation<? super RegisterDeviceMAHResponse> continuation) {
        C00581 c00581;
        EnrollmentProvider enrollmentProvider = this;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            int i = c00581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00581.label = i - Integer.MIN_VALUE;
            } else {
                c00581 = enrollmentProvider.new C00581(continuation);
            }
        } else {
            c00581 = enrollmentProvider.new C00581(continuation);
        }
        Object objAwaitResponse = c00581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00581.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwaitResponse);
                EnrollmentService enrollmentService = enrollmentProvider.enrollmentService;
                if (enrollmentService == null) {
                    Object serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), EnrollmentService.class, enrollmentProvider.sdkConfiguration.getHubConfiguration());
                    Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.EnrollmentService");
                    enrollmentService = (EnrollmentService) serviceInstance;
                }
                AlLog.d("Attempting to register device with a hubConfiguration: " + enrollmentProvider.sdkConfiguration.getHubConfiguration(), new Object[0]);
                AlLog.d("and a device id: " + enrollmentProvider.sdkConfiguration.getHubConfiguration().getDeviceID(), new Object[0]);
                Call<RegisterDeviceMAHResponse> callRegisterDevice = enrollmentService.registerDevice(registerDeviceMAHWebRequest);
                c00581.L$0 = enrollmentProvider;
                c00581.label = 1;
                objAwaitResponse = KotlinExtensions.awaitResponse(callRegisterDevice, c00581);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentProvider = (EnrollmentProvider) c00581.L$0;
                ResultKt.throwOnFailure(objAwaitResponse);
            }
            Response response = (Response) objAwaitResponse;
            RegisterDeviceMAHResponse registerDeviceMAHResponse = (RegisterDeviceMAHResponse) response.body();
            if (registerDeviceMAHResponse != null) {
                AlLog.d("Publishing device id of: " + registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), new Object[0]);
                enrollmentProvider.enrollmentService = null;
                Intrinsics.checkNotNull(registerDeviceMAHResponse);
                return registerDeviceMAHResponse;
            }
            enrollmentProvider.enrollmentService = null;
            throw enrollmentProvider.errorMapping(response.code());
        } catch (MobileAccessException e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.register_device_failed_public_key_error_description), companion.getString(R.string.public_key_failed_failure_reason), companion.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException, "Public key export exception occurred while awaiting response while registering device", new Object[0]);
            enrollmentProvider.enrollmentService = null;
            throw mobileAccessException;
        } catch (Exception e2) {
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException2 = new MobileAccessException(e2, mobileAccessExceptionType2, companion2.getString(R.string.register_device_failed_error_description), companion2.getString(R.string.register_device_failed_failure_reason), companion2.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException2, "Generic exception occurred while awaiting response while registering device", new Object[0]);
            enrollmentProvider.enrollmentService = null;
            throw mobileAccessException2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.allegion.accesssdk.interfaces.EnrollmentProvidable
    @Nullable
    public Object createAccount(@NotNull Continuation<? super CreateAccountMAHResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        EnrollmentProvider enrollmentProvider = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = enrollmentProvider.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = enrollmentProvider.new AnonymousClass1(continuation);
        }
        Object objAwaitResponse = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwaitResponse);
                EnrollmentService enrollmentService = enrollmentProvider.enrollmentService;
                if (enrollmentService == null) {
                    Object serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), EnrollmentService.class, enrollmentProvider.sdkConfiguration.getHubConfiguration());
                    Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.EnrollmentService");
                    enrollmentService = (EnrollmentService) serviceInstance;
                }
                AlLog.d("Attempting create account with hubConfiguration of: " + enrollmentProvider.sdkConfiguration.getHubConfiguration(), new Object[0]);
                AlLog.d("and device id of: " + enrollmentProvider.sdkConfiguration.getHubConfiguration().getDeviceID(), new Object[0]);
                Call<CreateAccountMAHResponse> callCreateAccount = enrollmentService.createAccount();
                anonymousClass1.L$0 = enrollmentProvider;
                anonymousClass1.label = 1;
                objAwaitResponse = KotlinExtensions.awaitResponse(callCreateAccount, anonymousClass1);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentProvider = (EnrollmentProvider) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objAwaitResponse);
            }
            Response response = (Response) objAwaitResponse;
            CreateAccountMAHResponse createAccountMAHResponse = (CreateAccountMAHResponse) response.body();
            if (createAccountMAHResponse != null) {
                enrollmentProvider.enrollmentService = null;
                Intrinsics.checkNotNull(createAccountMAHResponse);
                return createAccountMAHResponse;
            }
            enrollmentProvider.enrollmentService = null;
            throw enrollmentProvider.errorMapping(response.code());
        } catch (MobileAccessException e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.create_account_failed_error_description), companion.getString(R.string.public_key_failed_failure_reason), companion.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException, "Public key export exception occurred while creating account", new Object[0]);
            enrollmentProvider.enrollmentService = null;
            throw mobileAccessException;
        } catch (Exception e2) {
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException2 = new MobileAccessException(e2, mobileAccessExceptionType2, companion2.getString(R.string.create_account_failed_error_description), companion2.getString(R.string.create_account_failed_failure_reason), companion2.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
            AlLog.e(mobileAccessException2, "Generic exception occurred while creating account", new Object[0]);
            enrollmentProvider.enrollmentService = null;
            throw mobileAccessException2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.allegion.accesssdk.interfaces.EnrollmentProvidable
    @Nullable
    public Object createConnectedAccount(@NotNull CreateConnectedAccountRequest createConnectedAccountRequest, @NotNull Continuation<? super CreateConnectedAccountResponse> continuation) {
        C00571 c00571;
        EnrollmentProvider enrollmentProvider = this;
        if (continuation instanceof C00571) {
            c00571 = (C00571) continuation;
            int i = c00571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00571.label = i - Integer.MIN_VALUE;
            } else {
                c00571 = enrollmentProvider.new C00571(continuation);
            }
        } else {
            c00571 = enrollmentProvider.new C00571(continuation);
        }
        Object objAwaitResponse = c00571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00571.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwaitResponse);
                EnrollmentService enrollmentService = enrollmentProvider.enrollmentService;
                if (enrollmentService == null) {
                    Object serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), EnrollmentService.class, enrollmentProvider.sdkConfiguration.getHubConfiguration());
                    Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.EnrollmentService");
                    enrollmentService = (EnrollmentService) serviceInstance;
                }
                Call<CreateConnectedAccountMAHResponse> callCreateConnectedAccount = enrollmentService.createConnectedAccount(createConnectedAccountRequest.getAccount().getAccountID(), createConnectedAccountRequest.getIntegrationId(), new CreateConnectedAccountMAHWebRequest(createConnectedAccountRequest.getIdToken()));
                c00571.L$0 = enrollmentProvider;
                c00571.label = 1;
                objAwaitResponse = KotlinExtensions.awaitResponse(callCreateConnectedAccount, c00571);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentProvider = (EnrollmentProvider) c00571.L$0;
                ResultKt.throwOnFailure(objAwaitResponse);
            }
            Response response = (Response) objAwaitResponse;
            CreateConnectedAccountMAHResponse createConnectedAccountMAHResponse = (CreateConnectedAccountMAHResponse) response.body();
            if (createConnectedAccountMAHResponse != null) {
                enrollmentProvider.enrollmentService = null;
                return new CreateConnectedAccountResponse(new ConnectedAccountCore(createConnectedAccountMAHResponse.getId(), createConnectedAccountMAHResponse.getIntegrationDisplayName(), createConnectedAccountMAHResponse.getAssignmentIdentity(), createConnectedAccountMAHResponse.getIntegrationID()));
            }
            enrollmentProvider.enrollmentService = null;
            throw enrollmentProvider.errorMapping(response.code());
        } catch (MobileAccessException e) {
            enrollmentProvider.enrollmentService = null;
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.create_connected_account_failed_public_key_error_description), companion.getString(R.string.public_key_failed_failure_reason), companion.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
        } catch (Exception e2) {
            enrollmentProvider.enrollmentService = null;
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e2, mobileAccessExceptionType2, companion2.getString(R.string.create_connected_account_failed_error_description), companion2.getString(R.string.create_connected_account_failed_failure_reason), companion2.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.allegion.accesssdk.interfaces.EnrollmentProvidable
    @Nullable
    public Object retrieveConnectedAccount(@NotNull RetrieveConnectAccountRequest retrieveConnectAccountRequest, @NotNull Continuation<? super RetrieveConnectedAccountMAHResponse> continuation) {
        C00591 c00591;
        EnrollmentProvider enrollmentProvider = this;
        if (continuation instanceof C00591) {
            c00591 = (C00591) continuation;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = enrollmentProvider.new C00591(continuation);
            }
        } else {
            c00591 = enrollmentProvider.new C00591(continuation);
        }
        Object objAwaitResponse = c00591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00591.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwaitResponse);
                EnrollmentService enrollmentService = enrollmentProvider.enrollmentService;
                if (enrollmentService == null) {
                    Object serviceInstance = MAHAPIService.getServiceInstance(AlSdkEnvironment.INSTANCE.getCurrent(), EnrollmentService.class, enrollmentProvider.sdkConfiguration.getHubConfiguration());
                    Intrinsics.checkNotNull(serviceInstance, "null cannot be cast to non-null type com.allegion.accesshub.services.EnrollmentService");
                    enrollmentService = (EnrollmentService) serviceInstance;
                }
                Call<RetrieveConnectedAccountMAHResponse> callRetrieveConnectedAccount = enrollmentService.retrieveConnectedAccount(retrieveConnectAccountRequest.getAccountId(), retrieveConnectAccountRequest.getConnectedAccountId());
                c00591.L$0 = enrollmentProvider;
                c00591.label = 1;
                objAwaitResponse = KotlinExtensions.awaitResponse(callRetrieveConnectedAccount, c00591);
                if (objAwaitResponse == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enrollmentProvider = (EnrollmentProvider) c00591.L$0;
                ResultKt.throwOnFailure(objAwaitResponse);
            }
            Response response = (Response) objAwaitResponse;
            RetrieveConnectedAccountMAHResponse retrieveConnectedAccountMAHResponse = (RetrieveConnectedAccountMAHResponse) response.body();
            if (retrieveConnectedAccountMAHResponse != null) {
                enrollmentProvider.enrollmentService = null;
                Intrinsics.checkNotNull(retrieveConnectedAccountMAHResponse);
                return retrieveConnectedAccountMAHResponse;
            }
            enrollmentProvider.enrollmentService = null;
            throw enrollmentProvider.errorMapping(response.code());
        } catch (MobileAccessException e) {
            enrollmentProvider.enrollmentService = null;
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_connected_account_failed_public_key_error_description), companion.getString(R.string.public_key_failed_failure_reason), companion.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
        } catch (Exception e2) {
            enrollmentProvider.enrollmentService = null;
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(e2, mobileAccessExceptionType2, companion2.getString(R.string.retrieve_connected_account_failed_error_description), companion2.getString(R.string.retrieve_connected_account_failed_failure_reason), companion2.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
        }
    }

    private final MobileAccessException errorMapping(int errorCode) {
        AlLog.e("Received an error code from MAH of " + errorCode + " during enrollment process", new Object[0]);
        if (errorCode == 400) {
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            return new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.mah_400_error_code_enrollment_error_description), companion.getString(R.string.mah_400_error_code_enrollment_failure_reason), companion.getString(R.string.mah_400_error_code_enrollment_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 401) {
            Exception exc2 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            return new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.mah_401_error_code_enrollment_error_description), companion2.getString(R.string.mah_401_error_code_enrollment_failure_reason), companion2.getString(R.string.mah_401_error_code_enrollment_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 403) {
            Exception exc3 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType3 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion3 = StringHelper.INSTANCE;
            return new MobileAccessException(exc3, mobileAccessExceptionType3, companion3.getString(R.string.mah_403_error_code_enrollment_error_description), companion3.getString(R.string.mah_403_error_code_enrollment_failure_reason), companion3.getString(R.string.mah_403_error_code_enrollment_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 404) {
            Exception exc4 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType4 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion4 = StringHelper.INSTANCE;
            return new MobileAccessException(exc4, mobileAccessExceptionType4, companion4.getString(R.string.mah_404_error_code_enrollment_error_description), companion4.getString(R.string.mah_404_error_code_enrollment_failure_reason), companion4.getString(R.string.mah_404_error_code_enrollment_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 409) {
            Exception exc5 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType5 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion5 = StringHelper.INSTANCE;
            return new MobileAccessException(exc5, mobileAccessExceptionType5, companion5.getString(R.string.mah_409_error_code_error_description), companion5.getString(R.string.mah_409_error_code_failure_reason), companion5.getString(R.string.mah_409_error_code_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 415) {
            Exception exc6 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType6 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion6 = StringHelper.INSTANCE;
            return new MobileAccessException(exc6, mobileAccessExceptionType6, companion6.getString(R.string.mah_415_error_code_enrollment_error_description), companion6.getString(R.string.mah_415_error_code_failure_reason), companion6.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (errorCode == 500) {
            Exception exc7 = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType7 = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion7 = StringHelper.INSTANCE;
            return new MobileAccessException(exc7, mobileAccessExceptionType7, companion7.getString(R.string.mah_500_error_code_enrollment_error_description), companion7.getString(R.string.mah_500_error_code_enrollment_failure_reason), companion7.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        Exception exc8 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType8 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion8 = StringHelper.INSTANCE;
        return new MobileAccessException(exc8, mobileAccessExceptionType8, companion8.getString(R.string.mah_unknown_error_code_enrollment_error_description), companion8.getString(R.string.mah_unknown_error_code_enrollment_failure_reason), companion8.getString(R.string.re_enroll_device_recovery_suggestion), null, 32, null);
    }
}
