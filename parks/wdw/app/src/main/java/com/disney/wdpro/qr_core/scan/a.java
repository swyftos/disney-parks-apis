package com.disney.wdpro.qr_core.scan;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.display.rest.QRStatusResponse;
import com.disney.wdpro.qr_core.scan.data.LinkAccountType;
import com.disney.wdpro.qr_core.scan.data.Name;
import com.disney.wdpro.qr_core.scan.data.Profile;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.f;
import retrofit2.HttpException;
import retrofit2.Response;
import t50.GetProfileByQRCodeResponse;
import t50.LinkAccount;
import t50.LinkAccountByQRCodeRequest;
import t50.LinkAccountByQRCodeResponse;
import t50.LinkedAccount;

/* JADX INFO: loaded from: classes23.dex */
@Singleton
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b%\u0010&J(\u0010(\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b*\u0010&JB\u00100\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00172\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104¨\u00067"}, d2 = {"Lcom/disney/wdpro/qr_core/scan/a;", "", "Lu50/a;", "qrClient", "Lp50/f;", "swidProvider", "Lp50/d;", "env", "<init>", "(Lu50/a;Lp50/f;Lp50/d;)V", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "Lt50/c;", "linkAccountByQRCodeRequest", "Lt50/d;", "k", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Lt50/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lp50/c;", "j", "(Ljava/lang/Exception;)Lp50/c;", "", "errorMessage", "Lp50/b;", "g", "(Ljava/lang/String;)Lp50/b;", ResidencyVerificationHandler.ERROR_CODE, "h", "(Lp50/b;)Ljava/lang/String;", "qrCode", "Lt50/a;", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swid", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "f", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guid", "l", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "firstName", "lastName", "", "age", "dateOfBirth", "m", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu50/a;", "Lp50/f;", "Lp50/d;", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class a {

    @NotNull
    private final p50.d env;

    @NotNull
    private final u50.a qrClient;

    @NotNull
    private final f swidProvider;
    private static final String TAG = a.class.getSimpleName();

    @NotNull
    private static final String ERROR_FETCHING_QR_CACHE = "ERROR_FETCHING_QR_CACHE";

    @NotNull
    private static final String ERROR_FETCHING_OTP_CACHE = "ERROR_FETCHING_OTP_CACHE";

    @NotNull
    private static final String ERROR_LINKING_MANAGED_GUEST_ACCT = "ERROR_LINKING_MANAGED_GUEST_ACCT";

    @NotNull
    private static final String ERROR_CREATING_LINKING_MANAGED_ACCT = "ERROR_CREATING_LINKING_MANAGED_ACCT";

    @NotNull
    private static final String ERROR_PROCESSING_REQUEST = "ERROR_PROCESSING_REQUEST";

    @NotNull
    private static final String ERROR_LINKGING_CHILD_ACCOUNT = "GAM_ASSEMBLY_SERVICE_CHILD_GUEST_CLIENT_ERROR";

    @NotNull
    private static final String ERROR_VAULT_LINKGING_CHILD_ACCOUNT = "ERROR_LINKING_CHILD_SWID";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[p50.b.values().length];
            try {
                iArr[p50.b.INVALID_QR_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p50.b.INVALID_OTP_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/qr_core/display/data/QRStatus;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.QRCodeScanManager$checkQRStatus$2", f = "QRCodeScanManager.kt", i = {0}, l = {67}, m = "invokeSuspend", n = {"primarySwid"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super QRStatus>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $swid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, AgeBand ageBand, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$swid = str;
            this.$ageBand = ageBand;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.$swid, this.$ageBand, continuation);
        }

        public final Object invokeSuspend(Object obj) throws p50.c {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String swid = a.this.swidProvider.getSwid();
                    u50.a aVar = a.this.qrClient;
                    String authzClientId = a.this.env.getAuthzClientId();
                    String str = this.$swid;
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    AgeBand ageBand = this.$ageBand;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(swid);
                    this.label = 1;
                    obj = aVar.a(authzClientId, str, ageBand, swid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                QRStatus status = ((QRStatusResponse) obj).getStatus();
                if (status != null) {
                    return status;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (HttpException e) {
                throw new p50.c(p50.b.UNKNOWN, "Something went wrong", e);
            } catch (IOException e2) {
                throw new p50.c(p50.b.NETWORK_ERROR, "Something went wrong", e2);
            } catch (IllegalArgumentException e3) {
                throw new p50.c(p50.b.ILLEGAL_ARGUMENT, "Unexpected null", e3);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super QRStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lt50/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lt50/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.QRCodeScanManager$getProfileByQRCode$2", f = "QRCodeScanManager.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super GetProfileByQRCodeResponse>, Object> {
        final /* synthetic */ String $qrCode;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$qrCode = str;
            this.this$0 = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$qrCode, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) throws p50.c {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LogInstrumentation.d(a.TAG, "getMinProfile(qrCode: " + this.$qrCode + "):");
                    u50.a aVar = this.this$0.qrClient;
                    String authzClientId = this.this$0.env.getAuthzClientId();
                    String str = this.$qrCode;
                    this.label = 1;
                    obj = aVar.b(authzClientId, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                GetProfileByQRCodeResponse getProfileByQRCodeResponse = (GetProfileByQRCodeResponse) obj;
                LogInstrumentation.d(a.TAG, "    Response: " + getProfileByQRCodeResponse);
                return getProfileByQRCodeResponse;
            } catch (Exception e) {
                throw this.this$0.j(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super GetProfileByQRCodeResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lt50/d;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lt50/d;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.scan.QRCodeScanManager$linkAccountByQRCode$2", f = "QRCodeScanManager.kt", i = {0}, l = {138}, m = "invokeSuspend", n = {"swid"}, s = {"L$0"}, v = 1)
    @Instrumented
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super LinkAccountByQRCodeResponse>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ LinkAccountByQRCodeRequest $linkAccountByQRCodeRequest;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(LinkAccountByQRCodeRequest linkAccountByQRCodeRequest, AgeBand ageBand, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$linkAccountByQRCodeRequest = linkAccountByQRCodeRequest;
            this.$ageBand = ageBand;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.$linkAccountByQRCodeRequest, this.$ageBand, continuation);
        }

        public final Object invokeSuspend(Object obj) throws p50.c {
            Exception exc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String swid = a.this.swidProvider.getSwid();
                    LogInstrumentation.d(a.TAG, "    Request: " + this.$linkAccountByQRCodeRequest);
                    LogInstrumentation.d(a.TAG, "        SWID: " + swid);
                    LogInstrumentation.d(a.TAG, "        GUID: " + this.$linkAccountByQRCodeRequest.getLinkAccount().getGuid());
                    try {
                        u50.a aVar = a.this.qrClient;
                        String authzClientId = a.this.env.getAuthzClientId();
                        if (swid == null) {
                            throw new p50.c(p50.b.NULL_SWID, "SWID is null", null, 4, null);
                        }
                        AgeBand ageBand = this.$ageBand;
                        LinkAccountByQRCodeRequest linkAccountByQRCodeRequest = this.$linkAccountByQRCodeRequest;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(swid);
                        this.label = 1;
                        obj = aVar.c(authzClientId, swid, ageBand, linkAccountByQRCodeRequest, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        throw a.this.j(exc);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e2) {
                        exc = e2;
                        throw a.this.j(exc);
                    }
                }
                LinkAccountByQRCodeResponse linkAccountByQRCodeResponse = (LinkAccountByQRCodeResponse) obj;
                LogInstrumentation.d(a.TAG, "    Response: " + linkAccountByQRCodeResponse);
                List<LinkedAccount> listB = linkAccountByQRCodeResponse.b();
                String value = listB.get(0).getValue();
                String value2 = listB.get(1).getValue();
                LogInstrumentation.d(a.TAG, "        Parent SWID: " + value2);
                LogInstrumentation.d(a.TAG, "        Child SWID: " + value);
                return linkAccountByQRCodeResponse;
            } catch (Exception e3) {
                e = e3;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super LinkAccountByQRCodeResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull u50.a aVar, @NotNull f fVar, @NotNull p50.d dVar) {
        Intrinsics.checkNotNullParameter(aVar, "qrClient");
        Intrinsics.checkNotNullParameter(fVar, "swidProvider");
        Intrinsics.checkNotNullParameter(dVar, "env");
        this.qrClient = aVar;
        this.swidProvider = fVar;
        this.env = dVar;
    }

    private final p50.b g(String errorMessage) {
        if (StringsKt.contains$default(errorMessage, ERROR_FETCHING_QR_CACHE, false, 2, (Object) null)) {
            return p50.b.INVALID_QR_CODE;
        }
        if (StringsKt.contains$default(errorMessage, ERROR_FETCHING_OTP_CACHE, false, 2, (Object) null)) {
            return p50.b.INVALID_OTP_CODE;
        }
        if (StringsKt.contains$default(errorMessage, ERROR_VAULT_LINKGING_CHILD_ACCOUNT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_LINKGING_CHILD_ACCOUNT, false, 2, (Object) null)) {
            return p50.b.ERROR_LINKING_CHILD_ACCOUNT;
        }
        return (StringsKt.contains$default(errorMessage, ERROR_LINKING_MANAGED_GUEST_ACCT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_CREATING_LINKING_MANAGED_ACCT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_PROCESSING_REQUEST, false, 2, (Object) null)) ? p50.b.ERROR_LINKING_ACCOUNT : p50.b.UNKNOWN;
    }

    private final String h(p50.b errorCode) {
        int i = b.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i != 1) {
            return i != 2 ? "Something went wrong" : "Invalid OTP Code";
        }
        return "Invalid QR Code";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p50.c j(Exception e2) {
        Response response;
        ResponseBody responseBodyErrorBody;
        String strString;
        p50.b bVarG = p50.b.UNKNOWN;
        if ((e2 instanceof HttpException) && (response = ((HttpException) e2).response()) != null && (responseBodyErrorBody = response.errorBody()) != null && (strString = responseBodyErrorBody.string()) != null) {
            LogInstrumentation.d(TAG, "    ErrorBody: " + strString);
            bVarG = g(strString);
        }
        return new p50.c(bVarG, h(bVarG), e2);
    }

    private final Object k(AgeBand ageBand, LinkAccountByQRCodeRequest linkAccountByQRCodeRequest, Continuation<? super LinkAccountByQRCodeResponse> continuation) {
        return i.g(g1.b(), new e(linkAccountByQRCodeRequest, ageBand, null), continuation);
    }

    @Nullable
    public final Object f(@NotNull AgeBand ageBand, @NotNull String str, @NotNull Continuation<? super QRStatus> continuation) {
        return i.g(g1.b(), new c(str, ageBand, null), continuation);
    }

    @Nullable
    public final Object i(@NotNull String str, @NotNull Continuation<? super GetProfileByQRCodeResponse> continuation) {
        return i.g(g1.b(), new d(str, this, null), continuation);
    }

    @Nullable
    public final Object l(@NotNull AgeBand ageBand, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super LinkAccountByQRCodeResponse> continuation) {
        LogInstrumentation.d(TAG, "linkManagedGuestByQRCode(guid: " + str + ", qrCode: " + str2 + "):");
        return k(ageBand, new LinkAccountByQRCodeRequest(new LinkAccount(LinkAccountType.GUID, str2, str), null, 2, null), continuation);
    }

    @Nullable
    public final Object m(@NotNull AgeBand ageBand, @NotNull String str, @NotNull String str2, @NotNull String str3, int i, @Nullable String str4, @NotNull Continuation<? super LinkAccountByQRCodeResponse> continuation) {
        LogInstrumentation.d(TAG, "linkNewAccountByQRCode(qrCode: " + str + ", firstName: " + str2 + ", lastName: " + str3 + ", age: " + i + ", dateOfBirth: " + str4 + "):");
        return k(ageBand, new LinkAccountByQRCodeRequest(new LinkAccount(LinkAccountType.PROFILE, str, null, 4, null), new Profile(new Name(str2, str3), i, str4)), continuation);
    }

    @Nullable
    public final Object n(@NotNull AgeBand ageBand, @NotNull String str, @NotNull Continuation<? super LinkAccountByQRCodeResponse> continuation) {
        LogInstrumentation.d(TAG, "linkRegisteredGuestByQRCode(qrCode: " + str + "):");
        return k(ageBand, new LinkAccountByQRCodeRequest(new LinkAccount(LinkAccountType.AUTO, str, null, 4, null), null, 2, null), continuation);
    }
}
