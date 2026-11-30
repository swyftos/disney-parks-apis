package gq0;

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
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import rrdmyaixwdidvtq.C0109;
import rrdmyaixwdidvtq.C0155;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jk\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018Jw\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00192\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"Je\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b'\u0010\u0018J?\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010\u0015\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\u0010)\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u000200H\u0096@ø\u0001\u0000¢\u0006\u0004\b1\u00102J7\u00108\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000f2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b8\u00109J/\u0010:\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\b2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J7\u0010<\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u000f2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b<\u00109J/\u0010=\u001a\u00020\u00162\u0006\u00103\u001a\u00020\b2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020605\"\u000206H\u0096@ø\u0001\u0000¢\u0006\u0004\b=\u0010;J+\u0010D\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH\u0097@ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ+\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00192\u0006\u0010\u0015\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bJ\u0010GJK\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00120\f2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020I2\u0006\u0010\u0015\u001a\u00020\b2\b\u0010M\u001a\u0004\u0018\u00010\b2\b\u0010N\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010R\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006S"}, d2 = {"Lcom/inmobile/sse/MMEControllerSuspendableImpl;", "Lcom/inmobile/MMEControllerSuspendable;", "Lcom/inmobile/sse/core/api/ApiCore;", "apiCore", "Lcom/inmobile/sse/MMECommon;", "delegate", "<init>", "(Lcom/inmobile/sse/core/api/ApiCore;Lcom/inmobile/sse/MMECommon;)V", "", "accountGUID", "advertisingID", "applicationID", "", "customMap", "deviceToken", "", "serverKeysMessage", "serverUrl", "", "initiate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverURL", "", "unregister", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "logSelectionList", "transactionId", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "", "disclosureMap", "Lcom/inmobile/MMEConstants$MLEventType;", "eventType", "sendLogs", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customLogMap", "sendCustomLog", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lcom/inmobile/MMEConstants$MLEventType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signatureFile", "requestListVersion", "requestSelectionList", "deltaVersion", "requestListUpdate", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findHiddenBinaries", "Lcom/inmobile/RootLog;", "getRootDetectionState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MalwareLog;", "getMalwareDetectionState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filename", "data", "", "Lcom/inmobile/WhiteboxPolicy;", "policies", "whiteBoxCreateItem", "(Ljava/lang/String;[B[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxReadItem", "(Ljava/lang/String;[Lcom/inmobile/WhiteboxPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "whiteBoxUpdateItem", "whiteBoxDestroyItem", "Landroidx/fragment/app/r;", "activity", "Ls/f$d;", "promptInfo", "Ls/f$a;", "callback", "authenticate", "(Landroidx/fragment/app/r;Ls/f$d;Ls/f$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeviceToken", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uID", "Lcom/inmobile/InAuthenticateMessage;", "getPendingMessagesFromServer", "response", "inAuthenticateMessage", "eventId", MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, "sendCustomerResponse", "(Ljava/lang/String;Lcom/inmobile/InAuthenticateMessage;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/core/api/ApiCore;", "Lcom/inmobile/sse/MMECommon;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v0 implements MMEControllerSuspendable {
    public static int c = 0;
    public static int d = 2;
    public static int e = 8;
    public static int f = 1;
    private final C0155 a;
    private final C0109 b;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxReadItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ WhiteboxPolicy[] m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super a> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = whiteboxPolicyArr;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = k();
            int iN = (iK * (n() + iK)) % l();
            a aVar = v0.this.new a(this.l, this.m, continuation);
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileException, InMobileFailedException {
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
            C0155 c0155E = v0.e(v0.this);
            String str = this.l;
            WhiteboxPolicy[] whiteboxPolicyArr = this.m;
            Object[] objArrCopyOf = Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
            int iK = k();
            if ((iK * (n() + iK)) % l() != 0) {
                int iK2 = k();
                int iN = (iK2 * (n() + iK2)) % l();
            }
            this.j = 1;
            Object objN = c0155E.N(str, (WhiteboxPolicy[]) objArrCopyOf, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        public final Object o(Continuation<? super byte[]> continuation) {
            a aVar = (a) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = k();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            int iN2 = ((iK + n()) * k()) % l();
            m();
            return aVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListVersion$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(1, continuation);
            this.l = str;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            b bVar = v0.this.new b(this.l, continuation);
            int iK = k();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            int iL = (iK * (l() + iK)) % m();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super String> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = v0.e(v0.this);
                String str = this.l;
                this.j = 1;
                obj = c0155E.j(str, this);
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

        public final Object o(Continuation<? super String> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$unregister$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Continuation<? super c> continuation) {
            super(1, continuation);
            this.l = str;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            c cVar = v0.this.new c(this.l, continuation);
            if (((k() + n()) * k()) % l() != m()) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
            }
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return o(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iK = ((k() + n()) * k()) % l();
            m();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0109 c0109F = v0.f(v0.this);
                String str = this.l;
                this.j = 1;
                if (c0109F.g(str, this) == coroutine_suspended) {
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

        public final Object o(Continuation<? super Unit> continuation) {
            Object objInvokeSuspend = ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iK = ((k() + n()) * k()) % l();
            m();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/InAuthenticateMessage;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getPendingMessagesFromServer$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function1<Continuation<? super List<? extends InAuthenticateMessage>>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, Continuation<? super d> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            d dVar = v0.this.new d(this.l, this.m, continuation);
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends InAuthenticateMessage>> continuation) {
            Object objO = o(continuation);
            int iL = l();
            if ((iL * (k() + iL)) % n() != 0) {
                int iL2 = l();
                int iK = (iL2 * (k() + iL2)) % n();
            }
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InvalidResponseException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0109 c0109F = v0.f(v0.this);
                String str = this.l;
                String str2 = this.m;
                this.j = 1;
                Object objH = c0109F.h(str, str2, this);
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

        public final Object o(Continuation<? super List<InAuthenticateMessage>> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            d dVar = (d) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return dVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxCreateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ WhiteboxPolicy[] n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super e> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = whiteboxPolicyArr;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            e eVar = v0.this.new e(this.l, this.m, this.n, continuation);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return o(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = v0.e(v0.this);
                String str = this.l;
                byte[] bArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr = this.n;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.M(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        public final Object o(Continuation<? super Unit> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return ((e) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$initiate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;
        public final /* synthetic */ Map<String, String> p;
        public final /* synthetic */ String q;
        public final /* synthetic */ String r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, byte[] bArr, String str2, String str3, Map<String, String> map, String str4, String str5, Continuation<? super f> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = str2;
            this.o = str3;
            this.p = map;
            this.q = str4;
            this.r = str5;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            f fVar = v0.this.new f(this.l, this.m, this.n, this.o, this.p, this.q, this.r, continuation);
            if (((m() + k()) * m()) % l() != n()) {
                int iM = ((m() + k()) * m()) % l();
                n();
            }
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iM = ((m() + k()) * m()) % l();
            n();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InMobileFailedException {
            int iM = m();
            int iK = (iM * (k() + iM)) % l();
            int iM2 = ((m() + k()) * m()) % l();
            n();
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
            C0109 c0109F = v0.f(v0.this);
            String str = this.l;
            byte[] bArr = this.m;
            String str2 = this.n;
            String str3 = this.o;
            Map<String, String> map = this.p;
            String str4 = this.q;
            String str5 = this.r;
            this.j = 1;
            Object objK = c0109F.k(str, bArr, str2, str3, map, str4, str5, this);
            return objK == coroutine_suspended ? coroutine_suspended : objK;
        }

        public final Object o(Continuation<? super Map<String, ?>> continuation) {
            f fVar = (f) create(continuation);
            int iM = m();
            int iK = k();
            int iM2 = m();
            int iK2 = (iM2 * (k() + iM2)) % l();
            int iL = (iM * (iK + iM)) % l();
            return fVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomerResponse$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ InAuthenticateMessage m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;
        public final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super g> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = inAuthenticateMessage;
            this.n = str2;
            this.o = str3;
            this.p = str4;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            g gVar = v0.this.new g(this.l, this.m, this.n, this.o, this.p, continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            if (((k() + n()) * k()) % l() != m()) {
                int iK = ((k() + n()) * k()) % l();
                m();
            }
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidResponseException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException, InvalidResponseException, InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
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
            C0109 c0109F = v0.f(v0.this);
            String str = this.l;
            InAuthenticateMessage inAuthenticateMessage = this.m;
            String str2 = this.n;
            String str3 = this.o;
            String str4 = this.p;
            this.j = 1;
            Object objI = c0109F.i(str, inAuthenticateMessage, str2, str3, str4, this);
            int iK2 = k();
            int iN2 = (iK2 * (n() + iK2)) % l();
            return objI == coroutine_suspended ? coroutine_suspended : objI;
        }

        public final Object o(Continuation<? super Map<String, ?>> continuation) {
            g gVar = (g) create(continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            Unit unit = Unit.INSTANCE;
            int iK2 = ((k() + n()) * k()) % l();
            m();
            return gVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$authenticate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ androidx.fragment.app.r l;
        public final /* synthetic */ s.f.d m;
        public final /* synthetic */ s.f.a n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super h> continuation) {
            super(1, continuation);
            this.l = rVar;
            this.m = dVar;
            this.n = aVar;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return v0.this.new h(this.l, this.m, this.n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            v0.e(v0.this).s(this.l, this.m, this.n);
            return Unit.INSTANCE;
        }

        public final Object o(Continuation<? super Unit> continuation) {
            Continuation<Unit> continuationCreate = create(continuation);
            int iL = ((l() + k()) * l()) % n();
            m();
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return ((h) continuationCreate).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxDestroyItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ WhiteboxPolicy[] m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super i> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = whiteboxPolicyArr;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            i iVar = v0.this.new i(this.l, this.m, continuation);
            int iK = ((k() + l()) * k()) % m();
            n();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return iVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            Continuation<? super Unit> continuation2 = continuation;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return o(continuation2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iK = ((k() + l()) * k()) % m();
            n();
            int i = this.j;
            if (i == 0) {
                int iK2 = ((k() + l()) * k()) % m();
                n();
                ResultKt.throwOnFailure(obj);
                C0155 c0155E = v0.e(v0.this);
                String str = this.l;
                WhiteboxPolicy[] whiteboxPolicyArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.Q(str, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        public final Object o(Continuation<? super Unit> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            Object objInvokeSuspend = ((i) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$requestListUpdate$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(List<String> list, String str, String str2, Continuation<? super j> continuation) {
            super(1, continuation);
            this.l = list;
            this.m = str;
            this.n = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            j jVar = v0.this.new j(this.l, this.m, this.n, continuation);
            if (((k() + l()) * k()) % m() != n()) {
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
            }
            return jVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            int iK2 = ((k() + l()) * k()) % m();
            n();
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
                int iK = ((k() + l()) * k()) % m();
                n();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0109 c0109F = v0.f(v0.this);
            List<String> list = this.l;
            String str = this.m;
            int iK2 = ((k() + l()) * k()) % m();
            n();
            String str2 = this.n;
            this.j = 1;
            Object objF = c0109F.f(list, str, str2, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        public final Object o(Continuation<? super Map<String, ?>> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            return ((j) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendLogs$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class k extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ List<String> l;
        public final /* synthetic */ Map<String, String> m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> p;
        public final /* synthetic */ MMEConstants.MLEventType q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(List<String> list, Map<String, String> map, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super k> continuation) {
            super(1, continuation);
            this.l = list;
            this.m = map;
            this.n = str;
            this.o = str2;
            this.p = map2;
            this.q = mLEventType;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = ((k() + l()) * k()) % m();
            n();
            return v0.this.new k(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            int iK = k();
            int iK2 = ((k() + l()) * k()) % m();
            n();
            int iL = ((iK + l()) * k()) % m();
            n();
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
            C0109 c0109F = v0.f(v0.this);
            List<String> listEmptyList = this.l;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Map<String, String> map = this.m;
            String str = this.n;
            String str2 = this.o;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.p;
            MMEConstants.MLEventType mLEventType = this.q;
            this.j = 1;
            Object objM = c0109F.m(listEmptyList, map, str, str2, map2, mLEventType, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        public final Object o(Continuation<? super Map<String, ?>> continuation) throws InvalidParameterException, InMobileFailedException {
            int iK = ((k() + l()) * k()) % m();
            n();
            Object objInvokeSuspend = ((k) create(continuation)).invokeSuspend(Unit.INSTANCE);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return objInvokeSuspend;
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/MalwareLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getMalwareDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public static final class l extends SuspendLambda implements Function1<Continuation<? super MalwareLog>, Object> {
        public int j;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            l lVar = v0.this.new l(continuation);
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % n();
            return lVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super MalwareLog> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            return o(continuation);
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
            C0155 c0155E = v0.e(v0.this);
            if (((l() + k()) * l()) % n() != m()) {
                int iL = l();
                int iK = (iL * (k() + iL)) % n();
            }
            this.j = 1;
            Object objB = c0155E.b(this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object o(Continuation<? super MalwareLog> continuation) {
            if (((l() + k()) * l()) % n() != m()) {
                int iL = ((l() + k()) * l()) % n();
                m();
            }
            return ((l) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$updateDeviceToken$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    public static final class m extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2, Continuation<? super m> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = str2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            m mVar = v0.this.new m(this.l, this.m, continuation);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iK = ((k() + l()) * k()) % m();
                n();
                C0109 c0109F = v0.f(v0.this);
                String str = this.l;
                String str2 = this.m;
                int iK2 = ((k() + l()) * k()) % m();
                n();
                this.j = 1;
                if (c0109F.j(str, str2, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            int iK = k() + l();
            int iK2 = k();
            int iK3 = k();
            int iL = (iK3 * (l() + iK3)) % m();
            int iM = (iK * iK2) % m();
            n();
            return ((m) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/inmobile/RootLog;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$getRootDetectionState$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    public static final class n extends SuspendLambda implements Function1<Continuation<? super RootLog>, Object> {
        public int j;
        public final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z, Continuation<? super n> continuation) {
            super(1, continuation);
            this.l = z;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            n nVar = v0.this.new n(this.l, continuation);
            int iL2 = ((l() + k()) * l()) % n();
            m();
            return nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super RootLog> continuation) {
            int iL = ((l() + k()) * l()) % n();
            m();
            return o(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileFailedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InMobileFailedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int iL = ((l() + k()) * l()) % n();
            m();
            int i = this.j;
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
            C0155 c0155E = v0.e(v0.this);
            boolean z = this.l;
            this.j = 1;
            Object objG = c0155E.G(z, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object o(Continuation<? super RootLog> continuation) {
            int iL = l();
            int iK = (iL * (k() + iL)) % n();
            n nVar = (n) create(continuation);
            int iL2 = l();
            int iK2 = (iL2 * (k() + iL2)) % n();
            return nVar.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u008a@"}, d2 = {"<anonymous>", "", "", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$sendCustomLog$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class o extends SuspendLambda implements Function1<Continuation<? super Map<String, ?>>, Object> {
        public int j;
        public final /* synthetic */ Map<String, String> k;
        public final /* synthetic */ v0 l;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;
        public final /* synthetic */ Map<MMEConstants.DISCLOSURES, Boolean> o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Map<String, String> map, v0 v0Var, String str, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, Continuation<? super o> continuation) {
            super(1, continuation);
            this.k = map;
            this.l = v0Var;
            this.m = str;
            this.n = str2;
            this.o = map2;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            o oVar = new o(this.k, this.l, this.m, this.n, this.o, continuation);
            if (((k() + n()) * k()) % l() != m()) {
                int iK = k();
                int iN = (iK * (n() + iK)) % l();
            }
            return oVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Map<String, ?>> continuation) {
            Object objO = o(continuation);
            int iK = ((k() + n()) * k()) % l();
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            m();
            return objO;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InvalidParameterException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws InvalidParameterException {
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
            if (this.k.isEmpty()) {
                throw new InvalidParameterException("MISSING_PARAMETER : CUSTOM_LOG", "CustomLog parameter is null or empty");
            }
            C0109 c0109F = v0.f(this.l);
            List listEmptyList = CollectionsKt.emptyList();
            int iK = ((k() + n()) * k()) % l();
            m();
            Map<String, String> map = this.k;
            String str = this.m;
            String str2 = this.n;
            Map<MMEConstants.DISCLOSURES, Boolean> map2 = this.o;
            int iK2 = k();
            int iN = (iK2 * (n() + iK2)) % l();
            this.j = 1;
            Object objE = C0109.e(c0109F, listEmptyList, map, str, str2, map2, null, this, 32, null);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }

        public final Object o(Continuation<? super Map<String, ?>> continuation) {
            o oVar = (o) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iK = ((k() + n()) * k()) % l();
            m();
            return oVar.invokeSuspend(unit);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMEControllerSuspendableImpl$whiteBoxUpdateItem$2", f = "MMEControllerSuspendableImpl.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, s = {})
    public static final class p extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ String l;
        public final /* synthetic */ byte[] m;
        public final /* synthetic */ WhiteboxPolicy[] n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super p> continuation) {
            super(1, continuation);
            this.l = str;
            this.m = bArr;
            this.n = whiteboxPolicyArr;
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            int iK = k();
            int iL = (iK * (l() + iK)) % m();
            p pVar = v0.this.new p(this.l, this.m, this.n, continuation);
            int iK2 = ((k() + l()) * k()) % m();
            n();
            return pVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Unit> continuation) {
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return o(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iK = k();
                int iL = (iK * (l() + iK)) % m();
                C0155 c0155E = v0.e(v0.this);
                String str = this.l;
                byte[] bArr = this.m;
                WhiteboxPolicy[] whiteboxPolicyArr = this.n;
                WhiteboxPolicy[] whiteboxPolicyArr2 = (WhiteboxPolicy[]) Arrays.copyOf(whiteboxPolicyArr, whiteboxPolicyArr.length);
                this.j = 1;
                if (c0155E.O(str, bArr, whiteboxPolicyArr2, this) == coroutine_suspended) {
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

        public final Object o(Continuation<? super Unit> continuation) {
            p pVar = (p) create(continuation);
            Unit unit = Unit.INSTANCE;
            if (((k() + l()) * k()) % m() != n()) {
                int iK = ((k() + l()) * k()) % m();
                n();
            }
            return pVar.invokeSuspend(unit);
        }
    }

    public v0(C0155 apiCore, C0109 delegate) {
        Intrinsics.checkNotNullParameter(apiCore, "apiCore");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = apiCore;
        this.b = delegate;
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

    public static final /* synthetic */ C0155 e(v0 v0Var) {
        int i2 = e;
        if (((f + i2) * i2) % d != c) {
            e = 29;
            c = 28;
        }
        return v0Var.a;
    }

    public static final /* synthetic */ C0109 f(v0 v0Var) {
        C0109 c0109 = v0Var.b;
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
        return c0109;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object authenticate(androidx.fragment.app.r rVar, s.f.d dVar, s.f.a aVar, Continuation<? super Unit> continuation) throws InMobileException {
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

    public Object getMalwareDetectionState(Continuation<? super MalwareLog> continuation) {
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

    public Object getPendingMessagesFromServer(String str, String str2, Continuation<? super List<InAuthenticateMessage>> continuation) {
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

    public Object getRootDetectionState(boolean z, Continuation<? super RootLog> continuation) {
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

    public Object initiate(String str, String str2, String str3, Map<String, String> map, String str4, byte[] bArr, String str5, Continuation<? super Map<String, ?>> continuation) {
        if (((c() + a()) * c()) % d != c) {
            c = c();
        }
        return rrdmyaixwdidvtq.p0.k("7000", "MMEControllerSuspendable:initiate", new f(str, bArr, str3, str2, map, str5, str4, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object requestListUpdate(String str, List<String> list, String str2, Continuation<? super Map<String, ?>> continuation) throws InMobileException {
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

    public Object requestListVersion(String str, Continuation<? super String> continuation) {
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

    public Object sendCustomLog(String str, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) {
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

    public Object sendCustomerResponse(String str, InAuthenticateMessage inAuthenticateMessage, String str2, String str3, String str4, Continuation<? super Map<String, ?>> continuation) {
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

    public Object sendLogs(String str, List<String> list, Map<String, String> map, String str2, Map<MMEConstants.DISCLOSURES, Boolean> map2, MMEConstants.MLEventType mLEventType, Continuation<? super Map<String, ?>> continuation) {
        if (((e + a()) * e) % d != b()) {
            e = c();
            c = 97;
        }
        return rrdmyaixwdidvtq.p0.k("7002", "MMEControllerSuspendable:sendLogs", new k(list, map, str2, str, map2, mLEventType, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    public Object unregister(String str, Continuation<? super Unit> continuation) throws InMobileException {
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
    public Object updateDeviceToken(String str, String str2, Continuation<? super Unit> continuation) throws InMobileException {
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
    public Object whiteBoxCreateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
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
    public Object whiteBoxDestroyItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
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

    public Object whiteBoxReadItem(String str, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super byte[]> continuation) {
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
    public Object whiteBoxUpdateItem(String str, byte[] bArr, WhiteboxPolicy[] whiteboxPolicyArr, Continuation<? super Unit> continuation) throws InMobileException {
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
