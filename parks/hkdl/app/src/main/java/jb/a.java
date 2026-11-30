package jb;

import ab.j;
import ab.n;
import ab.s;
import gb.ImageFetchResult;
import gb.SourceFetchResult;
import gb.i;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p002wb.a0;
import p002wb.e0;
import p002wb.f0;
import p002wb.r;
import rb.ImageRequest;
import rb.Options;
import rb.SuccessResult;
import rb.l;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Ljb/a;", "Ljb/d;", "Lab/s;", "imageLoader", "Lwb/a0;", "systemCallbacks", "Lrb/s;", "requestService", "Lwb/r;", "logger", "<init>", "(Lab/s;Lwb/a0;Lrb/s;Lwb/r;)V", "Lrb/f;", "request", "", "mappedData", "Lrb/q;", "options", "Lab/j;", "eventListener", "Ljb/a$b;", "h", "(Lrb/f;Ljava/lang/Object;Lrb/q;Lab/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/h;", "components", "Lgb/i;", "i", "(Lab/h;Lrb/f;Ljava/lang/Object;Lrb/q;Lab/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgb/o;", "fetchResult", "g", "(Lgb/o;Lab/h;Lrb/f;Ljava/lang/Object;Lrb/q;Lab/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljb/d$a;", "chain", "Lrb/l;", "a", "(Ljb/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lab/s;", "b", "Lwb/a0;", "c", "Lrb/s;", "d", "Lwb/r;", "Lmb/e;", "e", "Lmb/e;", "memoryCacheService", "f", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
public final class a implements jb.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final rb.s requestService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final r logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final mb.e memoryCacheService;

    /* JADX INFO: renamed from: jb.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Ljb/a$b;", "", "Lab/n;", "image", "", "isSampled", "Leb/f;", "dataSource", "", "diskCacheKey", "<init>", "(Lab/n;ZLeb/f;Ljava/lang/String;)V", "a", "(Lab/n;ZLeb/f;Ljava/lang/String;)Ljb/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lab/n;", "e", "()Lab/n;", "b", "Z", "f", "()Z", "c", "Leb/f;", "()Leb/f;", "d", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final n image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final okio.f dataSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String diskCacheKey;

        public ExecuteResult(n nVar, boolean z, okio.f fVar, String str) {
            this.image = nVar;
            this.isSampled = z;
            this.dataSource = fVar;
            this.diskCacheKey = str;
        }

        public static /* synthetic */ ExecuteResult b(ExecuteResult executeResult, n nVar, boolean z, okio.f fVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                nVar = executeResult.image;
            }
            if ((i & 2) != 0) {
                z = executeResult.isSampled;
            }
            if ((i & 4) != 0) {
                fVar = executeResult.dataSource;
            }
            if ((i & 8) != 0) {
                str = executeResult.diskCacheKey;
            }
            return executeResult.a(nVar, z, fVar, str);
        }

        public final ExecuteResult a(n image, boolean isSampled, okio.f dataSource, String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final okio.f getDataSource() {
            return this.dataSource;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final n getImage() {
            return this.image;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) other;
            return Intrinsics.areEqual(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && Intrinsics.areEqual(this.diskCacheKey, executeResult.diskCacheKey);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsSampled() {
            return this.isSampled;
        }

        public int hashCode() {
            int iHashCode = ((((this.image.hashCode() * 31) + Boolean.hashCode(this.isSampled)) * 31) + this.dataSource.hashCode()) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {203}, m = "decode", n = {"fetchResult", "components", "request", "mappedData", "options", "eventListener", "pair", "decoder", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class c extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        int r;
        /* synthetic */ Object s;
        int u;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.s = obj;
            this.u |= Integer.MIN_VALUE;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {126, 130, 148}, m = "execute", n = {"request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "executeResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return a.this.h(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljb/a$b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljb/a$b;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super ExecuteResult>, Object> {
        int j;
        final /* synthetic */ Ref.ObjectRef<i> l;
        final /* synthetic */ Ref.ObjectRef<ab.h> m;
        final /* synthetic */ ImageRequest n;
        final /* synthetic */ Object o;
        final /* synthetic */ Ref.ObjectRef<Options> p;
        final /* synthetic */ j q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<i> objectRef, Ref.ObjectRef<ab.h> objectRef2, ImageRequest imageRequest, Object obj, Ref.ObjectRef<Options> objectRef3, j jVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.l = objectRef;
            this.m = objectRef2;
            this.n = imageRequest;
            this.o = obj;
            this.p = objectRef3;
            this.q = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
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
            a aVar = a.this;
            SourceFetchResult sourceFetchResult = (SourceFetchResult) this.l.element;
            ab.h hVar = (ab.h) this.m.element;
            ImageRequest imageRequest = this.n;
            Object obj2 = this.o;
            Options options = (Options) this.p.element;
            j jVar = this.q;
            this.j = 1;
            Object objG = aVar.g(sourceFetchResult, hVar, imageRequest, obj2, options, jVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ExecuteResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {169}, m = "fetch", n = {"components", "request", "mappedData", "options", "eventListener", "pair", "fetcher", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class f extends ContinuationImpl {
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

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {75}, m = "intercept", n = {"chain", "request", "data", "size", "eventListener", "options", "scale", "mappedData", "cacheKey", "cacheValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class g extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        /* synthetic */ Object t;
        int v;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lrb/u;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lrb/u;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor$intercept$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super SuccessResult>, Object> {
        int j;
        final /* synthetic */ ImageRequest l;
        final /* synthetic */ Object m;
        final /* synthetic */ Options n;
        final /* synthetic */ j o;
        final /* synthetic */ mb.d.Key p;
        final /* synthetic */ jb.d.a q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ImageRequest imageRequest, Object obj, Options options, j jVar, mb.d.Key key, jb.d.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.l = imageRequest;
            this.m = obj;
            this.n = options;
            this.o = jVar;
            this.p = key;
            this.q = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(this.l, this.m, this.n, this.o, this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            h hVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                ImageRequest imageRequest = this.l;
                Object obj2 = this.m;
                Options options = this.n;
                j jVar = this.o;
                this.j = 1;
                hVar = this;
                obj = aVar.h(imageRequest, obj2, options, jVar, hVar);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                hVar = this;
            }
            ExecuteResult executeResult = (ExecuteResult) obj;
            a.this.systemCallbacks.a();
            boolean zH = a.this.memoryCacheService.h(hVar.p, hVar.l, executeResult);
            n image = executeResult.getImage();
            ImageRequest imageRequest2 = hVar.l;
            okio.f dataSource = executeResult.getDataSource();
            mb.d.Key key = hVar.p;
            if (!zH) {
                key = null;
            }
            return new SuccessResult(image, imageRequest2, dataSource, key, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), e0.p(hVar.q));
        }

        public final Object invoke(p0 p0Var, Continuation<? super SuccessResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(s sVar, a0 a0Var, rb.s sVar2, r rVar) {
        this.imageLoader = sVar;
        this.systemCallbacks = a0Var;
        this.requestService = sVar2;
        this.logger = rVar;
        this.memoryCacheService = new mb.e(sVar, sVar2, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(gb.SourceFetchResult r7, ab.h r8, rb.ImageRequest r9, java.lang.Object r10, rb.Options r11, ab.j r12, kotlin.coroutines.Continuation<? super jb.a.ExecuteResult> r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jb.a.g(gb.o, ab.h, rb.f, java.lang.Object, rb.q, ab.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x014e A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #2 {all -> 0x00aa, blocks: (B:23:0x009f, B:42:0x0143, B:44:0x014e, B:48:0x0161, B:57:0x01a1, B:59:0x01a5, B:73:0x022d, B:74:0x0232), top: B:87:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x019c  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a5 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #2 {all -> 0x00aa, blocks: (B:23:0x009f, B:42:0x0143, B:44:0x014e, B:48:0x0161, B:57:0x01a1, B:59:0x01a5, B:73:0x022d, B:74:0x0232), top: B:87:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x022d A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #2 {all -> 0x00aa, blocks: (B:23:0x009f, B:42:0x0143, B:44:0x014e, B:48:0x0161, B:57:0x01a1, B:59:0x01a5, B:73:0x022d, B:74:0x0232), top: B:87:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0239  */
    /* JADX WARN: Code duplicated, block: B:79:0x023e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0220, code lost:
    
        if (r1 == r9) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ImageRequest imageRequest, Object obj, Options options, j jVar, Continuation<? super ExecuteResult> continuation) throws Throwable {
        d dVar;
        Options options2;
        Ref.ObjectRef objectRef;
        ImageRequest imageRequest2;
        Object obj2;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        j jVar2;
        Options options3;
        Object obj3;
        i iVar;
        ImageRequest imageRequest3;
        Ref.ObjectRef objectRef6;
        a aVar;
        ImageRequest imageRequest4;
        Ref.ObjectRef objectRef7;
        ExecuteResult executeResult;
        Ref.ObjectRef objectRef8;
        ImageRequest imageRequest5;
        ImageRequest imageRequest6;
        Ref.ObjectRef objectRef9;
        Object obj4;
        Ref.ObjectRef objectRef10;
        j jVar3;
        Options options4;
        SourceFetchResult sourceFetchResult;
        okio.s source;
        okio.s source2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.t = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objI = dVar2.r;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar2.t;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
            options2 = options;
            objectRef11.element = options2;
            Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
            objectRef12.element = this.imageLoader.getComponents();
            Ref.ObjectRef objectRef13 = new Ref.ObjectRef();
            try {
                objectRef11.element = this.requestService.d((Options) objectRef11.element);
                if (imageRequest.m() != null || imageRequest.getDecoderFactory() != null) {
                    objectRef12.element = e0.d(e0.e(((ab.h) objectRef12.element).k(), imageRequest.m()), imageRequest.getDecoderFactory()).p();
                }
                ab.h hVar = (ab.h) objectRef12.element;
                Options options5 = (Options) objectRef11.element;
                dVar2.j = imageRequest;
                dVar2.k = obj;
                dVar2.l = SpillingKt.nullOutSpilledVariable(options2);
                dVar2.m = jVar;
                dVar2.n = objectRef11;
                dVar2.o = objectRef12;
                dVar2.p = objectRef13;
                dVar2.q = objectRef13;
                dVar2.t = 1;
                objI = i(hVar, imageRequest, obj, options5, jVar, dVar2);
                if (objI != coroutine_suspended) {
                    imageRequest2 = imageRequest;
                    obj2 = obj;
                    objectRef2 = objectRef11;
                    objectRef3 = objectRef12;
                    objectRef4 = objectRef13;
                    objectRef5 = objectRef4;
                    jVar2 = jVar;
                    options3 = options2;
                    objectRef4.element = objI;
                    obj3 = objectRef5.element;
                    iVar = (i) obj3;
                    if (iVar instanceof SourceFetchResult) {
                        CoroutineContext decoderCoroutineContext = imageRequest2.getDecoderCoroutineContext();
                        objectRef = objectRef5;
                        objectRef8 = objectRef3;
                        e eVar = new e(objectRef, objectRef8, imageRequest2, obj2, objectRef2, jVar2, null);
                        aVar = this;
                        imageRequest5 = imageRequest2;
                        dVar2.j = imageRequest5;
                        dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.m = jVar2;
                        dVar2.n = objectRef2;
                        dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef8);
                        dVar2.p = objectRef;
                        dVar2.q = null;
                        dVar2.t = 2;
                        objI = kotlinx.coroutines.i.g(decoderCoroutineContext, eVar, dVar2);
                        if (objI != coroutine_suspended) {
                            imageRequest6 = imageRequest5;
                            objectRef = objectRef;
                            objectRef9 = objectRef8;
                            obj4 = obj2;
                            objectRef10 = objectRef2;
                            jVar3 = jVar2;
                            options4 = options3;
                            executeResult = (ExecuteResult) objI;
                            objectRef2 = objectRef10;
                            options3 = options4;
                            imageRequest4 = imageRequest6;
                            jVar2 = jVar3;
                            obj2 = obj4;
                            objectRef7 = objectRef9;
                            objectRef5 = objectRef;
                            Object obj5 = objectRef5.element;
                            if (obj5 instanceof SourceFetchResult) {
                            }
                            if (sourceFetchResult != null) {
                                e0.i(source2);
                            }
                            Options options6 = (Options) objectRef2.element;
                            r rVar = aVar.logger;
                            dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                            dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                            dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                            dVar2.m = SpillingKt.nullOutSpilledVariable(jVar2);
                            dVar2.n = SpillingKt.nullOutSpilledVariable(objectRef2);
                            dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef7);
                            dVar2.p = SpillingKt.nullOutSpilledVariable(objectRef5);
                            dVar2.q = SpillingKt.nullOutSpilledVariable(executeResult);
                            dVar2.t = 3;
                            objI = b.a(executeResult, imageRequest4, options6, jVar2, rVar, dVar2);
                        }
                    } else {
                        imageRequest3 = imageRequest2;
                        objectRef6 = objectRef3;
                        aVar = this;
                        if (iVar instanceof ImageFetchResult) {
                            throw new NoWhenBranchMatchedException();
                        }
                        imageRequest4 = imageRequest3;
                        objectRef7 = objectRef6;
                        executeResult = new ExecuteResult(((ImageFetchResult) obj3).getImage(), ((ImageFetchResult) objectRef5.element).getIsSampled(), ((ImageFetchResult) objectRef5.element).getDataSource(), null);
                        Object obj6 = objectRef5.element;
                        if (obj6 instanceof SourceFetchResult) {
                        }
                        if (sourceFetchResult != null) {
                            e0.i(source2);
                        }
                        Options options7 = (Options) objectRef2.element;
                        r rVar2 = aVar.logger;
                        dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                        dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.m = SpillingKt.nullOutSpilledVariable(jVar2);
                        dVar2.n = SpillingKt.nullOutSpilledVariable(objectRef2);
                        dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef7);
                        dVar2.p = SpillingKt.nullOutSpilledVariable(objectRef5);
                        dVar2.q = SpillingKt.nullOutSpilledVariable(executeResult);
                        dVar2.t = 3;
                        objI = b.a(executeResult, imageRequest4, options7, jVar2, rVar2, dVar2);
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                th = th;
                objectRef = objectRef13;
                Object obj7 = objectRef.element;
                if (obj7 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null && (source = sourceFetchResult.getSource()) != null) {
                    e0.i(source);
                }
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                objectRef = (Ref.ObjectRef) dVar2.p;
                objectRef9 = (Ref.ObjectRef) dVar2.o;
                objectRef10 = (Ref.ObjectRef) dVar2.n;
                jVar3 = (j) dVar2.m;
                options4 = (Options) dVar2.l;
                Object obj8 = dVar2.k;
                imageRequest6 = (ImageRequest) dVar2.j;
                try {
                    ResultKt.throwOnFailure(objI);
                    aVar = this;
                    obj4 = obj8;
                    dVar2 = dVar2;
                    executeResult = (ExecuteResult) objI;
                    objectRef2 = objectRef10;
                    options3 = options4;
                    imageRequest4 = imageRequest6;
                    jVar2 = jVar3;
                    obj2 = obj4;
                    objectRef7 = objectRef9;
                    objectRef5 = objectRef;
                    Object obj9 = objectRef5.element;
                    sourceFetchResult = obj9 instanceof SourceFetchResult ? (SourceFetchResult) obj9 : null;
                    if (sourceFetchResult != null && (source2 = sourceFetchResult.getSource()) != null) {
                        e0.i(source2);
                    }
                    Options options8 = (Options) objectRef2.element;
                    r rVar3 = aVar.logger;
                    dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                    dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                    dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                    dVar2.m = SpillingKt.nullOutSpilledVariable(jVar2);
                    dVar2.n = SpillingKt.nullOutSpilledVariable(objectRef2);
                    dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef7);
                    dVar2.p = SpillingKt.nullOutSpilledVariable(objectRef5);
                    dVar2.q = SpillingKt.nullOutSpilledVariable(executeResult);
                    dVar2.t = 3;
                    objI = b.a(executeResult, imageRequest4, options8, jVar2, rVar3, dVar2);
                } catch (Throwable th2) {
                    th = th2;
                    Object obj10 = objectRef.element;
                    sourceFetchResult = obj10 instanceof SourceFetchResult ? (SourceFetchResult) obj10 : null;
                    if (sourceFetchResult != null) {
                        e0.i(source);
                    }
                    throw th;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objI);
            }
            ExecuteResult executeResult2 = (ExecuteResult) objI;
            f0.k(executeResult2.getImage());
            return executeResult2;
        }
        objectRef4 = (Ref.ObjectRef) dVar2.q;
        objectRef5 = (Ref.ObjectRef) dVar2.p;
        Ref.ObjectRef objectRef14 = (Ref.ObjectRef) dVar2.o;
        Ref.ObjectRef objectRef15 = (Ref.ObjectRef) dVar2.n;
        jVar2 = (j) dVar2.m;
        options2 = (Options) dVar2.l;
        Object obj11 = dVar2.k;
        ImageRequest imageRequest7 = (ImageRequest) dVar2.j;
        try {
            ResultKt.throwOnFailure(objI);
            objectRef3 = objectRef14;
            imageRequest2 = imageRequest7;
            objectRef2 = objectRef15;
            obj2 = obj11;
            options3 = options2;
            objectRef4.element = objI;
            obj3 = objectRef5.element;
            iVar = (i) obj3;
            if (iVar instanceof SourceFetchResult) {
                CoroutineContext decoderCoroutineContext2 = imageRequest2.getDecoderCoroutineContext();
                objectRef = objectRef5;
                objectRef8 = objectRef3;
                try {
                    e eVar2 = new e(objectRef, objectRef8, imageRequest2, obj2, objectRef2, jVar2, null);
                    aVar = this;
                    imageRequest5 = imageRequest2;
                    dVar2.j = imageRequest5;
                    dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                    dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                    dVar2.m = jVar2;
                    dVar2.n = objectRef2;
                    dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef8);
                    dVar2.p = objectRef;
                    dVar2.q = null;
                    dVar2.t = 2;
                    objI = kotlinx.coroutines.i.g(decoderCoroutineContext2, eVar2, dVar2);
                    if (objI != coroutine_suspended) {
                        imageRequest6 = imageRequest5;
                        objectRef = objectRef;
                        objectRef9 = objectRef8;
                        obj4 = obj2;
                        objectRef10 = objectRef2;
                        jVar3 = jVar2;
                        options4 = options3;
                        executeResult = (ExecuteResult) objI;
                        objectRef2 = objectRef10;
                        options3 = options4;
                        imageRequest4 = imageRequest6;
                        jVar2 = jVar3;
                        obj2 = obj4;
                        objectRef7 = objectRef9;
                        objectRef5 = objectRef;
                        Object obj12 = objectRef5.element;
                        if (obj12 instanceof SourceFetchResult) {
                        }
                        if (sourceFetchResult != null) {
                            e0.i(source2);
                        }
                        Options options9 = (Options) objectRef2.element;
                        r rVar4 = aVar.logger;
                        dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                        dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.m = SpillingKt.nullOutSpilledVariable(jVar2);
                        dVar2.n = SpillingKt.nullOutSpilledVariable(objectRef2);
                        dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef7);
                        dVar2.p = SpillingKt.nullOutSpilledVariable(objectRef5);
                        dVar2.q = SpillingKt.nullOutSpilledVariable(executeResult);
                        dVar2.t = 3;
                        objI = b.a(executeResult, imageRequest4, options9, jVar2, rVar4, dVar2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    Object obj13 = objectRef.element;
                    if (obj13 instanceof SourceFetchResult) {
                    }
                    if (sourceFetchResult != null) {
                        e0.i(source);
                    }
                    throw th;
                }
            } else {
                imageRequest3 = imageRequest2;
                objectRef6 = objectRef3;
                aVar = this;
                if (iVar instanceof ImageFetchResult) {
                    throw new NoWhenBranchMatchedException();
                }
                imageRequest4 = imageRequest3;
                objectRef7 = objectRef6;
                executeResult = new ExecuteResult(((ImageFetchResult) obj3).getImage(), ((ImageFetchResult) objectRef5.element).getIsSampled(), ((ImageFetchResult) objectRef5.element).getDataSource(), null);
                Object obj14 = objectRef5.element;
                if (obj14 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult != null) {
                    e0.i(source2);
                }
                Options options10 = (Options) objectRef2.element;
                r rVar5 = aVar.logger;
                dVar2.j = SpillingKt.nullOutSpilledVariable(imageRequest4);
                dVar2.k = SpillingKt.nullOutSpilledVariable(obj2);
                dVar2.l = SpillingKt.nullOutSpilledVariable(options3);
                dVar2.m = SpillingKt.nullOutSpilledVariable(jVar2);
                dVar2.n = SpillingKt.nullOutSpilledVariable(objectRef2);
                dVar2.o = SpillingKt.nullOutSpilledVariable(objectRef7);
                dVar2.p = SpillingKt.nullOutSpilledVariable(objectRef5);
                dVar2.q = SpillingKt.nullOutSpilledVariable(executeResult);
                dVar2.t = 3;
                objI = b.a(executeResult, imageRequest4, options10, jVar2, rVar5, dVar2);
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
            objectRef = objectRef5;
            Object obj15 = objectRef.element;
            if (obj15 instanceof SourceFetchResult) {
            }
            if (sourceFetchResult != null) {
                e0.i(source);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:20:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(ab.h r7, rb.ImageRequest r8, java.lang.Object r9, rb.Options r10, ab.j r11, kotlin.coroutines.Continuation<? super gb.i> r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jb.a.i(ab.h, rb.f, java.lang.Object, rb.q, ab.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // jb.d
    public Object a(jb.d.a aVar, Continuation<? super l> continuation) throws Throwable {
        g gVar;
        jb.d.a aVar2 = aVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.v = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object obj = gVar2.t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar2.v;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ImageRequest request = aVar2.getRequest();
                Object data = request.getData();
                Size size = aVar2.getSize();
                j jVarM = e0.m(aVar2);
                Options optionsA = this.requestService.a(request, size);
                sb.f scale = optionsA.getScale();
                jVarM.l(request, data);
                Object objJ = this.imageLoader.getComponents().j(data, optionsA);
                jVarM.k(request, objJ);
                mb.d.Key keyF = this.memoryCacheService.f(request, objJ, optionsA, jVarM);
                mb.d.Value valueA = keyF != null ? this.memoryCacheService.a(request, keyF, size, scale) : null;
                if (valueA != null) {
                    return this.memoryCacheService.g(aVar2, request, keyF, valueA);
                }
                CoroutineContext fetcherCoroutineContext = request.getFetcherCoroutineContext();
                h hVar = new h(request, objJ, optionsA, jVarM, keyF, aVar2, null);
                gVar2.j = aVar2;
                gVar2.k = SpillingKt.nullOutSpilledVariable(request);
                gVar2.l = SpillingKt.nullOutSpilledVariable(data);
                gVar2.m = SpillingKt.nullOutSpilledVariable(size);
                gVar2.n = SpillingKt.nullOutSpilledVariable(jVarM);
                gVar2.o = SpillingKt.nullOutSpilledVariable(optionsA);
                gVar2.p = SpillingKt.nullOutSpilledVariable(scale);
                gVar2.q = SpillingKt.nullOutSpilledVariable(objJ);
                gVar2.r = SpillingKt.nullOutSpilledVariable(keyF);
                gVar2.s = SpillingKt.nullOutSpilledVariable(valueA);
                gVar2.v = 1;
                Object objG = kotlinx.coroutines.i.g(fetcherCoroutineContext, hVar, gVar2);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jb.d.a aVar3 = (jb.d.a) gVar2.j;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return e0.c(aVar2.getRequest(), th);
    }
}
