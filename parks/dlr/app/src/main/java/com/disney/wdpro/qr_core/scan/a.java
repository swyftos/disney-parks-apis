package com.disney.wdpro.qr_core.scan;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.scan.data.LinkAccountType;
import com.disney.wdpro.qr_core.scan.data.Name;
import com.disney.wdpro.qr_core.scan.data.Profile;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import g50.QRStatusResponse;
import h50.GetProfileByQRCodeResponse;
import h50.LinkAccount;
import h50.LinkAccountByQRCodeRequest;
import h50.LinkAccountByQRCodeResponse;
import h50.LinkedAccount;
import java.io.IOException;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u00014J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010 \u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b \u0010!J \u0010\"\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\"\u0010\u001eJB\u0010(\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/qr_core/scan/a;", "", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "Lh50/c;", "linkAccountByQRCodeRequest", "Lh50/d;", "k", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Lh50/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Lc50/b;", "j", "(Ljava/lang/Exception;)Lc50/b;", "", "errorMessage", "Lc50/a;", "g", "(Ljava/lang/String;)Lc50/a;", ResidencyVerificationHandler.ERROR_CODE, "h", "(Lc50/a;)Ljava/lang/String;", "qrCode", "Lh50/a;", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swid", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "f", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guid", "l", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "firstName", "lastName", "", "age", "dateOfBirth", "m", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li50/a;", "qrClient", "Li50/a;", "Lc50/e;", "swidProvider", "Lc50/e;", "Lc50/c;", "env", "Lc50/c;", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class a {

    @NotNull
    private final c50.c env;

    @NotNull
    private final i50.a qrClient;

    @NotNull
    private final c50.e swidProvider;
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
            int[] iArr = new int[c50.a.values().length];
            try {
                iArr[c50.a.INVALID_QR_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c50.a.INVALID_OTP_CODE.ordinal()] = 2;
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

        public final Object invokeSuspend(Object obj) throws c50.b {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a.d(a.this);
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                QRStatus status = ((QRStatusResponse) obj).getStatus();
                if (status != null) {
                    return status;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (IOException e) {
                throw new c50.b(c50.a.NETWORK_ERROR, "Something went wrong", e);
            } catch (IllegalArgumentException e2) {
                throw new c50.b(c50.a.ILLEGAL_ARGUMENT, "Unexpected null", e2);
            } catch (HttpException e3) {
                throw new c50.b(c50.a.UNKNOWN, "Something went wrong", e3);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super QRStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lh50/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lh50/a;"}, k = 3, mv = {2, 2, 0})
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

        public final Object invokeSuspend(Object obj) throws c50.b {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    GetProfileByQRCodeResponse getProfileByQRCodeResponse = (GetProfileByQRCodeResponse) obj;
                    LogInstrumentation.d(a.TAG, "    Response: " + getProfileByQRCodeResponse);
                    return getProfileByQRCodeResponse;
                }
                ResultKt.throwOnFailure(obj);
                LogInstrumentation.d(a.TAG, "getMinProfile(qrCode: " + this.$qrCode + "):");
                i50.a unused = this.this$0.qrClient;
                a.a(this.this$0);
                throw null;
            } catch (Exception e) {
                throw this.this$0.j(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super GetProfileByQRCodeResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lh50/d;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lh50/d;"}, k = 3, mv = {2, 2, 0})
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

        public final Object invokeSuspend(Object obj) throws c50.b {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a.d(a.this);
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                LinkAccountByQRCodeResponse linkAccountByQRCodeResponse = (LinkAccountByQRCodeResponse) obj;
                LogInstrumentation.d(a.TAG, "    Response: " + linkAccountByQRCodeResponse);
                List<LinkedAccount> listB = linkAccountByQRCodeResponse.b();
                String value = listB.get(0).getValue();
                String value2 = listB.get(1).getValue();
                LogInstrumentation.d(a.TAG, "        Parent SWID: " + value2);
                LogInstrumentation.d(a.TAG, "        Child SWID: " + value);
                return linkAccountByQRCodeResponse;
            } catch (Exception e) {
                throw a.this.j(e);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super LinkAccountByQRCodeResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ c50.c a(a aVar) {
        aVar.getClass();
        return null;
    }

    public static final /* synthetic */ c50.e d(a aVar) {
        aVar.getClass();
        return null;
    }

    private final c50.a g(String errorMessage) {
        if (StringsKt.contains$default(errorMessage, ERROR_FETCHING_QR_CACHE, false, 2, (Object) null)) {
            return c50.a.INVALID_QR_CODE;
        }
        if (StringsKt.contains$default(errorMessage, ERROR_FETCHING_OTP_CACHE, false, 2, (Object) null)) {
            return c50.a.INVALID_OTP_CODE;
        }
        if (StringsKt.contains$default(errorMessage, ERROR_VAULT_LINKGING_CHILD_ACCOUNT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_LINKGING_CHILD_ACCOUNT, false, 2, (Object) null)) {
            return c50.a.ERROR_LINKING_CHILD_ACCOUNT;
        }
        return (StringsKt.contains$default(errorMessage, ERROR_LINKING_MANAGED_GUEST_ACCT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_CREATING_LINKING_MANAGED_ACCT, false, 2, (Object) null) || StringsKt.contains$default(errorMessage, ERROR_PROCESSING_REQUEST, false, 2, (Object) null)) ? c50.a.ERROR_LINKING_ACCOUNT : c50.a.UNKNOWN;
    }

    private final String h(c50.a errorCode) {
        int i = b.$EnumSwitchMapping$0[errorCode.ordinal()];
        if (i != 1) {
            return i != 2 ? "Something went wrong" : "Invalid OTP Code";
        }
        return "Invalid QR Code";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c50.b j(Exception e2) {
        Response response;
        ResponseBody responseBodyErrorBody;
        String strString;
        c50.a aVarG = c50.a.UNKNOWN;
        if ((e2 instanceof HttpException) && (response = ((HttpException) e2).response()) != null && (responseBodyErrorBody = response.errorBody()) != null && (strString = responseBodyErrorBody.string()) != null) {
            LogInstrumentation.d(TAG, "    ErrorBody: " + strString);
            aVarG = g(strString);
        }
        return new c50.b(aVarG, h(aVarG), e2);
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
