package rrdmyaixwdidvtq;

import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.inmobile.BiometricAuthException;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidParameterException;
import com.inmobile.MLScoringLog;
import com.inmobile.MMEConstants;
import com.inmobile.MMENetworkingSuspendable;
import com.inmobile.MMESuspendable;
import com.inmobile.MalwareLog;
import com.inmobile.RootLog;
import com.inmobile.WhiteboxPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J)\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J5\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ)\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ)\u0010 \u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJa\u0010\"\u001a\u00020\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001d2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u00172\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010%2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010,J\u001b\u0010-\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010/J1\u00100\u001a\u00020\u00132\b\u00101\u001a\u0004\u0018\u00010\u00172\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010%H\u0096@ø\u0001\u0000¢\u0006\u0002\u00102J\u0019\u00103\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010/J\u001b\u00104\u001a\u0004\u0018\u00010\u00172\u0006\u00105\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010/J\u0019\u00106\u001a\u0002072\u0006\u0010*\u001a\u00020+H\u0096@ø\u0001\u0000¢\u0006\u0002\u00108J\u0011\u00109\u001a\u00020:H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J\u0019\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010?J%\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020A0%2\u0006\u0010B\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010CJ5\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u00132\b\u0010G\u001a\u0004\u0018\u00010\u00172\b\u0010H\u001a\u0004\u0018\u00010\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010IJ\u0011\u0010J\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J\u0019\u0010K\u001a\u00020)2\u0006\u00101\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010/J\u0011\u0010L\u001a\u00020)H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J!\u0010M\u001a\u00020N2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u0004\u0018\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010;J5\u0010Q\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u00132\b\u0010G\u001a\u0004\u0018\u00010\u00172\b\u0010H\u001a\u0004\u0018\u00010\u0017H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010IJ5\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u00132\u0012\u0010U\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0V\"\u00020WH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010XJ-\u0010Y\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u00172\u0012\u0010U\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0V\"\u00020WH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010ZJ/\u0010[\u001a\u0004\u0018\u00010\u00132\u0006\u0010S\u001a\u00020\u00172\u0012\u0010U\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0V\"\u00020WH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010ZJ5\u0010\\\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u00132\u0012\u0010U\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0V\"\u00020WH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010XR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006]"}, d2 = {"Lcom/inmobile/sse/MMESuspendableImpl;", "Lcom/inmobile/MMESuspendable;", "api", "Lcom/inmobile/sse/core/api/ApiCore;", "networking", "Lcom/inmobile/MMENetworkingSuspendable;", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/MMENetworkingSuspendable;)V", "getNetworking", "()Lcom/inmobile/MMENetworkingSuspendable;", "authenticate", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "promptInfo", "Landroidx/biometric/BiometricPrompt$PromptInfo;", "callback", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Landroidx/biometric/BiometricPrompt$AuthenticationCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateCustomerResponsePayload", "", "inAuthenticateMessage", "Lcom/inmobile/InAuthenticateMessage;", "response", "", "eventId", "priority", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateDeltaRequestPayload", "requestSelectionList", "", "toVersion", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateListRequestPayload", "version", "generateLogPayload", "logSelectionList", "customLog", "", "transactionID", "disclosureMap", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "eventType", "Lcom/inmobile/MMEConstants$MLEventType;", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generatePendingMessagesRequest", "uID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateRegistrationPayload", "deviceToken", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateUpdateDeviceTokenPayload", "getListVersion", "listType", "getLocalModelState", "Lcom/inmobile/MLScoringLog;", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMalwareDetectionState", "Lcom/inmobile/MalwareLog;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRootDetectionState", "Lcom/inmobile/RootLog;", "detectHiddenBinaries", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePayload", "", "opaqueObject", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "init", "accountGUID", "serverKeysMessage", "applicationID", "advertisingID", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "isDeviceTokenUpdated", "isRegistered", "requireAuthentication", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;", "(Landroidx/fragment/app/FragmentActivity;Landroidx/biometric/BiometricPrompt$PromptInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unRegister", "upgrade", "whiteBoxCreateItem", AppMeasurementSdk.ConditionalUserProperty.NAME, "data", "policies", "", "Lcom/inmobile/WhiteboxPolicy;", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "whiteBoxUpdateItem", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0382 implements MMESuspendable {

    /* JADX INFO: renamed from: Г0413041304130413ГГ, reason: contains not printable characters */
    public static int f15500413041304130413 = 1;

    /* JADX INFO: renamed from: ГГ041304130413ГГ, reason: contains not printable characters */
    public static int f1551041304130413 = 20;

    /* JADX INFO: renamed from: ГГ0413ГГ0413Г, reason: contains not printable characters */
    public static int f155204130413 = 0;

    /* JADX INFO: renamed from: ГГГГГ0413Г, reason: contains not printable characters */
    public static int f15530413 = 2;

    /* JADX INFO: renamed from: Ь042C042C042C042CЬ042C, reason: contains not printable characters */
    private final C0356 f1554042C042C042C042C042C;

    /* JADX INFO: renamed from: ЬЬЬЬЬ042C042C, reason: contains not printable characters */
    private final MMENetworkingSuspendable f1555042C042C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ψξξψψψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxUpdateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0383 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ц04460446цц0446ц, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1556044604460446;

        /* JADX INFO: renamed from: цц0446цц0446ц, reason: contains not printable characters */
        public final /* synthetic */ String f155804460446;

        /* JADX INFO: renamed from: ццц0446ц0446ц, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f155904460446;

        /* JADX INFO: renamed from: ццццц0446ц, reason: contains not printable characters */
        public int f15600446;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0383(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0383> continuation) {
            super(1, continuation);
            this.f155804460446 = str;
            this.f1556044604460446 = bArr;
            this.f155904460446 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: Ћ040B040BЋЋЋЋ, reason: contains not printable characters */
        public static int m3451040B040B() {
            return 2;
        }

        /* JADX INFO: renamed from: Ћ040BЋЋЋЋЋ, reason: contains not printable characters */
        public static int m3452040B() {
            return 16;
        }

        /* JADX INFO: renamed from: ЋЋ040BЋЋЋЋ, reason: contains not printable characters */
        public static int m3453040B() {
            return 1;
        }

        /* JADX INFO: renamed from: ЋЋЋ040BЋЋЋ, reason: contains not printable characters */
        public static int m3454040B() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0383 c0383 = C0382.this.new C0383(this.f155804460446, this.f1556044604460446, this.f155904460446, continuation);
            int iM3452040B = (m3452040B() + m3453040B()) * m3452040B();
            int iM3452040B2 = m3452040B();
            int iM3453040B = (iM3452040B2 * (m3453040B() + iM3452040B2)) % m3451040B040B();
            int iM3451040B040B = iM3452040B % m3451040B040B();
            m3454040B();
            return c0383;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Unit> continuation = (Continuation) obj;
            if (((m3452040B() + m3453040B()) * m3452040B()) % m3451040B040B() != m3454040B()) {
                int iM3452040B = ((m3452040B() + m3453040B()) * m3452040B()) % m3451040B040B();
                m3454040B();
            }
            return m3455045C045C045C045C045C(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f15600446;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                String str = this.f155804460446;
                byte[] bArr = this.f1556044604460446;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f155904460446;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f15600446 = 1;
                if (c0356M3450045C045C045C045C045C.m3362046B046B(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iM3452040B = m3452040B();
                    int iM3453040B = (iM3452040B * (m3453040B() + iM3452040B)) % m3451040B040B();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iM3452040B2 = m3452040B();
                    int iM3453040B2 = (iM3452040B2 * (m3453040B() + iM3452040B2)) % m3451040B040B();
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045Cќ045C045C045C045C, reason: contains not printable characters */
        public final Object m3455045C045C045C045C045C(Continuation<? super Unit> continuation) {
            int iM3452040B = ((m3452040B() + m3453040B()) * m3452040B()) % m3451040B040B();
            m3454040B();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ψξψψψψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxDestroyItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0384 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ц04460446ц0446цц, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1561044604460446;

        /* JADX INFO: renamed from: цц0446ц0446цц, reason: contains not printable characters */
        public final /* synthetic */ String f156304460446;

        /* JADX INFO: renamed from: цццц0446цц, reason: contains not printable characters */
        public int f15640446;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0384(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0384> continuation) {
            super(1, continuation);
            this.f156304460446 = str;
            this.f1561044604460446 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: ў045E045E045Eў045E045E, reason: contains not printable characters */
        public static int m3456045E045E045E045E045E() {
            return 93;
        }

        /* JADX INFO: renamed from: ў045Eўў045E045E045E, reason: contains not printable characters */
        public static int m3457045E045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўў045Eў045E045E045E, reason: contains not printable characters */
        public static int m3458045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўўў045E045E045E, reason: contains not printable characters */
        public static int m3459045E045E045E() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0384 c0384 = C0382.this.new C0384(this.f156304460446, this.f1561044604460446, continuation);
            int iM3456045E045E045E045E045E = ((m3456045E045E045E045E045E() + m3457045E045E045E045E()) * m3456045E045E045E045E045E()) % m3458045E045E045E045E();
            m3459045E045E045E();
            return c0384;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3456045E045E045E045E045E = ((m3456045E045E045E045E045E() + m3457045E045E045E045E()) * m3456045E045E045E045E045E()) % m3458045E045E045E045E();
            m3459045E045E045E();
            return m3460045C045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f15640446;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                String str = this.f156304460446;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1561044604460446;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f15640446 = 1;
                if (c0356M3450045C045C045C045C045C.m3364046B(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iM3456045E045E045E045E045E = ((m3456045E045E045E045E045E() + m3457045E045E045E045E()) * m3456045E045E045E045E045E()) % m3458045E045E045E045E();
                    m3459045E045E045E();
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                int iM3456045E045E045E045E045E2 = m3456045E045E045E045E045E();
                int iM3457045E045E045E045E = (iM3456045E045E045E045E045E2 * (m3457045E045E045E045E() + iM3456045E045E045E045E045E2)) % m3458045E045E045E045E();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045C045Cќ045C045C045C, reason: contains not printable characters */
        public final Object m3460045C045C045C045C045C(Continuation<? super Unit> continuation) {
            C0384 c0384Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM3456045E045E045E045E045E = m3456045E045E045E045E045E();
            int iM3457045E045E045E045E = (iM3456045E045E045E045E045E * (m3457045E045E045E045E() + iM3456045E045E045E045E045E)) % m3458045E045E045E045E();
            return c0384Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ψψξψψψψ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxReadItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0385 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ц0446044604460446цц, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f15650446044604460446;

        /* JADX INFO: renamed from: цц044604460446цц, reason: contains not printable characters */
        public final /* synthetic */ String f1567044604460446;

        /* JADX INFO: renamed from: ццц04460446цц, reason: contains not printable characters */
        public int f156804460446;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0385(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0385> continuation) {
            super(1, continuation);
            this.f1567044604460446 = str;
            this.f15650446044604460446 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: ў045E045Eў045E045E045E, reason: contains not printable characters */
        public static int m3461045E045E045E045E045E() {
            return 55;
        }

        /* JADX INFO: renamed from: ў045Eў045E045E045E045E, reason: contains not printable characters */
        public static int m3462045E045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўў045E045E045E045E045E, reason: contains not printable characters */
        public static int m3463045E045E045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўўў045E045E045E045E, reason: contains not printable characters */
        public static int m3464045E045E045E045E() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM3461045E045E045E045E045E = m3461045E045E045E045E045E();
            int iM3464045E045E045E045E = (iM3461045E045E045E045E045E * (m3464045E045E045E045E() + iM3461045E045E045E045E045E)) % m3462045E045E045E045E045E();
            C0385 c0385 = C0382.this.new C0385(this.f1567044604460446, this.f15650446044604460446, continuation);
            int iM3461045E045E045E045E045E2 = m3461045E045E045E045E045E();
            int iM3464045E045E045E045E2 = (iM3461045E045E045E045E045E2 * (m3464045E045E045E045E() + iM3461045E045E045E045E045E2)) % m3462045E045E045E045E045E();
            return c0385;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3461045E045E045E045E045E = m3461045E045E045E045E045E() + m3464045E045E045E045E();
            int iM3461045E045E045E045E045E2 = m3461045E045E045E045E045E();
            int iM3461045E045E045E045E045E3 = m3461045E045E045E045E045E();
            int iM3464045E045E045E045E = (iM3461045E045E045E045E045E3 * (m3464045E045E045E045E() + iM3461045E045E045E045E045E3)) % m3462045E045E045E045E045E();
            int iM3462045E045E045E045E045E = (iM3461045E045E045E045E045E * iM3461045E045E045E045E045E2) % m3462045E045E045E045E045E();
            m3463045E045E045E045E045E();
            return m3465045C045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object obj2;
            int iM3461045E045E045E045E045E = m3461045E045E045E045E045E();
            int iM3464045E045E045E045E = (iM3461045E045E045E045E045E * (m3464045E045E045E045E() + iM3461045E045E045E045E045E)) % m3462045E045E045E045E045E();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f156804460446;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0382 c0382 = C0382.this;
                    String str = this.f1567044604460446;
                    WhiteboxPolicy[] whiteboxPolicyArr = this.f15650446044604460446;
                    Result.Companion companion = Result.Companion;
                    int iM3461045E045E045E045E045E2 = m3461045E045E045E045E045E();
                    int iM3464045E045E045E045E2 = (iM3461045E045E045E045E045E2 * (m3464045E045E045E045E() + iM3461045E045E045E045E045E2)) % m3462045E045E045E045E045E();
                    C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(c0382);
                    WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                    this.f156804460446 = 1;
                    obj = c0356M3450045C045C045C045C045C.m3361046B046B(str, whiteboxPolicyArr2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            InMobileException inMobileException = Result.exceptionOrNull-impl(obj2);
            if (inMobileException == null) {
                return obj2;
            }
            if ((inMobileException instanceof InMobileException) && Intrinsics.areEqual(inMobileException.getMessage(), "FILE_DOES_NOT_EXIST")) {
                return null;
            }
            throw inMobileException;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: renamed from: ќќќ045C045C045C045C, reason: contains not printable characters */
        public final Object m3465045C045C045C045C(Continuation<? super byte[]> continuation) throws InMobileException {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM3461045E045E045E045E045E = m3461045E045E045E045E045E();
            int iM3464045E045E045E045E = (iM3461045E045E045E045E045E * (m3464045E045E045E045E() + iM3461045E045E045E045E045E)) % m3462045E045E045E045E045E();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυυυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateUpdateDeviceTokenPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {326}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0386 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: јј04580458ј0458ј, reason: contains not printable characters */
        public final /* synthetic */ String f1570045804580458;

        /* JADX INFO: renamed from: јјј0458ј0458ј, reason: contains not printable characters */
        public int f157104580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0386(String str, Continuation<? super C0386> continuation) {
            super(1, continuation);
            this.f1570045804580458 = str;
        }

        /* JADX INFO: renamed from: Г04130413ГГ04130413, reason: contains not printable characters */
        public static int m34660413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г0413Г04130413, reason: contains not printable characters */
        public static int m34670413041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413ГГ04130413, reason: contains not printable characters */
        public static int m3468041304130413() {
            return 84;
        }

        /* JADX INFO: renamed from: ГГГ0413Г04130413, reason: contains not printable characters */
        public static int m3469041304130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0386 c0386 = C0382.this.new C0386(this.f1570045804580458, continuation);
            int iM3468041304130413 = ((m3468041304130413() + m3469041304130413()) * m3468041304130413()) % m34670413041304130413();
            m34660413041304130413();
            return c0386;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM3470045C045C045C = m3470045C045C045C((Continuation) obj);
            if (((m3468041304130413() + m3469041304130413()) * m3468041304130413()) % m34670413041304130413() != m34660413041304130413()) {
                int iM3468041304130413 = m3468041304130413();
                int iM3469041304130413 = (iM3468041304130413 * (m3469041304130413() + iM3468041304130413)) % m34670413041304130413();
            }
            return objM3470045C045C045C;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f157104580458;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM3468041304130413 = ((m3468041304130413() + m3469041304130413()) * m3468041304130413()) % m34670413041304130413();
                m34660413041304130413();
                throw illegalStateException;
            }
            int iM3468041304130414 = m3468041304130413();
            int iM3469041304130413 = (iM3468041304130414 * (m3469041304130413() + iM3468041304130414)) % m34670413041304130413();
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            String str = this.f1570045804580458;
            this.f157104580458 = 1;
            Object objM33430429042904290429 = c0356M3450045C045C045C045C045C.m33430429042904290429(str, this);
            return objM33430429042904290429 == coroutine_suspended ? coroutine_suspended : objM33430429042904290429;
        }

        /* JADX INFO: renamed from: ќќќ045C045Cќ045C, reason: contains not printable characters */
        public final Object m3470045C045C045C(Continuation<? super byte[]> continuation) {
            int iM3468041304130413 = ((m3468041304130413() + m3469041304130413()) * m3468041304130413()) % m34670413041304130413();
            m34660413041304130413();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM3468041304130414 = m3468041304130413();
            int iM3469041304130413 = (iM3468041304130414 * (m3469041304130413() + iM3468041304130414)) % m34670413041304130413();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυυϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isDeviceTokenUpdated$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0387 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: ј0458045804580458ј0458, reason: contains not printable characters */
        public final /* synthetic */ String f157204580458045804580458;

        /* JADX INFO: renamed from: ј0458ј04580458ј0458, reason: contains not printable characters */
        public int f15730458045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0387(String str, Continuation<? super C0387> continuation) {
            super(1, continuation);
            this.f157204580458045804580458 = str;
        }

        /* JADX INFO: renamed from: ў045E045E045Eў045Eў, reason: contains not printable characters */
        public static int m3471045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ў045Eў045Eў045Eў, reason: contains not printable characters */
        public static int m3472045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўў045E045Eў045Eў, reason: contains not printable characters */
        public static int m3473045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўўў045Eў045Eў, reason: contains not printable characters */
        public static int m3474045E045E() {
            return 68;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0387 c0387 = C0382.this.new C0387(this.f157204580458045804580458, continuation);
            int iM3474045E045E = m3474045E045E();
            int iM3473045E045E045E = (iM3474045E045E * (m3473045E045E045E() + iM3474045E045E)) % m3471045E045E045E045E();
            int iM3474045E045E2 = m3474045E045E();
            int iM3473045E045E045E2 = (iM3474045E045E2 * (m3473045E045E045E() + iM3474045E045E2)) % m3471045E045E045E045E();
            return c0387;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3474045E045E = m3474045E045E();
            if ((iM3474045E045E * (m3473045E045E045E() + iM3474045E045E)) % m3471045E045E045E045E() != 0) {
                int iM3474045E045E2 = ((m3474045E045E() + m3473045E045E045E()) * m3474045E045E()) % m3471045E045E045E045E();
                m3472045E045E045E();
            }
            return m3475045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f15730458045804580458 != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM3474045E045E = ((m3474045E045E() + m3473045E045E045E()) * m3474045E045E()) % m3471045E045E045E045E();
                m3472045E045E045E();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            int iM3474045E045E2 = m3474045E045E();
            int iM3473045E045E045E = (iM3474045E045E2 * (m3473045E045E045E() + iM3474045E045E2)) % m3471045E045E045E045E();
            return Boxing.boxBoolean(c0356M3450045C045C045C045C045C.m33490429042904290429(this.f157204580458045804580458));
        }

        /* JADX INFO: renamed from: ќќќ045Cќ045C045C, reason: contains not printable characters */
        public final Object m3475045C045C045C(Continuation<? super Boolean> continuation) {
            C0387 c0387Create = create(continuation);
            int iM3474045E045E = ((m3474045E045E() + m3473045E045E045E()) * m3474045E045E()) % m3471045E045E045E045E();
            m3472045E045E045E();
            int iM3474045E045E2 = ((m3474045E045E() + m3473045E045E045E()) * m3474045E045E()) % m3471045E045E045E045E();
            m3472045E045E045E();
            return c0387Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυϒυυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$unRegister$2", f = "MMESuspendableImpl.kt", i = {1}, l = {170, 174}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class C0388 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ј045804580458ј04580458, reason: contains not printable characters */
        public Object f157504580458045804580458;

        /* JADX INFO: renamed from: јјјј045804580458, reason: contains not printable characters */
        public int f1577045804580458;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυϒυυυ$ϒϒϒυυυυ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0389 extends Lambda implements Function0<String> {

            /* JADX INFO: renamed from: јј0458ј045804580458, reason: contains not printable characters */
            public static final C0389 f15780458045804580458;

            static {
                C0389 c0389 = new C0389();
                int iM3480045E045E045E045E = m3480045E045E045E045E();
                int iM3483045E045E045E = (iM3480045E045E045E045E * (m3483045E045E045E() + iM3480045E045E045E045E)) % m3481045E045E045E045E();
                f15780458045804580458 = c0389;
                int iM3480045E045E045E045E2 = ((m3480045E045E045E045E() + m3483045E045E045E()) * m3480045E045E045E045E()) % m3481045E045E045E045E();
                m3482045E045E045E045E();
            }

            public C0389() {
                super(0);
            }

            /* JADX INFO: renamed from: ў045E045Eў045Eў045E, reason: contains not printable characters */
            public static int m3480045E045E045E045E() {
                return 80;
            }

            /* JADX INFO: renamed from: ў045Eў045E045Eў045E, reason: contains not printable characters */
            public static int m3481045E045E045E045E() {
                return 2;
            }

            /* JADX INFO: renamed from: ўў045E045E045Eў045E, reason: contains not printable characters */
            public static int m3482045E045E045E045E() {
                return 0;
            }

            /* JADX INFO: renamed from: ўўў045E045Eў045E, reason: contains not printable characters */
            public static int m3483045E045E045E() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                if (((m3480045E045E045E045E() + m3483045E045E045E()) * m3480045E045E045E045E()) % m3481045E045E045E045E() != m3482045E045E045E045E()) {
                    int iM3480045E045E045E045E = ((m3480045E045E045E045E() + m3483045E045E045E()) * m3480045E045E045E045E()) % m3481045E045E045E045E();
                    m3482045E045E045E045E();
                }
                return m3484045C045C045C045C045C();
            }

            /* JADX INFO: renamed from: ќ045C045C045Cќ045C045C, reason: contains not printable characters */
            public final String m3484045C045C045C045C045C() {
                int iM3480045E045E045E045E = m3480045E045E045E045E();
                int iM3483045E045E045E = iM3480045E045E045E045E * (m3483045E045E045E() + iM3480045E045E045E045E);
                int iM3480045E045E045E045E2 = m3480045E045E045E045E();
                int iM3483045E045E045E2 = (iM3480045E045E045E045E2 * (m3483045E045E045E() + iM3480045E045E045E045E2)) % m3481045E045E045E045E();
                int iM3481045E045E045E045E = iM3483045E045E045E % m3481045E045E045E045E();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }
        }

        public C0388(Continuation<? super C0388> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: ў045E045E045Eўў045E, reason: contains not printable characters */
        public static int m3476045E045E045E045E() {
            return 73;
        }

        /* JADX INFO: renamed from: ў045Eўў045Eў045E, reason: contains not printable characters */
        public static int m3477045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўўў045Eў045E, reason: contains not printable characters */
        public static int m3478045E045E() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0388 c0388 = C0382.this.new C0388(continuation);
            int iM3476045E045E045E045E = m3476045E045E045E045E();
            int iM3478045E045E = (iM3476045E045E045E045E * (m3478045E045E() + iM3476045E045E045E045E)) % m3477045E045E045E();
            return c0388;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3476045E045E045E045E = m3476045E045E045E045E();
            int iM3478045E045E = (iM3476045E045E045E045E * (m3478045E045E() + iM3476045E045E045E045E)) % m3477045E045E045E();
            int iM3476045E045E045E045E2 = m3476045E045E045E045E();
            int iM3478045E045E2 = (iM3476045E045E045E045E2 * (m3478045E045E() + iM3476045E045E045E045E2)) % m3477045E045E045E();
            return m3479045C045C045C((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x008b A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1577045804580458;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0382 c0382 = C0382.this;
                    Result.Companion companion = Result.Companion;
                    C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(c0382);
                    this.f1577045804580458 = 1;
                    obj = c0356M3450045C045C045C045C045C.m3350042904290429(this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.f157504580458045804580458;
                    ResultKt.throwOnFailure(obj);
                }
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
                obj2 = Result.constructor-impl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                C0491.m4011047F047F047F(C0456.f1863043E043E, th2, C0389.f15780458045804580458);
            }
            int iM3476045E045E045E045E = m3476045E045E045E045E();
            int iM3478045E045E = (iM3476045E045E045E045E * (m3478045E045E() + iM3476045E045E045E045E)) % m3477045E045E045E();
            C0356 c0356M3450045C045C045C045C045C2 = C0382.m3450045C045C045C045C045C(C0382.this);
            int iM3476045E045E045E045E2 = m3476045E045E045E045E();
            int iM3478045E045E2 = (iM3476045E045E045E045E2 * (m3478045E045E() + iM3476045E045E045E045E2)) % m3477045E045E045E();
            this.f157504580458045804580458 = obj2;
            this.f1577045804580458 = 2;
            if (c0356M3450045C045C045C045C045C2.m333904290429042904290429(this) != coroutine_suspended) {
                obj3 = obj2;
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
            }
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ќќќќ045C045C045C, reason: contains not printable characters */
        public final Object m3479045C045C045C(Continuation<? super byte[]> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυϒυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateListRequestPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0390 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ј0458ј0458јјј, reason: contains not printable characters */
        public final /* synthetic */ String f158004580458;

        /* JADX INFO: renamed from: јј0458јјјј, reason: contains not printable characters */
        public int f15810458;

        /* JADX INFO: renamed from: јјј0458јјј, reason: contains not printable characters */
        public final /* synthetic */ List<String> f15820458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0390(List<String> list, String str, Continuation<? super C0390> continuation) {
            super(1, continuation);
            this.f15820458 = list;
            this.f158004580458 = str;
        }

        /* JADX INFO: renamed from: Г04130413ГГГ0413, reason: contains not printable characters */
        public static int m3485041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г0413ГГ0413, reason: contains not printable characters */
        public static int m3486041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413ГГГ0413, reason: contains not printable characters */
        public static int m348704130413() {
            return 54;
        }

        /* JADX INFO: renamed from: ГГГ0413ГГ0413, reason: contains not printable characters */
        public static int m348804130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0390 c0390 = C0382.this.new C0390(this.f15820458, this.f158004580458, continuation);
            int iM348704130413 = ((m348704130413() + m348804130413()) * m348704130413()) % m3486041304130413();
            m3485041304130413();
            int iM348704130414 = m348704130413();
            int iM348804130413 = (iM348704130414 * (m348804130413() + iM348704130414)) % m3486041304130413();
            return c0390;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM348704130413 = m348704130413();
            int iM348804130413 = (iM348704130413 * (m348804130413() + iM348704130413)) % m3486041304130413();
            return m3489045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f15810458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            List<String> list = this.f15820458;
            String str = this.f158004580458;
            this.f15810458 = 1;
            Object objM335504290429 = c0356M3450045C045C045C045C045C.m335504290429(list, str, this);
            return objM335504290429 == coroutine_suspended ? coroutine_suspended : objM335504290429;
        }

        /* JADX INFO: renamed from: ќќќќ045Cќ045C, reason: contains not printable characters */
        public final Object m3489045C045C(Continuation<? super byte[]> continuation) {
            int iM348704130413 = (m348704130413() + m348804130413()) * m348704130413();
            int iM348704130414 = ((m348704130413() + m348804130413()) * m348704130413()) % m3486041304130413();
            m3485041304130413();
            int iM3486041304130413 = iM348704130413 % m3486041304130413();
            m3485041304130413();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυυϒϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getRootDetectionState$2", f = "MMESuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0391 extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {

        /* JADX INFO: renamed from: ј04580458045804580458ј, reason: contains not printable characters */
        public int f158304580458045804580458;

        /* JADX INFO: renamed from: ј0458јјјј0458, reason: contains not printable characters */
        public final /* synthetic */ boolean f158404580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0391(boolean z, Continuation<? super C0391> continuation) {
            super(1, continuation);
            this.f158404580458 = z;
        }

        /* JADX INFO: renamed from: ў045E045E045Eўўў, reason: contains not printable characters */
        public static int m3490045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ў045Eў045Eўўў, reason: contains not printable characters */
        public static int m3491045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўў045E045Eўўў, reason: contains not printable characters */
        public static int m3492045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўў045Eўўў, reason: contains not printable characters */
        public static int m3493045E() {
            return 10;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM3493045E = m3493045E();
            int iM3491045E045E = (iM3493045E * (m3491045E045E() + iM3493045E)) % m3492045E045E();
            C0391 c0391 = C0382.this.new C0391(this.f158404580458, continuation);
            int iM3493045E2 = m3493045E();
            int iM3491045E045E2 = (iM3493045E2 * (m3491045E045E() + iM3493045E2)) % m3492045E045E();
            return c0391;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3493045E = (m3493045E() + m3491045E045E()) * m3493045E();
            int iM3492045E045E = m3492045E045E();
            int iM3493045E2 = m3493045E();
            int iM3491045E045E = (iM3493045E2 * (m3491045E045E() + iM3493045E2)) % m3492045E045E();
            int i = iM3493045E % iM3492045E045E;
            m3490045E045E045E();
            return m3494045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f158304580458045804580458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM3493045E = m3493045E();
                int iM3491045E045E = (iM3493045E * (m3491045E045E() + iM3493045E)) % m3492045E045E();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            boolean z = this.f158404580458;
            this.f158304580458045804580458 = 1;
            Object objM335804290429 = c0356M3450045C045C045C045C045C.m335804290429(z, this);
            if (objM335804290429 != coroutine_suspended) {
                return objM335804290429;
            }
            int iM3493045E2 = m3493045E();
            int iM3491045E045E2 = (iM3493045E2 * (m3491045E045E() + iM3493045E2)) % m3492045E045E();
            return coroutine_suspended;
        }

        /* JADX INFO: renamed from: ќќќќќ045C045C, reason: contains not printable characters */
        public final Object m3494045C045C(Continuation<? super RootLog> continuation) {
            if (((m3493045E() + m3491045E045E()) * m3493045E()) % m3492045E045E() != m3490045E045E045E()) {
                int iM3493045E = m3493045E();
                int iM3491045E045E = (iM3493045E * (m3491045E045E() + iM3493045E)) % m3492045E045E();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒυυυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$upgrade$2", f = "MMESuspendableImpl.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0392 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ц0446ццццц, reason: contains not printable characters */
        public final /* synthetic */ String f15860446;

        /* JADX INFO: renamed from: цц0446цццц, reason: contains not printable characters */
        public final /* synthetic */ String f15870446;

        /* JADX INFO: renamed from: ј04580458ј045804580458, reason: contains not printable characters */
        public int f158804580458045804580458;

        /* JADX INFO: renamed from: ј0458ј0458045804580458, reason: contains not printable characters */
        public final /* synthetic */ String f158904580458045804580458;

        /* JADX INFO: renamed from: јј04580458045804580458, reason: contains not printable characters */
        public final /* synthetic */ byte[] f159004580458045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0392(String str, byte[] bArr, String str2, String str3, Continuation<? super C0392> continuation) {
            super(1, continuation);
            this.f158904580458045804580458 = str;
            this.f159004580458045804580458 = bArr;
            this.f15860446 = str2;
            this.f15870446 = str3;
        }

        /* JADX INFO: renamed from: ў045E045E045E045Eў045E, reason: contains not printable characters */
        public static int m3495045E045E045E045E045E() {
            return 39;
        }

        /* JADX INFO: renamed from: ў045Eўўў045E045E, reason: contains not printable characters */
        public static int m3496045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўў045Eўў045E045E, reason: contains not printable characters */
        public static int m3497045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўўўў045E045E, reason: contains not printable characters */
        public static int m3498045E045E() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM3495045E045E045E045E045E = m3495045E045E045E045E045E();
            if ((iM3495045E045E045E045E045E * (m3496045E045E045E() + iM3495045E045E045E045E045E)) % m3497045E045E045E() != 0) {
                int iM3495045E045E045E045E045E2 = m3495045E045E045E045E045E();
                int iM3496045E045E045E = (iM3495045E045E045E045E045E2 * (m3496045E045E045E() + iM3495045E045E045E045E045E2)) % m3497045E045E045E();
            }
            return C0382.this.new C0392(this.f158904580458045804580458, this.f159004580458045804580458, this.f15860446, this.f15870446, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m3495045E045E045E045E045E() + m3496045E045E045E()) * m3495045E045E045E045E045E()) % m3497045E045E045E() != m3498045E045E()) {
                int iM3495045E045E045E045E045E = ((m3495045E045E045E045E045E() + m3496045E045E045E()) * m3495045E045E045E045E045E()) % m3497045E045E045E();
                m3498045E045E();
            }
            return m3499045C045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f158804580458045804580458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            String str = this.f158904580458045804580458;
            byte[] bArr = this.f159004580458045804580458;
            String str2 = this.f15860446;
            String str3 = this.f15870446;
            if (((m3495045E045E045E045E045E() + m3496045E045E045E()) * m3495045E045E045E045E045E()) % m3497045E045E045E() != m3498045E045E()) {
                int iM3495045E045E045E045E045E = ((m3495045E045E045E045E045E() + m3496045E045E045E()) * m3495045E045E045E045E045E()) % m3497045E045E045E();
                m3498045E045E();
            }
            this.f158804580458045804580458 = 1;
            Object objM3363046B = c0356M3450045C045C045C045C045C.m3363046B(str, bArr, str2, str3, null, this);
            return objM3363046B == coroutine_suspended ? coroutine_suspended : objM3363046B;
        }

        /* JADX INFO: renamed from: ќ045Cќќ045C045C045C, reason: contains not printable characters */
        public final Object m3499045C045C045C045C(Continuation<? super byte[]> continuation) {
            int iM3495045E045E045E045E045E = m3495045E045E045E045E045E();
            int iM3496045E045E045E = (iM3495045E045E045E045E045E * (m3496045E045E045E() + iM3495045E045E045E045E045E)) % m3497045E045E045E();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒυυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generatePendingMessagesRequest$2", f = "MMESuspendableImpl.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0393 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ј0458045804580458јј, reason: contains not printable characters */
        public final /* synthetic */ String f15920458045804580458;

        /* JADX INFO: renamed from: ј0458ј04580458јј, reason: contains not printable characters */
        public int f1593045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0393(String str, Continuation<? super C0393> continuation) {
            super(1, continuation);
            this.f15920458045804580458 = str;
        }

        /* JADX INFO: renamed from: Г04130413Г0413Г0413, reason: contains not printable characters */
        public static int m35000413041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: Г0413Г04130413Г0413, reason: contains not printable characters */
        public static int m35010413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: ГГ0413Г0413Г0413, reason: contains not printable characters */
        public static int m3502041304130413() {
            return 71;
        }

        /* JADX INFO: renamed from: ГГГ04130413Г0413, reason: contains not printable characters */
        public static int m3503041304130413() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return C0382.this.new C0393(this.f15920458045804580458, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3502041304130413 = ((m3502041304130413() + m35000413041304130413()) * m3502041304130413()) % m3503041304130413();
            m35010413041304130413();
            return m3504045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            int iM3502041304130413 = m3502041304130413();
            int iM35000413041304130413 = (iM3502041304130413 * (m35000413041304130413() + iM3502041304130413)) % m3503041304130413();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1593045804580458;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                String str = this.f15920458045804580458;
                this.f1593045804580458 = 1;
                Object objM3348042904290429 = c0356M3450045C045C045C045C045C.m3348042904290429(str, this);
                return objM3348042904290429 == coroutine_suspended ? coroutine_suspended : objM3348042904290429;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM3502041304130414 = m3502041304130413();
            int iM35000413041304130414 = (iM3502041304130414 * (m35000413041304130413() + iM3502041304130414)) % m3503041304130413();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ќќ045Cќ045Cќ045C, reason: contains not printable characters */
        public final Object m3504045C045C045C(Continuation<? super byte[]> continuation) {
            C0393 c0393Create = create(continuation);
            int iM3502041304130413 = ((m3502041304130413() + m35000413041304130413()) * m3502041304130413()) % m3503041304130413();
            m35010413041304130413();
            Unit unit = Unit.INSTANCE;
            int iM3502041304130414 = m3502041304130413();
            int iM35000413041304130413 = (iM3502041304130414 * (m35000413041304130413() + iM3502041304130414)) % m3503041304130413();
            return c0393Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒυϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$init$2", f = "MMESuspendableImpl.kt", i = {}, l = {DelegateType.MAGIC_BAND_PURCHASED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0394 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ј045804580458јј0458, reason: contains not printable characters */
        public final /* synthetic */ String f15950458045804580458;

        /* JADX INFO: renamed from: ј0458ј0458јј0458, reason: contains not printable characters */
        public int f1596045804580458;

        /* JADX INFO: renamed from: ј0458јј0458ј0458, reason: contains not printable characters */
        public final /* synthetic */ String f1597045804580458;

        /* JADX INFO: renamed from: јј0458ј0458ј0458, reason: contains not printable characters */
        public final /* synthetic */ String f1599045804580458;

        /* JADX INFO: renamed from: јјјј0458ј0458, reason: contains not printable characters */
        public final /* synthetic */ byte[] f160004580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0394(String str, byte[] bArr, String str2, String str3, Continuation<? super C0394> continuation) {
            super(1, continuation);
            this.f15950458045804580458 = str;
            this.f160004580458 = bArr;
            this.f1597045804580458 = str2;
            this.f1599045804580458 = str3;
        }

        /* JADX INFO: renamed from: ў045E045E045E045Eўў, reason: contains not printable characters */
        public static int m3505045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ў045Eў045E045Eўў, reason: contains not printable characters */
        public static int m3506045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўў045E045E045Eўў, reason: contains not printable characters */
        public static int m3507045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўўў045E045Eўў, reason: contains not printable characters */
        public static int m3508045E045E() {
            return 66;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0394 c0394 = C0382.this.new C0394(this.f15950458045804580458, this.f160004580458, this.f1597045804580458, this.f1599045804580458, continuation);
            int iM3508045E045E = m3508045E045E();
            if ((iM3508045E045E * (m3507045E045E045E() + iM3508045E045E)) % m3505045E045E045E045E() != 0) {
                int iM3508045E045E2 = m3508045E045E();
                int iM3507045E045E045E = (iM3508045E045E2 * (m3507045E045E045E() + iM3508045E045E2)) % m3505045E045E045E045E();
            }
            return c0394;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1596045804580458;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                String str = this.f15950458045804580458;
                int iM3508045E045E = m3508045E045E();
                int iM3507045E045E045E = (iM3508045E045E * (m3507045E045E045E() + iM3508045E045E)) % m3505045E045E045E045E();
                byte[] bArr = this.f160004580458;
                String str2 = this.f1597045804580458;
                String str3 = this.f1599045804580458;
                int iM3508045E045E2 = ((m3508045E045E() + m3507045E045E045E()) * m3508045E045E()) % m3505045E045E045E045E();
                m3506045E045E045E();
                this.f1596045804580458 = 1;
                if (c0356M3450045C045C045C045C045C.m334104290429042904290429(str, bArr, str2, str3, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: ќќ045Cќќ045C045C, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m3508045E045E() + m3507045E045E045E()) * m3508045E045E()) % m3505045E045E045E045E() != m3506045E045E045E()) {
                int iM3508045E045E = m3508045E045E();
                int iM3507045E045E045E = (iM3508045E045E * (m3507045E045E045E() + iM3508045E045E)) % m3505045E045E045E045E();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒϒυυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$requireAuthentication$2", f = "MMESuspendableImpl.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0395 extends SuspendLambda implements Function1<Continuation<? super BiometricPrompt.AuthenticationResult>, Object> {

        /* JADX INFO: renamed from: ј0458ј0458ј04580458, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.PromptInfo f16020458045804580458;

        /* JADX INFO: renamed from: јј0458јј04580458, reason: contains not printable characters */
        public int f1603045804580458;

        /* JADX INFO: renamed from: јјј0458ј04580458, reason: contains not printable characters */
        public final /* synthetic */ FragmentActivity f1604045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0395(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, Continuation<? super C0395> continuation) {
            super(1, continuation);
            this.f1604045804580458 = fragmentActivity;
            this.f16020458045804580458 = promptInfo;
        }

        /* JADX INFO: renamed from: ў045E045E045E045E045Eў, reason: contains not printable characters */
        public static int m3510045E045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ў045Eў045E045E045Eў, reason: contains not printable characters */
        public static int m3511045E045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўў045E045E045E045Eў, reason: contains not printable characters */
        public static int m3512045E045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўўў045E045E045Eў, reason: contains not printable characters */
        public static int m3513045E045E045E() {
            return 96;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0395 c0395 = C0382.this.new C0395(this.f1604045804580458, this.f16020458045804580458, continuation);
            int iM3513045E045E045E = m3513045E045E045E();
            int iM3512045E045E045E045E = (iM3513045E045E045E * (m3512045E045E045E045E() + iM3513045E045E045E)) % m3510045E045E045E045E045E();
            int iM3513045E045E045E2 = m3513045E045E045E();
            int iM3512045E045E045E045E2 = (iM3513045E045E045E2 * (m3512045E045E045E045E() + iM3513045E045E045E2)) % m3510045E045E045E045E045E();
            return c0395;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3513045E045E045E = ((m3513045E045E045E() + m3512045E045E045E045E()) * m3513045E045E045E()) % m3510045E045E045E045E045E();
            m3511045E045E045E045E();
            return m3514045C045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iM3513045E045E045E = ((m3513045E045E045E() + m3512045E045E045E045E()) * m3513045E045E045E()) % m3510045E045E045E045E045E();
            m3511045E045E045E045E();
            int i = this.f1603045804580458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            C0382.m3450045C045C045C045C045C(C0382.this).m33520429042904290429(this.f1604045804580458, this.f16020458045804580458, new BiometricPrompt.AuthenticationCallback() { // from class: rrdmyaixwdidvtq.ϒυυυϒϒυ.ϒυϒϒυυυ.1

                /* JADX INFO: renamed from: ў045E045Eўўў045E, reason: contains not printable characters */
                public static int f1605045E045E045E = 2;

                /* JADX INFO: renamed from: ў045Eўўўў045E, reason: contains not printable characters */
                public static int f1606045E045E = 0;

                /* JADX INFO: renamed from: ўў045Eўўў045E, reason: contains not printable characters */
                public static int f1607045E045E = 1;

                /* JADX INFO: renamed from: ўўўўўў045E, reason: contains not printable characters */
                public static int f1608045E = 32;

                /* JADX INFO: renamed from: ў045Eў045Eўў045E, reason: contains not printable characters */
                public static int m3515045E045E045E() {
                    return 0;
                }

                /* JADX INFO: renamed from: ўў045E045Eўў045E, reason: contains not printable characters */
                public static int m3516045E045E045E() {
                    return 1;
                }

                /* JADX INFO: renamed from: ўўў045Eўў045E, reason: contains not printable characters */
                public static int m3517045E045E() {
                    return 64;
                }

                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    int i2 = f1608045E;
                    if (((f1607045E045E + i2) * i2) % f1605045E045E045E != f1606045E045E) {
                        f1608045E = 99;
                        f1606045E045E = m3517045E045E();
                    }
                    Intrinsics.checkNotNullParameter(errString, "errString");
                    int i3 = f1608045E;
                    if ((i3 * (f1607045E045E + i3)) % f1605045E045E045E != 0) {
                        f1608045E = 9;
                        f1606045E045E = m3517045E045E();
                    }
                    super.onAuthenticationError(errorCode, errString);
                    completableDeferredCompletableDeferred$default.completeExceptionally(new BiometricAuthException(errorCode, errString));
                }

                public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (((f1608045E + m3516045E045E045E()) * f1608045E) % f1605045E045E045E != m3515045E045E045E()) {
                        f1608045E = 40;
                        f1606045E045E = m3517045E045E();
                    }
                    super.onAuthenticationSucceeded(result);
                    completableDeferredCompletableDeferred$default.complete(result);
                    int i2 = f1608045E;
                    if ((i2 * (f1607045E045E + i2)) % f1605045E045E045E != 0) {
                        f1608045E = m3517045E045E();
                        f1606045E045E = 96;
                    }
                }
            });
            int iM3513045E045E045E2 = ((m3513045E045E045E() + m3512045E045E045E045E()) * m3513045E045E045E()) % m3510045E045E045E045E045E();
            m3511045E045E045E045E();
            this.f1603045804580458 = 1;
            Object objAwait = completableDeferredCompletableDeferred$default.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        /* JADX INFO: renamed from: ќќ045C045Cќ045C045C, reason: contains not printable characters */
        public final Object m3514045C045C045C045C(Continuation<? super BiometricPrompt.AuthenticationResult> continuation) {
            C0395 c0395Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((m3513045E045E045E() + m3512045E045E045E045E()) * m3513045E045E045E()) % m3510045E045E045E045E045E() != m3511045E045E045E045E()) {
                int iM3513045E045E045E = ((m3513045E045E045E() + m3512045E045E045E045E()) * m3513045E045E045E()) % m3510045E045E045E045E045E();
                m3511045E045E045E045E();
            }
            return c0395Create.invokeSuspend(unit);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒϒυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateCustomerResponsePayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0396 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬ042C042C042C, reason: contains not printable characters */
        public final /* synthetic */ String f1611042C042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬЬ042C042C042C, reason: contains not printable characters */
        public final /* synthetic */ String f1612042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042CЬ042C042C, reason: contains not printable characters */
        public int f1613042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042CЬ042C042C042C, reason: contains not printable characters */
        public final /* synthetic */ String f1614042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬ042C042C042C, reason: contains not printable characters */
        public final /* synthetic */ InAuthenticateMessage f1615042C042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0396(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super C0396> continuation) {
            super(1, continuation);
            this.f1615042C042C042C = inAuthenticateMessage;
            this.f1612042C042C042C042C = str;
            this.f1614042C042C042C042C = str2;
            this.f1611042C042C042C042C042C = str3;
        }

        /* JADX INFO: renamed from: Г04130413Г04130413Г, reason: contains not printable characters */
        public static int m35180413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г041304130413Г, reason: contains not printable characters */
        public static int m35190413041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413Г04130413Г, reason: contains not printable characters */
        public static int m3520041304130413() {
            return 8;
        }

        /* JADX INFO: renamed from: ГГГ041304130413Г, reason: contains not printable characters */
        public static int m3521041304130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0396 c0396 = C0382.this.new C0396(this.f1615042C042C042C, this.f1612042C042C042C042C, this.f1614042C042C042C042C, this.f1611042C042C042C042C042C, continuation);
            if (((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413() != m35180413041304130413()) {
                int iM3520041304130413 = ((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413();
                m35180413041304130413();
            }
            return c0396;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3520041304130413 = m3520041304130413();
            int iM3521041304130413 = (iM3520041304130413 * (m3521041304130413() + iM3520041304130413)) % m35190413041304130413();
            return m3522045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            if (((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413() != m35180413041304130413()) {
                int iM3520041304130413 = ((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413();
                m35180413041304130413();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1613042C042C042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            InAuthenticateMessage inAuthenticateMessage = this.f1615042C042C042C;
            String str = this.f1612042C042C042C042C;
            String str2 = this.f1614042C042C042C042C;
            String str3 = this.f1611042C042C042C042C042C;
            this.f1613042C042C042C042C = 1;
            Object objM33590429 = c0356M3450045C045C045C045C045C.m33590429(inAuthenticateMessage, str, str2, str3, this);
            return objM33590429 == coroutine_suspended ? coroutine_suspended : objM33590429;
        }

        /* JADX INFO: renamed from: ќќ045C045Cќќ045C, reason: contains not printable characters */
        public final Object m3522045C045C045C(Continuation<? super byte[]> continuation) {
            int iM3520041304130413 = ((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413();
            m35180413041304130413();
            int iM3520041304130414 = ((m3520041304130413() + m3521041304130413()) * m3520041304130413()) % m35190413041304130413();
            m35180413041304130413();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒυϒϒϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getLocalModelState$2", f = "MMESuspendableImpl.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0397 extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {

        /* JADX INFO: renamed from: јј0458ј04580458ј, reason: contains not printable characters */
        public int f1617045804580458;

        /* JADX INFO: renamed from: јјј045804580458ј, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f1618045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0397(MMEConstants.MLEventType mLEventType, Continuation<? super C0397> continuation) {
            super(1, continuation);
            this.f1618045804580458 = mLEventType;
        }

        /* JADX INFO: renamed from: Г04130413Г041304130413, reason: contains not printable characters */
        public static int m352304130413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413Г0413041304130413, reason: contains not printable characters */
        public static int m352404130413041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413Г041304130413, reason: contains not printable characters */
        public static int m35250413041304130413() {
            return 35;
        }

        /* JADX INFO: renamed from: ГГГ0413041304130413, reason: contains not printable characters */
        public static int m35260413041304130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0397 c0397 = C0382.this.new C0397(this.f1618045804580458, continuation);
            int iM35250413041304130413 = m35250413041304130413();
            int iM35260413041304130413 = (iM35250413041304130413 * (m35260413041304130413() + iM35250413041304130413)) % m352404130413041304130413();
            int iM35250413041304130414 = ((m35250413041304130413() + m35260413041304130413()) * m35250413041304130413()) % m352404130413041304130413();
            m352304130413041304130413();
            return c0397;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM35250413041304130413 = m35250413041304130413();
            int iM35260413041304130413 = iM35250413041304130413 * (m35260413041304130413() + iM35250413041304130413);
            int iM35250413041304130414 = m35250413041304130413();
            int iM35260413041304130414 = (iM35250413041304130414 * (m35260413041304130413() + iM35250413041304130414)) % m352404130413041304130413();
            int iM352404130413041304130413 = iM35260413041304130413 % m352404130413041304130413();
            return m3527045C045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            int iM35250413041304130413 = ((m35250413041304130413() + m35260413041304130413()) * m35250413041304130413()) % m352404130413041304130413();
            m352304130413041304130413();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1617045804580458;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                MMEConstants.MLEventType mLEventType = this.f1618045804580458;
                this.f1617045804580458 = 1;
                Object objM33530429042904290429 = c0356M3450045C045C045C045C045C.m33530429042904290429(mLEventType, this);
                return objM33530429042904290429 == coroutine_suspended ? coroutine_suspended : objM33530429042904290429;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM35250413041304130414 = m35250413041304130413();
            int iM35260413041304130413 = (iM35250413041304130414 * (m35260413041304130413() + iM35250413041304130414)) % m352404130413041304130413();
            throw illegalStateException;
        }

        /* JADX INFO: renamed from: ќќ045C045C045Cќ045C, reason: contains not printable characters */
        public final Object m3527045C045C045C045C(Continuation<? super MLScoringLog> continuation) {
            int iM35250413041304130413 = m35250413041304130413();
            int iM35260413041304130413 = (iM35250413041304130413 * (m35260413041304130413() + iM35250413041304130413)) % m352404130413041304130413();
            C0397 c0397Create = create(continuation);
            int iM35250413041304130414 = ((m35250413041304130413() + m35260413041304130413()) * m35250413041304130413()) % m352404130413041304130413();
            m352304130413041304130413();
            return c0397Create.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒυυυυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxCreateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0398 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: ц044604460446ццц, reason: contains not printable characters */
        public final /* synthetic */ WhiteboxPolicy[] f1619044604460446;

        /* JADX INFO: renamed from: ц04460446цццц, reason: contains not printable characters */
        public int f162004460446;

        /* JADX INFO: renamed from: ц0446ц0446ццц, reason: contains not printable characters */
        public final /* synthetic */ String f162104460446;

        /* JADX INFO: renamed from: цц04460446ццц, reason: contains not printable characters */
        public final /* synthetic */ byte[] f162204460446;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0398(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super C0398> continuation) {
            super(1, continuation);
            this.f162104460446 = str;
            this.f162204460446 = bArr;
            this.f1619044604460446 = whiteboxPolicyArr;
        }

        /* JADX INFO: renamed from: ў045E045Eўў045E045E, reason: contains not printable characters */
        public static int m3528045E045E045E045E() {
            return 93;
        }

        /* JADX INFO: renamed from: ў045Eў045Eў045E045E, reason: contains not printable characters */
        public static int m3529045E045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўў045E045Eў045E045E, reason: contains not printable characters */
        public static int m3530045E045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўўў045Eў045E045E, reason: contains not printable characters */
        public static int m3531045E045E045E() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0398 c0398 = C0382.this.new C0398(this.f162104460446, this.f162204460446, this.f1619044604460446, continuation);
            int iM3528045E045E045E045E = m3528045E045E045E045E();
            int iM3531045E045E045E = (iM3528045E045E045E045E * (m3531045E045E045E() + iM3528045E045E045E045E)) % m3529045E045E045E045E();
            return c0398;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3528045E045E045E045E = m3528045E045E045E045E();
            int iM3528045E045E045E045E2 = m3528045E045E045E045E();
            int iM3531045E045E045E = (iM3528045E045E045E045E2 * (m3531045E045E045E() + iM3528045E045E045E045E2)) % m3529045E045E045E045E();
            int iM3531045E045E045E2 = ((iM3528045E045E045E045E + m3531045E045E045E()) * m3528045E045E045E045E()) % m3529045E045E045E045E();
            m3530045E045E045E045E();
            return m3532045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f162004460446;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                String str = this.f162104460446;
                byte[] bArr = this.f162204460446;
                WhiteboxPolicy[] whiteboxPolicyArr = this.f1619044604460446;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.f162004460446 = 1;
                if (c0356M3450045C045C045C045C045C.m3360046B046B(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iM3528045E045E045E045E = m3528045E045E045E045E();
                    int iM3531045E045E045E = (iM3528045E045E045E045E * (m3531045E045E045E() + iM3528045E045E045E045E)) % m3529045E045E045E045E();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iM3528045E045E045E045E2 = ((m3528045E045E045E045E() + m3531045E045E045E()) * m3528045E045E045E045E()) % m3529045E045E045E045E();
                m3530045E045E045E045E();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќќ045Cќ045C045C045C, reason: contains not printable characters */
        public final Object m3532045C045C045C045C(Continuation<? super Unit> continuation) {
            int iM3528045E045E045E045E = m3528045E045E045E045E();
            int iM3531045E045E045E = m3531045E045E045E();
            int iM3528045E045E045E045E2 = ((m3528045E045E045E045E() + m3531045E045E045E()) * m3528045E045E045E045E()) % m3529045E045E045E045E();
            m3530045E045E045E045E();
            int iM3528045E045E045E045E3 = ((iM3528045E045E045E045E + iM3531045E045E045E) * m3528045E045E045E045E()) % m3529045E045E045E045E();
            m3530045E045E045E045E();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒυυυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateRegistrationPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {VirtualQueueJobServiceHelper.DEFAULT_DELAY}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0399 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ј04580458јј0458ј, reason: contains not printable characters */
        public final /* synthetic */ String f1624045804580458;

        /* JADX INFO: renamed from: јј0458јј0458ј, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f162604580458;

        /* JADX INFO: renamed from: јјјјј0458ј, reason: contains not printable characters */
        public int f16270458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0399(Map<String, String> map, String str, Continuation<? super C0399> continuation) {
            super(1, continuation);
            this.f162604580458 = map;
            this.f1624045804580458 = str;
        }

        /* JADX INFO: renamed from: Г0413041304130413Г0413, reason: contains not printable characters */
        public static int m353304130413041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: Г0413ГГГ04130413, reason: contains not printable characters */
        public static int m3534041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: ГГ041304130413Г0413, reason: contains not printable characters */
        public static int m35350413041304130413() {
            return 31;
        }

        /* JADX INFO: renamed from: ГГГГГ04130413, reason: contains not printable characters */
        public static int m353604130413() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM35350413041304130413 = ((m35350413041304130413() + m353304130413041304130413()) * m35350413041304130413()) % m353604130413();
            m3534041304130413();
            return C0382.this.new C0399(this.f162604580458, this.f1624045804580458, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM35350413041304130413 = ((m35350413041304130413() + m353304130413041304130413()) * m35350413041304130413()) % m353604130413();
            m3534041304130413();
            Object objM3537045C045C045C045C = m3537045C045C045C045C((Continuation) obj);
            int iM35350413041304130414 = ((m35350413041304130413() + m353304130413041304130413()) * m35350413041304130413()) % m353604130413();
            m3534041304130413();
            return objM3537045C045C045C045C;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16270458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            Map<String, String> map = this.f162604580458;
            String str = this.f1624045804580458;
            int iM35350413041304130413 = m35350413041304130413();
            int iM353304130413041304130413 = (iM35350413041304130413 * (m353304130413041304130413() + iM35350413041304130413)) % m353604130413();
            this.f16270458 = 1;
            Object objM33420429042904290429 = c0356M3450045C045C045C045C045C.m33420429042904290429(map, str, this);
            return objM33420429042904290429 == coroutine_suspended ? coroutine_suspended : objM33420429042904290429;
        }

        /* JADX INFO: renamed from: ќ045C045Cќ045Cќ045C, reason: contains not printable characters */
        public final Object m3537045C045C045C045C(Continuation<? super byte[]> continuation) {
            C0399 c0399Create = create(continuation);
            int iM35350413041304130413 = ((m35350413041304130413() + m353304130413041304130413()) * m35350413041304130413()) % m353604130413();
            m3534041304130413();
            Object objInvokeSuspend = c0399Create.invokeSuspend(Unit.INSTANCE);
            int iM35350413041304130414 = m35350413041304130413();
            int iM353304130413041304130413 = (iM35350413041304130414 * (m353304130413041304130413() + iM35350413041304130414)) % m353604130413();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒυυϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isBiometricsEnrolled$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0400 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: ј04580458ј0458ј0458, reason: contains not printable characters */
        public int f16280458045804580458;

        public C0400(Continuation<? super C0400> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: ў045E045Eўў045Eў, reason: contains not printable characters */
        public static int m3538045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ў045Eўўў045Eў, reason: contains not printable characters */
        public static int m3539045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўў045Eўў045Eў, reason: contains not printable characters */
        public static int m3540045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўўўў045Eў, reason: contains not printable characters */
        public static int m3541045E() {
            return 13;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0400 c0400 = C0382.this.new C0400(continuation);
            int iM3541045E = m3541045E();
            if ((iM3541045E * (m3539045E045E() + iM3541045E)) % m3540045E045E() != 0) {
                int iM3541045E2 = ((m3541045E() + m3539045E045E()) * m3541045E()) % m3540045E045E();
                m3538045E045E045E();
            }
            return c0400;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3541045E = m3541045E();
            int iM3539045E045E = (iM3541045E * (m3539045E045E() + iM3541045E)) % m3540045E045E();
            return m3542045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f16280458045804580458 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int iM3541045E = m3541045E();
            if ((iM3541045E * (m3539045E045E() + iM3541045E)) % m3540045E045E() != 0) {
                int iM3541045E2 = ((m3541045E() + m3539045E045E()) * m3541045E()) % m3540045E045E();
                m3538045E045E045E();
            }
            return Boxing.boxBoolean(C0382.m3450045C045C045C045C045C(C0382.this).m3357042904290429());
        }

        /* JADX INFO: renamed from: ќ045C045Cќќ045C045C, reason: contains not printable characters */
        public final Object m3542045C045C045C045C(Continuation<? super Boolean> continuation) {
            int iM3541045E = ((m3541045E() + m3539045E045E()) * m3541045E()) % m3540045E045E();
            m3538045E045E045E();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒυϒυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateDeltaRequestPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0401 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ЬЬ042C042C042C042C042C, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1631042C042C042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042C042C042C042C, reason: contains not printable characters */
        public int f1632042C042C042C042C;

        /* JADX INFO: renamed from: ј0458јјјјј, reason: contains not printable characters */
        public final /* synthetic */ String f16330458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0401(List<String> list, String str, Continuation<? super C0401> continuation) {
            super(1, continuation);
            this.f1631042C042C042C042C042C = list;
            this.f16330458 = str;
        }

        /* JADX INFO: renamed from: Г04130413041304130413Г, reason: contains not printable characters */
        public static int m354304130413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413ГГГГ0413, reason: contains not printable characters */
        public static int m354404130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ0413041304130413Г, reason: contains not printable characters */
        public static int m35450413041304130413() {
            return 18;
        }

        /* JADX INFO: renamed from: ГГГГГГ0413, reason: contains not printable characters */
        public static int m35460413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM35450413041304130413 = m35450413041304130413();
            int iM35460413 = (iM35450413041304130413 * (m35460413() + iM35450413041304130413)) % m354404130413();
            C0401 c0401 = C0382.this.new C0401(this.f1631042C042C042C042C042C, this.f16330458, continuation);
            int iM35450413041304130414 = m35450413041304130413();
            int iM35460414 = (iM35450413041304130414 * (m35460413() + iM35450413041304130414)) % m354404130413();
            return c0401;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM35450413041304130413 = ((m35450413041304130413() + m35460413()) * m35450413041304130413()) % m354404130413();
            m354304130413041304130413();
            return m3547045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1632042C042C042C042C;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM35450413041304130413 = ((m35450413041304130413() + m35460413()) * m35450413041304130413()) % m354404130413();
                m354304130413041304130413();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            List<String> list = this.f1631042C042C042C042C042C;
            String str = this.f16330458;
            this.f1632042C042C042C042C = 1;
            Object objM335104290429 = c0356M3450045C045C045C045C045C.m335104290429(list, str, this);
            int iM35450413041304130414 = m35450413041304130413();
            int iM35460413 = (iM35450413041304130414 * (m35460413() + iM35450413041304130414)) % m354404130413();
            return objM335104290429 == coroutine_suspended ? coroutine_suspended : objM335104290429;
        }

        /* JADX INFO: renamed from: ќ045C045C045Cќќ045C, reason: contains not printable characters */
        public final Object m3547045C045C045C045C(Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM35450413041304130413 = ((m35450413041304130413() + m35460413()) * m35450413041304130413()) % m354404130413();
            m354304130413041304130413();
            int iM35450413041304130414 = m35450413041304130413();
            int iM35460413 = (iM35450413041304130414 * (m35460413() + iM35450413041304130414)) % m354404130413();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒυϒϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getMalwareDetectionState$2", f = "MMESuspendableImpl.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0402 extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {

        /* JADX INFO: renamed from: ј0458ј045804580458ј, reason: contains not printable characters */
        public int f16340458045804580458;

        public C0402(Continuation<? super C0402> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: ГГ04130413041304130413, reason: contains not printable characters */
        public static int m354804130413041304130413() {
            return 59;
        }

        /* JADX INFO: renamed from: ў045E045Eўўўў, reason: contains not printable characters */
        public static int m3549045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ў045Eўўўўў, reason: contains not printable characters */
        public static int m3550045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўў045Eўўўў, reason: contains not printable characters */
        public static int m3551045E() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0402 c0402 = C0382.this.new C0402(continuation);
            if (((m354804130413041304130413() + m3551045E()) * m354804130413041304130413()) % m3549045E045E() != m3550045E()) {
                int iM354804130413041304130413 = ((m354804130413041304130413() + m3551045E()) * m354804130413041304130413()) % m3549045E045E();
                m3550045E();
            }
            return c0402;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM354804130413041304130413 = ((m354804130413041304130413() + m3551045E()) * m354804130413041304130413()) % m3549045E045E();
            m3550045E();
            return m3552045C045C045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16340458045804580458;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
                this.f16340458045804580458 = 1;
                Object objM334004290429042904290429 = c0356M3450045C045C045C045C045C.m334004290429042904290429(this);
                return objM334004290429042904290429 == coroutine_suspended ? coroutine_suspended : objM334004290429042904290429;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((m354804130413041304130413() + m3551045E()) * m354804130413041304130413()) % m3549045E045E() != m3550045E()) {
                int iM354804130413041304130413 = ((m354804130413041304130413() + m3551045E()) * m354804130413041304130413()) % m3549045E045E();
                m3550045E();
            }
            return obj;
        }

        /* JADX INFO: renamed from: ќ045C045C045C045Cќ045C, reason: contains not printable characters */
        public final Object m3552045C045C045C045C045C(Continuation<? super MalwareLog> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒϒυυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateLogPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMMESuspendableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,339:1\n3792#2:340\n4307#2,2:341\n*S KotlinDebug\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n*L\n107#1:340\n107#1:341,2\n*E\n"})
    public static final class C0403 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: ј045804580458јјј, reason: contains not printable characters */
        public final /* synthetic */ List<String> f1636045804580458;

        /* JADX INFO: renamed from: ј04580458ј0458јј, reason: contains not printable characters */
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> f1637045804580458;

        /* JADX INFO: renamed from: ј0458јј0458јј, reason: contains not printable characters */
        public final /* synthetic */ Map<String, String> f163804580458;

        /* JADX INFO: renamed from: јј04580458јјј, reason: contains not printable characters */
        public int f163904580458;

        /* JADX INFO: renamed from: јј0458ј0458јј, reason: contains not printable characters */
        public final /* synthetic */ String f164004580458;

        /* JADX INFO: renamed from: јјј04580458јј, reason: contains not printable characters */
        public final /* synthetic */ MMEConstants.MLEventType f164104580458;

        /* JADX INFO: renamed from: јјјј0458јј, reason: contains not printable characters */
        public final /* synthetic */ C0382 f16420458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0403(List<String> list, C0382 c0382, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super C0403> continuation) {
            super(1, continuation);
            this.f1636045804580458 = list;
            this.f16420458 = c0382;
            this.f163804580458 = map;
            this.f164004580458 = str;
            this.f1637045804580458 = map2;
            this.f164104580458 = mLEventType;
        }

        /* JADX INFO: renamed from: Г041304130413ГГ0413, reason: contains not printable characters */
        public static int m35530413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413ГГ0413Г0413, reason: contains not printable characters */
        public static int m3554041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ04130413ГГ0413, reason: contains not printable characters */
        public static int m3555041304130413() {
            return 33;
        }

        /* JADX INFO: renamed from: ГГГГ0413Г0413, reason: contains not printable characters */
        public static int m355604130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0403 c0403 = new C0403(this.f1636045804580458, this.f16420458, this.f163804580458, this.f164004580458, this.f1637045804580458, this.f164104580458, continuation);
            if (((m3555041304130413() + m355604130413()) * m3555041304130413()) % m3554041304130413() != m35530413041304130413()) {
                int iM3555041304130413 = ((m3555041304130413() + m355604130413()) * m3555041304130413()) % m3554041304130413();
                m35530413041304130413();
            }
            return c0403;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3555041304130413 = ((m3555041304130413() + m355604130413()) * m3555041304130413()) % m3554041304130413();
            m35530413041304130413();
            return m3557045C045C045C((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
            List<? extends EnumC0085> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f163904580458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM3555041304130413 = ((m3555041304130413() + m355604130413()) * m3555041304130413()) % m3554041304130413();
            m35530413041304130413();
            ResultKt.throwOnFailure(obj);
            List<String> list = this.f1636045804580458;
            if (list != null) {
                EnumC0085[] enumC0085ArrValues = EnumC0085.values();
                listEmptyList = new ArrayList<>();
                for (EnumC0085 enumC0085 : enumC0085ArrValues) {
                    if (list.contains(enumC0085.m2072043B043B043B043B043B())) {
                        listEmptyList.add(enumC0085);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<? extends EnumC0085> list2 = listEmptyList;
            if (this.f1636045804580458 != null && list2.isEmpty()) {
                int iM3555041304130414 = m3555041304130413();
                int iM355604130413 = (iM3555041304130414 * (m355604130413() + iM3555041304130414)) % m3554041304130413();
                if (!this.f1636045804580458.contains("android_message_digest")) {
                    throw new InvalidParameterException("THE SELECTED LOGS ARE NOT IN THE SERVER LOG CONFIGURATION", "Selected logs are not in the server log config: " + this.f1636045804580458);
                }
            }
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(this.f16420458);
            List<String> list3 = this.f1636045804580458;
            boolean z = list3 != null && list3.contains("android_message_digest");
            Map<String, String> map = this.f163804580458;
            String str = this.f164004580458;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.f1637045804580458;
            MMEConstants.MLEventType mLEventType = this.f164104580458;
            this.f163904580458 = 1;
            Object objM335604290429 = c0356M3450045C045C045C045C045C.m335604290429(list2, z, map, str, map2, mLEventType, this);
            return objM335604290429 == coroutine_suspended ? coroutine_suspended : objM335604290429;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: renamed from: ќ045Cќќ045Cќ045C, reason: contains not printable characters */
        public final Object m3557045C045C045C(Continuation<? super byte[]> continuation) throws InvalidParameterException {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM3555041304130413 = m3555041304130413();
            int iM355604130413 = m355604130413() + iM3555041304130413;
            int iM3555041304130414 = m3555041304130413();
            int iM355604130414 = (iM3555041304130414 * (m355604130413() + iM3555041304130414)) % m3554041304130413();
            int iM3554041304130413 = (iM3555041304130413 * iM355604130413) % m3554041304130413();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒϒυϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$handlePayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0404 extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {

        /* JADX INFO: renamed from: јј0458јјј0458, reason: contains not printable characters */
        public int f164404580458;

        /* JADX INFO: renamed from: јјј0458јј0458, reason: contains not printable characters */
        public final /* synthetic */ byte[] f164504580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0404(byte[] bArr, Continuation<? super C0404> continuation) {
            super(1, continuation);
            this.f164504580458 = bArr;
        }

        /* JADX INFO: renamed from: ў045E045Eў045Eўў, reason: contains not printable characters */
        public static int m3558045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ў045Eўў045Eўў, reason: contains not printable characters */
        public static int m3559045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ўў045Eў045Eўў, reason: contains not printable characters */
        public static int m3560045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўўўў045Eўў, reason: contains not printable characters */
        public static int m3561045E() {
            return 76;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0404 c0404 = C0382.this.new C0404(this.f164504580458, continuation);
            int iM3561045E = m3561045E();
            if ((iM3561045E * (m3560045E045E() + iM3561045E)) % m3558045E045E045E() != 0) {
                int iM3561045E2 = m3561045E();
                int iM3560045E045E = (iM3561045E2 * (m3560045E045E() + iM3561045E2)) % m3558045E045E045E();
            }
            return c0404;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM3561045E = m3561045E();
            int iM3560045E045E = (iM3561045E * (m3560045E045E() + iM3561045E)) % m3558045E045E045E();
            Object objM3562045C045C045C = m3562045C045C045C((Continuation) obj);
            int iM3561045E2 = ((m3561045E() + m3560045E045E()) * m3561045E()) % m3558045E045E045E();
            m3559045E045E();
            return objM3562045C045C045C;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f164404580458 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return C0382.m3450045C045C045C045C045C(C0382.this).m33440429042904290429(this.f164504580458);
        }

        /* JADX INFO: renamed from: ќ045Cќќќ045C045C, reason: contains not printable characters */
        public final Object m3562045C045C045C(Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((m3561045E() + m3560045E045E()) * m3561045E()) % m3558045E045E045E() != m3559045E045E()) {
                int iM3561045E = m3561045E();
                int iM3560045E045E = (iM3561045E * (m3560045E045E() + iM3561045E)) % m3558045E045E045E();
            }
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒϒϒυυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isRegistered$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0405 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: јјјјј04580458, reason: contains not printable characters */
        public int f164704580458;

        public C0405(Continuation<? super C0405> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: renamed from: ў045E045Eў045E045Eў, reason: contains not printable characters */
        public static int m3563045E045E045E045E() {
            return 0;
        }

        /* JADX INFO: renamed from: ў045Eўў045E045Eў, reason: contains not printable characters */
        public static int m3564045E045E045E() {
            return 1;
        }

        /* JADX INFO: renamed from: ўў045Eў045E045Eў, reason: contains not printable characters */
        public static int m3565045E045E045E() {
            return 2;
        }

        /* JADX INFO: renamed from: ўўўў045E045Eў, reason: contains not printable characters */
        public static int m3566045E045E() {
            return 89;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0405 c0405 = C0382.this.new C0405(continuation);
            if (((m3566045E045E() + m3564045E045E045E()) * m3566045E045E()) % m3565045E045E045E() != m3563045E045E045E045E()) {
                int iM3566045E045E = ((m3566045E045E() + m3564045E045E045E()) * m3566045E045E()) % m3565045E045E045E();
                m3563045E045E045E045E();
            }
            return c0405;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Boolean> continuation = (Continuation) obj;
            int iM3566045E045E = m3566045E045E();
            if ((iM3566045E045E * (m3564045E045E045E() + iM3566045E045E)) % m3565045E045E045E() != 0) {
                int iM3566045E045E2 = ((m3566045E045E() + m3564045E045E045E()) * m3566045E045E()) % m3565045E045E045E();
                m3563045E045E045E045E();
            }
            return m3567045C045C045C045C(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object obj2;
            int iM3566045E045E = m3566045E045E();
            int iM3564045E045E045E = (iM3566045E045E * (m3564045E045E045E() + iM3566045E045E)) % m3565045E045E045E();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f164704580458 != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0382 c0382 = C0382.this;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(C0382.m3450045C045C045C045C045C(c0382).m33540429042904290429()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            InMobileException inMobileException = Result.exceptionOrNull-impl(obj2);
            if (inMobileException == null) {
                return obj2;
            }
            int iM3566045E045E2 = m3566045E045E();
            int iM3564045E045E045E2 = (iM3566045E045E2 * (m3564045E045E045E() + iM3566045E045E2)) % m3565045E045E045E();
            if ((inMobileException instanceof InMobileException) && Intrinsics.areEqual(inMobileException.getMessage(), "SDK_NOT_INITIALIZED")) {
                return Boxing.boxBoolean(false);
            }
            throw inMobileException;
        }

        /* JADX INFO: renamed from: ќ045Cќ045Cќ045C045C, reason: contains not printable characters */
        public final Object m3567045C045C045C045C(Continuation<? super Boolean> continuation) {
            int iM3566045E045E = ((m3566045E045E() + m3564045E045E045E()) * m3566045E045E()) % m3565045E045E045E();
            m3563045E045E045E045E();
            int iM3566045E045E2 = m3566045E045E();
            int iM3564045E045E045E = (iM3566045E045E2 * (m3564045E045E045E() + iM3566045E045E2)) % m3565045E045E045E();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒϒϒυϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$authenticate$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0406 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: Ь042C042CЬЬ042C042C, reason: contains not printable characters */
        public final /* synthetic */ FragmentActivity f1648042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬ042CЬ042C042C, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.AuthenticationCallback f1649042C042C042C042C;

        /* JADX INFO: renamed from: Ь042CЬЬЬ042C042C, reason: contains not printable characters */
        public int f1650042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042CЬ042C042C, reason: contains not printable characters */
        public final /* synthetic */ BiometricPrompt.PromptInfo f1652042C042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0406(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super C0406> continuation) {
            super(1, continuation);
            this.f1648042C042C042C042C = fragmentActivity;
            this.f1652042C042C042C = promptInfo;
            this.f1649042C042C042C042C = authenticationCallback;
        }

        /* JADX INFO: renamed from: Г041304130413Г0413Г, reason: contains not printable characters */
        public static int m35680413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: Г0413ГГ04130413Г, reason: contains not printable characters */
        public static int m3569041304130413() {
            return 2;
        }

        /* JADX INFO: renamed from: ГГ04130413Г0413Г, reason: contains not printable characters */
        public static int m3570041304130413() {
            return 77;
        }

        /* JADX INFO: renamed from: ГГГГ04130413Г, reason: contains not printable characters */
        public static int m357104130413() {
            return 1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0406 c0406 = C0382.this.new C0406(this.f1648042C042C042C042C, this.f1652042C042C042C, this.f1649042C042C042C042C, continuation);
            int iM3570041304130413 = m3570041304130413();
            int iM357104130413 = (iM3570041304130413 * (m357104130413() + iM3570041304130413)) % m3569041304130413();
            int iM3570041304130414 = m3570041304130413();
            int iM357104130414 = (iM3570041304130414 * (m357104130413() + iM3570041304130414)) % m3569041304130413();
            return c0406;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objM3572045C045C045C = m3572045C045C045C((Continuation) obj);
            if (((m3570041304130413() + m357104130413()) * m3570041304130413()) % m3569041304130413() != m35680413041304130413()) {
                int iM3570041304130413 = m3570041304130413();
                int iM357104130413 = (iM3570041304130413 * (m357104130413() + iM3570041304130413)) % m3569041304130413();
            }
            return objM3572045C045C045C;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1650042C042C042C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            FragmentActivity fragmentActivity = this.f1648042C042C042C042C;
            int iM3570041304130413 = m3570041304130413();
            int iM357104130413 = (iM3570041304130413 * (m357104130413() + iM3570041304130413)) % m3569041304130413();
            c0356M3450045C045C045C045C045C.m33520429042904290429(fragmentActivity, this.f1652042C042C042C, this.f1649042C042C042C042C);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ќ045Cќ045Cќќ045C, reason: contains not printable characters */
        public final Object m3572045C045C045C(Continuation<? super Unit> continuation) {
            int iM3570041304130413 = m3570041304130413();
            int iM3570041304130414 = ((m3570041304130413() + m357104130413()) * m3570041304130413()) % m3569041304130413();
            m35680413041304130413();
            int iM357104130413 = (iM3570041304130413 * (m357104130413() + iM3570041304130413)) % m3569041304130413();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυυυϒϒυ$ϒϒϒϒϒυυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getListVersion$2", f = "MMESuspendableImpl.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0407 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: ј045804580458ј0458ј, reason: contains not printable characters */
        public int f16530458045804580458;

        /* JADX INFO: renamed from: ј0458јј04580458ј, reason: contains not printable characters */
        public final /* synthetic */ String f1654045804580458;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0407(String str, Continuation<? super C0407> continuation) {
            super(1, continuation);
            this.f1654045804580458 = str;
        }

        /* JADX INFO: renamed from: Г041304130413Г04130413, reason: contains not printable characters */
        public static int m357304130413041304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: Г0413ГГ041304130413, reason: contains not printable characters */
        public static int m35740413041304130413() {
            return 0;
        }

        /* JADX INFO: renamed from: ГГ04130413Г04130413, reason: contains not printable characters */
        public static int m35750413041304130413() {
            return 33;
        }

        /* JADX INFO: renamed from: ГГГГ041304130413, reason: contains not printable characters */
        public static int m3576041304130413() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0407 c0407 = C0382.this.new C0407(this.f1654045804580458, continuation);
            int iM35750413041304130413 = m35750413041304130413();
            int iM357304130413041304130413 = (iM35750413041304130413 * (m357304130413041304130413() + iM35750413041304130413)) % m3576041304130413();
            return c0407;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM35750413041304130413 = m35750413041304130413();
            int iM357304130413041304130413 = (iM35750413041304130413 * (m357304130413041304130413() + iM35750413041304130413)) % m3576041304130413();
            return m3577045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f16530458045804580458;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM35750413041304130413 = m35750413041304130413();
                int iM357304130413041304130413 = (iM35750413041304130413 * (m357304130413041304130413() + iM35750413041304130413)) % m3576041304130413();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0356 c0356M3450045C045C045C045C045C = C0382.m3450045C045C045C045C045C(C0382.this);
            String str = this.f1654045804580458;
            int iM35750413041304130414 = ((m35750413041304130413() + m357304130413041304130413()) * m35750413041304130413()) % m3576041304130413();
            m35740413041304130413();
            this.f16530458045804580458 = 1;
            Object objM33460429042904290429 = c0356M3450045C045C045C045C045C.m33460429042904290429(str, this);
            return objM33460429042904290429 == coroutine_suspended ? coroutine_suspended : objM33460429042904290429;
        }

        /* JADX INFO: renamed from: ќ045Cќ045C045Cќ045C, reason: contains not printable characters */
        public final Object m3577045C045C045C045C(Continuation<? super String> continuation) {
            int iM35750413041304130413 = ((m35750413041304130413() + m357304130413041304130413()) * m35750413041304130413()) % m3576041304130413();
            m35740413041304130413();
            int iM35750413041304130414 = ((m35750413041304130413() + m357304130413041304130413()) * m35750413041304130413()) % m3576041304130413();
            m35740413041304130413();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public C0382(C0356 c0356, MMENetworkingSuspendable mMENetworkingSuspendable) {
        Intrinsics.checkNotNullParameter(c0356, "api");
        Intrinsics.checkNotNullParameter(mMENetworkingSuspendable, "networking");
        this.f1554042C042C042C042C042C = c0356;
        this.f1555042C042C = mMENetworkingSuspendable;
    }

    /* JADX INFO: renamed from: Г04130413ГГ0413Г, reason: contains not printable characters */
    public static int m3446041304130413() {
        return 2;
    }

    /* JADX INFO: renamed from: Г0413Г0413Г0413Г, reason: contains not printable characters */
    public static int m3447041304130413() {
        return 0;
    }

    /* JADX INFO: renamed from: Г0413ГГГ0413Г, reason: contains not printable characters */
    public static int m344804130413() {
        return 11;
    }

    /* JADX INFO: renamed from: ГГГ0413Г0413Г, reason: contains not printable characters */
    public static int m344904130413() {
        return 1;
    }

    /* JADX INFO: renamed from: ќќ045C045C045C045C045C, reason: contains not printable characters */
    public static final /* synthetic */ C0356 m3450045C045C045C045C045C(C0382 c0382) {
        int i = f1551041304130413;
        int iM344904130413 = i * (m344904130413() + i);
        int i2 = f15530413;
        int i3 = f1551041304130413;
        if ((i3 * (f15500413041304130413 + i3)) % i2 != 0) {
            f1551041304130413 = 62;
            f155204130413 = m344804130413();
        }
        if (iM344904130413 % i2 != 0) {
            f1551041304130413 = 98;
            f155204130413 = 94;
        }
        return c0382.f1554042C042C042C042C042C;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object authenticate(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, BiometricPrompt.AuthenticationCallback authenticationCallback, Continuation<? super Unit> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("1022", "MMESuspendable:authenticate:callback", new C0406(fragmentActivity, promptInfo, authenticationCallback, null), continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object generateCustomerResponsePayload(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super byte[]> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("4006", "MMESuspendable:generateCustomerResponsePayload:", new C0396(inAuthenticateMessage, str, str2, str3, null), continuation);
        int i = f1551041304130413;
        int i2 = f15500413041304130413;
        int i3 = (i + i2) * i;
        if (((i2 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        if (i3 % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        return objM3715042404240424;
    }

    public Object generateDeltaRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) {
        C0401 c0401 = new C0401(list, str, null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        return C0433.m3715042404240424("1007", "MMESuspendable:generateDeltaRequestPayload:", c0401, continuation);
    }

    public Object generateListRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) {
        C0390 c0390 = new C0390(list, str, null);
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % f15530413 != 0) {
            int iM344804130413 = m344804130413();
            f1551041304130413 = iM344804130413;
            f155204130413 = 50;
            if ((iM344804130413 * (f15500413041304130413 + iM344804130413)) % f15530413 != 0) {
                f1551041304130413 = m344804130413();
                f155204130413 = m344804130413();
            }
        }
        return C0433.m3715042404240424("1006", "MMESuspendable:generateListRequestPayload:", c0390, continuation);
    }

    public Object generateLogPayload(List<String> list, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super byte[]> continuation) {
        C0403 c0403 = new C0403(list, this, map, str, map2, mLEventType, null);
        int i = f1551041304130413;
        int i2 = f15500413041304130413;
        int i3 = f15530413;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        if (i4 != m3447041304130413()) {
            f1551041304130413 = 2;
            f155204130413 = m344804130413();
        }
        return C0433.m3715042404240424("1004", "MMESuspendable:generateLogPayload:", c0403, continuation);
    }

    public Object generatePendingMessagesRequest(String str, Continuation<? super byte[]> continuation) {
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = 76;
        }
        return C0433.m3715042404240424("4004", "MMESuspendable:generatePendingMessagesRequest:", new C0393(str, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object generateRegistrationPayload(String str, Map<String, String> map, Continuation<? super byte[]> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("1002", "MMESuspendable:generateRegistrationPayload:", new C0399(map, str, null), continuation);
        int i = f1551041304130413;
        int i2 = f15500413041304130413;
        int i3 = (i + i2) * i;
        if ((i * (i2 + i)) % f15530413 != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = 77;
        }
        if (i3 % f15530413 != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = 43;
        }
        return objM3715042404240424;
    }

    public Object generateUpdateDeviceTokenPayload(String str, Continuation<? super byte[]> continuation) {
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % m3446041304130413() != f155204130413) {
            f1551041304130413 = 23;
            f155204130413 = 8;
        }
        return C0433.m3715042404240424("4013", "MMESuspendable:generateUpdateDeviceTokenPayload:", new C0386(str, null), continuation);
    }

    public Object getListVersion(String str, Continuation<? super String> continuation) {
        C0407 c0407 = new C0407(str, null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % m3446041304130413() != f155204130413) {
            f1551041304130413 = 84;
            f155204130413 = 28;
        }
        return C0433.m3715042404240424("1008", "MMESuspendable:getListVersion:", c0407, continuation);
    }

    public Object getLocalModelState(MMEConstants.MLEventType mLEventType, Continuation<? super MLScoringLog> continuation) {
        C0397 c0397 = new C0397(mLEventType, null);
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % f15530413 != 0) {
            f1551041304130413 = 57;
            f155204130413 = 80;
        }
        return C0433.m3715042404240424("6027", "MMESuspendable:getLocalModelState:", c0397, continuation);
    }

    public Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation) {
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % m3446041304130413() != 0) {
            f1551041304130413 = 89;
            f155204130413 = 67;
        }
        return C0433.m3715042404240424("1014", "MMESuspendable:getMalwareDetectionState:", new C0402(null), continuation);
    }

    public MMENetworkingSuspendable getNetworking() {
        MMENetworkingSuspendable mMENetworkingSuspendable = this.f1555042C042C;
        int i = f1551041304130413;
        int i2 = i * (f15500413041304130413 + i);
        int i3 = f15530413;
        if (i2 % i3 != 0) {
            f1551041304130413 = 18;
            f15500413041304130413 = 59;
            if ((18 * (59 + 18)) % i3 != 0) {
                f1551041304130413 = m344804130413();
                f15500413041304130413 = 12;
            }
        }
        return mMENetworkingSuspendable;
    }

    public Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation) {
        C0391 c0391 = new C0391(z, null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % m3446041304130413() != f155204130413) {
            f1551041304130413 = 73;
            f155204130413 = m344804130413();
        }
        int i2 = f1551041304130413;
        if ((i2 * (f15500413041304130413 + i2)) % f15530413 != 0) {
            f1551041304130413 = 48;
            f155204130413 = 83;
        }
        return C0433.m3715042404240424("1013", "MMESuspendable:getRootDetectionState:", c0391, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object handlePayload(byte[] bArr, Continuation<? super Map<String, ?>> continuation) throws InMobileException {
        C0404 c0404 = new C0404(bArr, null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        Object objM3715042404240424 = C0433.m3715042404240424("1009", "MMESuspendable:handlePayload:", c0404, continuation);
        int i2 = f1551041304130413;
        if (((f15500413041304130413 + i2) * i2) % f15530413 != f155204130413) {
            f1551041304130413 = 32;
            f155204130413 = 74;
        }
        return objM3715042404240424;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object init(String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws InMobileException {
        C0394 c0394 = new C0394(str, bArr, str2, str3, null);
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % f15530413 != 0) {
            int iM344804130413 = m344804130413();
            f1551041304130413 = iM344804130413;
            f15500413041304130413 = 64;
            if (((iM344804130413 + 64) * iM344804130413) % m3446041304130413() != f155204130413) {
                f1551041304130413 = 48;
                f155204130413 = m344804130413();
            }
        }
        Object objM3715042404240424 = C0433.m3715042404240424("6000", "MMESuspendable:init:", c0394, continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    public Object isBiometricsEnrolled(Continuation<? super Boolean> continuation) {
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = 16;
        }
        int i2 = f1551041304130413;
        if ((i2 * (f15500413041304130413 + i2)) % m3446041304130413() != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = 42;
        }
        return C0433.m3715042404240424("1024", "MMESuspendable:isBiometricsEnrolled:", new C0400(null), continuation);
    }

    public Object isDeviceTokenUpdated(String str, Continuation<? super Boolean> continuation) {
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % f15530413 != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        C0387 c0387 = new C0387(str, null);
        int i2 = f1551041304130413;
        if (((f15500413041304130413 + i2) * i2) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        return C0433.m3715042404240424("4014", "MMESuspendable:isDeviceTokenUpdated:", c0387, continuation);
    }

    public Object isRegistered(Continuation<? super Boolean> continuation) {
        C0405 c0405 = new C0405(null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
            int i2 = f1551041304130413;
            if (((f15500413041304130413 + i2) * i2) % m3446041304130413() != f155204130413) {
                f1551041304130413 = m344804130413();
                f155204130413 = m344804130413();
            }
        }
        return C0433.m3715042404240424("1003", "MMESuspendable:isRegistered:", c0405, continuation);
    }

    public Object requireAuthentication(FragmentActivity fragmentActivity, BiometricPrompt.PromptInfo promptInfo, Continuation<? super BiometricPrompt.AuthenticationResult> continuation) {
        C0395 c0395 = new C0395(fragmentActivity, promptInfo, null);
        int i = f1551041304130413;
        int i2 = f15500413041304130413;
        int i3 = f15530413;
        if (((i + i2) * i) % i3 != f155204130413) {
            f1551041304130413 = 71;
            f155204130413 = 13;
        }
        if (((i + i2) * f1551041304130413) % i3 != f155204130413) {
            f1551041304130413 = 65;
            f155204130413 = 54;
        }
        return C0433.m3715042404240424("1022", "MMESuspendable:authenticate:sequential", c0395, continuation);
    }

    public Object unRegister(Continuation<? super byte[]> continuation) {
        int i = f1551041304130413;
        int i2 = f15500413041304130413;
        int i3 = (i + i2) * i;
        int i4 = f15530413;
        if (i3 % i4 != f155204130413) {
            f1551041304130413 = 46;
            f155204130413 = 75;
            if ((46 * (i2 + 46)) % i4 != 0) {
                f1551041304130413 = 74;
                f155204130413 = m344804130413();
            }
        }
        return C0433.m3715042404240424("1010", "MMESuspendable:unRegister:", new C0388(null), continuation);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates")
    public Object upgrade(String str, byte[] bArr, String str2, String str3, Continuation<? super byte[]> continuation) {
        if (((m344804130413() + f15500413041304130413) * m344804130413()) % f15530413 != f155204130413) {
            int iM344804130413 = m344804130413();
            f1551041304130413 = iM344804130413;
            f155204130413 = 2;
            if (((iM344804130413 + m344904130413()) * f1551041304130413) % f15530413 != f155204130413) {
                f1551041304130413 = m344804130413();
                f155204130413 = m344804130413();
            }
        }
        return C0433.m3715042404240424("1001", "MMESuspendable:upgrade:", new C0392(str, bArr, str2, str3, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        Object objM3715042404240424 = C0433.m3715042404240424("1015", "MMESuspendable:whiteBoxCreateItem:", new C0398(str, bArr, whiteboxPolicyArr, null), continuation);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            int iM344804130413 = m344804130413();
            if ((iM344804130413 * (f15500413041304130413 + iM344804130413)) % f15530413 != 0) {
                f1551041304130413 = m344804130413();
                f155204130413 = m344804130413();
            }
            f1551041304130413 = 25;
            f155204130413 = 21;
        }
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        int iM344804130413 = m344804130413();
        if ((iM344804130413 * (f15500413041304130413 + iM344804130413)) % f15530413 != 0) {
            f1551041304130413 = m344804130413();
            int iM344804130414 = m344804130413();
            f155204130413 = iM344804130414;
            int i = f1551041304130413;
            if (((f15500413041304130413 + i) * i) % f15530413 != iM344804130414) {
                f1551041304130413 = m344804130413();
                f155204130413 = m344804130413();
            }
        }
        Object objM3715042404240424 = C0433.m3715042404240424("1018", "MMESuspendable:whiteBoxDestroyItem:", new C0384(str, whiteboxPolicyArr, null), continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }

    public Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) {
        C0385 c0385 = new C0385(str, whiteboxPolicyArr, null);
        int iM344804130413 = m344804130413();
        int i = f1551041304130413;
        if ((i * (f15500413041304130413 + i)) % m3446041304130413() != 0) {
            f1551041304130413 = 69;
            f155204130413 = 15;
        }
        if ((iM344804130413 * (f15500413041304130413 + iM344804130413)) % f15530413 != 0) {
            f1551041304130413 = m344804130413();
            f155204130413 = m344804130413();
        }
        return C0433.m3715042404240424("1017", "MMESuspendable:whiteBoxReadItem:", c0385, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        C0383 c0383 = new C0383(str, bArr, whiteboxPolicyArr, null);
        int i = f1551041304130413;
        if (((f15500413041304130413 + i) * i) % f15530413 != f155204130413) {
            f1551041304130413 = 93;
            f155204130413 = 30;
        }
        Object objM3715042404240424 = C0433.m3715042404240424("1016", "MMESuspendable:whiteBoxUpdateItem:", c0383, continuation);
        return objM3715042404240424 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM3715042404240424 : Unit.INSTANCE;
    }
}
