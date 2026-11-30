package ab;

import android.content.Context;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import rb.ErrorResult;
import rb.ImageRequest;
import rb.SuccessResult;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00100R\u001a\u00106\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u00103\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u00108R\u001d\u0010?\u001a\u0004\u0018\u00010:8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b;\u0010<*\u0004\b=\u0010>R\u001d\u0010C\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b$\u0010A*\u0004\bB\u0010>R\u000b\u0010E\u001a\u00020D8\u0002X\u0082\u0004¨\u0006F"}, d2 = {"Lab/w;", "Lab/s;", "Lab/w$a;", "options", "<init>", "(Lab/w$a;)V", "Lrb/f;", "initialRequest", "", "type", "Lrb/l;", "h", "(Lrb/f;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lrb/u;", "result", "Ltb/a;", "target", "Lab/j;", "eventListener", "", "l", "(Lrb/u;Ltb/a;Lab/j;)V", "Lrb/e;", "k", "(Lrb/e;Ltb/a;Lab/j;)V", "request", "j", "(Lrb/f;Lab/j;)V", "Lrb/d;", "d", "(Lrb/f;)Lrb/d;", "e", "(Lrb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/s$a;", "c", "()Lab/s$a;", "a", "Lab/w$a;", "i", "()Lab/w$a;", "Lkotlinx/coroutines/p0;", "b", "Lkotlinx/coroutines/p0;", "scope", "Lwb/a0;", "Lwb/a0;", "systemCallbacks", "Lrb/s;", "Lrb/s;", "requestService", "Lab/h;", "Lab/h;", "getComponents", "()Lab/h;", "components", "Lrb/f$b;", "()Lrb/f$b;", "defaults", "Lmb/d;", "f", "()Lmb/d;", "getMemoryCache$delegate", "(Lab/w;)Ljava/lang/Object;", "memoryCache", "Lfb/a;", "()Lfb/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "shutdown", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n1#1,309:1\n1#2:310\n68#3,4:311\n62#3,4:330\n68#3,4:349\n56#4,15:315\n56#4,15:334\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n*L\n182#1:311,4\n198#1:330,4\n212#1:349,4\n185#1:315,15\n201#1:334,15\n*E\n"})
public final class w implements s {
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(w.class, "f");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p0 scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p002wb.a0 systemCallbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final rb.s requestService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final h components;
    private volatile /* synthetic */ int f;

    /* JADX INFO: renamed from: ab.w$a, reason: from toString */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b#\u00101R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b-\u00103¨\u00064"}, d2 = {"Lab/w$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Lrb/f$b;", "defaults", "Lkotlin/Lazy;", "Lkotlin/coroutines/CoroutineContext;", "mainCoroutineContextLazy", "Lmb/d;", "memoryCacheLazy", "Lfb/a;", "diskCacheLazy", "Lab/j$c;", "eventListenerFactory", "Lab/h;", "componentRegistry", "Lwb/r;", "logger", "<init>", "(Landroid/content/Context;Lrb/f$b;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lab/j$c;Lab/h;Lwb/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lrb/f$b;", "c", "()Lrb/f$b;", "Lkotlin/Lazy;", "g", "()Lkotlin/Lazy;", "d", "h", "e", "f", "Lab/j$c;", "()Lab/j$c;", "Lab/h;", "()Lab/h;", "Lwb/r;", "()Lwb/r;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Context application;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Lazy<CoroutineContext> mainCoroutineContextLazy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Lazy<mb.d> memoryCacheLazy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final Lazy<fb.a> diskCacheLazy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final j.c eventListenerFactory;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final h componentRegistry;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final p002wb.r logger;

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Context context, ImageRequest.Defaults defaults, Lazy<? extends CoroutineContext> lazy, Lazy<? extends mb.d> lazy2, Lazy<? extends fb.a> lazy3, j.c cVar, h hVar, p002wb.r rVar) {
            this.application = context;
            this.defaults = defaults;
            this.mainCoroutineContextLazy = lazy;
            this.memoryCacheLazy = lazy2;
            this.diskCacheLazy = lazy3;
            this.eventListenerFactory = cVar;
            this.componentRegistry = hVar;
            this.logger = rVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getApplication() {
            return this.application;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final h getComponentRegistry() {
            return this.componentRegistry;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageRequest.Defaults getDefaults() {
            return this.defaults;
        }

        public final Lazy<fb.a> d() {
            return this.diskCacheLazy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final j.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.areEqual(this.application, options.application) && Intrinsics.areEqual(this.defaults, options.defaults) && Intrinsics.areEqual(this.mainCoroutineContextLazy, options.mainCoroutineContextLazy) && Intrinsics.areEqual(this.memoryCacheLazy, options.memoryCacheLazy) && Intrinsics.areEqual(this.diskCacheLazy, options.diskCacheLazy) && Intrinsics.areEqual(this.eventListenerFactory, options.eventListenerFactory) && Intrinsics.areEqual(this.componentRegistry, options.componentRegistry) && Intrinsics.areEqual(this.logger, options.logger);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final p002wb.r getLogger() {
            return this.logger;
        }

        public final Lazy<CoroutineContext> g() {
            return this.mainCoroutineContextLazy;
        }

        public final Lazy<mb.d> h() {
            return this.memoryCacheLazy;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.application.hashCode() * 31) + this.defaults.hashCode()) * 31) + this.mainCoroutineContextLazy.hashCode()) * 31) + this.memoryCacheLazy.hashCode()) * 31) + this.diskCacheLazy.hashCode()) * 31) + this.eventListenerFactory.hashCode()) * 31) + this.componentRegistry.hashCode()) * 31;
            p002wb.r rVar = this.logger;
            return iHashCode + (rVar == null ? 0 : rVar.hashCode());
        }

        public String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", mainCoroutineContextLazy=" + this.mainCoroutineContextLazy + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + this.eventListenerFactory + ", componentRegistry=" + this.componentRegistry + ", logger=" + this.logger + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lrb/l;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lrb/l;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super rb.l>, Object> {
        int j;
        final /* synthetic */ ImageRequest l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageRequest imageRequest, Continuation<? super b> continuation) {
            super(2, continuation);
            this.l = imageRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w.this.new b(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
            w wVar = w.this;
            ImageRequest imageRequest = this.l;
            this.j = 1;
            Object objH = wVar.h(imageRequest, 0, this);
            return objH == coroutine_suspended ? coroutine_suspended : objH;
        }

        public final Object invoke(p0 p0Var, Continuation<? super rb.l> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lrb/l;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lrb/l;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$2", f = "RealImageLoader.kt", i = {0, 0}, l = {87}, m = "invokeSuspend", n = {"$this$coroutineScope", "job"}, s = {"L$0", "L$1"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super rb.l>, Object> {
        Object j;
        int k;
        private /* synthetic */ Object l;
        final /* synthetic */ ImageRequest n;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lrb/l;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lrb/l;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "coil3.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super rb.l>, Object> {
            int j;
            final /* synthetic */ w k;
            final /* synthetic */ ImageRequest l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar, ImageRequest imageRequest, Continuation<? super a> continuation) {
                super(2, continuation);
                this.k = wVar;
                this.l = imageRequest;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.k, this.l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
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
                w wVar = this.k;
                ImageRequest imageRequest = this.l;
                this.j = 1;
                Object objH = wVar.h(imageRequest, 1, this);
                return objH == coroutine_suspended ? coroutine_suspended : objH;
            }

            public final Object invoke(p0 p0Var, Continuation<? super rb.l> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ImageRequest imageRequest, Continuation<? super c> continuation) {
            super(2, continuation);
            this.n = imageRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = w.this.new c(this.n, continuation);
            cVar.l = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.l;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            w0 w0VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) w.this.getOptions().g().getValue(), (r0) null, new a(w.this, this.n, null), 2, (Object) null);
            w0<rb.l> w0VarA = a0.c(this.n, w0VarB).a();
            this.l = SpillingKt.nullOutSpilledVariable(p0Var);
            this.j = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.k = 1;
            Object objAwait = w0VarA.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        public final Object invoke(p0 p0Var, Continuation<? super rb.l> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {117, 129, 133}, m = "execute", n = {"initialRequest", "requestDelegate", "request", "eventListener", "type", "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "type", "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "size", "type"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        int q;
        /* synthetic */ Object r;
        int t;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return w.this.h(null, 0, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lrb/l;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lrb/l;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super rb.l>, Object> {
        int j;
        final /* synthetic */ ImageRequest k;
        final /* synthetic */ w l;
        final /* synthetic */ Size m;
        final /* synthetic */ j n;
        final /* synthetic */ n o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ImageRequest imageRequest, w wVar, Size size, j jVar, n nVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = imageRequest;
            this.l = wVar;
            this.m = size;
            this.n = jVar;
            this.o = nVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.k, this.l, this.m, this.n, this.o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
            jb.e eVar = new jb.e(this.k, this.l.getComponents().g(), 0, this.k, this.m, this.n, this.o != null);
            this.j = 1;
            Object objF = eVar.f(this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        public final Object invoke(p0 p0Var, Continuation<? super rb.l> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public w(Options options) {
        this.options = options;
        this.scope = z.c(options.getLogger());
        p002wb.a0 a0VarA = p002wb.b0.a(this);
        this.systemCallbacks = a0VarA;
        rb.s sVarA = rb.t.a(this, a0VarA, options.getLogger());
        this.requestService = sVarA;
        options.h();
        options.d();
        this.components = z.e(c0.a(b0.a(a0.a(z.f(options.getComponentRegistry().k(), options), options), options), options)).i(new jb.a(this, a0VarA, sVarA, options.getLogger())).p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ae A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object h(ImageRequest imageRequest, int i, Continuation<? super rb.l> continuation) {
        d dVar;
        rb.r rVarE;
        ImageRequest imageRequestB;
        j jVarC;
        rb.r rVar;
        j jVar;
        rb.r rVar2;
        int i2;
        ImageRequest imageRequest2;
        j jVar2;
        ImageRequest imageRequest3;
        rb.r rVar3;
        n nVar;
        sb.j jVar3;
        mb.d dVarF;
        mb.d.Value valueA;
        rb.l lVar;
        ImageRequest imageRequest4 = imageRequest;
        int i3 = i;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i4 = dVar.t;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.t = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objG = dVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = dVar2.t;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = dVar2.q;
                jVar = (j) dVar2.m;
                imageRequestB = (ImageRequest) dVar2.l;
                rVar2 = (rb.r) dVar2.k;
                ImageRequest imageRequest5 = (ImageRequest) dVar2.j;
                try {
                    ResultKt.throwOnFailure(objG);
                    i3 = i6;
                    imageRequest4 = imageRequest5;
                    jVarC = jVar;
                    rVarE = rVar2;
                } catch (Throwable th) {
                    th = th;
                    rVar = rVar2;
                }
            } else if (i5 == 2) {
                int i7 = dVar2.q;
                sb.j jVar4 = (sb.j) dVar2.o;
                n nVar2 = (n) dVar2.n;
                j jVar5 = (j) dVar2.m;
                ImageRequest imageRequest6 = (ImageRequest) dVar2.l;
                rb.r rVar4 = (rb.r) dVar2.k;
                ImageRequest imageRequest7 = (ImageRequest) dVar2.j;
                try {
                    ResultKt.throwOnFailure(objG);
                    nVar = nVar2;
                    jVar2 = jVar5;
                    rVar3 = rVar4;
                    imageRequest3 = imageRequest7;
                    i2 = i7;
                    jVar3 = jVar4;
                    imageRequest2 = imageRequest6;
                    try {
                        Size size = (Size) objG;
                        jVar2.m(imageRequest2, size);
                        CoroutineContext interceptorCoroutineContext = imageRequest2.getInterceptorCoroutineContext();
                        e eVar = new e(imageRequest2, this, size, jVar2, nVar, null);
                        dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest3);
                        dVar2.k = rVar3;
                        dVar2.l = imageRequest2;
                        dVar2.m = jVar2;
                        dVar2.n = SpillingKt.nullOutSpilledVariable(nVar);
                        dVar2.o = SpillingKt.nullOutSpilledVariable(jVar3);
                        dVar2.p = SpillingKt.nullOutSpilledVariable(size);
                        dVar2.q = i2;
                        dVar2.t = 3;
                        objG = kotlinx.coroutines.i.g(interceptorCoroutineContext, eVar, dVar2);
                        if (objG != coroutine_suspended) {
                            j jVar6 = jVar2;
                            imageRequestB = imageRequest2;
                            jVar = jVar6;
                            rVar = rVar3;
                            lVar = (rb.l) objG;
                            if (lVar instanceof SuccessResult) {
                                l((SuccessResult) lVar, imageRequestB.getTarget(), jVar);
                            } else {
                                if (!(lVar instanceof ErrorResult)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                k((ErrorResult) lVar, imageRequestB.getTarget(), jVar);
                            }
                            rVar.complete();
                            return lVar;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        j jVar7 = jVar2;
                        imageRequestB = imageRequest2;
                        jVar = jVar7;
                        rVar = rVar3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    jVar = jVar5;
                    imageRequestB = imageRequest6;
                    rVar = rVar4;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) dVar2.m;
                imageRequestB = (ImageRequest) dVar2.l;
                rVar = (rb.r) dVar2.k;
                try {
                    ResultKt.throwOnFailure(objG);
                    lVar = (rb.l) objG;
                    if (lVar instanceof SuccessResult) {
                        l((SuccessResult) lVar, imageRequestB.getTarget(), jVar);
                    } else {
                        if (!(lVar instanceof ErrorResult)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        k((ErrorResult) lVar, imageRequestB.getTarget(), jVar);
                    }
                    rVar.complete();
                    return lVar;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            try {
                if (th instanceof CancellationException) {
                    j(imageRequestB, jVar);
                    throw th;
                }
                ErrorResult errorResultC = p002wb.e0.c(imageRequestB, th);
                k(errorResultC, imageRequestB.getTarget(), jVar);
                rVar.complete();
                return errorResultC;
            } catch (Throwable th5) {
                rVar.complete();
                throw th5;
            }
        }
        ResultKt.throwOnFailure(objG);
        rVarE = this.requestService.e(imageRequest4, i2.m(dVar2.getContext()), i3 == 0);
        rVarE.b();
        imageRequestB = this.requestService.b(imageRequest4);
        jVarC = this.options.getEventListenerFactory().c(imageRequestB);
        try {
            if (Intrinsics.areEqual(imageRequestB.getData(), rb.n.a)) {
                throw new rb.o();
            }
            rVarE.start();
            if (i3 == 0) {
                dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                dVar2.k = rVarE;
                dVar2.l = imageRequestB;
                dVar2.m = jVarC;
                dVar2.q = i3;
                dVar2.t = 1;
                if (rVarE.a(dVar2) != coroutine_suspended) {
                    rVar2 = rVarE;
                    rVarE = rVar2;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th6) {
            th = th6;
            rVar = rVarE;
            jVar = jVarC;
        }
        mb.d.Key placeholderMemoryCacheKey = imageRequestB.getPlaceholderMemoryCacheKey();
        n image = null;
        if (placeholderMemoryCacheKey != null && (dVarF = f()) != null && (valueA = dVarF.a(placeholderMemoryCacheKey)) != null) {
            image = valueA.getImage();
        }
        tb.a target = imageRequestB.getTarget();
        if (target != null) {
            target.a(image == null ? imageRequestB.B() : image);
        }
        jVarC.b(imageRequestB);
        ImageRequest.d listener = imageRequestB.getListener();
        if (listener != null) {
            listener.b(imageRequestB);
        }
        sb.j sizeResolver = imageRequestB.getSizeResolver();
        jVarC.n(imageRequestB, sizeResolver);
        dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
        dVar2.k = rVarE;
        dVar2.l = imageRequestB;
        dVar2.m = jVarC;
        dVar2.n = image;
        dVar2.o = SpillingKt.nullOutSpilledVariable(sizeResolver);
        dVar2.q = i3;
        dVar2.t = 2;
        Object objA = sizeResolver.a(dVar2);
        if (objA != coroutine_suspended) {
            j jVar8 = jVarC;
            i2 = i3;
            imageRequest2 = imageRequestB;
            jVar2 = jVar8;
            imageRequest3 = imageRequest4;
            rVar3 = rVarE;
            objG = objA;
            nVar = image;
            jVar3 = sizeResolver;
            Size size2 = (Size) objG;
            jVar2.m(imageRequest2, size2);
            CoroutineContext interceptorCoroutineContext2 = imageRequest2.getInterceptorCoroutineContext();
            e eVar2 = new e(imageRequest2, this, size2, jVar2, nVar, null);
            dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest3);
            dVar2.k = rVar3;
            dVar2.l = imageRequest2;
            dVar2.m = jVar2;
            dVar2.n = SpillingKt.nullOutSpilledVariable(nVar);
            dVar2.o = SpillingKt.nullOutSpilledVariable(jVar3);
            dVar2.p = SpillingKt.nullOutSpilledVariable(size2);
            dVar2.q = i2;
            dVar2.t = 3;
            objG = kotlinx.coroutines.i.g(interceptorCoroutineContext2, eVar2, dVar2);
            if (objG != coroutine_suspended) {
                j jVar9 = jVar2;
                imageRequestB = imageRequest2;
                jVar = jVar9;
                rVar = rVar3;
                lVar = (rb.l) objG;
                if (lVar instanceof SuccessResult) {
                    l((SuccessResult) lVar, imageRequestB.getTarget(), jVar);
                } else {
                    if (!(lVar instanceof ErrorResult)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    k((ErrorResult) lVar, imageRequestB.getTarget(), jVar);
                }
                rVar.complete();
                return lVar;
            }
        }
        return coroutine_suspended;
    }

    private final void j(ImageRequest request, j eventListener) {
        p002wb.r logger = this.options.getLogger();
        if (logger != null) {
            wb.r.a aVar = wb.r.a.Info;
            if (logger.b().compareTo(aVar) <= 0) {
                logger.a("RealImageLoader", aVar, "🏗 Cancelled - " + request.getData(), null);
            }
        }
        eventListener.c(request);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.c(request);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    private final void k(ErrorResult result, tb.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        p002wb.r logger = this.options.getLogger();
        if (logger != null) {
            Throwable throwable = result.getThrowable();
            wb.r.a aVarB = logger.b();
            wb.r.a aVar = wb.r.a.Error;
            if (aVarB.compareTo(aVar) <= 0) {
                logger.a("RealImageLoader", aVar, "🚨 Failed - " + request.getData(), throwable);
            }
        }
        if (target instanceof vb.e) {
            vb.d dVarA = rb.k.s(result.getRequest()).a((vb.e) target, result);
            if (dVarA instanceof vb.c) {
                target.d(result.getImage());
            } else {
                eventListener.r(result.getRequest(), dVarA);
                dVarA.a();
                eventListener.q(result.getRequest(), dVarA);
            }
        } else if (target != null) {
            target.d(result.getImage());
        }
        eventListener.d(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.d(request, result);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    private final void l(SuccessResult result, tb.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        okio.f dataSource = result.getDataSource();
        p002wb.r logger = this.options.getLogger();
        if (logger != null) {
            wb.r.a aVar = wb.r.a.Info;
            if (logger.b().compareTo(aVar) <= 0) {
                logger.a("RealImageLoader", aVar, p002wb.e0.l(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
            }
        }
        if (target instanceof vb.e) {
            vb.d dVarA = rb.k.s(result.getRequest()).a((vb.e) target, result);
            if (dVarA instanceof vb.c) {
                target.c(result.getImage());
            } else {
                eventListener.r(result.getRequest(), dVarA);
                dVarA.a();
                eventListener.q(result.getRequest(), dVarA);
            }
        } else if (target != null) {
            target.c(result.getImage());
        }
        eventListener.a(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.a(request, result);
        }
    }

    @Override // ab.s
    public fb.a a() {
        return (fb.a) this.options.d().getValue();
    }

    @Override // ab.s
    public ImageRequest.Defaults b() {
        return this.options.getDefaults();
    }

    @Override // ab.s
    public s.a c() {
        return new s.a(this.options);
    }

    @Override // ab.s
    public rb.d d(ImageRequest request) {
        return a0.c(request, kotlinx.coroutines.i.b(this.scope, (CoroutineContext) this.options.g().getValue(), (r0) null, new b(request, null), 2, (Object) null));
    }

    @Override // ab.s
    public Object e(ImageRequest imageRequest, Continuation<? super rb.l> continuation) {
        return !a0.d(imageRequest) ? h(imageRequest, 1, continuation) : q0.g(new c(imageRequest, null), continuation);
    }

    @Override // ab.s
    public mb.d f() {
        return (mb.d) this.options.h().getValue();
    }

    @Override // ab.s
    public h getComponents() {
        return this.components;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }
}
