package hb;

import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ErrorResult;
import yb.ImageRequest;
import yb.SuccessResult;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00107\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u00106R\u001d\u0010<\u001a\u0004\u0018\u0001088VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b0\u00109*\u0004\b:\u0010;R\u001d\u0010@\u001a\u0004\u0018\u00010=8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b!\u0010>*\u0004\b?\u0010;R\u000b\u0010B\u001a\u00020A8\u0002X\u0082\u0004¨\u0006C"}, d2 = {"Lhb/w;", "Lhb/s;", "Lhb/w$a;", "options", "<init>", "(Lhb/w$a;)V", "Lyb/f;", "initialRequest", "", "type", "Lyb/k;", "g", "(Lyb/f;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyb/t;", "result", "Lac/a;", "target", "Lhb/j;", "eventListener", "", "k", "(Lyb/t;Lac/a;Lhb/j;)V", "Lyb/e;", "j", "(Lyb/e;Lac/a;Lhb/j;)V", "request", "i", "(Lyb/f;Lhb/j;)V", "Lyb/d;", "b", "(Lyb/f;)Lyb/d;", "d", "(Lyb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lhb/w$a;", "h", "()Lhb/w$a;", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/p0;", "scope", "Ldc/a0;", "c", "Ldc/a0;", "systemCallbacks", "Lyb/r;", "Lyb/r;", "requestService", "Lhb/h;", "e", "Lhb/h;", "getComponents", "()Lhb/h;", "components", "Lyb/f$b;", "()Lyb/f$b;", "defaults", "Ltb/d;", "()Ltb/d;", "getMemoryCache$delegate", "(Lhb/w;)Ljava/lang/Object;", "memoryCache", "Lmb/a;", "()Lmb/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "shutdown", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n1#1,309:1\n1#2:310\n68#3,4:311\n62#3,4:330\n68#3,4:349\n56#4,15:315\n56#4,15:334\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n*L\n182#1:311,4\n198#1:330,4\n212#1:349,4\n185#1:315,15\n201#1:334,15\n*E\n"})
public final class w implements s {
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(w.class, "f");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Options options;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final okio.a0 systemCallbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final yb.r requestService;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final h components;
    private volatile /* synthetic */ int f;

    /* JADX INFO: renamed from: hb.w$a, reason: from toString */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b,\u0010/R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b#\u00101R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b-\u00103¨\u00064"}, d2 = {"Lhb/w$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Lyb/f$b;", "defaults", "Lkotlin/Lazy;", "Lkotlin/coroutines/CoroutineContext;", "mainCoroutineContextLazy", "Ltb/d;", "memoryCacheLazy", "Lmb/a;", "diskCacheLazy", "Lhb/j$c;", "eventListenerFactory", "Lhb/h;", "componentRegistry", "Ldc/r;", "logger", "<init>", "(Landroid/content/Context;Lyb/f$b;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lhb/j$c;Lhb/h;Ldc/r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lyb/f$b;", "c", "()Lyb/f$b;", "Lkotlin/Lazy;", "g", "()Lkotlin/Lazy;", "d", "h", "e", "f", "Lhb/j$c;", "()Lhb/j$c;", "Lhb/h;", "()Lhb/h;", "Ldc/r;", "()Ldc/r;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final Context application;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final ImageRequest.Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final Lazy<CoroutineContext> mainCoroutineContextLazy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        private final Lazy<tb.d> memoryCacheLazy;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        private final Lazy<mb.a> diskCacheLazy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        private final j.c eventListenerFactory;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        private final h componentRegistry;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        private final okio.r logger;

