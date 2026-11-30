package rrdmyaixwdidvtq;

import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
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
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019Jc\u0010!\u001a\u00020\n2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001a2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\b\u0010'\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b(\u0010&J\u001d\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010)\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-0\u00162\u0006\u0010,\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u0004\u0018\u00010\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0014J\u001b\u00103\u001a\u0002022\u0006\u00101\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\u0002052\u0006\u0010 \u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u0013\u00109\u001a\u000208H\u0096@ø\u0001\u0000¢\u0006\u0004\b9\u0010\u0014J7\u0010?\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\n2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\b?\u0010@J7\u0010A\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\n2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bA\u0010@J1\u0010B\u001a\u0004\u0018\u00010\n2\u0006\u0010:\u001a\u00020\b2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ/\u0010D\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\b2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0096@ø\u0001\u0000¢\u0006\u0004\bD\u0010CJ+\u0010K\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020IH\u0096@ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ#\u0010N\u001a\u00020M2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020GH\u0096@ø\u0001\u0000¢\u0006\u0004\bN\u0010OJ\u0013\u0010P\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\bP\u0010\u0014J7\u0010V\u001a\u00020\n2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010\b2\b\u0010U\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020\n2\b\u0010X\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bY\u0010+J\u001b\u0010Z\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bZ\u0010+J\u001b\u0010[\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b[\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010_\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006`"}, d2 = {"Lcom/inmobile/sse/MMESuspendableImpl;", "Lcom/inmobile/MMESuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "api", "Lcom/inmobile/MMENetworkingSuspendable;", "networking", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/MMENetworkingSuspendable;)V", "", "accountGUID", "", "serverKeysMessage", "applicationID", "advertisingID", "", "init", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgrade", "", "isRegistered", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceToken", "", "customLog", "generateRegistrationPayload", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "transactionID", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "generateLogPayload", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSelectionList", "version", "generateListRequestPayload", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toVersion", "generateDeltaRequestPayload", "listType", "getListVersion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opaqueObject", "", "handlePayload", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unRegister", "detectHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MLScoringLog;", "getLocalModelState", "(Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "name", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls/f$b;", "requireAuthentication", "(Landroidx/fragment/app/r;Ls/f$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricsEnrolled", "Lcom/inmobile/InAuthenticateMessage;", "inAuthenticateMessage", "response", "eventId", "priority", "generateCustomerResponsePayload", "(Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "generatePendingMessagesRequest", "generateUpdateDeviceTokenPayload", "isDeviceTokenUpdated", "Lcom/inmobile/MMENetworkingSuspendable;", "getNetworking", "()Lcom/inmobile/MMENetworkingSuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class o0 implements MMESuspendable {
    public static int c = 20;
    public static int d = 1;
    public static int e = 2;
    public static int f;

    @NotNull
    private final C0068 a;

    @NotNull
    private final MMENetworkingSuspendable b;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxUpdateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ WhiteboxPolicy[] s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super a> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = whiteboxPolicyArr;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            a aVar = o0.this.new a(this.q, this.r, this.s, continuation);
            int iL = (l() + m()) * l();
            int iL2 = l();
            int iM = (iL2 * (m() + iL2)) % k();
            int iK = iL % k();
            n();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Unit> continuation = (Continuation) obj;
            if (((l() + m()) * l()) % k() != n()) {
                int iL = ((l() + m()) * l()) % k();
                n();
            }
            return o(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                String str = this.q;
                byte[] bArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr = this.s;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            int iL = ((l() + m()) * l()) % k();
            n();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxDestroyItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ WhiteboxPolicy[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super b> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = whiteboxPolicyArr;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super Unit> continuation) {
            b bVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return bVarCreate.invokeSuspend(unit);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            b bVar = o0.this.new b(this.q, this.r, continuation);
            int iK = ((k() + l()) * k()) % m();
            n();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return a((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                String str = this.q;
                WhiteboxPolicy[] whiteboxPolicyArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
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
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ WhiteboxPolicy[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super c> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = whiteboxPolicyArr;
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
        @Nullable
        public final Object a(@Nullable Continuation<? super byte[]> continuation) throws InMobileException {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            return objInvokeSuspend;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            c cVar = o0.this.new c(this.q, this.r, continuation);
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = k() + n();
            int iK2 = k();
            int iK3 = k();
            int iN = (iK3 * (n() + iK3)) % l();
            int iL = (iK * iK2) % l();
            m();
            return a((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileException {
            Object obj2;
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    o0 o0Var = o0.this;
                    String str = this.q;
                    WhiteboxPolicy[] whiteboxPolicyArr = this.r;
                    Result.Companion companion = Result.Companion;
                    int iK2 = k();
                    int iN2 = (iK2 * (n() + iK2)) % l();
                    C0068 c0068E = o0.e(o0Var);
                    WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                    this.o = 1;
                    obj = c0068E.N(str, whiteboxPolicyArr2, this);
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
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateUpdateDeviceTokenPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {326}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(1, continuation);
            this.q = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            d dVar = o0.this.new d(this.q, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objO = o((Continuation) obj);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            C0068 c0068E = o0.e(o0.this);
            String str = this.q;
            this.o = 1;
            Object objG = c0068E.g(str, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isDeviceTokenUpdated$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Continuation<? super e> continuation) {
            super(1, continuation);
            this.q = str;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super Boolean> continuation) {
            e eVarCreate = create(continuation);
            int iN = ((n() + m()) * n()) % k();
            l();
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return eVarCreate.invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            e eVar = o0.this.new e(this.q, continuation);
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            int iN2 = n();
            int iM2 = (iN2 * (m() + iN2)) % k();
            return eVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = ((n() + m()) * n()) % k();
                l();
            }
            return a((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iN = ((n() + m()) * n()) % k();
                l();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            int iN2 = n();
            int iM = (iN2 * (m() + iN2)) % k();
            return Boxing.boxBoolean(c0068E.m(this.q));
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$unRegister$2", f = "MMESuspendableImpl.kt", i = {1}, l = {170, 174}, m = "invokeSuspend", n = {"payload"}, s = {"L$0"})
    public static final class f extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public Object o;
        public int p;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function0<String> {
            public static final a l;

            static {
                a aVar = new a();
                int iG = g();
                int iJ = (iG * (j() + iG)) % h();
                l = aVar;
                int iG2 = ((g() + j()) * g()) % h();
                i();
            }

            public a() {
                super(0);
            }

            public static int g() {
                return 80;
            }

            public static int h() {
                return 2;
            }

            public static int i() {
                return 0;
            }

            public static int j() {
                return 1;
            }

            @NotNull
            public final String f() {
                int iG = g();
                int iJ = iG * (j() + iG);
                int iG2 = g();
                int iJ2 = (iG2 * (j() + iG2)) % h();
                int iH = iJ % h();
                return "Unregistration with the server failed. Cleanup will proceed anyway.";
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                if (((g() + j()) * g()) % h() != i()) {
                    int iG = ((g() + j()) * g()) % h();
                    i();
                }
                return f();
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

        @Nullable
        public final Object a(@Nullable Continuation<? super byte[]> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            f fVar = o0.this.new f(continuation);
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            return fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            int iK2 = k();
            int iM2 = (iK2 * (m() + iK2)) % l();
            return a((Continuation) obj);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x008b A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    o0 o0Var = o0.this;
                    Result.Companion companion = Result.Companion;
                    C0068 c0068E = o0.e(o0Var);
                    this.p = 1;
                    obj = c0068E.o(this);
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
                    obj3 = this.o;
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
                w0.f(s0.a, th2, a.l);
            }
            int iK = k();
            int iM = (iK * (m() + iK)) % l();
            C0068 c0068E2 = o0.e(o0.this);
            int iK2 = k();
            int iM2 = (iK2 * (m() + iK2)) % l();
            this.o = obj2;
            this.p = 2;
            if (c0068E2.a(this) != coroutine_suspended) {
                obj3 = obj2;
                if (Result.isFailure-impl(obj3)) {
                    return null;
                }
                return obj3;
            }
            return coroutine_suspended;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateListRequestPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ List<String> q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(List<String> list, String str, Continuation<? super g> continuation) {
            super(1, continuation);
            this.q = list;
            this.r = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            g gVar = o0.this.new g(this.q, this.r, continuation);
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            List<String> list = this.q;
            String str = this.r;
            this.o = 1;
            Object objY = c0068E.y(list, str, this);
            return objY == coroutine_suspended ? coroutine_suspended : objY;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            int iM = (m() + n()) * m();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            int iL = iM % l();
            k();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getRootDetectionState$2", f = "MMESuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {
        public int o;
        public final /* synthetic */ boolean q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z, Continuation<? super h> continuation) {
            super(1, continuation);
            this.q = z;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super RootLog> continuation) {
            if (((n() + l()) * n()) % m() != k()) {
                int iN = n();
                int iL = (iN * (l() + iN)) % m();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            h hVar = o0.this.new h(this.q, continuation);
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            return hVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iN = (n() + l()) * n();
            int iM = m();
            int iN2 = n();
            int iL = (iN2 * (l() + iN2)) % m();
            int i = iN % iM;
            k();
            return a((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            C0068 c0068E = o0.e(o0.this);
            boolean z = this.q;
            this.o = 1;
            Object objG = c0068E.G(z, this);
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
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, byte[] bArr, String str2, String str3, Continuation<? super i> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = str2;
            this.t = str3;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super byte[]> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = k();
            if ((iK * (l() + iK)) % m() != 0) {
                int iK2 = k();
                int iL = (iK2 * (l() + iK2)) % m();
            }
            return o0.this.new i(this.q, this.r, this.s, this.t, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return a((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            String str = this.q;
            byte[] bArr = this.r;
            String str2 = this.s;
            String str3 = this.t;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            this.o = 1;
            Object objP = c0068E.P(str, bArr, str2, str3, null, this);
            return objP == coroutine_suspended ? coroutine_suspended : objP;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generatePendingMessagesRequest$2", f = "MMESuspendableImpl.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, Continuation<? super j> continuation) {
            super(1, continuation);
            this.q = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return o0.this.new j(this.q, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + k()) * m()) % n();
            l();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                String str = this.q;
                this.o = 1;
                Object objL = c0068E.l(str, this);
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

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            j jVarCreate = create(continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            Unit unit = Unit.INSTANCE;
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            return jVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$init$2", f = "MMESuspendableImpl.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, byte[] bArr, String str2, String str3, Continuation<? super k> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = str2;
            this.t = str3;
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

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((n() + m()) * n()) % k() != l()) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
            }
            return objInvokeSuspend;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            k kVar = o0.this.new k(this.q, this.r, this.s, this.t, continuation);
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return kVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                String str = this.q;
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
                byte[] bArr = this.r;
                String str2 = this.s;
                String str3 = this.t;
                int iN2 = ((n() + m()) * n()) % k();
                l();
                this.o = 1;
                if (c0068E.c(str, bArr, str2, str3, this) == coroutine_suspended) {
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
        public int o;
        public final /* synthetic */ androidx.fragment.app.r q;
        public final /* synthetic */ s.f.d r;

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

            public void onAuthenticationError(int errorCode, @NotNull CharSequence errString) {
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

            public void onAuthenticationSucceeded(@NotNull s.f.b result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (((b + b()) * b) % e != a()) {
                    b = 40;
                    c = c();
                }
                super.onAuthenticationSucceeded(result);
                this.a.D(result);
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
            this.q = rVar;
            this.r = dVar;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super s.f.b> continuation) {
            l lVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((n() + m()) * n()) % k() != l()) {
                int iN = ((n() + m()) * n()) % k();
                l();
            }
            return lVarCreate.invokeSuspend(unit);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            l lVar = o0.this.new l(this.q, this.r, continuation);
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            int iN2 = n();
            int iM2 = (iN2 * (m() + iN2)) % k();
            return lVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iN = ((n() + m()) * n()) % k();
            l();
            return a((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iN = ((n() + m()) * n()) % k();
            l();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x xVarC = kotlinx.coroutines.z.c((f2) null, 1, (Object) null);
            o0.e(o0.this).s(this.q, this.r, new a(xVarC));
            int iN2 = ((n() + m()) * n()) % k();
            l();
            this.o = 1;
            Object objAwait = xVarC.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateCustomerResponsePayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ InAuthenticateMessage q;
        public final /* synthetic */ String r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InAuthenticateMessage inAuthenticateMessage, String str, String str2, String str3, Continuation<? super m> continuation) {
            super(1, continuation);
            this.q = inAuthenticateMessage;
            this.r = str;
            this.s = str2;
            this.t = str3;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            m mVar = o0.this.new m(this.q, this.r, this.s, this.t, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            return mVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            InAuthenticateMessage inAuthenticateMessage = this.q;
            String str = this.r;
            String str2 = this.s;
            String str3 = this.t;
            this.o = 1;
            Object objH = c0068E.H(inAuthenticateMessage, str, str2, str3, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            int iM = ((m() + n()) * m()) % l();
            k();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MLScoringLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getLocalModelState$2", f = "MMESuspendableImpl.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
    public static final class n extends SuspendLambda implements Function1<Continuation<? super MLScoringLog>, Object> {
        public int o;
        public final /* synthetic */ MMEConstants.MLEventType q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(MMEConstants.MLEventType mLEventType, Continuation<? super n> continuation) {
            super(1, continuation);
            this.q = mLEventType;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            n nVar = o0.this.new n(this.q, continuation);
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return nVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = m();
            int iN = iM * (n() + iM);
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            int iL = iN % l();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            int iM = ((m() + n()) * m()) % l();
            k();
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                MMEConstants.MLEventType mLEventType = this.q;
                this.o = 1;
                Object objT = c0068E.t(mLEventType, this);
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

        @Nullable
        public final Object o(@Nullable Continuation<? super MLScoringLog> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            n nVarCreate = create(continuation);
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return nVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$whiteBoxCreateItem$2", f = "MMESuspendableImpl.kt", i = {}, l = {OppErrorCodes.CART_VAL_ERR_ALCOHOL_WARNING}, m = "invokeSuspend", n = {}, s = {})
    public static final class o extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ WhiteboxPolicy[] s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super o> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = whiteboxPolicyArr;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super Unit> continuation) {
            int iK = k();
            int iN = n();
            int iK2 = ((k() + n()) * k()) % l();
            m();
            int iK3 = ((iK + iN) * k()) % l();
            m();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            o oVar = o0.this.new o(this.q, this.r, this.s, continuation);
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            return oVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = ((iK + n()) * k()) % l();
            m();
            return a((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                String str = this.q;
                byte[] bArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr = this.s;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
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
        public int o;
        public final /* synthetic */ Map<String, String> q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Map<String, String> map, String str, Continuation<? super p> continuation) {
            super(1, continuation);
            this.q = map;
            this.r = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            return o0.this.new p(this.q, this.r, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + k()) * m()) % n();
            l();
            Object objO = o((Continuation) obj);
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return objO;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            Map<String, String> map = this.q;
            String str = this.r;
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            this.o = 1;
            Object objD = c0068E.d(map, str, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            p pVarCreate = create(continuation);
            int iM = ((m() + k()) * m()) % n();
            l();
            Object objInvokeSuspend = pVarCreate.invokeSuspend(Unit.INSTANCE);
            int iM2 = m();
            int iK = (iM2 * (k() + iM2)) % n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isBiometricsEnrolled$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int o;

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

        @Nullable
        public final Object a(@Nullable Continuation<? super Boolean> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            q qVar = o0.this.new q(continuation);
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return qVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            return a((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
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
        public int o;
        public final /* synthetic */ List<String> q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(List<String> list, String str, Continuation<? super r> continuation) {
            super(1, continuation);
            this.q = list;
            this.r = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            r rVar = o0.this.new r(this.q, this.r, continuation);
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            return rVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            C0068 c0068E = o0.e(o0.this);
            List<String> list = this.q;
            String str = this.r;
            this.o = 1;
            Object objQ = c0068E.q(list, str, this);
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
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
        public int o;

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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            s sVar = o0.this.new s(continuation);
            if (((k() + o()) * k()) % m() != n()) {
                int iK = ((k() + o()) * k()) % m();
                n();
            }
            return sVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = ((k() + o()) * k()) % m();
            n();
            return l((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = o0.e(o0.this);
                this.o = 1;
                Object objB = c0068E.b(this);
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

        @Nullable
        public final Object l(@Nullable Continuation<? super MalwareLog> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$generateLogPayload$2", f = "MMESuspendableImpl.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMMESuspendableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,339:1\n3792#2:340\n4307#2,2:341\n*S KotlinDebug\n*F\n+ 1 MMESuspendableImpl.kt\ncom/inmobile/sse/MMESuspendableImpl$generateLogPayload$2\n*L\n107#1:340\n107#1:341,2\n*E\n"})
    public static final class t extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ List<String> p;
        public final /* synthetic */ o0 q;
        public final /* synthetic */ Map<String, String> r;
        public final /* synthetic */ String s;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> t;
        public final /* synthetic */ MMEConstants.MLEventType u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(List<String> list, o0 o0Var, Map<String, String> map, String str, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super t> continuation) {
            super(1, continuation);
            this.p = list;
            this.q = o0Var;
            this.r = map;
            this.s = str;
            this.t = map2;
            this.u = mLEventType;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            t tVar = new t(this.p, this.q, this.r, this.s, this.t, this.u, continuation);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = ((m() + n()) * m()) % l();
                k();
            }
            return tVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + n()) * m()) % l();
            k();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
            List<? extends rrdmyaixwdidvtq.h> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            List<String> list = this.p;
            if (list != null) {
                rrdmyaixwdidvtq.h[] hVarArrValues = rrdmyaixwdidvtq.h.values();
                listEmptyList = new ArrayList<>();
                for (rrdmyaixwdidvtq.h hVar : hVarArrValues) {
                    if (list.contains(hVar.m1331043B043B043B043B043B())) {
                        listEmptyList.add(hVar);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<? extends rrdmyaixwdidvtq.h> list2 = listEmptyList;
            if (this.p != null && list2.isEmpty()) {
                int iM2 = m();
                int iN = (iM2 * (n() + iM2)) % l();
                if (!this.p.contains("android_message_digest")) {
                    throw new InvalidParameterException("THE SELECTED LOGS ARE NOT IN THE SERVER LOG CONFIGURATION", "Selected logs are not in the server log config: " + this.p);
                }
            }
            C0068 c0068E = o0.e(this.q);
            List<String> list3 = this.p;
            boolean z = list3 != null && list3.contains("android_message_digest");
            Map<String, String> map = this.r;
            String str = this.s;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.t;
            MMEConstants.MLEventType mLEventType = this.u;
            this.o = 1;
            Object objD = c0068E.D(list2, z, map, str, map2, mLEventType, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) throws InvalidParameterException {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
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
        public int o;
        public final /* synthetic */ byte[] q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(byte[] bArr, Continuation<? super u> continuation) {
            super(1, continuation);
            this.q = bArr;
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

        @Nullable
        public final Object a(@Nullable Continuation<? super Map<String, ?>> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            if (((n() + m()) * n()) % k() != l()) {
                int iN = n();
                int iM = (iN * (m() + iN)) % k();
            }
            return objInvokeSuspend;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            u uVar = o0.this.new u(this.q, continuation);
            int iN = n();
            if ((iN * (m() + iN)) % k() != 0) {
                int iN2 = n();
                int iM = (iN2 * (m() + iN2)) % k();
            }
            return uVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iN = n();
            int iM = (iN * (m() + iN)) % k();
            Object objA = a((Continuation) obj);
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return objA;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return o0.e(o0.this).h(this.q);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$isRegistered$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class v extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        public int o;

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

        @Nullable
        public final Object a(@Nullable Continuation<? super Boolean> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            int iN2 = n();
            int iL = (iN2 * (l() + iN2)) % m();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            v vVar = o0.this.new v(continuation);
            if (((n() + l()) * n()) % m() != k()) {
                int iN = ((n() + l()) * n()) % m();
                k();
            }
            return vVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Boolean> continuation = (Continuation) obj;
            int iN = n();
            if ((iN * (l() + iN)) % m() != 0) {
                int iN2 = ((n() + l()) * n()) % m();
                k();
            }
            return a(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileException {
            Object obj2;
            int iN = n();
            int iL = (iN * (l() + iN)) % m();
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            o0 o0Var = o0.this;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(Boxing.boxBoolean(o0.e(o0Var).v()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            InMobileException inMobileException = Result.exceptionOrNull-impl(obj2);
            if (inMobileException == null) {
                return obj2;
            }
            int iN2 = n();
            int iL2 = (iN2 * (l() + iN2)) % m();
            if ((inMobileException instanceof InMobileException) && Intrinsics.areEqual(inMobileException.getMessage(), "SDK_NOT_INITIALIZED")) {
                return Boxing.boxBoolean(false);
            }
            throw inMobileException;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$authenticate$2", f = "MMESuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class w extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ androidx.fragment.app.r q;
        public final /* synthetic */ s.f.d r;
        public final /* synthetic */ s.f.a s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super w> continuation) {
            super(1, continuation);
            this.q = rVar;
            this.r = dVar;
            this.s = aVar;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            w wVar = o0.this.new w(this.q, this.r, this.s, continuation);
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            int iM2 = m();
            int iN2 = (iM2 * (n() + iM2)) % l();
            return wVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objO = o((Continuation) obj);
            if (((m() + n()) * m()) % l() != k()) {
                int iM = m();
                int iN = (iM * (n() + iM)) % l();
            }
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = o0.e(o0.this);
            androidx.fragment.app.r rVar = this.q;
            int iM = m();
            int iN = (iM * (n() + iM)) % l();
            c0068E.s(rVar, this.r, this.s);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            int iM = m();
            int iM2 = ((m() + n()) * m()) % l();
            k();
            int iN = (iM * (n() + iM)) % l();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMESuspendableImpl$getListVersion$2", f = "MMESuspendableImpl.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    public static final class x extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(String str, Continuation<? super x> continuation) {
            super(1, continuation);
            this.q = str;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            x xVar = o0.this.new x(this.q, continuation);
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return xVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = m();
            int iK = (iM * (k() + iM)) % n();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            C0068 c0068E = o0.e(o0.this);
            String str = this.q;
            int iM2 = ((m() + k()) * m()) % n();
            l();
            this.o = 1;
            Object objJ = c0068E.j(str, this);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super String> continuation) {
            int iM = ((m() + k()) * m()) % n();
            l();
            int iM2 = ((m() + k()) * m()) % n();
            l();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public o0(@NotNull C0068 c0068, @NotNull MMENetworkingSuspendable mMENetworkingSuspendable) {
        Intrinsics.checkNotNullParameter(c0068, "api");
        Intrinsics.checkNotNullParameter(mMENetworkingSuspendable, "networking");
        this.a = c0068;
        this.b = mMENetworkingSuspendable;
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

    public static final /* synthetic */ C0068 e(o0 o0Var) {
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
    @Nullable
    public Object authenticate(@NotNull androidx.fragment.app.r rVar, @NotNull s.f.d dVar, @NotNull s.f.a aVar, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        Object objK = p0.k("1022", "MMESuspendable:authenticate:callback", new w(rVar, dVar, aVar, null), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object generateCustomerResponsePayload(@NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super byte[]> continuation) throws InMobileException {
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

    @Nullable
    public Object generateDeltaRequestPayload(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super byte[]> continuation) {
        r rVar = new r(list, str, null);
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = c();
        }
        return p0.k("1007", "MMESuspendable:generateDeltaRequestPayload:", rVar, continuation);
    }

    @Nullable
    public Object generateListRequestPayload(@NotNull List<String> list, @Nullable String str, @NotNull Continuation<? super byte[]> continuation) {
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

    @Nullable
    public Object generateLogPayload(@Nullable List<String> list, @Nullable Map<String, String> map, @Nullable String str, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super byte[]> continuation) {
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

    @Nullable
    public Object generatePendingMessagesRequest(@Nullable String str, @NotNull Continuation<? super byte[]> continuation) {
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = c();
            f = 76;
        }
        return p0.k("4004", "MMESuspendable:generatePendingMessagesRequest:", new j(str, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object generateRegistrationPayload(@Nullable String str, @Nullable Map<String, String> map, @NotNull Continuation<? super byte[]> continuation) throws InMobileException {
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

    @Nullable
    public Object generateUpdateDeviceTokenPayload(@NotNull String str, @NotNull Continuation<? super byte[]> continuation) {
        int i2 = c;
        if (((d + i2) * i2) % a() != f) {
            c = 23;
            f = 8;
        }
        return p0.k("4013", "MMESuspendable:generateUpdateDeviceTokenPayload:", new d(str, null), continuation);
    }

    @Nullable
    public Object getListVersion(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        x xVar = new x(str, null);
        int i2 = c;
        if (((d + i2) * i2) % a() != f) {
            c = 84;
            f = 28;
        }
        return p0.k("1008", "MMESuspendable:getListVersion:", xVar, continuation);
    }

    @Nullable
    public Object getLocalModelState(@NotNull MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super MLScoringLog> continuation) {
        n nVar = new n(mLEventType, null);
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            c = 57;
            f = 80;
        }
        return p0.k("6027", "MMESuspendable:getLocalModelState:", nVar, continuation);
    }

    @Nullable
    public Object getMalwareDetectionState(@NotNull Continuation<? super MalwareLog> continuation) {
        int i2 = c;
        if ((i2 * (d + i2)) % a() != 0) {
            c = 89;
            f = 67;
        }
        return p0.k("1014", "MMESuspendable:getMalwareDetectionState:", new s(null), continuation);
    }

    @NotNull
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

    @Nullable
    public Object getRootDetectionState(boolean z, @NotNull Continuation<? super RootLog> continuation) {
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
    @Nullable
    public Object handlePayload(@NotNull byte[] bArr, @NotNull Continuation<? super Map<String, ?>> continuation) throws InMobileException {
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
    @Nullable
    public Object init(@NotNull String str, @NotNull byte[] bArr, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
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

    @Nullable
    public Object isBiometricsEnrolled(@NotNull Continuation<? super Boolean> continuation) {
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

    @Nullable
    public Object isDeviceTokenUpdated(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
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

    @Nullable
    public Object isRegistered(@NotNull Continuation<? super Boolean> continuation) {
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

    @Nullable
    public Object requireAuthentication(@NotNull androidx.fragment.app.r rVar, @NotNull s.f.d dVar, @NotNull Continuation<? super s.f.b> continuation) {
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

    @Nullable
    public Object unRegister(@NotNull Continuation<? super byte[]> continuation) {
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
    @Nullable
    public Object upgrade(@NotNull String str, @NotNull byte[] bArr, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super byte[]> continuation) {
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
    @Nullable
    public Object whiteBoxCreateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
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
    @Nullable
    public Object whiteBoxDestroyItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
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

    @Nullable
    public Object whiteBoxReadItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super byte[]> continuation) {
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
    @Nullable
    public Object whiteBoxUpdateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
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
