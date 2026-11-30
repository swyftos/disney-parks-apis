package rrdmyaixwdidvtq;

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
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0016R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/MMENetworkingImpl;", "Lcom/inmobile/MMENetworking;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "network", "Lcom/inmobile/sse/networking/NetworkRequestService;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/inmobile/sse/networking/NetworkRequestService;)V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "sendPayloadMultipart", "Ljava/util/concurrent/Future;", "", "data", "serverUrl", "", "", "callback", "Lcom/inmobile/InMobileCallback;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0643 implements MMENetworking {

    /* JADX INFO: renamed from: И0418041804180418И0418, reason: contains not printable characters */
    public static int f432804180418041804180418 = 59;

    /* JADX INFO: renamed from: И0418ИИИ04180418, reason: contains not printable characters */
    public static int f4329041804180418 = 2;

    /* JADX INFO: renamed from: ИИИ0418И04180418, reason: contains not printable characters */
    public static int f4330041804180418 = 0;

    /* JADX INFO: renamed from: ИИИИИ04180418, reason: contains not printable characters */
    public static int f433104180418 = 1;

    /* JADX INFO: renamed from: Ь042C042C042C042C042CЬ, reason: contains not printable characters */
    private final C0716 f4332042C042C042C042C042C;

    /* JADX INFO: renamed from: ЬЬ042C042C042C042CЬ, reason: contains not printable characters */
    private final CoroutineScope f4333042C042C042C042C;

    /* JADX INFO: renamed from: ЬЬЬЬЬЬ042C, reason: contains not printable characters */
    private final Lazy f4334042C;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒυυϒϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$1", f = "MMENetworkingImpl.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0644 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042CЬ042CЬЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f4336042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042CЬЬЬ042C, reason: contains not printable characters */
        public int f4337042C042C;

        /* JADX INFO: renamed from: ЬЬЬ042CЬЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f4338042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0644(String str, byte[] bArr, Continuation<? super C0644> continuation) {
            super(1, continuation);
            this.f4338042C042C = str;
            this.f4336042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: И04180418И041804180418, reason: contains not printable characters */
        public static int m1092304180418041804180418() {
            return 39;
        }

        /* JADX INFO: renamed from: И0418И0418041804180418, reason: contains not printable characters */
        public static int m1092404180418041804180418() {
            return 1;
        }

        /* JADX INFO: renamed from: ИИ04180418041804180418, reason: contains not printable characters */
        public static int m1092504180418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИИ0418041804180418, reason: contains not printable characters */
        public static int m109260418041804180418() {
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0644 c0644 = C0643.this.new C0644(this.f4338042C042C, this.f4336042C042C042C, continuation);
            int iM1092304180418041804180418 = m1092304180418041804180418();
            int iM1092304180418041804180419 = m1092304180418041804180418();
            int iM1092404180418041804180418 = (iM1092304180418041804180419 * (m1092404180418041804180418() + iM1092304180418041804180419)) % m1092504180418041804180418();
            int iM1092404180418041804180419 = (iM1092304180418041804180418 * (m1092404180418041804180418() + iM1092304180418041804180418)) % m1092504180418041804180418();
            return c0644;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            if (((m1092304180418041804180418() + m1092404180418041804180418()) * m1092304180418041804180418()) % m1092504180418041804180418() != m109260418041804180418()) {
                int iM1092304180418041804180418 = m1092304180418041804180418();
                int iM1092404180418041804180418 = (iM1092304180418041804180418 * (m1092404180418041804180418() + iM1092304180418041804180418)) % m1092504180418041804180418();
            }
            return m10927045C045C045C045C(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4337042C042C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            C0716 c0716M10922045C = C0643.m10922045C(C0643.this);
            String str = this.f4338042C042C;
            int iM1092304180418041804180418 = ((m1092304180418041804180418() + m1092404180418041804180418()) * m1092304180418041804180418()) % m1092504180418041804180418();
            m109260418041804180418();
            byte[] bArr = this.f4336042C042C042C;
            this.f4337042C042C = 1;
            Object objM1131904240424 = c0716M10922045C.m1131904240424(str, bArr, this);
            int iM1092304180418041804180419 = m1092304180418041804180418();
            int iM1092404180418041804180418 = (iM1092304180418041804180419 * (m1092404180418041804180418() + iM1092304180418041804180419)) % m1092504180418041804180418();
            return objM1131904240424 == coroutine_suspended ? coroutine_suspended : objM1131904240424;
        }

        /* JADX INFO: renamed from: ќќ045C045C045C045Cќ, reason: contains not printable characters */
        public final Object m10927045C045C045C045C(Continuation<? super byte[]> continuation) {
            Continuation<Unit> continuationCreate = create(continuation);
            int iM1092304180418041804180418 = m1092304180418041804180418();
            int iM1092404180418041804180418 = (iM1092304180418041804180418 * (m1092404180418041804180418() + iM1092304180418041804180418)) % m1092504180418041804180418();
            Object objInvokeSuspend = ((C0644) continuationCreate).invokeSuspend(Unit.INSTANCE);
            int iM1092304180418041804180419 = m1092304180418041804180418();
            int iM1092404180418041804180419 = (iM1092304180418041804180419 * (m1092404180418041804180418() + iM1092304180418041804180419)) % m1092504180418041804180418();
            return objInvokeSuspend;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒϒυϒϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class C0645 extends Lambda implements Function0<ExecutorService> {

        /* JADX INFO: renamed from: Ь042CЬЬЬЬ042C, reason: contains not printable characters */
        public static final C0645 f4339042C042C;

        static {
            C0645 c0645 = new C0645();
            int iM1092804180418041804180418 = m1092804180418041804180418();
            int iM10931041804180418 = (iM1092804180418041804180418 * (m10931041804180418() + iM1092804180418041804180418)) % m109290418041804180418();
            f4339042C042C = c0645;
        }

        public C0645() {
            super(0);
        }

        /* JADX INFO: renamed from: И041804180418И04180418, reason: contains not printable characters */
        public static int m1092804180418041804180418() {
            return 22;
        }

        /* JADX INFO: renamed from: И0418ИИ041804180418, reason: contains not printable characters */
        public static int m109290418041804180418() {
            return 2;
        }

        /* JADX INFO: renamed from: ИИ0418И041804180418, reason: contains not printable characters */
        public static int m109300418041804180418() {
            return 0;
        }

        /* JADX INFO: renamed from: ИИИИ041804180418, reason: contains not printable characters */
        public static int m10931041804180418() {
            return 1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ExecutorService invoke() {
            ExecutorService executorServiceM10932045C045C045C045C = m10932045C045C045C045C();
            int iM1092804180418041804180418 = ((m1092804180418041804180418() + m10931041804180418()) * m1092804180418041804180418()) % m109290418041804180418();
            m109300418041804180418();
            int iM1092804180418041804180419 = m1092804180418041804180418();
            int iM10931041804180418 = (iM1092804180418041804180419 * (m10931041804180418() + iM1092804180418041804180419)) % m109290418041804180418();
            return executorServiceM10932045C045C045C045C;
        }

        /* JADX INFO: renamed from: ќ045Cќ045C045C045Cќ, reason: contains not printable characters */
        public final ExecutorService m10932045C045C045C045C() {
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
            int iM1092804180418041804180418 = m1092804180418041804180418();
            if ((iM1092804180418041804180418 * (m10931041804180418() + iM1092804180418041804180418)) % m109290418041804180418() != 0) {
                int iM1092804180418041804180419 = m1092804180418041804180418();
                int iM10931041804180418 = (iM1092804180418041804180419 * (m10931041804180418() + iM1092804180418041804180419)) % m109290418041804180418();
            }
            return executorServiceNewCachedThreadPool;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$ϒϒϒυϒϒυ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.MMENetworkingImpl$sendPayloadMultipart$2$1", f = "MMENetworkingImpl.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0646 extends SuspendLambda implements Function1<Continuation<? super byte[]>, Object> {

        /* JADX INFO: renamed from: Ь042CЬЬ042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ byte[] f4341042C042C042C;

        /* JADX INFO: renamed from: ЬЬ042C042CЬЬ042C, reason: contains not printable characters */
        public int f4342042C042C042C;

        /* JADX INFO: renamed from: ЬЬЬЬ042CЬ042C, reason: contains not printable characters */
        public final /* synthetic */ String f4343042C042C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0646(String str, byte[] bArr, Continuation<? super C0646> continuation) {
            super(1, continuation);
            this.f4343042C042C = str;
            this.f4341042C042C042C = bArr;
        }

        /* JADX INFO: renamed from: Г04130413ГГГГ, reason: contains not printable characters */
        public static int m1093304130413() {
            return 1;
        }

        /* JADX INFO: renamed from: Г0413ГГГГГ, reason: contains not printable characters */
        public static int m109340413() {
            return 10;
        }

        /* JADX INFO: renamed from: ГГ0413ГГГГ, reason: contains not printable characters */
        public static int m109350413() {
            return 0;
        }

        /* JADX INFO: renamed from: ГГГ0413ГГГ, reason: contains not printable characters */
        public static int m109360413() {
            return 2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            C0646 c0646 = C0643.this.new C0646(this.f4343042C042C, this.f4341042C042C042C, continuation);
            int iM109340413 = ((m109340413() + m1093304130413()) * m109340413()) % m109360413();
            m109350413();
            return c0646;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super byte[]> continuation) {
            int iM109340413 = ((m109340413() + m1093304130413()) * m109340413()) % m109360413();
            m109350413();
            Object objM10937045C045C045C045C045C = m10937045C045C045C045C045C(continuation);
            int iM109340414 = m109340413();
            int iM1093304130413 = (iM109340414 * (m1093304130413() + iM109340414)) % m109360413();
            return objM10937045C045C045C045C045C;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f4342042C042C042C;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                int iM109340413 = ((m109340413() + m1093304130413()) * m109340413()) % m109360413();
                m109350413();
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            C0716 c0716M10922045C = C0643.m10922045C(C0643.this);
            String str = this.f4343042C042C;
            byte[] bArr = this.f4341042C042C042C;
            this.f4342042C042C042C = 1;
            Object objM1131904240424 = c0716M10922045C.m1131904240424(str, bArr, this);
            int iM109340414 = ((m109340413() + m1093304130413()) * m109340413()) % m109360413();
            m109350413();
            return objM1131904240424 == coroutine_suspended ? coroutine_suspended : objM1131904240424;
        }

        /* JADX INFO: renamed from: ќ045C045C045C045C045Cќ, reason: contains not printable characters */
        public final Object m10937045C045C045C045C045C(Continuation<? super byte[]> continuation) {
            int iM109340413 = ((m109340413() + m1093304130413()) * m109340413()) % m109360413();
            m109350413();
            C0646 c0646 = (C0646) create(continuation);
            Unit unit = Unit.INSTANCE;
            int iM109340414 = m109340413();
            int iM1093304130413 = (iM109340414 * (m1093304130413() + iM109340414)) % m109360413();
            return c0646.invokeSuspend(unit);
        }
    }

    public C0643(CoroutineScope scope, C0716 network) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(network, "network");
        this.f4333042C042C042C042C = scope;
        this.f4332042C042C042C042C042C = network;
        this.f4334042C = LazyKt.lazy(C0645.f4339042C042C);
    }

    /* JADX INFO: renamed from: И04180418ИИ04180418, reason: contains not printable characters */
    public static int m109160418041804180418() {
        return 2;
    }

    /* JADX INFO: renamed from: И0418И0418И04180418, reason: contains not printable characters */
    public static int m109170418041804180418() {
        return 1;
    }

    /* JADX INFO: renamed from: ИИ04180418И04180418, reason: contains not printable characters */
    public static int m109180418041804180418() {
        return 0;
    }

    /* JADX INFO: renamed from: ИИ0418ИИ04180418, reason: contains not printable characters */
    public static int m10919041804180418() {
        return 50;
    }

    /* JADX INFO: renamed from: ќ045Cќќќќ045C, reason: contains not printable characters */
    private final ExecutorService m10920045C045C() {
        ExecutorService executorService = (ExecutorService) this.f4334042C.getValue();
        int i = f432804180418041804180418;
        if ((i * (f433104180418 + i)) % f4329041804180418 != 0) {
            int iM10919041804180418 = m10919041804180418();
            int i2 = f432804180418041804180418;
            if ((i2 * (f433104180418 + i2)) % m109160418041804180418() != 0) {
                f432804180418041804180418 = 72;
                f433104180418 = 88;
            }
            f432804180418041804180418 = iM10919041804180418;
            f433104180418 = 37;
        }
        return executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ќќ045Cќќќ045C, reason: contains not printable characters */
    public static final byte[] m10921045C045C(C0643 this$0, String serverUrl, byte[] data) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(serverUrl, "$serverUrl");
        Intrinsics.checkNotNullParameter(data, "$data");
        int i = f432804180418041804180418;
        if (((f433104180418 + i) * i) % f4329041804180418 != f4330041804180418) {
            int iM10919041804180418 = m10919041804180418();
            f432804180418041804180418 = iM10919041804180418;
            f4330041804180418 = 95;
            if (((f433104180418 + iM10919041804180418) * iM10919041804180418) % f4329041804180418 != 95) {
                f432804180418041804180418 = m10919041804180418();
                f4330041804180418 = 16;
            }
        }
        return (byte[]) C0666.m110410424042404240424("5003", "MMENetworking:sendPayloadMultipart:Future", this$0.new C0646(serverUrl, data, null));
    }

    /* JADX INFO: renamed from: ќќќќќќ045C, reason: contains not printable characters */
    public static final /* synthetic */ C0716 m10922045C(C0643 c0643) {
        if (((m10919041804180418() + f433104180418) * m10919041804180418()) % f4329041804180418 != m109180418041804180418()) {
            f432804180418041804180418 = m10919041804180418();
            f4330041804180418 = 48;
        }
        C0716 c0716 = c0643.f4332042C042C042C042C042C;
        if (((f432804180418041804180418 + m109170418041804180418()) * f432804180418041804180418) % f4329041804180418 != f4330041804180418) {
            f432804180418041804180418 = m10919041804180418();
            f4330041804180418 = m10919041804180418();
        }
        return c0716;
    }

    @Override // com.inmobile.MMENetworking
    public Future<byte[]> sendPayloadMultipart(final byte[] data, final String serverUrl) {
        int iM109170418041804180418 = f432804180418041804180418 + m109170418041804180418();
        int i = f432804180418041804180418;
        int i2 = f4329041804180418;
        int i3 = (iM109170418041804180418 * i) % i2;
        int i4 = f4330041804180418;
        if ((i * (f433104180418 + i)) % i2 != 0) {
            f432804180418041804180418 = m10919041804180418();
            f4330041804180418 = m10919041804180418();
        }
        if (i3 != i4) {
            f432804180418041804180418 = 43;
            f4330041804180418 = m10919041804180418();
        }
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Future<byte[]> futureSubmit = m10920045C045C().submit(new Callable() { // from class: rrdmyaixwdidvtq.ϒυϒϒϒϒυ$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0643.m10921045C045C(this.f$0, serverUrl, data);
            }
        });
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "executor.submit<ByteArra…)\n            }\n        }");
        return futureSubmit;
    }

    @Override // com.inmobile.MMENetworking
    public void sendPayloadMultipart(byte[] data, String serverUrl, InMobileCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = f432804180418041804180418;
        if (((f433104180418 + i) * i) % f4329041804180418 != f4330041804180418) {
            f432804180418041804180418 = 11;
            f4330041804180418 = 97;
            if (((11 + m109170418041804180418()) * f432804180418041804180418) % f4329041804180418 != f4330041804180418) {
                f432804180418041804180418 = m10919041804180418();
                f4330041804180418 = m10919041804180418();
            }
        }
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0666.m110430424042404240424(this.f4333042C042C042C042C, "5003", "MMENetworking:sendPayloadMultipart:Callback", callback, new C0644(serverUrl, data, null));
    }
}
