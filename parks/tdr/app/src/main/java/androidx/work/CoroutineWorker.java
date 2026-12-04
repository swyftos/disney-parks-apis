package androidx.work;

import Ca.e;
import Ca.i;
import Ka.p;
import Xa.I;
import Xa.J;
import Xa.K;
import Xa.L;
import Xa.a0;
import Xa.g;
import Xa.w0;
import Xa.y;
import Xa.y0;
import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.t;
import p019d2.k;
import za.G;
import za.s;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010&\u001a\u00020 8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010\u0013\u001a\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/f;", "Landroidx/work/ListenableWorker$a;", "p", "()Lcom/google/common/util/concurrent/f;", "r", "(LCa/e;)Ljava/lang/Object;", "Ld2/f;", "t", "d", "Lza/G;", "m", "()V", "LXa/y;", "f", "LXa/y;", "w", "()LXa/y;", "job", "Landroidx/work/impl/utils/futures/c;", "g", "Landroidx/work/impl/utils/futures/c;", "v", "()Landroidx/work/impl/utils/futures/c;", "future", "LXa/I;", "h", "LXa/I;", "s", "()LXa/I;", "getCoroutineContext$annotations", "coroutineContext", "work-runtime-ktx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class CoroutineWorker extends ListenableWorker {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final y job;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.impl.utils.futures.c<ListenableWorker.a> future;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final I coroutineContext;

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CoroutineWorker.this.v().isCancelled()) {
                w0.a.a(CoroutineWorker.this.getJob(), (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @f(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends l implements p<J, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f12891j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f12892k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<p019d2.f> f12893l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f12894m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k<p019d2.f> kVar, CoroutineWorker coroutineWorker, e<? super b> eVar) {
            super(2, eVar);
            this.f12893l = kVar;
            this.f12894m = coroutineWorker;
        }

        public final e<G> create(Object obj, e<?> eVar) {
            return new b(this.f12893l, this.f12894m, eVar);
        }

        public final Object invoke(J j5, e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            k kVar;
            Object objF = Da.b.f();
            int i5 = this.f12892k;
            if (i5 == 0) {
                s.b(obj);
                k<p019d2.f> kVar2 = this.f12893l;
                CoroutineWorker coroutineWorker = this.f12894m;
                this.f12891j = kVar2;
                this.f12892k = 1;
                Object objT = coroutineWorker.t(this);
                if (objT == objF) {
                    return objF;
                }
                obj = objT;
                kVar = kVar2;
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) this.f12891j;
                s.b(obj);
            }
            kVar.c(obj);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @f(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {1, 5, 1})
    static final class c extends l implements p<J, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12895j;

        c(e<? super c> eVar) {
            super(2, eVar);
        }

        public final e<G> create(Object obj, e<?> eVar) {
            return CoroutineWorker.this.new c(eVar);
        }

        public final Object invoke(J j5, e<? super G> eVar) {
            return create(j5, eVar).invokeSuspend(G.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i5 = this.f12895j;
            try {
                if (i5 == 0) {
                    s.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f12895j = 1;
                    obj = coroutineWorker.r(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                CoroutineWorker.this.v().q((ListenableWorker.a) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.v().r(th);
            }
            return G.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        t.f(context, "appContext");
        t.f(workerParameters, "params");
        this.job = y0.b((w0) null, 1, (Object) null);
        androidx.work.impl.utils.futures.c<ListenableWorker.a> cVarU = androidx.work.impl.utils.futures.c.u();
        t.e(cVarU, "create()");
        this.future = cVarU;
        cVarU.b(new a(), h().c());
        this.coroutineContext = a0.a();
    }

    static /* synthetic */ Object u(CoroutineWorker coroutineWorker, e eVar) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.ListenableWorker
    public final com.google.common.util.concurrent.f<p019d2.f> d() {
        y yVarB = y0.b((w0) null, 1, (Object) null);
        J jA = K.a(getCoroutineContext().plus(yVarB));
        k kVar = new k(yVarB, null, 2, null);
        g.d(jA, (i) null, (L) null, new b(kVar, this, null), 3, (Object) null);
        return kVar;
    }

    @Override // androidx.work.ListenableWorker
    public final void m() {
        super.m();
        this.future.cancel(false);
    }

    @Override // androidx.work.ListenableWorker
    public final com.google.common.util.concurrent.f<ListenableWorker.a> p() {
        g.d(K.a(getCoroutineContext().plus(this.job)), (i) null, (L) null, new c(null), 3, (Object) null);
        return this.future;
    }

    public abstract Object r(e<? super ListenableWorker.a> eVar);

    /* JADX INFO: renamed from: s, reason: from getter */
    public I getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object t(e<? super p019d2.f> eVar) {
        return u(this, eVar);
    }

    public final androidx.work.impl.utils.futures.c<ListenableWorker.a> v() {
        return this.future;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final y getJob() {
        return this.job;
    }
}
