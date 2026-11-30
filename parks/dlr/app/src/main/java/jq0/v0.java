package jq0;

import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.inmobile.InAuthenticateMessage;
import com.inmobile.InMobileException;
import com.inmobile.InMobileFailedException;
import com.inmobile.InvalidParameterException;
import com.inmobile.InvalidResponseException;
import com.inmobile.MMEConstants;
import com.inmobile.MMEController;
import com.inmobile.MMEControllerSuspendable;
import com.inmobile.MalwareLog;
import com.inmobile.RootLog;
import com.inmobile.WhiteboxPolicy;
import com.inmobile.uba.Uba;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.C0022;
import rrdmyaixwdidvtq.C0068;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jk\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018Jw\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00192\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"Je\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010\u0018J?\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\u0010)\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0004\b1\u00102J7\u00108\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000f2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b8\u00109J/\u0010:\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\b2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J7\u0010<\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000f2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b<\u00109J/\u0010=\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b=\u0010;J+\u0010D\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0097@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ+\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00192\u0006\u0010\u0015\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bJ\u0010GJK\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020I2\u0006\u0010\u0015\u001a\u00020\b2\b\u0010M\u001a\u0004\u0018\u00010\b2\b\u0010N\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010R\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006S"}, d2 = {"Lcom/inmobile/sse/MMEControllerSuspendableImpl;", "Lcom/inmobile/MMEControllerSuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/MMECommon;", "delegate", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/MMECommon;)V", "", "accountGUID", "advertisingID", "applicationID", "", "customMap", "deviceToken", "", "serverKeysMessage", "serverUrl", "", "initiate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverURL", "", "unregister", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "sendLogs", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customLogMap", "sendCustomLog", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signatureFile", "requestListVersion", "requestSelectionList", "deltaVersion", "requestListUpdate", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filename", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "Lcom/inmobile/InAuthenticateMessage;", "getPendingMessagesFromServer", "response", "inAuthenticateMessage", "eventId", "priority", "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/api/ApiCore;", "Lcom/inmobile/sse/MMECommon;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v0 implements MMEControllerSuspendable {
    public static int c = 0;
    public static int d = 2;
    public static int e = 8;
    public static int f = 1;

    @NotNull
    private final C0068 a;

    @NotNull
    private final C0022 b;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxReadItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ WhiteboxPolicy[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super a> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = whiteboxPolicyArr;
        }

        public static int k() {
            return 97;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            a aVar = v0.this.new a(this.q, this.r, continuation);
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException, InMobileException, InMobileFailedException {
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
            C0068 c0068E = v0.e(v0.this);
            String str = this.q;
            WhiteboxPolicy[] whiteboxPolicyArr = this.r;
            Object[] objArrCopyOf = Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            int iK = k();
            if ((iK * (n() + iK)) % l() != 0) {
                int iK2 = k();
                int iN = (iK2 * (n() + iK2)) % l();
            }
            this.o = 1;
            Object objN = c0068E.N(str, (WhiteboxPolicy[]) objArrCopyOf, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super byte[]> continuation) {
            a aVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = ((iK + n()) * k()) % l();
            m();
            return aVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListVersion$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(1, continuation);
            this.q = str;
        }

        public static int k() {
            return 98;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            b bVar = v0.this.new b(this.q, continuation);
            int iK = k();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            int iL = (iK * (l() + iK)) % m();
            return bVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = v0.e(v0.this);
                String str = this.q;
                this.o = 1;
                obj = c0068E.j(str, this);
                if (obj == coroutine_suspended) {
                    int iK = ((k() + l()) * k()) % m();
                    n();
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            if (str2 != null) {
                return str2;
            }
            throw new InMobileFailedException("MISSING_SIGFILE", "Could not find a valid sigfile");
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super String> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$unregister$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(1, continuation);
            this.q = str;
        }

        public static int k() {
            return 64;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            c cVar = v0.this.new c(this.q, continuation);
            if (((k() + n()) * k()) % l() != m()) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
            }
            return cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iK = ((k() + n()) * k()) % l();
            m();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0022 c0022F = v0.f(v0.this);
                String str = this.q;
                this.o = 1;
                if (c0022F.g(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                int iK2 = k();
                int iN = (iK2 * (n() + iK2)) % l();
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iK = ((k() + n()) * k()) % l();
            m();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getPendingMessagesFromServer$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, Continuation<? super d> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = str2;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 91;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            d dVar = v0.this.new d(this.q, this.r, continuation);
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            return dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objO = o((Continuation) obj);
            int iL = l();
            if ((iL * (k() + iL)) % n() != 0) {
                int iL2 = l();
                int iK = (iL2 * (k() + iL2)) % n();
            }
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException, InvalidResponseException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0022 c0022F = v0.f(v0.this);
                String str = this.q;
                String str2 = this.r;
                this.o = 1;
                Object objH = c0022F.h(str, str2, this);
                return objH == coroutine_suspended ? coroutine_suspended : objH;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                int iL = ((l() + k()) * l()) % n();
                m();
                return obj;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            int iL2 = l();
            int iK = (iL2 * (k() + iL2)) % n();
            throw illegalStateException;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            d dVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return dVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxCreateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ WhiteboxPolicy[] s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super e> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = whiteboxPolicyArr;
        }

        public static int k() {
            return 12;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            e eVar = v0.this.new e(this.q, this.r, this.s, continuation);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return eVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = v0.e(v0.this);
                String str = this.q;
                byte[] bArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr = this.s;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$initiate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;
        public final /* synthetic */ Map<String, String> u;
        public final /* synthetic */ String v;
        public final /* synthetic */ String w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super f> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = str2;
            this.t = str3;
            this.u = map;
            this.v = str4;
            this.w = str5;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 31;
        }

        public static int n() {
            return 0;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            f fVar = v0.this.new f(this.q, this.r, this.s, this.t, this.u, this.v, this.w, continuation);
            if (((m() + k()) * m()) % l() != n()) {
                int iM = ((m() + k()) * m()) % l();
                n();
            }
            return fVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM = ((m() + k()) * m()) % l();
            n();
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            int iM2 = ((m() + k()) * m()) % l();
            n();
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
            C0022 c0022F = v0.f(v0.this);
            String str = this.q;
            byte[] bArr = this.r;
            String str2 = this.s;
            String str3 = this.t;
            Map<String, String> map = this.u;
            String str4 = this.v;
            String str5 = this.w;
            this.o = 1;
            Object objK = c0022F.k(str, bArr, str2, str3, map, str4, str5, this);
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Map<String, ?>> continuation) {
            f fVarCreate = create(continuation);
            int iM = m();
            int iK = k();
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            int iL = (iM * (iK + iM)) % l();
            return fVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomerResponse$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ InAuthenticateMessage r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;
        public final /* synthetic */ String u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super g> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = inAuthenticateMessage;
            this.s = str2;
            this.t = str3;
            this.u = str4;
        }

        public static int k() {
            return 18;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            g gVar = v0.this.new g(this.q, this.r, this.s, this.t, this.u, continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            return gVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((k() + n()) * k()) % l() != m()) {
                int iK = ((k() + n()) * k()) % l();
                m();
            }
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException, InvalidResponseException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            ResultKt.throwOnFailure(obj);
            C0022 c0022F = v0.f(v0.this);
            String str = this.q;
            InAuthenticateMessage inAuthenticateMessage = this.r;
            String str2 = this.s;
            String str3 = this.t;
            String str4 = this.u;
            this.o = 1;
            Object objI = c0022F.i(str, inAuthenticateMessage, str2, str3, str4, this);
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Map<String, ?>> continuation) {
            g gVarCreate = create(continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            Unit unit = Unit.INSTANCE;
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return gVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$authenticate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ androidx.fragment.app.r q;
        public final /* synthetic */ s.f.d r;
        public final /* synthetic */ s.f.a s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super h> continuation) {
            super(1, continuation);
            this.q = rVar;
            this.r = dVar;
            this.s = aVar;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 75;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return v0.this.new h(this.q, this.r, this.s, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            v0.e(v0.this).s(this.q, this.r, this.s);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            h hVarCreate = create(continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return hVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxDestroyItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {OppErrorCodes.CART_VAL_ERR_ORDERS_DISABLED}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ WhiteboxPolicy[] r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super i> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = whiteboxPolicyArr;
        }

        public static int k() {
            return 30;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            i iVar = v0.this.new i(this.q, this.r, continuation);
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return iVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Continuation<? super Unit> continuation = (Continuation) obj;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return o(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iK = ((k() + l()) * k()) % m();
            n();
            int i = this.o;
            if (i == 0) {
                int iK2 = ((k() + l()) * k()) % m();
                n();
                ResultKt.throwOnFailure(obj);
                C0068 c0068E = v0.e(v0.this);
                String str = this.q;
                WhiteboxPolicy[] whiteboxPolicyArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListUpdate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int o;
        public final /* synthetic */ List<String> q;
        public final /* synthetic */ String r;
        public final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(List<String> list, String str, String str2, Continuation<? super j> continuation) {
            super(1, continuation);
            this.q = list;
            this.r = str;
            this.s = str2;
        }

        public static int k() {
            return 73;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            j jVar = v0.this.new j(this.q, this.r, this.s, continuation);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return jVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = ((k() + l()) * k()) % m();
            n();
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
                int iK = ((k() + l()) * k()) % m();
                n();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0022 c0022F = v0.f(v0.this);
            List<String> list = this.q;
            String str = this.r;
            int iK2 = ((k() + l()) * k()) % m();
            n();
            String str2 = this.s;
            this.o = 1;
            Object objF = c0022F.f(list, str, str2, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Map<String, ?>> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendLogs$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int o;
        public final /* synthetic */ List<String> q;
        public final /* synthetic */ Map<String, String> r;
        public final /* synthetic */ String s;
        public final /* synthetic */ String t;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> u;
        public final /* synthetic */ MMEConstants.MLEventType v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<String> list, Map<String, String> map, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super k> continuation) {
            super(1, continuation);
            this.q = list;
            this.r = map;
            this.s = str;
            this.t = str2;
            this.u = map2;
            this.v = mLEventType;
        }

        public static int k() {
            return 20;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return v0.this.new k(this.q, this.r, this.s, this.t, this.u, this.v, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iK = k();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            int iL = ((iK + l()) * k()) % m();
            n();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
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
            if (rrdmyaixwdidvtq.i0.e() != null) {
                synchronized (MMEController.Companion.getLockUba$sse_stNormalRelease()) {
                    try {
                        Uba ubaE = rrdmyaixwdidvtq.i0.e();
                        if (ubaE != null) {
                            ubaE.upload();
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            C0022 c0022F = v0.f(v0.this);
            List<String> listEmptyList = this.q;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.r;
            String str = this.s;
            String str2 = this.t;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.u;
            MMEConstants.MLEventType mLEventType = this.v;
            this.o = 1;
            Object objM = c0022F.m(listEmptyList, map, str, str2, map2, mLEventType, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object o(@Nullable Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException {
            int iK = ((k() + l()) * k()) % m();
            n();
            Object objInvokeSuspend = create(continuation).invokeSuspend(Unit.INSTANCE);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getMalwareDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {
        public int o;

        public l(Continuation<? super l> continuation) {
            super(1, continuation);
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 24;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            l lVar = v0.this.new l(continuation);
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % n();
            return lVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return o((Continuation) obj);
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
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = v0.e(v0.this);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            this.o = 1;
            Object objB = c0068E.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super MalwareLog> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$updateDeviceToken$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2, Continuation<? super m> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = str2;
        }

        public static int k() {
            return 62;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            m mVar = v0.this.new m(this.q, this.r, continuation);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return mVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iK = ((k() + l()) * k()) % m();
                n();
                C0022 c0022F = v0.f(v0.this);
                String str = this.q;
                String str2 = this.r;
                int iK2 = ((k() + l()) * k()) % m();
                n();
                this.o = 1;
                if (c0022F.j(str, str2, this) == coroutine_suspended) {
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

        @Nullable
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            int iK = k() + l();
            int iK2 = k();
            int iK3 = k();
            int iL = (iK3 * (l() + iK3)) % m();
            int iM = (iK * iK2) % m();
            n();
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getRootDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    public static final class n extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {
        public int o;
        public final /* synthetic */ boolean q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z, Continuation<? super n> continuation) {
            super(1, continuation);
            this.q = z;
        }

        public static int k() {
            return 1;
        }

        public static int l() {
            return 47;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 2;
        }

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            n nVar = v0.this.new n(this.q, continuation);
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return nVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iL = ((l() + k()) * l()) % n();
            m();
            return o((Continuation) obj);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            int iL2 = ((l() + k()) * l()) % n();
            m();
            ResultKt.throwOnFailure(obj);
            C0068 c0068E = v0.e(v0.this);
            boolean z = this.q;
            this.o = 1;
            Object objG = c0068E.G(z, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super RootLog> continuation) {
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            n nVarCreate = create(continuation);
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % n();
            return nVarCreate.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomLog$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class o extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int o;
        public final /* synthetic */ Map<String, String> p;
        public final /* synthetic */ v0 q;
        public final /* synthetic */ String r;
        public final /* synthetic */ String s;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Map<String, String> map, v0 v0Var, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, Continuation<? super o> continuation) {
            super(1, continuation);
            this.p = map;
            this.q = v0Var;
            this.r = str;
            this.s = str2;
            this.t = map2;
        }

        public static int k() {
            return 31;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            o oVar = new o(this.p, this.q, this.r, this.s, this.t, continuation);
            if (((k() + n()) * k()) % l() != m()) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
            }
            return oVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            Object objO = o((Continuation) obj);
            int iK = ((k() + n()) * k()) % l();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            m();
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws InvalidParameterException {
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
            if (this.p.isEmpty()) {
                throw new InvalidParameterException("MISSING_PARAMETER : CUSTOM_LOG", "CustomLog parameter is null or empty");
            }
            C0022 c0022F = v0.f(this.q);
            List listEmptyList = CollectionsKt.emptyList();
            int iK = ((k() + n()) * k()) % l();
            m();
            Map<String, String> map = this.p;
            String str = this.r;
            String str2 = this.s;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.t;
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            this.o = 1;
            Object objE = C0022.e(c0022F, listEmptyList, map, str, str2, map2, null, this, 32, null);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        @Nullable
        public final Object o(@Nullable Continuation<? super Map<String, ?>> continuation) {
            o oVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = ((k() + n()) * k()) % l();
            m();
            return oVarCreate.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxUpdateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int o;
        public final /* synthetic */ String q;
        public final /* synthetic */ byte[] r;
        public final /* synthetic */ WhiteboxPolicy[] s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super p> continuation) {
            super(1, continuation);
            this.q = str;
            this.r = bArr;
            this.s = whiteboxPolicyArr;
        }

        public static int k() {
            return 21;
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

        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            p pVar = v0.this.new p(this.q, this.r, this.s, continuation);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return pVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return o((Continuation) obj);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                C0068 c0068E = v0.e(v0.this);
                String str = this.q;
                byte[] bArr = this.r;
                WhiteboxPolicy[] whiteboxPolicyArr = this.s;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.o = 1;
                if (c0068E.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
                    int iK2 = ((k() + l()) * k()) % m();
                    n();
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

        @Nullable
        public final Object o(@Nullable Continuation<? super Unit> continuation) {
            p pVarCreate = create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return pVarCreate.invokeSuspend(unit);
        }
    }

    public v0(@NotNull C0068 c0068, @NotNull C0022 c0022) {
        Intrinsics.checkNotNullParameter(c0068, "apiCore");
        Intrinsics.checkNotNullParameter(c0022, "delegate");
        this.a = c0068;
        this.b = c0022;
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 0;
    }

    public static int c() {
        return 21;
    }

    public static int d() {
        return 2;
    }

    public static final /* synthetic */ C0068 e(v0 v0Var) {
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = 29;
            c = 28;
        }
        return v0Var.a;
    }

    public static final /* synthetic */ C0022 f(v0 v0Var) {
        C0022 c0022 = v0Var.b;
        int iC = c();
        if ((iC * (f + iC)) % d() != 0) {
            int i2 = e;
            if ((i2 * (f + i2)) % d != 0) {
                e = 1;
                c = c();
            }
            e = 6;
            c = c();
        }
        return c0022;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object authenticate(@NotNull androidx.fragment.app.r rVar, @NotNull s.f.d dVar, @NotNull s.f.a aVar, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        int i2 = e;
        int i3 = f;
        if (((i2 + i3) * i2) % d != c) {
            if ((i2 * (i3 + i2)) % d() != 0) {
                e = c();
                c = c();
            }
            e = 47;
            c = c();
        }
        Object objK = rrdmyaixwdidvtq.p0.k("7018", "MMEControllerSuspendable:authenticate", new h(rVar, dVar, aVar, null), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    @Nullable
    public Object getMalwareDetectionState(@NotNull Continuation<? super MalwareLog> continuation) {
        l lVar = new l(null);
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = c();
            c = c();
            int i3 = e;
            if ((i3 * (a() + i3)) % d != 0) {
                e = 44;
                c = 67;
            }
        }
        return rrdmyaixwdidvtq.p0.k("7008", "MMEControllerSuspendable:getMalwareDetectionState", lVar, continuation);
    }

    @Nullable
    public Object getPendingMessagesFromServer(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super List<InAuthenticateMessage>> continuation) {
        d dVar = new d(str2, str, null);
        if (((c() + a()) * c()) % d != b()) {
            e = 75;
            c = 2;
        }
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = 53;
            c = 50;
        }
        return rrdmyaixwdidvtq.p0.k("3008", "MMEControllerSuspendable:getPendingMessagesFromServer", dVar, continuation);
    }

    @Nullable
    public Object getRootDetectionState(boolean z, @NotNull Continuation<? super RootLog> continuation) {
        if (((c() + f) * c()) % d != c) {
            e = 8;
            c = c();
        }
        n nVar = new n(z, null);
        int iC = c();
        if ((iC * (f + iC)) % d != 0) {
            e = c();
            c = 18;
        }
        return rrdmyaixwdidvtq.p0.k("7007", "MMEControllerSuspendable:getRootDetectionState", nVar, continuation);
    }

    @Nullable
    public Object initiate(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, String> map, @Nullable String str4, @NotNull byte[] bArr, @NotNull String str5, @NotNull Continuation<? super Map<String, ?>> continuation) {
        if (((c() + a()) * c()) % d != c) {
            c = c();
        }
        return rrdmyaixwdidvtq.p0.k("7000", "MMEControllerSuspendable:initiate", new f(str, bArr, str3, str2, map, str5, str4, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object requestListUpdate(@NotNull String str, @NotNull List<String> list, @Nullable String str2, @NotNull Continuation<? super Map<String, ?>> continuation) throws InMobileException {
        Object objK = rrdmyaixwdidvtq.p0.k("7005", "MMEControllerSuspendable:requestListUpdate", new j(list, str2, str, null), continuation);
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = c();
            c = 71;
            int iC = c();
            if ((iC * (f + iC)) % d() != 0) {
                e = c();
                c = 47;
            }
        }
        return objK;
    }

    @Nullable
    public Object requestListVersion(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        b bVar = new b(str, null);
        int iC = (c() + f) * c();
        int i2 = d;
        if (iC % i2 != c) {
            e = 13;
            c = 99;
            if ((13 * (f + 13)) % i2 != 0) {
                e = c();
                c = c();
            }
        }
        return rrdmyaixwdidvtq.p0.k("7004", "MMEControllerSuspendable:requestListVersion", bVar, continuation);
    }

    @Nullable
    public Object sendCustomLog(@NotNull String str, @NotNull Map<String, String> map, @Nullable String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation) {
        o oVar = new o(map, this, str2, str, map2, null);
        int i2 = e;
        int i3 = f;
        int i4 = i2 * (i2 + i3);
        int i5 = d;
        if (i4 % i5 != 0) {
            e = 50;
            c = 75;
            if (((i3 + 50) * 50) % i5 != 75) {
                e = c();
                c = c();
            }
        }
        return rrdmyaixwdidvtq.p0.k("7003", "MMEControllerSuspendable:sendCustomLog", oVar, continuation);
    }

    @Nullable
    public Object sendCustomerResponse(@NotNull String str, @NotNull InAuthenticateMessage inAuthenticateMessage, @NotNull String str2, @Nullable String str3, @Nullable String str4, @NotNull Continuation<? super Map<String, ?>> continuation) {
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = c();
            c = c();
        }
        g gVar = new g(str, inAuthenticateMessage, str2, str3, str4, null);
        int i3 = e;
        if ((i3 * (f + i3)) % d() != 0) {
            e = c();
            c = 43;
        }
        return rrdmyaixwdidvtq.p0.k("3001", "MMEControllerSuspendable:sendCustomerResponse", gVar, continuation);
    }

    @Nullable
    public Object sendLogs(@NotNull String str, @Nullable List<String> list, @Nullable Map<String, String> map, @Nullable String str2, @Nullable Map<MMEConstants.DISCLOSURES, Boolean> map2, @Nullable MMEConstants.MLEventType mLEventType, @NotNull Continuation<? super Map<String, ?>> continuation) {
        if (((e + a()) * e) % d != b()) {
            e = c();
            c = 97;
        }
        return rrdmyaixwdidvtq.p0.k("7002", "MMEControllerSuspendable:sendLogs", new k(list, map, str2, str, map2, mLEventType, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object unregister(@NotNull String str, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        int i2 = e;
        if ((i2 * (f + i2)) % d != 0) {
            e = c();
            c = 7;
        }
        c cVar = new c(str, null);
        int i3 = e;
        if ((i3 * (f + i3)) % d != 0) {
            e = c();
            c = c();
        }
        Object objK = rrdmyaixwdidvtq.p0.k("7001", "MMEControllerSuspendable:unregister", cVar, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object updateDeviceToken(@Nullable String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        m mVar = new m(str, str2, null);
        int i2 = e;
        int i3 = f;
        int i4 = i2 + i3;
        if ((i2 * (i3 + i2)) % d != 0) {
            e = c();
            c = 42;
        }
        if ((i4 * e) % d != c) {
            e = c();
            c = c();
        }
        Object objK = rrdmyaixwdidvtq.p0.k("3008", "MMEControllerSuspendable:updateDeviceToken", mVar, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object whiteBoxCreateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        e eVar = new e(str, bArr, whiteboxPolicyArr, null);
        int i2 = e;
        int i3 = f;
        int i4 = d;
        if (((i2 + i3) * i2) % i4 != 0) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                e = c();
                c = 49;
            }
            e = 19;
            c = c();
        }
        Object objK = rrdmyaixwdidvtq.p0.k("7011", "MMEControllerSuspendable:whiteBoxCreateItem", eVar, continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object whiteBoxDestroyItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = 90;
            c = 92;
        }
        if (((c() + f) * c()) % d != c) {
            e = c();
            c = c();
        }
        Object objK = rrdmyaixwdidvtq.p0.k("7014", "MMEControllerSuspendable:whiteBoxDestroyItem", new i(str, whiteboxPolicyArr, null), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    @Nullable
    public Object whiteBoxReadItem(@NotNull String str, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super byte[]> continuation) {
        a aVar = new a(str, whiteboxPolicyArr, null);
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = c();
            c = c();
        }
        if (((e + a()) * e) % d() != c) {
            e = 92;
            c = 41;
        }
        return rrdmyaixwdidvtq.p0.k("7012", "MMEControllerSuspendable:whiteBoxReadItem", aVar, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    @Nullable
    public Object whiteBoxUpdateItem(@NotNull String str, @NotNull byte[] bArr, @NotNull WhiteboxPolicy[] whiteboxPolicyArr, @NotNull Continuation<? super Unit> continuation) throws InMobileException {
        Object objK = rrdmyaixwdidvtq.p0.k("7013", "MMEControllerSuspendable:whiteBoxUpdateItem", new p(str, bArr, whiteboxPolicyArr, null), continuation);
        if (objK == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objK;
        }
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = c();
            c = 75;
        }
        return Unit.INSTANCE;
    }
}
