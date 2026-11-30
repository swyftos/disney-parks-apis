package rrdmyaixwdidvtq;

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
import com.wdpr.ee.ra.rahybrid.util.Constants;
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
import org.apache.tika.mime.MimeTypesReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019Jc\u0010!\u001a\u00020\n2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001a2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\b\u0010'\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b(\u0010&J\u001d\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010)\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-0\u00162\u0006\u0010,\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u0004\u0018\u00010\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0014J\u001b\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u0002052\u0006\u0010 \u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0013\u00109\u001a\u000208H\u0096@ø\u0001\u0000¢\u0006\u0004\b9\u0010\u0014J7\u0010?\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\n2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J7\u0010A\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\n2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bA\u0010@J1\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010:\u001a\u00020\b2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ/\u0010D\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bD\u0010CJ+\u0010K\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0096@ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ#\u0010N\u001a\u00020M2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0096@ø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u0013\u0010P\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\bP\u0010\u0014J7\u0010V\u001a\u00020\n2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010\b2\b\u0010U\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020\n2\b\u0010X\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bY\u0010+J\u001b\u0010Z\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bZ\u0010+J\u001b\u0010[\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b[\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010_\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006`"}, d2 = {"Lcom/inmobile/sse/MMESuspendableImpl;", "Lcom/inmobile/MMESuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/MMENetworkingSuspendable;", "networking", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/MMENetworkingSuspendable;)V", "", "accountGUID", "", "serverKeysMessage", "applicationID", "advertisingID", "", "init", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgrade", "", "isRegistered", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "", "customLog", "generateRegistrationPayload", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "transactionID", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "generateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSelectionList", Constants.versionKey, "generateListRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opaqueObject", "", "handlePayload", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unRegister", "detectHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MLScoringLog;", "getLocalModelState", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "name", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls/f$b;", "requireAuthentication", "(Landroidx/fragment/app/r;Ls/f$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "Lcom/inmobile/MMENetworkingSuspendable;", "getNetworking", "()Lcom/inmobile/MMENetworkingSuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class o0 implements MMESuspendable {
    public static int c = 20;
    public static int d = 1;
    public static int e = 2;
    public static int f;
    private final C0155 a;
    private final MMENetworkingSuspendable b;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxUpdateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ WhiteboxPolicy[] n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super a> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = whiteboxPolicyArr;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 16;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            a aVar = o0.this.new a(this.l, this.m, this.n, continuation);
            int iL = (l() + m()) * l();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            int iK = iL % k();
            n();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            Continuation<? super Unit> continuation2 = continuation;
            if (((l() + m()) * l()) % k() != n()) {
                int iL = ((l() + m()) * l()) % k();
                n();
            }
            return o(continuation2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                String str = this.l;
                byte[] bArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr = this.n;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iL = l();
                    int iM = (iL * (m() + iL)) % k();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iL2 = l();
                    int iM2 = (iL2 * (m() + iL2)) % k();
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object o(Continuation<? super Unit> continuation) {
            int iL = ((l() + m()) * l()) % k();
            n();
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxDestroyItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ WhiteboxPolicy[] m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super b> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = whiteboxPolicyArr;
        }

        public static int k() {
            return 93;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        public final Object a(Continuation<? super Unit> continuation) {
            b bVar = (b) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return bVar.invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            b bVar = o0.this.new b(this.l, this.m, continuation);
            int iK = ((k() + l()) * k()) % m();
            n();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                String str = this.l;
                WhiteboxPolicy[] whiteboxPolicyArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    int iK = ((k() + l()) * k()) % m();
                    n();
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxReadItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ WhiteboxPolicy[] m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super c> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = whiteboxPolicyArr;
        }

        public static int k() {
            return 55;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        public final Object a(Continuation<? super byte[]> continuation) throws InMobileException {
            Object objInvokeSuspend = ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            c cVar = o0.this.new c(this.l, this.m, continuation);
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iK = k() + n();
            int iK2 = k();
            int iK3 = k();
            int iN = (iK3 * (n() + iK3)) % l();
            int iL = (iK * iK2) % l();
            m();
            return a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object objM21constructorimpl;
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    o0 o0Var = o0.this;
                    String str = this.l;
                    WhiteboxPolicy[] whiteboxPolicyArr = this.m;
                    Result.Companion companion = Result.INSTANCE;
                    int iK2 = k();
                    int iN2 = (iK2 * (n() + iK2)) % l();
                    C0155 c0155E = o0.e(o0Var);
                    WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                    this.j = 1;
                    obj = c0155E.N(str, whiteboxPolicyArr2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM21constructorimpl = Result.m21constructorimpl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            InMobileException inMobileExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
            if (inMobileExceptionM24exceptionOrNullimpl == null) {
                return objM21constructorimpl;
            }
            if ((inMobileExceptionM24exceptionOrNullimpl instanceof InMobileException) && Intrinsics.areEqual(inMobileExceptionM24exceptionOrNullimpl.getMessage(), "FILE_DOES_NOT_EXIST")) {
                return null;
            }
            throw inMobileExceptionM24exceptionOrNullimpl;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateUpdateDeviceTokenPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {326}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(1, continuation);
            this.l = str;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 84;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            d dVar = o0.this.new d(this.l, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) throws InMobileFailedException {
            Object objO = o(continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM = ((m() + n()) * m()) % l();
                k();
                throw illegalStateException;
            }
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            String str = this.l;
            this.j = 1;
            Object objG = c0155E.g(str, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object o(Continuation<? super byte[]> continuation) throws InMobileFailedException {
            int iM = ((m() + n()) * m()) % l();
            k();
            Object objInvokeSuspend = ((d) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isDeviceTokenUpdated$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Continuation<? super e> continuation) {
            super(1, continuation);
            this.l = str;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 68;
        }

        public final Object a(Continuation<? super Boolean> continuation) {
            Continuation<Unit> continuationCreate = create(continuation);
            int iN = ((n() + m()) * n()) % k();
            l();
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return ((e) continuationCreate).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            e eVar = o0.this.new e(this.l, continuation);
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            int iN2 = n();
            int iM2 = (iN2 * (m() + iN2)) % k();
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Boolean> continuation) {
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = ((n() + m()) * n()) % k();
                l();
            }
            return a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iN = ((n() + m()) * n()) % k();
                l();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            int iN2 = n();
            int iM = (iN2 * (m() + iN2)) % k();
            return Boxing.boxBoolean(c0155E.m(this.l));
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$unRegister$2", f = "MMESuspendableImpl.kt", i = {1}, l = {170, 174}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class f extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public Object j;
        public int k;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function0<String> {
            public static final a a;

            static {
                a aVar = new a();
                int iB = b();
                int iE = (iB * (e() + iB)) % c();
                a = aVar;
                int iB2 = ((b() + e()) * b()) % c();
                d();
            }

            public a() {
                super(0);
            }

            public static int b() {
                return 80;
            }

            public static int c() {
                return 2;
            }

            public static int d() {
                return 0;
            }

            public static int e() {
                return 1;
            }

            public final String a() {
                int iB = b();
                int iE = iB * (e() + iB);
                int iB2 = b();
                int iE2 = (iB2 * (e() + iB2)) % c();
                int iC = iE % c();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                if (((b() + e()) * b()) % c() != d()) {
                    int iB = ((b() + e()) * b()) % c();
                    d();
                }
                return a();
            }
        }

        public f(Continuation<? super f> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 73;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 1;
        }

        public final Object a(Continuation<? super byte[]> continuation) {
            return ((f) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            f fVar = o0.this.new f(continuation);
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            int iK2 = k();
            int iM2 = (iK2 * (m() + iK2)) % l();
            return a(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x008b A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM21constructorimpl;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    o0 o0Var = o0.this;
                    Result.Companion companion = Result.INSTANCE;
                    C0155 c0155E = o0.e(o0Var);
                    this.k = 1;
                    obj = c0155E.o(this);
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
                    obj2 = this.j;
                    ResultKt.throwOnFailure(obj);
                }
                if (Result.m27isFailureimpl(obj2)) {
                    return null;
                }
                return obj2;
                objM21constructorimpl = Result.m21constructorimpl((byte[]) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
            if (thM24exceptionOrNullimpl != null) {
                w0.f(s0.a, thM24exceptionOrNullimpl, a.a);
            }
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            C0155 c0155E2 = o0.e(o0.this);
            int iK2 = k();
            int iM2 = (iK2 * (m() + iK2)) % l();
            this.j = objM21constructorimpl;
            this.k = 2;
            if (c0155E2.a(this) != coroutine_suspended) {
                obj2 = objM21constructorimpl;
                if (Result.m27isFailureimpl(obj2)) {
                    return null;
                }
                return obj2;
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateListRequestPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List<String> list, String str, Continuation<? super g> continuation) {
            super(1, continuation);
            this.l = list;
            this.m = str;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 54;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            g gVar = o0.this.new g(this.l, this.m, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            List<String> list = this.l;
            String str = this.m;
            this.j = 1;
            Object objY = c0155E.y(list, str, this);
            return objY == coroutine_suspended ? coroutine_suspended : objY;
        }

        public final Object o(Continuation<? super byte[]> continuation) {
            int iM = (m() + n()) * m();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            int iL = iM % l();
            k();
            return ((g) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getRootDetectionState$2", f = "MMESuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {
        public int j;
        public final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z, Continuation<? super h> continuation) {
            super(1, continuation);
            this.l = z;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 10;
        }

        public final Object a(Continuation<? super RootLog> continuation) {
            if (((n() + l()) * n()) % m() != k()) {
                int iN = n();
                int iL = (iN * (l() + iN)) % m();
            }
            return ((h) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            h hVar = o0.this.new h(this.l, continuation);
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super RootLog> continuation) {
            int iN = (n() + l()) * n();
            int iM = m();
            int iN2 = n();
            int iL = (iN2 * (l() + iN2)) % m();
            int i = iN % iM;
            k();
            return a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iN = n();
                int iL = (iN * (l() + iN)) % m();
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            boolean z = this.l;
            this.j = 1;
            Object objG = c0155E.G(z, this);
            if (objG != coroutine_suspended) {
                return objG;
            }
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$upgrade$2", f = "MMESuspendableImpl.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, byte[] bArr, String str2, String str3, Continuation<? super i> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = str2;
            this.o = str3;
        }

        public static int k() {
            return 39;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        public final Object a(Continuation<? super byte[]> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return ((i) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = k();
            if ((iK * (l() + iK)) % m() != 0) {
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
            }
            return o0.this.new i(this.l, this.m, this.n, this.o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            String str = this.l;
            byte[] bArr = this.m;
            String str2 = this.n;
            String str3 = this.o;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            this.j = 1;
            Object objP = c0155E.P(str, bArr, str2, str3, null, this);
            return objP == coroutine_suspended ? coroutine_suspended : objP;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generatePendingMessagesRequest$2", f = "MMESuspendableImpl.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, Continuation<? super j> continuation) {
            super(1, continuation);
            this.l = str;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 71;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return o0.this.new j(this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                String str = this.l;
                this.j = 1;
                Object objL = c0155E.l(str, this);
                return objL == coroutine_suspended ? coroutine_suspended : objL;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % n();
            throw illegalStateException;
        }

        public final Object o(Continuation<? super byte[]> continuation) {
            Continuation<Unit> continuationCreate = create(continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            Unit unit = Unit.INSTANCE;
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            return ((j) continuationCreate).invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$init$2", f = "MMESuspendableImpl.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, byte[] bArr, String str2, String str3, Continuation<? super k> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = str2;
            this.o = str3;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 66;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = ((k) create(continuation)).invokeSuspend(Unit.INSTANCE);
            if (((n() + m()) * n()) % k() != l()) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            k kVar = o0.this.new k(this.l, this.m, this.n, this.o, continuation);
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                String str = this.l;
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
                byte[] bArr = this.m;
                String str2 = this.n;
                String str3 = this.o;
                int iN2 = ((n() + m()) * n()) % k();
                l();
                this.j = 1;
                if (c0155E.c(str, bArr, str2, str3, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls/f$b;", "<anonymous>", "()Ls/f$b;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$requireAuthentication$2", f = "MMESuspendableImpl.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends SuspendLambda implements Function1<Continuation<? super s.f.b>, Object> {
        public int j;
        public final /* synthetic */ androidx.fragment.app.r l;
        public final /* synthetic */ s.f.d m;

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/inmobile/sse/MMESuspendableImpl$requireAuthentication$2$1", "Ls/f$a;", "", "errorCode", "", "errString", "", "onAuthenticationError", "(ILjava/lang/CharSequence;)V", "Ls/f$b;", "result", "onAuthenticationSucceeded", "(Ls/f$b;)V", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends s.f.a {
            public static int b = 32;
            public static int c = 0;
            public static int d = 1;
            public static int e = 2;
            public final /* synthetic */ kotlinx.coroutines.x<s.f.b> a;

            public a(kotlinx.coroutines.x<s.f.b> xVar) {
                this.a = xVar;
            }

            public static int a() {
                return 0;
            }

            public static int b() {
                return 1;
            }

            public static int c() {
                return 64;
            }

            public void onAuthenticationError(int errorCode, CharSequence errString) {
                int i = b;
                if (((d + i) * i) % e != c) {
                    b = 99;
                    c = c();
                }
                Intrinsics.checkNotNullParameter(errString, "errString");
                int i2 = b;
                if ((i2 * (d + i2)) % e != 0) {
                    b = 9;
                    c = c();
                }
                super.onAuthenticationError(errorCode, errString);
                this.a.a(new BiometricAuthException(errorCode, errString));
            }

            public void onAuthenticationSucceeded(s.f.b result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (((b + b()) * b) % e != a()) {
                    b = 40;
                    c = c();
                }
                super.onAuthenticationSucceeded(result);
                this.a.s(result);
                int i = b;
                if ((i * (d + i)) % e != 0) {
                    b = c();
                    c = 96;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(androidx.fragment.app.r rVar, s.f.d dVar, Continuation<? super l> continuation) {
            super(1, continuation);
            this.l = rVar;
            this.m = dVar;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 96;
        }

        public final Object a(Continuation<? super s.f.b> continuation) {
            l lVar = (l) create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((n() + m()) * n()) % k() != l()) {
                int iN = ((n() + m()) * n()) % k();
                l();
            }
            return lVar.invokeSuspend(unit);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            l lVar = o0.this.new l(this.l, this.m, continuation);
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            int iN2 = n();
            int iM2 = (iN2 * (m() + iN2)) % k();
            return lVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super s.f.b> continuation) {
            int iN = ((n() + m()) * n()) % k();
            l();
            return a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iN = ((n() + m()) * n()) % k();
            l();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x xVarB = kotlinx.coroutines.z.b(null, 1, null);
            o0.e(o0.this).s(this.l, this.m, new a(xVarB));
            int iN2 = ((n() + m()) * n()) % k();
            l();
            this.j = 1;
            Object objAwait = xVarB.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateCustomerResponsePayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ InAuthenticateMessage l;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super m> continuation) {
            super(1, continuation);
            this.l = inAuthenticateMessage;
            this.m = str;
            this.n = str2;
            this.o = str3;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 8;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            m mVar = o0.this.new m(this.l, this.m, this.n, this.o, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            InAuthenticateMessage inAuthenticateMessage = this.l;
            String str = this.m;
            String str2 = this.n;
            String str3 = this.o;
            this.j = 1;
            Object objH = c0155E.H(inAuthenticateMessage, str, str2, str3, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        public final Object o(Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return ((m) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getLocalModelState$2", f = "MMESuspendableImpl.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
    public static final class n extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {
        public int j;
        public final /* synthetic */ MMEConstants.MLEventType l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(MMEConstants.MLEventType mLEventType, Continuation<? super n> continuation) {
            super(1, continuation);
            this.l = mLEventType;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 35;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            n nVar = o0.this.new n(this.l, continuation);
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super MLScoringLog> continuation) {
            int iM = m();
            int iN = iM * (n() + iM);
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            int iL = iN % l();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            int iM = ((m() + n()) * m()) % l();
            k();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                MMEConstants.MLEventType mLEventType = this.l;
                this.j = 1;
                Object objT = c0155E.t(mLEventType, this);
                return objT == coroutine_suspended ? coroutine_suspended : objT;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            throw illegalStateException;
        }

        public final Object o(Continuation<? super MLScoringLog> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            n nVar = (n) create(continuation);
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return nVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxCreateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    public static final class o extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ WhiteboxPolicy[] n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super o> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = whiteboxPolicyArr;
        }

        public static int k() {
            return 93;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        public final Object a(Continuation<? super Unit> continuation) {
            int iK = k();
            int iN = n();
            int iK2 = ((k() + n()) * k()) % l();
            m();
            int iK3 = ((iK + iN) * k()) % l();
            m();
            return ((o) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            o oVar = o0.this.new o(this.l, this.m, this.n, continuation);
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            return oVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = ((iK + n()) * k()) % l();
            m();
            return a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                String str = this.l;
                byte[] bArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr = this.n;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iK = k();
                    int iN = (iK * (n() + iK)) % l();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iK2 = ((k() + n()) * k()) % l();
                m();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateRegistrationPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ Map<String, String> l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Map<String, String> map, String str, Continuation<? super p> continuation) {
            super(1, continuation);
            this.l = map;
            this.m = str;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 31;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            return o0.this.new p(this.l, this.m, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) throws InMobileFailedException {
            int iM = ((m() + k()) * m()) % n();
            l();
            Object objO = o(continuation);
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            Map<String, String> map = this.l;
            String str = this.m;
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            this.j = 1;
            Object objD = c0155E.d(map, str, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        public final Object o(Continuation<? super byte[]> continuation) throws InMobileFailedException {
            p pVar = (p) create(continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            Object objInvokeSuspend = pVar.invokeSuspend(Unit.INSTANCE);
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isBiometricsEnrolled$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int j;

        public q(Continuation<? super q> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 13;
        }

        public final Object a(Continuation<? super Boolean> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            return ((q) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            q qVar = o0.this.new q(continuation);
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return qVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Boolean> continuation) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            return a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return Boxing.boxBoolean(o0.e(o0.this).E());
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateDeltaRequestPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class r extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(List<String> list, String str, Continuation<? super r> continuation) {
            super(1, continuation);
            this.l = list;
            this.m = str;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 18;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            r rVar = o0.this.new r(this.l, this.m, continuation);
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            return rVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM = ((m() + n()) * m()) % l();
                k();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            List<String> list = this.l;
            String str = this.m;
            this.j = 1;
            Object objQ = c0155E.q(list, str, this);
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object o(Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
            Object objInvokeSuspend = ((r) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getMalwareDetectionState$2", f = "MMESuspendableImpl.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    public static final class s extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {
        public int j;

        public s(Continuation<? super s> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 59;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        public static int o() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            s sVar = o0.this.new s(continuation);
            if (((k() + o()) * k()) % m() != n()) {
                int iK = ((k() + o()) * k()) % m();
                n();
            }
            return sVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super MalwareLog> continuation) {
            int iK = ((k() + o()) * k()) % m();
            n();
            return l(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = o0.e(o0.this);
                this.j = 1;
                Object objB = c0155E.b(this);
                return objB == coroutine_suspended ? coroutine_suspended : objB;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((k() + o()) * k()) % m() != n()) {
                int iK = ((k() + o()) * k()) % m();
                n();
            }
            return obj;
        }

        public final Object l(Continuation<? super MalwareLog> continuation) {
            return ((s) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateLogPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMMESuspendableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,339:1\n3792#2:340\n4307#2,2:341\n*S KotlinDebug\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n*L\n107#1:340\n107#1:341,2\n*E\n"})
    public static final class t extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ List<String> k;
        public final /* synthetic */ o0 l;
        public final /* synthetic */ Map<String, String> m;
        public final /* synthetic */ String n;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> o;
        public final /* synthetic */ MMEConstants.MLEventType p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(List<String> list, o0 o0Var, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super t> continuation) {
            super(1, continuation);
            this.k = list;
            this.l = o0Var;
            this.m = map;
            this.n = str;
            this.o = map2;
            this.p = mLEventType;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 33;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            t tVar = new t(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            return tVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            List<? extends rrdmyaixwdidvtq.h> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iM = ((m() + n()) * m()) % l();
            k();
            ResultKt.throwOnFailure(obj);
            List<String> list = this.k;
            if (list != null) {
                rrdmyaixwdidvtq.h[] hVarArrValues = rrdmyaixwdidvtq.h.values();
                listEmptyList = new ArrayList<>();
                for (rrdmyaixwdidvtq.h hVar : hVarArrValues) {
                    if (list.contains(hVar.m1728043B043B043B043B043B())) {
                        listEmptyList.add(hVar);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<? extends rrdmyaixwdidvtq.h> list2 = listEmptyList;
            if (this.k != null && list2.isEmpty()) {
                int iM2 = m();
                int iN = (iM2 * (n() + iM2)) % l();
                if (!this.k.contains("android_message_digest")) {
                    throw new InvalidParameterException("THE SELECTED LOGS ARE NOT IN THE SERVER LOG CONFIGURATION", "Selected logs are not in the server log config: " + this.k);
                }
            }
            C0155 c0155E = o0.e(this.l);
            List<String> list3 = this.k;
            boolean z = list3 != null && list3.contains("android_message_digest");
            Map<String, String> map = this.m;
            String str = this.n;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.o;
            MMEConstants.MLEventType mLEventType = this.p;
            this.j = 1;
            Object objD = c0155E.D(list2, z, map, str, map2, mLEventType, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object o(Continuation<? super byte[]> continuation) throws InvalidParameterException, InMobileFailedException {
            Object objInvokeSuspend = ((t) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iM = m();
            int iN = n() + iM;
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            int iL = (iM * iN) % l();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$handlePayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class u extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ byte[] l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(byte[] bArr, Continuation<? super u> continuation) {
            super(1, continuation);
            this.l = bArr;
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 76;
        }

        public final Object a(Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = ((u) create(continuation)).invokeSuspend(Unit.INSTANCE);
            if (((n() + m()) * n()) % k() != l()) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
            }
            return objInvokeSuspend;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            u uVar = o0.this.new u(this.l, continuation);
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return uVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            Object objA = a(continuation);
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return objA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return o0.e(o0.this).h(this.l);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isRegistered$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class v extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int j;

        public v(Continuation<? super v> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 89;
        }

        public final Object a(Continuation<? super Boolean> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            int iN2 = n();
            int iL = (iN2 * (l() + iN2)) % m();
            return ((v) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            v vVar = o0.this.new v(continuation);
            if (((n() + l()) * n()) % m() != k()) {
                int iN = ((n() + l()) * n()) % m();
                k();
            }
            return vVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Boolean> continuation) {
            Continuation<? super Boolean> continuation2 = continuation;
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return a(continuation2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileException {
            Object objM21constructorimpl;
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o0 o0Var = o0.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(Boxing.boxBoolean(o0.e(o0Var).v()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
            }
            InMobileException inMobileExceptionM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl);
            if (inMobileExceptionM24exceptionOrNullimpl == null) {
                return objM21constructorimpl;
            }
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            if ((inMobileExceptionM24exceptionOrNullimpl instanceof InMobileException) && Intrinsics.areEqual(inMobileExceptionM24exceptionOrNullimpl.getMessage(), "SDK_NOT_INITIALIZED")) {
                return Boxing.boxBoolean(false);
            }
            throw inMobileExceptionM24exceptionOrNullimpl;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$authenticate$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class w extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ androidx.fragment.app.r l;
        public final /* synthetic */ s.f.d m;
        public final /* synthetic */ s.f.a n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super w> continuation) {
            super(1, continuation);
            this.l = rVar;
            this.m = dVar;
            this.n = aVar;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 77;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            w wVar = o0.this.new w(this.l, this.m, this.n, continuation);
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            return wVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            Object objO = o(continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            androidx.fragment.app.r rVar = this.l;
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            c0155E.s(rVar, this.m, this.n);
            return Unit.INSTANCE;
        }

        public final Object o(Continuation<? super Unit> continuation) {
            int iM = m();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            int iN = (iM * (n() + iM)) % l();
            return ((w) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getListVersion$2", f = "MMESuspendableImpl.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    public static final class x extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(String str, Continuation<? super x> continuation) {
            super(1, continuation);
            this.l = str;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 33;
        }

        public static int n() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            x xVar = o0.this.new x(this.l, continuation);
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return xVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super String> continuation) {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iM = m();
                int iK = (iM * (k() + iM)) % n();
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0155 c0155E = o0.e(o0.this);
            String str = this.l;
            int iM2 = ((m() + k()) * m()) % n();
            l();
            this.j = 1;
            Object objJ = c0155E.j(str, this);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        }

        public final Object o(Continuation<? super String> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return ((x) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public o0(C0155 api, MMENetworkingSuspendable networking) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(networking, "networking");
        this.a = api;
        this.b = networking;
    }

    public static int a() {
        return 2;
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 11;
    }

    public static int d() {
        return 1;
    }

    public static final /* synthetic */ C0155 e(o0 o0Var) {
        int i2 = c;
        int iD = i2 * (d() + i2);
        int i3 = e;
        int i4 = c;
        if ((i4 * (d + i4)) % i3 != 0) {
            c = 62;
            f = c();
        }
        if (iD % i3 != 0) {
            c = 98;
            f = 94;
        }
        return o0Var.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object authenticate(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super Unit> continuation) throws InMobileException {
        Object objK = p0.k("1022", "MMESuspendable:authenticate:callback", new w(rVar, dVar, aVar, null), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object generateCustomerResponsePayload(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super byte[]> continuation) throws InMobileException {
        Object objK = p0.k("4006", "MMESuspendable:generateCustomerResponsePayload:", new m(inAuthenticateMessage, str, str2, str3, null), continuation);
        int i2 = c;
        int i3 = d;
        int i4 = (i2 + i3) * i2;
        if (((i3 + i2) * i2) % e != f) {
            c = c();
            f = c();
        }
        if (i4 % e != f) {
            c = c();
            f = c();
        }
        return objK;
    }

    public Object generateDeltaRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) {
        r rVar = new r(list, str, null);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = c();
        }
        return p0.k("1007", "MMESuspendable:generateDeltaRequestPayload:", rVar, continuation);
    }

    public Object generateListRequestPayload(List<String> list, String str, Continuation<? super byte[]> continuation) {
        g gVar = new g(list, str, null);
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            int iC = c();
            c = iC;
            f = 50;
            if ((iC * (d + iC)) % e != 0) {
                c = c();
                f = c();
            }
        }
        return p0.k("1006", "MMESuspendable:generateListRequestPayload:", gVar, continuation);
    }

    public Object generateLogPayload(List<String> list, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super byte[]> continuation) {
        t tVar = new t(list, this, map, str, map2, mLEventType, null);
        int i2 = c;
        int i3 = d;
        int i4 = e;
        int i5 = ((i2 + i3) * i2) % i4;
        if ((i2 * (i3 + i2)) % i4 != 0) {
            c = c();
            f = c();
        }
        if (i5 != b()) {
            c = 2;
            f = c();
        }
        return p0.k("1004", "MMESuspendable:generateLogPayload:", tVar, continuation);
    }

    public Object generatePendingMessagesRequest(String str, Continuation<? super byte[]> continuation) {
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = 76;
        }
        return p0.k("4004", "MMESuspendable:generatePendingMessagesRequest:", new j(str, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object generateRegistrationPayload(String str, Map<String, String> map, Continuation<? super byte[]> continuation) throws InMobileException {
        Object objK = p0.k("1002", "MMESuspendable:generateRegistrationPayload:", new p(map, str, null), continuation);
        int i2 = c;
        int i3 = d;
        int i4 = (i2 + i3) * i2;
        if ((i2 * (i3 + i2)) % e != 0) {
            c = c();
            f = 77;
        }
        if (i4 % e != 0) {
            c = c();
            f = 43;
        }
        return objK;
    }

    public Object generateUpdateDeviceTokenPayload(String str, Continuation<? super byte[]> continuation) {
        int i2 = c;
        if (((d + i2) * i2) % a() != f) {
            c = 23;
            f = 8;
        }
        return p0.k("4013", "MMESuspendable:generateUpdateDeviceTokenPayload:", new d(str, null), continuation);
    }

    public Object getListVersion(String str, Continuation<? super String> continuation) {
        x xVar = new x(str, null);
        int i2 = c;
        if (((d + i2) * i2) % a() != f) {
            c = 84;
            f = 28;
        }
        return p0.k("1008", "MMESuspendable:getListVersion:", xVar, continuation);
    }

    public Object getLocalModelState(MMEConstants.MLEventType mLEventType, Continuation<? super MLScoringLog> continuation) {
        n nVar = new n(mLEventType, null);
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            c = 57;
            f = 80;
        }
        return p0.k("6027", "MMESuspendable:getLocalModelState:", nVar, continuation);
    }

    public Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation) {
        int i2 = c;
        if ((i2 * (d + i2)) % a() != 0) {
            c = 89;
            f = 67;
        }
        return p0.k("1014", "MMESuspendable:getMalwareDetectionState:", new s(null), continuation);
    }

    public MMENetworkingSuspendable getNetworking() {
        MMENetworkingSuspendable mMENetworkingSuspendable = this.b;
        int i2 = c;
        int i3 = i2 * (d + i2);
        int i4 = e;
        if (i3 % i4 != 0) {
            c = 18;
            d = 59;
            if ((18 * (59 + 18)) % i4 != 0) {
                c = c();
                d = 12;
            }
        }
        return mMENetworkingSuspendable;
    }

    public Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation) {
        h hVar = new h(z, null);
        int i2 = c;
        if (((d + i2) * i2) % a() != f) {
            c = 73;
            f = c();
        }
        int i3 = c;
        if ((i3 * (d + i3)) % e != 0) {
            c = 48;
            f = 83;
        }
        return p0.k("1013", "MMESuspendable:getRootDetectionState:", hVar, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object handlePayload(byte[] bArr, Continuation<? super Map<String, ?>> continuation) throws InMobileException {
        u uVar = new u(bArr, null);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = c();
        }
        Object objK = p0.k("1009", "MMESuspendable:handlePayload:", uVar, continuation);
        int i3 = c;
        if (((d + i3) * i3) % e != f) {
            c = 32;
            f = 74;
        }
        return objK;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object init(String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws InMobileException {
        k kVar = new k(str, bArr, str2, str3, null);
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            int iC = c();
            c = iC;
            d = 64;
            if (((iC + 64) * iC) % a() != f) {
                c = 48;
                f = c();
            }
        }
        Object objK = p0.k("6000", "MMESuspendable:init:", kVar, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public Object isBiometricsEnrolled(Continuation<? super Boolean> continuation) {
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = 16;
        }
        int i3 = c;
        if ((i3 * (d + i3)) % a() != 0) {
            c = c();
            f = 42;
        }
        return p0.k("1024", "MMESuspendable:isBiometricsEnrolled:", new q(null), continuation);
    }

    public Object isDeviceTokenUpdated(String str, Continuation<? super Boolean> continuation) {
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            c = c();
            f = c();
        }
        e eVar = new e(str, null);
        int i3 = c;
        if (((d + i3) * i3) % e != f) {
            c = c();
            f = c();
        }
        return p0.k("4014", "MMESuspendable:isDeviceTokenUpdated:", eVar, continuation);
    }

    public Object isRegistered(Continuation<? super Boolean> continuation) {
        v vVar = new v(null);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = c();
            int i3 = c;
            if (((d + i3) * i3) % a() != f) {
                c = c();
                f = c();
            }
        }
        return p0.k("1003", "MMESuspendable:isRegistered:", vVar, continuation);
    }

    public Object requireAuthentication(androidx.fragment.app.r rVar, s.f.d dVar, Continuation<? super s.f.b> continuation) {
        l lVar = new l(rVar, dVar, null);
        int i2 = c;
        int i3 = d;
        int i4 = e;
        if (((i2 + i3) * i2) % i4 != f) {
            c = 71;
            f = 13;
        }
        if (((i2 + i3) * c) % i4 != f) {
            c = 65;
            f = 54;
        }
        return p0.k("1022", "MMESuspendable:authenticate:sequential", lVar, continuation);
    }

    public Object unRegister(Continuation<? super byte[]> continuation) {
        int i2 = c;
        int i3 = d;
        int i4 = (i2 + i3) * i2;
        int i5 = e;
        if (i4 % i5 != f) {
            c = 46;
            f = 75;
            if ((46 * (i3 + 46)) % i5 != 0) {
                c = 74;
                f = c();
            }
        }
        return p0.k("1010", "MMESuspendable:unRegister:", new f(null), continuation);
    }

    @Deprecated(message = "This function is no longer necessary for SDK updates")
    public Object upgrade(String str, byte[] bArr, String str2, String str3, Continuation<? super byte[]> continuation) {
        if (((c() + d) * c()) % e != f) {
            int iC = c();
            c = iC;
            f = 2;
            if (((iC + d()) * c) % e != f) {
                c = c();
                f = c();
            }
        }
        return p0.k("1001", "MMESuspendable:upgrade:", new i(str, bArr, str2, str3, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        Object objK = p0.k("1015", "MMESuspendable:whiteBoxCreateItem:", new o(str, bArr, whiteboxPolicyArr, null), continuation);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            int iC = c();
            if ((iC * (d + iC)) % e != 0) {
                c = c();
                f = c();
            }
            c = 25;
            f = 21;
        }
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        int iC = c();
        if ((iC * (d + iC)) % e != 0) {
            c = c();
            int iC2 = c();
            f = iC2;
            int i2 = c;
            if (((d + i2) * i2) % e != iC2) {
                c = c();
                f = c();
            }
        }
        Object objK = p0.k("1018", "MMESuspendable:whiteBoxDestroyItem:", new b(str, whiteboxPolicyArr, null), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) {
        c cVar = new c(str, whiteboxPolicyArr, null);
        int iC = c();
        int i2 = c;
        if ((i2 * (d + i2)) % a() != 0) {
            c = 69;
            f = 15;
        }
        if ((iC * (d + iC)) % e != 0) {
            c = c();
            f = c();
        }
        return p0.k("1017", "MMESuspendable:whiteBoxReadItem:", cVar, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
        a aVar = new a(str, bArr, whiteboxPolicyArr, null);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = 93;
            f = 30;
        }
        Object objK = p0.k("1016", "MMESuspendable:whiteBoxUpdateItem:", aVar, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }
}
