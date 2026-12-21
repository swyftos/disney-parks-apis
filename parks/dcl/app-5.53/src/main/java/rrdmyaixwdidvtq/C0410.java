package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.ewcs.ConsentTokenErrorClassifier;
import com.inmobile.InMobileCallback;
import com.inmobile.MMENetworking;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0016R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/MMENetworkingImpl;", "Lcom/inmobile/MMENetworking;", "scope", "Lkotlinx/coroutines/CoroutineScope;", ConsentTokenErrorClassifier.CATEGORY_NETWORK, "Lcom/inmobile/sse/networking/NetworkRequestService;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/networking/NetworkRequestService;)V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "sendPayloadMultipart", "Ljava/util/concurrent/Future;", "", "data", "serverUrl", "", "", "callback", "Lcom/inmobile/InMobileCallback;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0410 implements MMENetworking {

    /* JADX INFO: renamed from: И0418041804180418И0418, reason: contains not printable characters */
    public static int f166504180418041804180418 = 59;

    /* JADX INFO: renamed from: И0418ИИИ04180418, reason: contains not printable characters */
    public static int f1666041804180418 = 2;

    /* JADX INFO: renamed from: ИИИ0418И04180418, reason: contains not printable characters */
    public static int f1667041804180418 = 0;

    /* JADX INFO: renamed from: ИИИИИ04180418, reason: contains not printable characters */
    public static int f166804180418 = 1;

    /* JADX INFO: renamed from: Ь042C042C042C042C042CЬ, reason: contains not printable characters */
    private final C0483 f1669042C042C042C042C042C;

    /* JADX INFO: renamed from: ЬЬ042C042C042C042CЬ, reason: contains not printable characters */
    private final CoroutineScope f1670042C042C042C042C;

    /* JADX INFO: renamed from: ЬЬЬЬЬЬ042C, reason: contains not printable characters */
    private final Lazy f1671042C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒυυϒϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$1", f = "MMENetworkingImpl.kt", i = {}, l = {DelegateType.BOOK_ACTIVITIES}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0411 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042CЬ042CЬЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1673042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042CЬЬЬ042C, reason: contains not printable characters */
        public int f1674042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042CЬЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f1675042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0411(String str, byte[] bArr, Continuation<? super C0411> continuation) {
            super(1, continuation);
            this.f1675042C042C = str;
            this.f1673042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: И04180418И041804180418, reason: contains not printable characters */
        public static int m359304180418041804180418() {
            return 39;
        }

        /* JADX INFO: renamed from: И0418И0418041804180418, reason: contains not printable characters */
        public static int m359404180418041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ04180418041804180418, reason: contains not printable characters */
        public static int m359504180418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ0418041804180418, reason: contains not printable characters */
        public static int m35960418041804180418() {
            return 0;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0411 c0411 = C0410.this.new C0411(this.f1675042C042C, this.f1673042C042C042C, continuation);
            int iM359304180418041804180418 = m359304180418041804180418();
            int iM359304180418041804180419 = m359304180418041804180418();
            int iM359404180418041804180418 = (iM359304180418041804180419 * (m359404180418041804180418() + iM359304180418041804180419)) % m359504180418041804180418();
            int iM359404180418041804180419 = (iM359304180418041804180418 * (m359404180418041804180418() + iM359304180418041804180418)) % m359504180418041804180418();
            return c0411;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            if (((m359304180418041804180418() + m359404180418041804180418()) * m359304180418041804180418()) % m359504180418041804180418() != m35960418041804180418()) {
                int iM359304180418041804180418 = m359304180418041804180418();
                int iM359404180418041804180418 = (iM359304180418041804180418 * (m359404180418041804180418() + iM359304180418041804180418)) % m359504180418041804180418();
            }
            return m3597045C045C045C045C((Continuation) obj);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1674042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0483 c0483M3592045C = C0410.m3592045C(C0410.this);
            String str = this.f1675042C042C;
            int iM359304180418041804180418 = ((m359304180418041804180418() + m359404180418041804180418()) * m359304180418041804180418()) % m359504180418041804180418();
            m35960418041804180418();
            byte[] bArr = this.f1673042C042C042C;
            this.f1674042C042C = 1;
            Object objM398904240424 = c0483M3592045C.m398904240424(str, bArr, this);
            int iM359304180418041804180419 = m359304180418041804180418();
            int iM359404180418041804180418 = (iM359304180418041804180419 * (m359404180418041804180418() + iM359304180418041804180419)) % m359504180418041804180418();
            return objM398904240424 == coroutine_suspended ? coroutine_suspended : objM398904240424;
        }

        /* JADX INFO: renamed from: ќќ045C045C045C045Cќ, reason: contains not printable characters */
        public final Object m3597045C045C045C045C(Continuation<? super byte[]> continuation) {
            C0411 c0411Create = create(continuation);
            int iM359304180418041804180418 = m359304180418041804180418();
            int iM359404180418041804180418 = (iM359304180418041804180418 * (m359404180418041804180418() + iM359304180418041804180418)) % m359504180418041804180418();
            Object objInvokeSuspend = c0411Create.invokeSuspend(Unit.INSTANCE);
            int iM359304180418041804180419 = m359304180418041804180418();
            int iM359404180418041804180419 = (iM359304180418041804180419 * (m359404180418041804180418() + iM359304180418041804180419)) % m359504180418041804180418();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒϒυϒϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class C0412 extends Lambda implements Function0<ExecutorService> {

        /* JADX INFO: renamed from: Ь042CЬЬЬЬ042C, reason: contains not printable characters */
        public static final C0412 f1676042C042C;

        static {
            C0412 c0412 = new C0412();
            int iM359804180418041804180418 = m359804180418041804180418();
            int iM3601041804180418 = (iM359804180418041804180418 * (m3601041804180418() + iM359804180418041804180418)) % m35990418041804180418();
            f1676042C042C = c0412;
        }

        public C0412() {
            super(0);
        }

        /* JADX INFO: renamed from: И041804180418И04180418, reason: contains not printable characters */
        public static int m359804180418041804180418() {
            return 22;
        }

        /* JADX INFO: renamed from: И0418ИИ041804180418, reason: contains not printable characters */
        public static int m35990418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ0418И041804180418, reason: contains not printable characters */
        public static int m36000418041804180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИИ041804180418, reason: contains not printable characters */
        public static int m3601041804180418() {
            return 1;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            ExecutorService executorServiceM3602045C045C045C045C = m3602045C045C045C045C();
            int iM359804180418041804180418 = ((m359804180418041804180418() + m3601041804180418()) * m359804180418041804180418()) % m35990418041804180418();
            m36000418041804180418();
            int iM359804180418041804180419 = m359804180418041804180418();
            int iM3601041804180418 = (iM359804180418041804180419 * (m3601041804180418() + iM359804180418041804180419)) % m35990418041804180418();
            return executorServiceM3602045C045C045C045C;
        }

        /* JADX INFO: renamed from: ќ045Cќ045C045C045Cќ, reason: contains not printable characters */
        public final ExecutorService m3602045C045C045C045C() {
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            int iM359804180418041804180418 = m359804180418041804180418();
            if ((iM359804180418041804180418 * (m3601041804180418() + iM359804180418041804180418)) % m35990418041804180418() != 0) {
                int iM359804180418041804180419 = m359804180418041804180418();
                int iM3601041804180418 = (iM359804180418041804180419 * (m3601041804180418() + iM359804180418041804180419)) % m35990418041804180418();
            }
            return executorServiceNewCachedThreadPool;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒϒϒυϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$2$1", f = "MMENetworkingImpl.kt", i = {}, l = {DelegateType.HEALTH_FORM}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0413 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042CЬЬ042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f1678042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042CЬЬ042C, reason: contains not printable characters */
        public int f1679042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬ042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f1680042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0413(String str, byte[] bArr, Continuation<? super C0413> continuation) {
            super(1, continuation);
            this.f1680042C042C = str;
            this.f1678042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: Г04130413ГГГГ, reason: contains not printable characters */
        public static int m360304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: Г0413ГГГГГ, reason: contains not printable characters */
        public static int m36040413() {
            return 10;
        }

        /* JADX INFO: renamed from: ГГ0413ГГГГ, reason: contains not printable characters */
        public static int m36050413() {
            return 0;
        }

        /* JADX INFO: renamed from: ГГГ0413ГГГ, reason: contains not printable characters */
        public static int m36060413() {
            return 2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0413 c0413 = C0410.this.new C0413(this.f1680042C042C, this.f1678042C042C042C, continuation);
            int iM36040413 = ((m36040413() + m360304130413()) * m36040413()) % m36060413();
            m36050413();
            return c0413;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM36040413 = ((m36040413() + m360304130413()) * m36040413()) % m36060413();
            m36050413();
            Object objM3607045C045C045C045C045C = m3607045C045C045C045C045C((Continuation) obj);
            int iM36040414 = m36040413();
            int iM360304130413 = (iM36040414 * (m360304130413() + iM36040414)) % m36060413();
            return objM3607045C045C045C045C045C;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f1679042C042C042C;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM36040413 = ((m36040413() + m360304130413()) * m36040413()) % m36060413();
                m36050413();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0483 c0483M3592045C = C0410.m3592045C(C0410.this);
            String str = this.f1680042C042C;
            byte[] bArr = this.f1678042C042C042C;
            this.f1679042C042C042C = 1;
            Object objM398904240424 = c0483M3592045C.m398904240424(str, bArr, this);
            int iM36040414 = ((m36040413() + m360304130413()) * m36040413()) % m36060413();
            m36050413();
            return objM398904240424 == coroutine_suspended ? coroutine_suspended : objM398904240424;
        }

        /* JADX INFO: renamed from: ќ045C045C045C045C045Cќ, reason: contains not printable characters */
        public final Object m3607045C045C045C045C045C(Continuation<? super byte[]> continuation) {
            int iM36040413 = ((m36040413() + m360304130413()) * m36040413()) % m36060413();
            m36050413();
            C0413 c0413Create = create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM36040414 = m36040413();
            int iM360304130413 = (iM36040414 * (m360304130413() + iM36040414)) % m36060413();
            return c0413Create.invokeSuspend(unit);
        }
    }

    public C0410(CoroutineScope coroutineScope, C0483 c0483) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(c0483, ConsentTokenErrorClassifier.CATEGORY_NETWORK);
        this.f1670042C042C042C042C = coroutineScope;
        this.f1669042C042C042C042C042C = c0483;
        this.f1671042C = LazyKt.lazy(C0412.f1676042C042C);
    }

    /* JADX INFO: renamed from: И04180418ИИ04180418, reason: contains not printable characters */
    public static int m35860418041804180418() {
        return 2;
    }

    /* JADX INFO: renamed from: И0418И0418И04180418, reason: contains not printable characters */
    public static int m35870418041804180418() {
        return 1;
    }

    /* JADX INFO: renamed from: ИИ04180418И04180418, reason: contains not printable characters */
    public static int m35880418041804180418() {
        return 0;
    }

    /* JADX INFO: renamed from: ИИ0418ИИ04180418, reason: contains not printable characters */
    public static int m3589041804180418() {
        return 50;
    }

    /* JADX INFO: renamed from: ќ045Cќќќќ045C, reason: contains not printable characters */
    private final ExecutorService m3590045C045C() {
        ExecutorService executorService = (ExecutorService) this.f1671042C.getValue();
        int i = f166504180418041804180418;
        if ((i * (f166804180418 + i)) % f1666041804180418 != 0) {
            int iM3589041804180418 = m3589041804180418();
            int i2 = f166504180418041804180418;
            if ((i2 * (f166804180418 + i2)) % m35860418041804180418() != 0) {
                f166504180418041804180418 = 72;
                f166804180418 = 88;
            }
            f166504180418041804180418 = iM3589041804180418;
            f166804180418 = 37;
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ќќ045Cќќќ045C, reason: contains not printable characters */
    public static final byte[] m3591045C045C(C0410 c0410, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(c0410, "this$0");
        Intrinsics.checkNotNullParameter(str, "$serverUrl");
        Intrinsics.checkNotNullParameter(bArr, "$data");
        int i = f166504180418041804180418;
        if (((f166804180418 + i) * i) % f1666041804180418 != f1667041804180418) {
            int iM3589041804180418 = m3589041804180418();
            f166504180418041804180418 = iM3589041804180418;
            f1667041804180418 = 95;
            if (((f166804180418 + iM3589041804180418) * iM3589041804180418) % f1666041804180418 != 95) {
                f166504180418041804180418 = m3589041804180418();
                f1667041804180418 = 16;
            }
        }
        return (byte[]) C0433.m37110424042404240424("5003", "MMENetworking:sendPayloadMultipart:Future", c0410.new C0413(str, bArr, null));
    }

    /* JADX INFO: renamed from: ќќќќќќ045C, reason: contains not printable characters */
    public static final /* synthetic */ C0483 m3592045C(C0410 c0410) {
        if (((m3589041804180418() + f166804180418) * m3589041804180418()) % f1666041804180418 != m35880418041804180418()) {
            f166504180418041804180418 = m3589041804180418();
            f1667041804180418 = 48;
        }
        C0483 c0483 = c0410.f1669042C042C042C042C042C;
        if (((f166504180418041804180418 + m35870418041804180418()) * f166504180418041804180418) % f1666041804180418 != f1667041804180418) {
            f166504180418041804180418 = m3589041804180418();
            f1667041804180418 = m3589041804180418();
        }
        return c0483;
    }

    public Future<byte[]> sendPayloadMultipart(final byte[] data, final String serverUrl) {
        int iM35870418041804180418 = f166504180418041804180418 + m35870418041804180418();
        int i = f166504180418041804180418;
        int i2 = f1666041804180418;
        int i3 = (iM35870418041804180418 * i) % i2;
        int i4 = f1667041804180418;
        if ((i * (f166804180418 + i)) % i2 != 0) {
            f166504180418041804180418 = m3589041804180418();
            f1667041804180418 = m3589041804180418();
        }
        if (i3 != i4) {
            f166504180418041804180418 = 43;
            f1667041804180418 = m3589041804180418();
        }
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Future<byte[]> futureSubmit = m3590045C045C().submit(new Callable() { // from class: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0410.m3591045C045C(this.f$0, serverUrl, data);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "executor.submit<ByteArra…)\n            }\n        }");
        return futureSubmit;
    }

    public void sendPayloadMultipart(byte[] data, String serverUrl, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = f166504180418041804180418;
        if (((f166804180418 + i) * i) % f1666041804180418 != f1667041804180418) {
            f166504180418041804180418 = 11;
            f1667041804180418 = 97;
            if (((11 + m35870418041804180418()) * f166504180418041804180418) % f1666041804180418 != f1667041804180418) {
                f166504180418041804180418 = m3589041804180418();
                f1667041804180418 = m3589041804180418();
            }
        }
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0433.m37130424042404240424(this.f1670042C042C042C042C, "5003", "MMENetworking:sendPayloadMultipart:Callback", callback, new C0411(serverUrl, data, null));
    }
}
