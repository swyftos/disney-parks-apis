package androidx.work;

import Ca.e;
import Ka.p;
import Xa.A;
import Xa.B0;
import Xa.C2042c0;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import Xa.K;
import Xa.L;
import Xa.M;
import android.content.Context;
import p030c2.k;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010&\u001a\u00020 8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010\u0013\u001a\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/f;", "Landroidx/work/ListenableWorker$a;", "p", "()Lcom/google/common/util/concurrent/f;", "r", "(LCa/e;)Ljava/lang/Object;", "Lc2/f;", "t", "d", "Lza/G;", "m", "()V", "LXa/A;", "f", "LXa/A;", "w", "()LXa/A;", "job", "Landroidx/work/impl/utils/futures/c;", "g", "Landroidx/work/impl/utils/futures/c;", "v", "()Landroidx/work/impl/utils/futures/c;", "future", "LXa/K;", "h", "LXa/K;", "s", "()LXa/K;", "getCoroutineContext$annotations", "coroutineContext", "work-runtime-ktx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class CoroutineWorker extends ListenableWorker {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final A job;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.impl.utils.futures.c<ListenableWorker.a> future;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final K coroutineContext;

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CoroutineWorker.this.v().isCancelled()) {
                InterfaceC2085y0.a.a(CoroutineWorker.this.getJob(), null, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @f(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, 5, 1})
    static final class b extends l implements p<L, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f22243j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f22244k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ k<p030c2.f> f22245l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f22246m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k<p030c2.f> kVar, CoroutineWorker coroutineWorker, e<? super b> eVar) {
            super(2, eVar);
            this.f22245l = kVar;
            this.f22246m = coroutineWorker;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return new b(this.f22245l, this.f22246m, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super G> eVar) {
            return ((b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            k kVar;
            Object objF = Da.b.f();
            int i10 = this.f22244k;
            if (i10 == 0) {
                s.b(obj);
                k<p030c2.f> kVar2 = this.f22245l;
                CoroutineWorker coroutineWorker = this.f22246m;
                this.f22243j = kVar2;
                this.f22244k = 1;
                Object objT = coroutineWorker.t(this);
                if (objT == objF) {
                    return objF;
                }
                obj = objT;
                kVar = kVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) this.f22243j;
                s.b(obj);
            }
            kVar.b(obj);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @f(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {1, 5, 1})
    static final class c extends l implements p<L, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f22247j;

        c(e<? super c> eVar) {
            super(2, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return CoroutineWorker.this.new c(eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super G> eVar) {
            return ((c) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f22247j;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f22247j = 1;
                    obj = coroutineWorker.r(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                CoroutineWorker.this.v().q((ListenableWorker.a) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.v().r(th);
            }
            return G.f62060a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        C4448t.f(appContext, "appContext");
        C4448t.f(params, "params");
        this.job = B0.b(null, 1, null);
        androidx.work.impl.utils.futures.c<ListenableWorker.a> cVarU = androidx.work.impl.utils.futures.c.u();
        C4448t.e(cVarU, "create()");
        this.future = cVarU;
        cVarU.i(new a(), h().c());
        this.coroutineContext = C2042c0.a();
    }

    static /* synthetic */ Object u(CoroutineWorker coroutineWorker, e eVar) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.ListenableWorker
    public final com.google.common.util.concurrent.f<p030c2.f> d() {
        A aB = B0.b(null, 1, null);
        L lA = M.a(getCoroutineContext().plus(aB));
        k kVar = new k(aB, null, 2, null);
        C2057k.d(lA, null, null, new b(kVar, this, null), 3, null);
        return kVar;
    }

    @Override // androidx.work.ListenableWorker
    public final void m() {
        super.m();
        this.future.cancel(false);
    }

    @Override // androidx.work.ListenableWorker
    public final com.google.common.util.concurrent.f<ListenableWorker.a> p() {
        C2057k.d(M.a(getCoroutineContext().plus(this.job)), null, null, new c(null), 3, null);
        return this.future;
    }

    public abstract Object r(e<? super ListenableWorker.a> eVar);

    /* JADX INFO: renamed from: s, reason: from getter */
    public K getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object t(e<? super p030c2.f> eVar) {
        return u(this, eVar);
    }

    public final androidx.work.impl.utils.futures.c<ListenableWorker.a> v() {
        return this.future;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final A getJob() {
        return this.job;
    }
}
