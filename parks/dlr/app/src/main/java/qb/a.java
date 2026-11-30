package qb;

import apptentive.com.android.feedback.Apptentive;
import hb.j;
import hb.n;
import hb.s;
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
import nb.ImageFetchResult;
import nb.SourceFetchResult;
import nb.i;
import okio.a0;
import okio.e0;
import okio.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ImageRequest;
import yb.Options;
import yb.SuccessResult;
import yb.k;
import yb.r;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lqb/a;", "Lqb/d;", "Lhb/s;", "imageLoader", "Ldc/a0;", "systemCallbacks", "Lyb/r;", "requestService", "Ldc/r;", "logger", "<init>", "(Lhb/s;Ldc/a0;Lyb/r;Ldc/r;)V", "Lyb/f;", "request", "", "mappedData", "Lyb/p;", "options", "Lhb/j;", "eventListener", "Lqb/a$b;", "h", "(Lyb/f;Ljava/lang/Object;Lyb/p;Lhb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhb/h;", "components", "Lnb/i;", "i", "(Lhb/h;Lyb/f;Ljava/lang/Object;Lyb/p;Lhb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnb/o;", "fetchResult", "g", "(Lnb/o;Lhb/h;Lyb/f;Ljava/lang/Object;Lyb/p;Lhb/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqb/d$a;", "chain", "Lyb/k;", "a", "(Lqb/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhb/s;", "b", "Ldc/a0;", "c", "Lyb/r;", "d", "Ldc/r;", "Ltb/e;", "e", "Ltb/e;", "memoryCacheService", "f", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
public final class a implements qb.d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final a0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final r requestService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final okio.r logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final tb.e memoryCacheService;

    /* JADX INFO: renamed from: qb.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ:\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\u000f¨\u0006\""}, d2 = {"Lqb/a$b;", "", "Lhb/n;", "image", "", "isSampled", "Llb/f;", "dataSource", "", "diskCacheKey", "<init>", "(Lhb/n;ZLlb/f;Ljava/lang/String;)V", "a", "(Lhb/n;ZLlb/f;Ljava/lang/String;)Lqb/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lhb/n;", "e", "()Lhb/n;", "b", "Z", "f", "()Z", "c", "Llb/f;", "()Llb/f;", "d", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final /* data */ class ExecuteResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final n image;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isSampled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final p000lb.f dataSource;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        private final String diskCacheKey;

        public ExecuteResult(@NotNull n nVar, boolean z, @NotNull p000lb.f fVar, @Nullable String str) {
            this.image = nVar;
            this.isSampled = z;
            this.dataSource = fVar;
            this.diskCacheKey = str;
        }

        public static /* synthetic */ ExecuteResult b(ExecuteResult executeResult, n nVar, boolean z, p000lb.f fVar, String str, int i, Object obj) {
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

        @NotNull
        public final ExecuteResult a(@NotNull n image, boolean isSampled, @NotNull p000lb.f dataSource, @Nullable String diskCacheKey) {
            return new ExecuteResult(image, isSampled, dataSource, diskCacheKey);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final p000lb.f getDataSource() {
            return this.dataSource;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDiskCacheKey() {
            return this.diskCacheKey;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final n getImage() {
            return this.image;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ')';
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {203}, m = "decode", n = {"fetchResult", "components", "request", "mappedData", "options", "eventListener", "pair", "decoder", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class c extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        int w;
        /* synthetic */ Object x;
        int z;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {126, 130, 148}, m = "execute", n = {"request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "request", "mappedData", "options", "eventListener", "options", "components", "fetchResult", "executeResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class d extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        /* synthetic */ Object w;
        int y;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return a.this.h(null, null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lqb/a$b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lqb/a$b;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super ExecuteResult>, Object> {
        int o;
        final /* synthetic */ Ref.ObjectRef<i> q;
        final /* synthetic */ Ref.ObjectRef<hb.h> r;
        final /* synthetic */ ImageRequest s;
        final /* synthetic */ Object t;
        final /* synthetic */ Ref.ObjectRef<Options> u;
        final /* synthetic */ j v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<i> objectRef, Ref.ObjectRef<hb.h> objectRef2, ImageRequest imageRequest, Object obj, Ref.ObjectRef<Options> objectRef3, j jVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.q = objectRef;
            this.r = objectRef2;
            this.s = imageRequest;
            this.t = obj;
            this.u = objectRef3;
            this.v = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.q, this.r, this.s, this.t, this.u, this.v, continuation);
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
            a aVar = a.this;
            SourceFetchResult sourceFetchResult = (SourceFetchResult) this.q.element;
            hb.h hVar = (hb.h) this.r.element;
            ImageRequest imageRequest = this.s;
            Object obj2 = this.t;
            Options options = (Options) this.u.element;
            j jVar = this.v;
            this.o = 1;
            Object objG = aVar.g(sourceFetchResult, hVar, imageRequest, obj2, options, jVar, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ExecuteResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {169}, m = "fetch", n = {"components", "request", "mappedData", "options", "eventListener", "pair", "fetcher", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class f extends ContinuationImpl {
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

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE, Apptentive.PUSH_PROVIDER_APPTENTIVE}, l = {75}, m = "intercept", n = {"chain", "request", "data", "size", "eventListener", "options", "scale", "mappedData", "cacheKey", "cacheValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class g extends ContinuationImpl {
        int A;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        Object x;
        /* synthetic */ Object y;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.y = obj;
            this.A |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lyb/t;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lyb/t;"}, k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor$intercept$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super SuccessResult>, Object> {
        int o;
        final /* synthetic */ ImageRequest q;
        final /* synthetic */ Object r;
        final /* synthetic */ Options s;
        final /* synthetic */ j t;
        final /* synthetic */ tb.d.Key u;
        final /* synthetic */ qb.d.a v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ImageRequest imageRequest, Object obj, Options options, j jVar, tb.d.Key key, qb.d.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.q = imageRequest;
            this.r = obj;
            this.s = options;
            this.t = jVar;
            this.u = key;
            this.v = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(this.q, this.r, this.s, this.t, this.u, this.v, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            h hVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                ImageRequest imageRequest = this.q;
                Object obj2 = this.r;
                Options options = this.s;
                j jVar = this.t;
                this.o = 1;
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
            boolean zH = a.this.memoryCacheService.h(hVar.u, hVar.q, executeResult);
            n image = executeResult.getImage();
            ImageRequest imageRequest2 = hVar.q;
            p000lb.f dataSource = executeResult.getDataSource();
            tb.d.Key key = hVar.u;
            if (!zH) {
                key = null;
            }
            return new SuccessResult(image, imageRequest2, dataSource, key, executeResult.getDiskCacheKey(), executeResult.getIsSampled(), e0.p(hVar.v));
        }

        public final Object invoke(p0 p0Var, Continuation<? super SuccessResult> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull s sVar, @NotNull a0 a0Var, @NotNull r rVar, @Nullable okio.r rVar2) {
        this.imageLoader = sVar;
        this.systemCallbacks = a0Var;
        this.requestService = rVar;
        this.logger = rVar2;
        this.memoryCacheService = new tb.e(sVar, rVar, rVar2);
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
    public final java.lang.Object g(nb.SourceFetchResult r7, hb.h r8, yb.ImageRequest r9, java.lang.Object r10, yb.Options r11, hb.j r12, kotlin.coroutines.Continuation<? super qb.a.ExecuteResult> r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.a.g(nb.o, hb.h, yb.f, java.lang.Object, yb.p, hb.j, kotlin.coroutines.Continuation):java.lang.Object");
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
        p000lb.s source;
        p000lb.s source2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.y = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object objI = dVar2.w;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar2.y;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objI);
            Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
            options2 = options;
            objectRef11.element = options2;
            Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
            objectRef12.element = this.imageLoader.getComponents();
            Ref.ObjectRef objectRef13 = new Ref.ObjectRef();
            try {
                objectRef11.element = this.requestService.c((Options) objectRef11.element);
                if (imageRequest.m() != null || imageRequest.getDecoderFactory() != null) {
                    objectRef12.element = e0.e(e0.d(((hb.h) objectRef12.element).k(), imageRequest.m()), imageRequest.getDecoderFactory()).p();
                }
                hb.h hVar = (hb.h) objectRef12.element;
                Options options5 = (Options) objectRef11.element;
                dVar2.o = imageRequest;
                dVar2.p = obj;
                dVar2.q = SpillingKt.nullOutSpilledVariable(options2);
                dVar2.r = jVar;
                dVar2.s = objectRef11;
                dVar2.t = objectRef12;
                dVar2.u = objectRef13;
                dVar2.v = objectRef13;
                dVar2.y = 1;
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
                        dVar2.o = imageRequest5;
                        dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.r = jVar2;
                        dVar2.s = objectRef2;
                        dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef8);
                        dVar2.u = objectRef;
                        dVar2.v = null;
                        dVar2.y = 2;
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
                            okio.r rVar = aVar.logger;
                            dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                            dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                            dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                            dVar2.r = SpillingKt.nullOutSpilledVariable(jVar2);
                            dVar2.s = SpillingKt.nullOutSpilledVariable(objectRef2);
                            dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef7);
                            dVar2.u = SpillingKt.nullOutSpilledVariable(objectRef5);
                            dVar2.v = SpillingKt.nullOutSpilledVariable(executeResult);
                            dVar2.y = 3;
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
                        okio.r rVar2 = aVar.logger;
                        dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                        dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.r = SpillingKt.nullOutSpilledVariable(jVar2);
                        dVar2.s = SpillingKt.nullOutSpilledVariable(objectRef2);
                        dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef7);
                        dVar2.u = SpillingKt.nullOutSpilledVariable(objectRef5);
                        dVar2.v = SpillingKt.nullOutSpilledVariable(executeResult);
                        dVar2.y = 3;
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
                objectRef = (Ref.ObjectRef) dVar2.u;
                objectRef9 = (Ref.ObjectRef) dVar2.t;
                objectRef10 = (Ref.ObjectRef) dVar2.s;
                jVar3 = (j) dVar2.r;
                options4 = (Options) dVar2.q;
                Object obj8 = dVar2.p;
                imageRequest6 = (ImageRequest) dVar2.o;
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
                    okio.r rVar3 = aVar.logger;
                    dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                    dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                    dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                    dVar2.r = SpillingKt.nullOutSpilledVariable(jVar2);
                    dVar2.s = SpillingKt.nullOutSpilledVariable(objectRef2);
                    dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef7);
                    dVar2.u = SpillingKt.nullOutSpilledVariable(objectRef5);
                    dVar2.v = SpillingKt.nullOutSpilledVariable(executeResult);
                    dVar2.y = 3;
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
        objectRef4 = (Ref.ObjectRef) dVar2.v;
        objectRef5 = (Ref.ObjectRef) dVar2.u;
        Ref.ObjectRef objectRef14 = (Ref.ObjectRef) dVar2.t;
        Ref.ObjectRef objectRef15 = (Ref.ObjectRef) dVar2.s;
        jVar2 = (j) dVar2.r;
        options2 = (Options) dVar2.q;
        Object obj11 = dVar2.p;
        ImageRequest imageRequest7 = (ImageRequest) dVar2.o;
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
                    dVar2.o = imageRequest5;
                    dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                    dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                    dVar2.r = jVar2;
                    dVar2.s = objectRef2;
                    dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef8);
                    dVar2.u = objectRef;
                    dVar2.v = null;
                    dVar2.y = 2;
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
                        okio.r rVar4 = aVar.logger;
                        dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                        dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                        dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                        dVar2.r = SpillingKt.nullOutSpilledVariable(jVar2);
                        dVar2.s = SpillingKt.nullOutSpilledVariable(objectRef2);
                        dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef7);
                        dVar2.u = SpillingKt.nullOutSpilledVariable(objectRef5);
                        dVar2.v = SpillingKt.nullOutSpilledVariable(executeResult);
                        dVar2.y = 3;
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
                okio.r rVar5 = aVar.logger;
                dVar2.o = SpillingKt.nullOutSpilledVariable(imageRequest4);
                dVar2.p = SpillingKt.nullOutSpilledVariable(obj2);
                dVar2.q = SpillingKt.nullOutSpilledVariable(options3);
                dVar2.r = SpillingKt.nullOutSpilledVariable(jVar2);
                dVar2.s = SpillingKt.nullOutSpilledVariable(objectRef2);
                dVar2.t = SpillingKt.nullOutSpilledVariable(objectRef7);
                dVar2.u = SpillingKt.nullOutSpilledVariable(objectRef5);
                dVar2.v = SpillingKt.nullOutSpilledVariable(executeResult);
                dVar2.y = 3;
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
    public final java.lang.Object i(hb.h r7, yb.ImageRequest r8, java.lang.Object r9, yb.Options r10, hb.j r11, kotlin.coroutines.Continuation<? super nb.i> r12) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qb.a.i(hb.h, yb.f, java.lang.Object, yb.p, hb.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // qb.d
    @Nullable
    public Object a(@NotNull qb.d.a aVar, @NotNull Continuation<? super k> continuation) throws Throwable {
        g gVar;
        qb.d.a aVar2 = aVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.A = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object obj = gVar2.y;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar2.A;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ImageRequest request = aVar2.getRequest();
                Object data = request.getData();
                Size size = aVar2.getSize();
                j jVarM = e0.m(aVar2);
                Options optionsD = this.requestService.d(request, size);
                zb.f scale = optionsD.getScale();
                jVarM.l(request, data);
                Object objJ = this.imageLoader.getComponents().j(data, optionsD);
                jVarM.k(request, objJ);
                tb.d.Key keyF = this.memoryCacheService.f(request, objJ, optionsD, jVarM);
                tb.d.Value valueA = keyF != null ? this.memoryCacheService.a(request, keyF, size, scale) : null;
                if (valueA != null) {
                    return this.memoryCacheService.g(aVar2, request, keyF, valueA);
                }
                CoroutineContext fetcherCoroutineContext = request.getFetcherCoroutineContext();
                h hVar = new h(request, objJ, optionsD, jVarM, keyF, aVar2, null);
                gVar2.o = aVar2;
                gVar2.p = SpillingKt.nullOutSpilledVariable(request);
                gVar2.q = SpillingKt.nullOutSpilledVariable(data);
                gVar2.r = SpillingKt.nullOutSpilledVariable(size);
                gVar2.s = SpillingKt.nullOutSpilledVariable(jVarM);
                gVar2.t = SpillingKt.nullOutSpilledVariable(optionsD);
                gVar2.u = SpillingKt.nullOutSpilledVariable(scale);
                gVar2.v = SpillingKt.nullOutSpilledVariable(objJ);
                gVar2.w = SpillingKt.nullOutSpilledVariable(keyF);
                gVar2.x = SpillingKt.nullOutSpilledVariable(valueA);
                gVar2.A = 1;
                Object objG = kotlinx.coroutines.i.g(fetcherCoroutineContext, hVar, gVar2);
                return objG == coroutine_suspended ? coroutine_suspended : objG;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qb.d.a aVar3 = (qb.d.a) gVar2.o;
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
