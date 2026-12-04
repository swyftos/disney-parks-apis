package p002ab;

import Ca.e;
import Ka.p;
import Ka.q;
import kotlin.n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.d;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.jvm.internal.r;
import p079za.C1965e;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\u001aM\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\u0010\u0007\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000120\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0011\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000320\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lab/d;", "Lkotlin/Function2;", "Lab/e;", "LCa/e;", "Lza/G;", "", "action", "e", "(Lab/d;LKa/p;)Lab/d;", "Lkotlin/Function3;", "", "d", "(Lab/d;LKa/q;)Lab/d;", "b", "(Lab/e;)V", "cause", "c", "(Lab/e;LKa/q;Ljava/lang/Throwable;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class k {

    /* JADX INFO: compiled from: Emitters.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {212}, m = "invokeSafely$FlowKt__EmittersKt")
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a<T> extends d {
        Object j;
        /* synthetic */ Object k;
        int l;

        a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.l |= Integer.MIN_VALUE;
            return k.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/k$b", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements d<T> {
        final /* synthetic */ d a;
        final /* synthetic */ q b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, 117, 124}, m = "collect")
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends d {
            /* synthetic */ Object j;
            int k;
            Object m;
            Object n;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.j = obj;
                this.k |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(d dVar, q qVar) {
            this.a = dVar;
            this.b = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p002ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
            a aVar;
            n nVar;
            n nVar2;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i = aVar.k;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.k = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.j;
            Object objF = Da.b.f();
            int i2 = aVar.k;
            try {
                try {
                    if (i2 == 0) {
                        s.b(obj);
                        d dVar = this.a;
                        aVar.m = this;
                        aVar.n = eVar;
                        aVar.k = 1;
                        if (dVar.collect(eVar, aVar) != objF) {
                        }
                        return objF;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Throwable th = (Throwable) aVar.m;
                            s.b(obj);
                            throw th;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        nVar2 = (n) aVar.m;
                        try {
                            s.b(obj);
                            nVar2.releaseIntercepted();
                            return G.a;
                        } catch (Throwable th2) {
                            th = th2;
                            nVar2.releaseIntercepted();
                            throw th;
                        }
                    }
                    eVar = (e) aVar.n;
                    this = (b) aVar.m;
                    s.b(obj);
                    q qVar = this.b;
                    aVar.m = nVar;
                    aVar.n = null;
                    aVar.k = 3;
                    r.c(6);
                    Object objInvoke = qVar.invoke(nVar, null, aVar);
                    r.c(7);
                    if (objInvoke != objF) {
                        nVar2 = nVar;
                        nVar2.releaseIntercepted();
                        return G.a;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    nVar2 = nVar;
                    nVar2.releaseIntercepted();
                    throw th;
                }
                nVar = new n(eVar, aVar.getContext());
            } catch (Throwable th4) {
                b<T> bVar = this;
                C c = new C(th4);
                q qVar2 = bVar.b;
                aVar.m = th4;
                aVar.n = null;
                aVar.k = 2;
                if (k.c(c, qVar2, th4, aVar) != objF) {
                    throw th4;
                }
            }
            return objF;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/k$c", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements d<T> {
        final /* synthetic */ p a;
        final /* synthetic */ d b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {112, 116}, m = "collect")
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends d {
            /* synthetic */ Object j;
            int k;
            Object m;
            Object n;
            Object o;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.j = obj;
                this.k |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(p pVar, d dVar) {
            this.a = pVar;
            this.b = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r5.collect(r6, r0) == r1) goto L27;
         */
        @Override // p002ab.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
            a aVar;
            n nVar;
            c<T> cVar;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i = aVar.k;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.k = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.j;
            Object objF = Da.b.f();
            int i2 = aVar.k;
            if (i2 != 0) {
                if (i2 == 1) {
                    nVar = (n) aVar.o;
                    eVar = (e) aVar.n;
                    cVar = (c) aVar.m;
                    try {
                        s.b(obj);
                        nVar.releaseIntercepted();
                        d dVar = cVar.b;
                        aVar.m = null;
                        aVar.n = null;
                        aVar.o = null;
                        aVar.k = 2;
                    } catch (Throwable th) {
                        th = th;
                        nVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.a;
            }
            s.b(obj);
            n nVar2 = new n(eVar, aVar.getContext());
            try {
                p pVar = this.a;
                aVar.m = this;
                aVar.n = eVar;
                aVar.o = nVar2;
                aVar.k = 1;
                r.c(6);
                Object objInvoke = pVar.invoke(nVar2, aVar);
                r.c(7);
                if (objInvoke != objF) {
                    cVar = this;
                    nVar = nVar2;
                    nVar.releaseIntercepted();
                    d dVar2 = cVar.b;
                    aVar.m = null;
                    aVar.n = null;
                    aVar.o = null;
                    aVar.k = 2;
                }
                return objF;
            } catch (Throwable th2) {
                th = th2;
                nVar = nVar2;
                nVar.releaseIntercepted();
                throw th;
            }
        }
    }

    public static final void b(e<?> eVar) {
        if (eVar instanceof C) {
            throw ((C) eVar).e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object c(e<? super T> eVar, q<? super e<? super T>, ? super Throwable, ? super e<? super G>, ? extends Object> qVar, Throwable th, e<? super G> eVar2) {
        a aVar;
        if (eVar2 instanceof a) {
            aVar = (a) eVar2;
            int i = aVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.l = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.k;
        Object objF = Da.b.f();
        int i2 = aVar.l;
        try {
            if (i2 == 0) {
                s.b(obj);
                aVar.j = th;
                aVar.l = 1;
                if (qVar.invoke(eVar, th, aVar) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.j;
                s.b(obj);
            }
            return G.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                C1965e.a(th2, th);
            }
            throw th2;
        }
    }

    public static final <T> d<T> d(d<? extends T> dVar, q<? super e<? super T>, ? super Throwable, ? super e<? super G>, ? extends Object> qVar) {
        return new b(dVar, qVar);
    }

    public static final <T> d<T> e(d<? extends T> dVar, p<? super e<? super T>, ? super e<? super G>, ? extends Object> pVar) {
        return new c(pVar, dVar);
    }
}
