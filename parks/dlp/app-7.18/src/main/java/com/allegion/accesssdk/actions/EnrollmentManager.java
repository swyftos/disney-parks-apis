package com.allegion.accesssdk.actions;

import android.annotation.SuppressLint;
import com.allegion.accesshub.models.CreateAccountMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHResponse;
import com.allegion.accesshub.models.RegisterDeviceMAHWebRequest;
import com.allegion.accesshub.models.RetrieveConnectedAccountMAHResponse;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.configuration.SDKConfiguration;
import com.allegion.accesssdk.delegates.CreateConnectedAccountDelegate;
import com.allegion.accesssdk.delegates.RetrieveConnectedAccountDelegate;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.EnrollDeviceDelegate;
import com.allegion.accesssdk.interfaces.EnrollmentManagement;
import com.allegion.accesssdk.interfaces.EnrollmentProvidable;
import com.allegion.accesssdk.interfaces.Publisher;
import com.allegion.accesssdk.models.Account;
import com.allegion.accesssdk.models.requests.CreateConnectedAccountRequest;
import com.allegion.accesssdk.models.requests.EnrollmentRequest;
import com.allegion.accesssdk.models.requests.RetrieveConnectAccountRequest;
import com.allegion.accesssdk.models.responses.CreateConnectedAccountResponse;
import com.allegion.accesssdk.models.responses.EnrollmentResponse;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.logging.AlLog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0013H\u0083@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u001bH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/allegion/accesssdk/actions/EnrollmentManager;", "Lcom/allegion/accesssdk/interfaces/EnrollmentManagement;", "enrollmentProvidable", "Lcom/allegion/accesssdk/interfaces/EnrollmentProvidable;", "sdkConfiguration", "Lcom/allegion/accesssdk/configuration/SDKConfiguration;", "accountPublisher", "Lcom/allegion/accesssdk/interfaces/Publisher;", "Lcom/allegion/accesssdk/models/Account;", "(Lcom/allegion/accesssdk/interfaces/EnrollmentProvidable;Lcom/allegion/accesssdk/configuration/SDKConfiguration;Lcom/allegion/accesssdk/interfaces/Publisher;)V", "createConnectedAccount", "", "createConnectedAccountRequest", "Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;", "completion", "Lcom/allegion/accesssdk/delegates/CreateConnectedAccountDelegate;", "enrollDevice", "request", "Lcom/allegion/accesssdk/models/requests/EnrollmentRequest;", "Lcom/allegion/accesssdk/interfaces/EnrollDeviceDelegate;", "executeCreateConnectedAccount", "(Lcom/allegion/accesssdk/models/requests/CreateConnectedAccountRequest;Lcom/allegion/accesssdk/delegates/CreateConnectedAccountDelegate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeDeviceEnrollment", "(Lcom/allegion/accesssdk/models/requests/EnrollmentRequest;Lcom/allegion/accesssdk/interfaces/EnrollDeviceDelegate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRetrieveConnectedAccount", "retrieveConnectAccountRequest", "Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;", "Lcom/allegion/accesssdk/delegates/RetrieveConnectedAccountDelegate;", "(Lcom/allegion/accesssdk/models/requests/RetrieveConnectAccountRequest;Lcom/allegion/accesssdk/delegates/RetrieveConnectedAccountDelegate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveConnectedAccount", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EnrollmentManager implements EnrollmentManagement {

    @NotNull
    private final Publisher<Account> accountPublisher;

    @NotNull
    private final EnrollmentProvidable enrollmentProvidable;

    @NotNull
    private final SDKConfiguration sdkConfiguration;

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$executeCreateConnectedAccount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager", f = "EnrollmentManager.kt", i = {0}, l = {137}, m = "executeCreateConnectedAccount", n = {"completion"}, s = {"L$0"})
    static final class C00531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00531(Continuation<? super C00531> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentManager.this.executeCreateConnectedAccount(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$executeDeviceEnrollment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager", f = "EnrollmentManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {55, 65, 67}, m = "executeDeviceEnrollment", n = {"this", "request", "completion", "this", "request", "completion", "atomicRegisterDeviceResponse", "completion", "atomicCreateAccountResponse", "atomicRegisterDeviceResponse"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class C00541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00541(Continuation<? super C00541> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentManager.this.executeDeviceEnrollment(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$executeRetrieveConnectedAccount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager", f = "EnrollmentManager.kt", i = {0}, l = {175}, m = "executeRetrieveConnectedAccount", n = {"completion"}, s = {"L$0"})
    static final class C00551 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00551(Continuation<? super C00551> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EnrollmentManager.this.executeRetrieveConnectedAccount(null, null, this);
        }
    }

    public EnrollmentManager(@NotNull EnrollmentProvidable enrollmentProvidable, @NotNull SDKConfiguration sDKConfiguration, @NotNull Publisher<Account> publisher) {
        Intrinsics.checkNotNullParameter(enrollmentProvidable, "enrollmentProvidable");
        Intrinsics.checkNotNullParameter(sDKConfiguration, "sdkConfiguration");
        Intrinsics.checkNotNullParameter(publisher, "accountPublisher");
        this.enrollmentProvidable = enrollmentProvidable;
        this.sdkConfiguration = sDKConfiguration;
        this.accountPublisher = publisher;
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$enrollDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager$enrollDevice$1", f = "EnrollmentManager.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class C00521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EnrollDeviceDelegate $completion;
        final /* synthetic */ EnrollmentRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00521(EnrollmentRequest enrollmentRequest, EnrollDeviceDelegate enrollDeviceDelegate, Continuation<? super C00521> continuation) {
            super(2, continuation);
            this.$request = enrollmentRequest;
            this.$completion = enrollDeviceDelegate;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EnrollmentManager.this.new C00521(this.$request, this.$completion, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EnrollmentManager enrollmentManager = EnrollmentManager.this;
                EnrollmentRequest enrollmentRequest = this.$request;
                EnrollDeviceDelegate enrollDeviceDelegate = this.$completion;
                this.label = 1;
                if (enrollmentManager.executeDeviceEnrollment(enrollmentRequest, enrollDeviceDelegate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.EnrollmentManagement
    public void enrollDevice(@NotNull EnrollmentRequest request, @NotNull EnrollDeviceDelegate completion) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(completion, "completion");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00521(request, completion, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.allegion.accesssdk.interfaces.EnrollDeviceDelegate] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.allegion.accesssdk.interfaces.EnrollDeviceDelegate] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.allegion.accesssdk.interfaces.EnrollDeviceDelegate] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.allegion.accesssdk.interfaces.EnrollDeviceDelegate] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @SuppressLint({"CheckResult"})
    public final Object executeDeviceEnrollment(EnrollmentRequest enrollmentRequest, EnrollDeviceDelegate enrollDeviceDelegate, Continuation<? super Unit> continuation) {
        C00541 c00541;
        EnrollDeviceDelegate enrollDeviceDelegate2;
        EnrollmentRequest enrollmentRequest2;
        Object obj;
        EnrollDeviceDelegate enrollDeviceDelegate3;
        EnrollmentManager enrollmentManager;
        RegisterDeviceMAHResponse registerDeviceMAHResponse;
        EnrollmentRequest enrollmentRequest3;
        CreateAccountMAHResponse createAccountMAHResponse;
        Object objCreateConnectedAccount;
        CreateAccountMAHResponse createAccountMAHResponse2;
        ?? r2;
        EnrollmentManager enrollmentManager2 = this;
        if (continuation instanceof C00541) {
            c00541 = (C00541) continuation;
            int i = c00541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00541.label = i - Integer.MIN_VALUE;
            } else {
                c00541 = enrollmentManager2.new C00541(continuation);
            }
        } else {
            c00541 = enrollmentManager2.new C00541(continuation);
        }
        Object obj2 = c00541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = c00541.label;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(obj2);
                AlLog.i("Enrolling device.", new Object[0]);
                try {
                    SDKConfiguration sDKConfiguration = enrollmentManager2.sdkConfiguration;
                    EnrollmentProvidable enrollmentProvidable = enrollmentManager2.enrollmentProvidable;
                    String hexString = Hex.toHexString(sDKConfiguration.exportEccDevicePublicKeyUncompressed());
                    Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
                    RegisterDeviceMAHWebRequest registerDeviceMAHWebRequest = new RegisterDeviceMAHWebRequest(hexString);
                    c00541.L$0 = enrollmentManager2;
                    enrollmentRequest2 = enrollmentRequest;
                    c00541.L$1 = enrollmentRequest2;
                    enrollDeviceDelegate2 = enrollDeviceDelegate;
                    try {
                        c00541.L$2 = enrollDeviceDelegate2;
                        c00541.label = 1;
                        Object objRegisterDevice = enrollmentProvidable.registerDevice(registerDeviceMAHWebRequest, c00541);
                        if (objRegisterDevice == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objRegisterDevice;
                        enrollDeviceDelegate3 = enrollDeviceDelegate2;
                    } catch (MobileAccessException e) {
                        e = e;
                        r4 = enrollDeviceDelegate2;
                        r4.enrollDevice(new MobileAccessException(e, MobileAccessExceptionType.OPERATION_FAILED, StringHelper.INSTANCE.getString(R.string.enrollment_request_failed_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null));
                        AlLog.d("Device enrollment failed: " + e, new Object[0]);
                        return Unit.INSTANCE;
                    } catch (Exception e2) {
                        e = e2;
                        r4 = enrollDeviceDelegate2;
                        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                        StringHelper.Companion companion = StringHelper.INSTANCE;
                        r4.enrollDevice(new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.enrollment_request_failed_error_description), companion.getString(R.string.enrollment_request_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
                        AlLog.d("Device enrollment failed: " + e, new Object[0]);
                        return Unit.INSTANCE;
                    }
                } catch (MobileAccessException e3) {
                    e = e3;
                    enrollDeviceDelegate2 = enrollDeviceDelegate;
                } catch (Exception e4) {
                    e = e4;
                    enrollDeviceDelegate2 = enrollDeviceDelegate;
                }
            } else {
                if (r4 != 1) {
                    if (r4 == 2) {
                        registerDeviceMAHResponse = (RegisterDeviceMAHResponse) c00541.L$3;
                        EnrollDeviceDelegate enrollDeviceDelegate4 = (EnrollDeviceDelegate) c00541.L$2;
                        enrollmentRequest3 = (EnrollmentRequest) c00541.L$1;
                        enrollmentManager = (EnrollmentManager) c00541.L$0;
                        ResultKt.throwOnFailure(obj2);
                        r4 = enrollDeviceDelegate4;
                        createAccountMAHResponse = (CreateAccountMAHResponse) obj2;
                        EnrollmentProvidable enrollmentProvidable2 = enrollmentManager.enrollmentProvidable;
                        CreateConnectedAccountRequest createConnectedAccountRequest = new CreateConnectedAccountRequest(new Account(registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), createAccountMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String()), enrollmentRequest3.getIntegrationId(), enrollmentRequest3.getIdToken());
                        c00541.L$0 = r4;
                        c00541.L$1 = createAccountMAHResponse;
                        c00541.L$2 = registerDeviceMAHResponse;
                        c00541.L$3 = null;
                        c00541.label = 3;
                        objCreateConnectedAccount = enrollmentProvidable2.createConnectedAccount(createConnectedAccountRequest, c00541);
                        if (objCreateConnectedAccount == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        createAccountMAHResponse2 = createAccountMAHResponse;
                        obj2 = objCreateConnectedAccount;
                        r2 = r4;
                        EnrollmentResponse enrollmentResponse = new EnrollmentResponse(new Account(registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), createAccountMAHResponse2.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String()), ((CreateConnectedAccountResponse) obj2).getConnectedAccountCore());
                        AlLog.d("Device successfully enrolled.", new Object[0]);
                        r2.enrollDevice(enrollmentResponse);
                        return Unit.INSTANCE;
                    }
                    if (r4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    registerDeviceMAHResponse = (RegisterDeviceMAHResponse) c00541.L$2;
                    createAccountMAHResponse2 = (CreateAccountMAHResponse) c00541.L$1;
                    r2 = (EnrollDeviceDelegate) c00541.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        r2 = r2;
                        EnrollmentResponse enrollmentResponse2 = new EnrollmentResponse(new Account(registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), createAccountMAHResponse2.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String()), ((CreateConnectedAccountResponse) obj2).getConnectedAccountCore());
                        AlLog.d("Device successfully enrolled.", new Object[0]);
                        r2.enrollDevice(enrollmentResponse2);
                        return Unit.INSTANCE;
                    } catch (MobileAccessException e5) {
                        e = e5;
                        r4 = r2;
                        r4.enrollDevice(new MobileAccessException(e, MobileAccessExceptionType.OPERATION_FAILED, StringHelper.INSTANCE.getString(R.string.enrollment_request_failed_error_description), e.getFailureReason(), e.getRecoverySuggestion(), null, 32, null));
                        AlLog.d("Device enrollment failed: " + e, new Object[0]);
                        return Unit.INSTANCE;
                    } catch (Exception e6) {
                        e = e6;
                        r4 = r2;
                        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
                        StringHelper.Companion companion2 = StringHelper.INSTANCE;
                        r4.enrollDevice(new MobileAccessException(e, mobileAccessExceptionType2, companion2.getString(R.string.enrollment_request_failed_error_description), companion2.getString(R.string.enrollment_request_failed_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null));
                        AlLog.d("Device enrollment failed: " + e, new Object[0]);
                        return Unit.INSTANCE;
                    }
                }
                EnrollDeviceDelegate enrollDeviceDelegate5 = (EnrollDeviceDelegate) c00541.L$2;
                EnrollmentRequest enrollmentRequest4 = (EnrollmentRequest) c00541.L$1;
                EnrollmentManager enrollmentManager3 = (EnrollmentManager) c00541.L$0;
                ResultKt.throwOnFailure(obj2);
                enrollmentRequest2 = enrollmentRequest4;
                enrollmentManager2 = enrollmentManager3;
                obj = obj2;
                enrollDeviceDelegate3 = enrollDeviceDelegate5;
            }
            RegisterDeviceMAHResponse registerDeviceMAHResponse2 = (RegisterDeviceMAHResponse) obj;
            enrollmentManager2.accountPublisher.publishUpdate(new Account(registerDeviceMAHResponse2.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), Account.INSTANCE.getEmpty().getAccountID()));
            EnrollmentProvidable enrollmentProvidable3 = enrollmentManager2.enrollmentProvidable;
            c00541.L$0 = enrollmentManager2;
            c00541.L$1 = enrollmentRequest2;
            c00541.L$2 = enrollDeviceDelegate3;
            c00541.L$3 = registerDeviceMAHResponse2;
            c00541.label = 2;
            Object objCreateAccount = enrollmentProvidable3.createAccount(c00541);
            if (objCreateAccount == coroutine_suspended) {
                return coroutine_suspended;
            }
            enrollmentManager = enrollmentManager2;
            registerDeviceMAHResponse = registerDeviceMAHResponse2;
            enrollmentRequest3 = enrollmentRequest2;
            obj2 = objCreateAccount;
            r4 = enrollDeviceDelegate3;
            createAccountMAHResponse = (CreateAccountMAHResponse) obj2;
            EnrollmentProvidable enrollmentProvidable4 = enrollmentManager.enrollmentProvidable;
            CreateConnectedAccountRequest createConnectedAccountRequest2 = new CreateConnectedAccountRequest(new Account(registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), createAccountMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String()), enrollmentRequest3.getIntegrationId(), enrollmentRequest3.getIdToken());
            c00541.L$0 = r4;
            c00541.L$1 = createAccountMAHResponse;
            c00541.L$2 = registerDeviceMAHResponse;
            c00541.L$3 = null;
            c00541.label = 3;
            objCreateConnectedAccount = enrollmentProvidable4.createConnectedAccount(createConnectedAccountRequest2, c00541);
            if (objCreateConnectedAccount == coroutine_suspended) {
                return coroutine_suspended;
            }
            createAccountMAHResponse2 = createAccountMAHResponse;
            obj2 = objCreateConnectedAccount;
            r2 = r4;
            EnrollmentResponse enrollmentResponse3 = new EnrollmentResponse(new Account(registerDeviceMAHResponse.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String(), createAccountMAHResponse2.getCom.amplitude.android.migration.DatabaseConstants.ID_FIELD java.lang.String()), ((CreateConnectedAccountResponse) obj2).getConnectedAccountCore());
            AlLog.d("Device successfully enrolled.", new Object[0]);
            r2.enrollDevice(enrollmentResponse3);
            return Unit.INSTANCE;
        } catch (MobileAccessException e7) {
            e = e7;
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$createConnectedAccount$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager$createConnectedAccount$1", f = "EnrollmentManager.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CreateConnectedAccountDelegate $completion;
        final /* synthetic */ CreateConnectedAccountRequest $createConnectedAccountRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CreateConnectedAccountRequest createConnectedAccountRequest, CreateConnectedAccountDelegate createConnectedAccountDelegate, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$createConnectedAccountRequest = createConnectedAccountRequest;
            this.$completion = createConnectedAccountDelegate;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EnrollmentManager.this.new AnonymousClass1(this.$createConnectedAccountRequest, this.$completion, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EnrollmentManager enrollmentManager = EnrollmentManager.this;
                CreateConnectedAccountRequest createConnectedAccountRequest = this.$createConnectedAccountRequest;
                CreateConnectedAccountDelegate createConnectedAccountDelegate = this.$completion;
                this.label = 1;
                if (enrollmentManager.executeCreateConnectedAccount(createConnectedAccountRequest, createConnectedAccountDelegate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.EnrollmentManagement
    @SuppressLint({"CheckResult"})
    public void createConnectedAccount(@NotNull CreateConnectedAccountRequest createConnectedAccountRequest, @NotNull CreateConnectedAccountDelegate completion) {
        Intrinsics.checkNotNullParameter(createConnectedAccountRequest, "createConnectedAccountRequest");
        Intrinsics.checkNotNullParameter(completion, "completion");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(createConnectedAccountRequest, completion, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeCreateConnectedAccount(CreateConnectedAccountRequest createConnectedAccountRequest, CreateConnectedAccountDelegate createConnectedAccountDelegate, Continuation<? super Unit> continuation) {
        C00531 c00531;
        if (continuation instanceof C00531) {
            c00531 = (C00531) continuation;
            int i = c00531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00531.label = i - Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(continuation);
            }
        } else {
            c00531 = new C00531(continuation);
        }
        Object objCreateConnectedAccount = c00531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00531.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objCreateConnectedAccount);
                AlLog.d("Creating ConnectedAccount", new Object[0]);
                EnrollmentProvidable enrollmentProvidable = this.enrollmentProvidable;
                c00531.L$0 = createConnectedAccountDelegate;
                c00531.label = 1;
                objCreateConnectedAccount = enrollmentProvidable.createConnectedAccount(createConnectedAccountRequest, c00531);
                if (objCreateConnectedAccount == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                createConnectedAccountDelegate = (CreateConnectedAccountDelegate) c00531.L$0;
                ResultKt.throwOnFailure(objCreateConnectedAccount);
            }
            AlLog.d("ConnectedAccount successfully connected", new Object[0]);
            createConnectedAccountDelegate.createConnectedAccount((CreateConnectedAccountResponse) objCreateConnectedAccount);
            return Unit.INSTANCE;
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            createConnectedAccountDelegate.createConnectedAccount(new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.create_connected_account_failed_error_description), companion.getString(R.string.create_connected_account_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.EnrollmentManager$retrieveConnectedAccount$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.EnrollmentManager$retrieveConnectedAccount$1", f = "EnrollmentManager.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    static final class C00561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RetrieveConnectedAccountDelegate $completion;
        final /* synthetic */ RetrieveConnectAccountRequest $retrieveConnectAccountRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00561(RetrieveConnectAccountRequest retrieveConnectAccountRequest, RetrieveConnectedAccountDelegate retrieveConnectedAccountDelegate, Continuation<? super C00561> continuation) {
            super(2, continuation);
            this.$retrieveConnectAccountRequest = retrieveConnectAccountRequest;
            this.$completion = retrieveConnectedAccountDelegate;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EnrollmentManager.this.new C00561(this.$retrieveConnectAccountRequest, this.$completion, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EnrollmentManager enrollmentManager = EnrollmentManager.this;
                RetrieveConnectAccountRequest retrieveConnectAccountRequest = this.$retrieveConnectAccountRequest;
                RetrieveConnectedAccountDelegate retrieveConnectedAccountDelegate = this.$completion;
                this.label = 1;
                if (enrollmentManager.executeRetrieveConnectedAccount(retrieveConnectAccountRequest, retrieveConnectedAccountDelegate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.EnrollmentManagement
    public void retrieveConnectedAccount(@NotNull RetrieveConnectAccountRequest retrieveConnectAccountRequest, @NotNull RetrieveConnectedAccountDelegate completion) {
        Intrinsics.checkNotNullParameter(retrieveConnectAccountRequest, "retrieveConnectAccountRequest");
        Intrinsics.checkNotNullParameter(completion, "completion");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00561(retrieveConnectAccountRequest, completion, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeRetrieveConnectedAccount(RetrieveConnectAccountRequest retrieveConnectAccountRequest, RetrieveConnectedAccountDelegate retrieveConnectedAccountDelegate, Continuation<? super Unit> continuation) {
        C00551 c00551;
        if (continuation instanceof C00551) {
            c00551 = (C00551) continuation;
            int i = c00551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00551.label = i - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(continuation);
            }
        } else {
            c00551 = new C00551(continuation);
        }
        Object objRetrieveConnectedAccount = c00551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00551.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objRetrieveConnectedAccount);
                AlLog.d("Retrieving ConnectedAccount", new Object[0]);
                EnrollmentProvidable enrollmentProvidable = this.enrollmentProvidable;
                c00551.L$0 = retrieveConnectedAccountDelegate;
                c00551.label = 1;
                objRetrieveConnectedAccount = enrollmentProvidable.retrieveConnectedAccount(retrieveConnectAccountRequest, c00551);
                if (objRetrieveConnectedAccount == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                retrieveConnectedAccountDelegate = (RetrieveConnectedAccountDelegate) c00551.L$0;
                ResultKt.throwOnFailure(objRetrieveConnectedAccount);
            }
            AlLog.d("ConnectedAccount successfully retrieved", new Object[0]);
            retrieveConnectedAccountDelegate.retrieveConnectedAccount((RetrieveConnectedAccountMAHResponse) objRetrieveConnectedAccount);
            return Unit.INSTANCE;
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            retrieveConnectedAccountDelegate.retrieveConnectedAccount(new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_connected_account_failed_error_description), companion.getString(R.string.retrieve_connected_account_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
            return Unit.INSTANCE;
        }
    }
}