        /* JADX WARN: Multi-variable type inference failed */
        public Options(@NotNull Context context, @NotNull ImageRequest.Defaults defaults, @NotNull Lazy<? extends CoroutineContext> lazy, @NotNull Lazy<? extends tb.d> lazy2, @NotNull Lazy<? extends mb.a> lazy3, @NotNull j.c cVar, @NotNull h hVar, @Nullable okio.r rVar) {
            this.application = context;
            this.defaults = defaults;
            this.mainCoroutineContextLazy = lazy;
            this.memoryCacheLazy = lazy2;
            this.diskCacheLazy = lazy3;
            this.eventListenerFactory = cVar;
            this.componentRegistry = hVar;
            this.logger = rVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getApplication() {
            return this.application;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final h getComponentRegistry() {
            return this.componentRegistry;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageRequest.Defaults getDefaults() {
            return this.defaults;
        }

        @NotNull
        public final Lazy<mb.a> d() {
            return this.diskCacheLazy;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final j.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.areEqual(this.application, options.application) && Intrinsics.areEqual(this.defaults, options.defaults) && Intrinsics.areEqual(this.mainCoroutineContextLazy, options.mainCoroutineContextLazy) && Intrinsics.areEqual(this.memoryCacheLazy, options.memoryCacheLazy) && Intrinsics.areEqual(this.diskCacheLazy, options.diskCacheLazy) && Intrinsics.areEqual(this.eventListenerFactory, options.eventListenerFactory) && Intrinsics.areEqual(this.componentRegistry, options.componentRegistry) && Intrinsics.areEqual(this.logger, options.logger);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final okio.r getLogger() {
            return this.logger;
        }

        @NotNull
        public final Lazy<CoroutineContext> g() {
            return this.mainCoroutineContextLazy;
        }

        @NotNull
        public final Lazy<tb.d> h() {
            return this.memoryCacheLazy;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.application.hashCode() * 31) + this.defaults.hashCode()) * 31) + this.mainCoroutineContextLazy.hashCode()) * 31) + this.memoryCacheLazy.hashCode()) * 31) + this.diskCacheLazy.hashCode()) * 31) + this.eventListenerFactory.hashCode()) * 31) + this.componentRegistry.hashCode()) * 31;
            okio.r rVar = this.logger;
            return iHashCode + (rVar == null ? 0 : rVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", mainCoroutineContextLazy=" + this.mainCoroutineContextLazy + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + this.eventListenerFactory + ", componentRegistry=" + this.componentRegistry + ", logger=" + this.logger + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyb/k;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyb/k;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super yb.k>, Object> {
        int o;
        final /* synthetic */ ImageRequest q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageRequest imageRequest, Continuation<? super b> continuation) {
            super(2, continuation);
            this.q = imageRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w.this.new b(this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
            w wVar = w.this;
            ImageRequest imageRequest = this.q;
            this.o = 1;
            Object objG = wVar.g(imageRequest, 0, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super yb.k> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyb/k;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyb/k;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$2", f = "RealImageLoader.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {87}, m = "invokeSuspend", n = {"$this$coroutineScope", "job"}, s = {"L$0", "L$1"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super yb.k>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ ImageRequest s;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyb/k;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyb/k;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
        @DebugMetadata(c = "coil3.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super yb.k>, Object> {
            int o;
            final /* synthetic */ w p;
            final /* synthetic */ ImageRequest q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar, ImageRequest imageRequest, Continuation<? super a> continuation) {
                super(2, continuation);
                this.p = wVar;
                this.q = imageRequest;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.p, this.q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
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
                w wVar = this.p;
                ImageRequest imageRequest = this.q;
                this.o = 1;
                Object objG = wVar.g(imageRequest, 1, this);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            }

            public final Object invoke(p0 p0Var, Continuation<? super yb.k> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ImageRequest imageRequest, Continuation<? super c> continuation) {
            super(2, continuation);
            this.s = imageRequest;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = w.this.new c(this.s, continuation);
            cVar.q = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.q;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            w0 w0VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) w.this.getOptions().g().getValue(), (r0) null, new a(w.this, this.s, null), 2, (Object) null);
            w0<yb.k> w0VarA = a0.c(this.s, w0VarB).a();
            this.q = SpillingKt.nullOutSpilledVariable(p0Var);
            this.o = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.p = 1;
            Object objAwait = w0VarA.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        public final Object invoke(p0 p0Var, Continuation<? super yb.k> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {117, 129, 133}, m = "execute", n = {"initialRequest", "requestDelegate", "request", "eventListener", "type", "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "type", "initialRequest", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "size", "type"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class d extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        int v;
        /* synthetic */ Object w;
        int y;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return w.this.g(null, 0, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyb/k;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyb/k;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super yb.k>, Object> {
        int o;
        final /* synthetic */ ImageRequest p;
        final /* synthetic */ w q;
        final /* synthetic */ Size r;
        final /* synthetic */ j s;
        final /* synthetic */ n t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ImageRequest imageRequest, w wVar, Size size, j jVar, n nVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.p = imageRequest;
            this.q = wVar;
            this.r = size;
            this.s = jVar;
            this.t = nVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.p, this.q, this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
            qb.e eVar = new qb.e(this.p, this.q.getComponents().g(), 0, this.p, this.r, this.s, this.t != null);
            this.o = 1;
            Object objF = eVar.f(this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }

        public final Object invoke(p0 p0Var, Continuation<? super yb.k> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public w(@NotNull Options options) {
        this.options = options;
        this.scope = z.c(options.getLogger());
        okio.a0 a0VarA = okio.b0.a(this);
        this.systemCallbacks = a0VarA;
        yb.r rVarA = yb.s.a(this, a0VarA, options.getLogger());
        this.requestService = rVarA;
        options.h();
        options.d();
        this.components = z.e(c0.a(b0.a(a0.a(z.f(options.getComponentRegistry().k(), options), options), options), options)).i(new qb.a(this, a0VarA, rVarA, options.getLogger())).p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ae A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cb A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #3 {all -> 0x0059, blocks: (B:15:0x0054, B:71:0x01a8, B:73:0x01ae, B:74:0x01b9, B:76:0x01bd, B:79:0x01cb, B:80:0x01d0), top: B:100:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object g(ImageRequest imageRequest, int i, Continuation<? super yb.k> continuation) {
        d dVar;
        yb.q qVarE;
        ImageRequest imageRequestA;
        j jVarB;
        yb.q qVar;
        j jVar;
        yb.q qVar2;
        int i2;
        ImageRequest imageRequest2;
        j jVar2;
        ImageRequest imageRequest3;
        yb.q qVar3;
        n nVar;
        zb.j jVar3;
        tb.d dVarE;
        tb.d.Value valueA;
        yb.k kVar;
        ImageRequest imageRequest4 = imageRequest;
        int i3 = i;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i4 = dVar.y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.y = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objG = dVar2.w;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = dVar2.y;
        if (i5 != 0) {
            if (i5 == 1) {
                int i6 = dVar2.v;
                jVar = (j) dVar2.r;
                imageRequestA = (ImageRequest) dVar2.q;
                qVar2 = (yb.q) dVar2.p;
                ImageRequest imageRequest5 = (ImageRequest) dVar2.o;
                try {
                    ResultKt.throwOnFailure(objG);
                    i3 = i6;
                    imageRequest4 = imageRequest5;
                    jVarB = jVar;
                    qVarE = qVar2;
                } catch (Throwable th) {
                    th = th;
                    qVar = qVar2;
                }
            } else if (i5 == 2) {
                int i7 = dVar2.v;
                zb.j jVar4 = (zb.j) dVar2.t;
                n nVar2 = (n) dVar2.s;
                j jVar5 = (j) dVar2.r;
                ImageRequest imageRequest6 = (ImageRequest) dVar2.q;
                yb.q qVar4 = (yb.q) dVar2.p;
                ImageRequest imageRequest7 = (ImageRequest) dVar2.o;
                try {
                    ResultKt.throwOnFailure(objG);
                    nVar = nVar2;
                    jVar2 = jVar5;
                    qVar3 = qVar4;
                    imageRequest3 = imageRequest7;
                    i2 = i7;
                    jVar3 = jVar4;
                    imageRequest2 = imageRequest6;
                    try {
                        Size size = (Size) objG;
                        jVar2.m(imageRequest2, size);
                        CoroutineContext interceptorCoroutineContext = imageRequest2.getInterceptorCoroutineContext();
                        e eVar = new e(imageRequest2, this, size, jVar2, nVar, null);
                        dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest3);
                        dVar2.p = qVar3;
                        dVar2.q = imageRequest2;
                        dVar2.r = jVar2;
                        dVar2.s = SpillingKt.nullOutSpilledVariable(nVar);
                        dVar2.t = SpillingKt.nullOutSpilledVariable(jVar3);
                        dVar2.u = SpillingKt.nullOutSpilledVariable(size);
                        dVar2.v = i2;
                        dVar2.y = 3;
                        objG = kotlinx.coroutines.i.g(interceptorCoroutineContext, eVar, dVar2);
                        if (objG != coroutine_suspended) {
                            j jVar6 = jVar2;
                            imageRequestA = imageRequest2;
                            jVar = jVar6;
                            qVar = qVar3;
                            kVar = (yb.k) objG;
                            if (kVar instanceof SuccessResult) {
                                k((SuccessResult) kVar, imageRequestA.getTarget(), jVar);
                            } else {
                                if (!(kVar instanceof ErrorResult)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                j((ErrorResult) kVar, imageRequestA.getTarget(), jVar);
                            }
                            qVar.complete();
                            return kVar;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        j jVar7 = jVar2;
                        imageRequestA = imageRequest2;
                        jVar = jVar7;
                        qVar = qVar3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    jVar = jVar5;
                    imageRequestA = imageRequest6;
                    qVar = qVar4;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) dVar2.r;
                imageRequestA = (ImageRequest) dVar2.q;
                qVar = (yb.q) dVar2.p;
                try {
                    ResultKt.throwOnFailure(objG);
                    kVar = (yb.k) objG;
                    if (kVar instanceof SuccessResult) {
                        k((SuccessResult) kVar, imageRequestA.getTarget(), jVar);
                    } else {
                        if (!(kVar instanceof ErrorResult)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        j((ErrorResult) kVar, imageRequestA.getTarget(), jVar);
                    }
                    qVar.complete();
                    return kVar;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            try {
                if (th instanceof CancellationException) {
                    i(imageRequestA, jVar);
                    throw th;
                }
                ErrorResult errorResultC = okio.e0.c(imageRequestA, th);
                j(errorResultC, imageRequestA.getTarget(), jVar);
                qVar.complete();
                return errorResultC;
            } catch (Throwable th5) {
                qVar.complete();
                throw th5;
            }
        }
        ResultKt.throwOnFailure(objG);
        qVarE = this.requestService.e(imageRequest4, i2.m(dVar2.getContext()), i3 == 0);
        qVarE.b();
        imageRequestA = this.requestService.a(imageRequest4);
        jVarB = this.options.getEventListenerFactory().b(imageRequestA);
        try {
            if (Intrinsics.areEqual(imageRequestA.getData(), yb.m.a)) {
                throw new yb.n();
            }
            qVarE.start();
            if (i3 == 0) {
                dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                dVar2.p = qVarE;
                dVar2.q = imageRequestA;
                dVar2.r = jVarB;
                dVar2.v = i3;
                dVar2.y = 1;
                if (qVarE.a(dVar2) != coroutine_suspended) {
                    qVar2 = qVarE;
                    qVarE = qVar2;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th6) {
            th = th6;
            qVar = qVarE;
            jVar = jVarB;
        }
        tb.d.Key placeholderMemoryCacheKey = imageRequestA.getPlaceholderMemoryCacheKey();
        n image = null;
        if (placeholderMemoryCacheKey != null && (dVarE = e()) != null && (valueA = dVarE.a(placeholderMemoryCacheKey)) != null) {
            image = valueA.getImage();
        }
        ac.a target = imageRequestA.getTarget();
        if (target != null) {
            target.onStart(image == null ? imageRequestA.B() : image);
        }
        jVarB.a(imageRequestA);
        ImageRequest.d listener = imageRequestA.getListener();
        if (listener != null) {
            listener.a(imageRequestA);
        }
        zb.j sizeResolver = imageRequestA.getSizeResolver();
        jVarB.n(imageRequestA, sizeResolver);
        dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
        dVar2.p = qVarE;
        dVar2.q = imageRequestA;
        dVar2.r = jVarB;
        dVar2.s = image;
        dVar2.t = SpillingKt.nullOutSpilledVariable(sizeResolver);
        dVar2.v = i3;
        dVar2.y = 2;
        Object objA = sizeResolver.a(dVar2);
        if (objA != coroutine_suspended) {
            j jVar8 = jVarB;
            i2 = i3;
            imageRequest2 = imageRequestA;
            jVar2 = jVar8;
            imageRequest3 = imageRequest4;
            qVar3 = qVarE;
            objG = objA;
            nVar = image;
            jVar3 = sizeResolver;
            Size size2 = (Size) objG;
            jVar2.m(imageRequest2, size2);
            CoroutineContext interceptorCoroutineContext2 = imageRequest2.getInterceptorCoroutineContext();
            e eVar2 = new e(imageRequest2, this, size2, jVar2, nVar, null);
            dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest3);
            dVar2.p = qVar3;
            dVar2.q = imageRequest2;
            dVar2.r = jVar2;
            dVar2.s = SpillingKt.nullOutSpilledVariable(nVar);
            dVar2.t = SpillingKt.nullOutSpilledVariable(jVar3);
            dVar2.u = SpillingKt.nullOutSpilledVariable(size2);
            dVar2.v = i2;
            dVar2.y = 3;
            objG = kotlinx.coroutines.i.g(interceptorCoroutineContext2, eVar2, dVar2);
            if (objG != coroutine_suspended) {
                j jVar9 = jVar2;
                imageRequestA = imageRequest2;
                jVar = jVar9;
                qVar = qVar3;
                kVar = (yb.k) objG;
                if (kVar instanceof SuccessResult) {
                    k((SuccessResult) kVar, imageRequestA.getTarget(), jVar);
                } else {
                    if (!(kVar instanceof ErrorResult)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j((ErrorResult) kVar, imageRequestA.getTarget(), jVar);
                }
                qVar.complete();
                return kVar;
            }
        }
        return coroutine_suspended;
    }

    private final void i(ImageRequest request, j eventListener) {
        okio.r logger = this.options.getLogger();
        if (logger != null) {
            dc.r.a aVar = dc.r.a.Info;
            if (logger.a().compareTo(aVar) <= 0) {
                logger.b("RealImageLoader", aVar, "🏗 Cancelled - " + request.getData(), null);
            }
        }
        eventListener.d(request);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.d(request);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    private final void j(ErrorResult result, ac.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        okio.r logger = this.options.getLogger();
        if (logger != null) {
            Throwable throwable = result.getThrowable();
            dc.r.a aVarA = logger.a();
            dc.r.a aVar = dc.r.a.Error;
            if (aVarA.compareTo(aVar) <= 0) {
                logger.b("RealImageLoader", aVar, "🚨 Failed - " + request.getData(), throwable);
            }
        }
        if (target instanceof cc.e) {
            cc.d dVarA = yb.j.p(result.getRequest()).a((cc.e) target, result);
            if (dVarA instanceof cc.c) {
                target.onError(result.getImage());
            } else {
                eventListener.r(result.getRequest(), dVarA);
                dVarA.a();
                eventListener.q(result.getRequest(), dVarA);
            }
        } else if (target != null) {
            target.onError(result.getImage());
        }
        eventListener.b(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.b(request, result);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    private final void k(SuccessResult result, ac.a target, j eventListener) {
        ImageRequest request = result.getRequest();
        p000lb.f dataSource = result.getDataSource();
        okio.r logger = this.options.getLogger();
        if (logger != null) {
            dc.r.a aVar = dc.r.a.Info;
            if (logger.a().compareTo(aVar) <= 0) {
                logger.b("RealImageLoader", aVar, okio.e0.l(dataSource) + " Successful (" + dataSource.name() + ") - " + request.getData(), null);
            }
        }
        if (target instanceof cc.e) {
            cc.d dVarA = yb.j.p(result.getRequest()).a((cc.e) target, result);
            if (dVarA instanceof cc.c) {
                target.onSuccess(result.getImage());
            } else {
                eventListener.r(result.getRequest(), dVarA);
                dVarA.a();
                eventListener.q(result.getRequest(), dVarA);
            }
        } else if (target != null) {
            target.onSuccess(result.getImage());
        }
        eventListener.c(request, result);
        ImageRequest.d listener = request.getListener();
        if (listener != null) {
            listener.c(request, result);
        }
    }

    @Override // hb.s
    @Nullable
    public mb.a a() {
        return (mb.a) this.options.d().getValue();
    }

    @Override // hb.s
    @NotNull
    public yb.d b(@NotNull ImageRequest request) {
        return a0.c(request, kotlinx.coroutines.i.b(this.scope, (CoroutineContext) this.options.g().getValue(), (r0) null, new b(request, null), 2, (Object) null));
    }

    @Override // hb.s
    @NotNull
    public ImageRequest.Defaults c() {
        return this.options.getDefaults();
    }

    @Override // hb.s
    @Nullable
    public Object d(@NotNull ImageRequest imageRequest, @NotNull Continuation<? super yb.k> continuation) {
        return !a0.d(imageRequest) ? g(imageRequest, 1, continuation) : q0.g(new c(imageRequest, null), continuation);
    }

    @Override // hb.s
    @Nullable
    public tb.d e() {
        return (tb.d) this.options.h().getValue();
    }

    @Override // hb.s
    @NotNull
    public h getComponents() {
        return this.components;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }
}
