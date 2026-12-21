package p012ab;

import Ca.e;
import Ka.p;
import Ka.q;
import p026bb.n;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.r;
import p337za.C5826e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\u001aM\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\u0010\u0007\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000120\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0011\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000320\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lab/d;", "Lkotlin/Function2;", "Lab/e;", "LCa/e;", "Lza/G;", "", "action", "e", "(Lab/d;LKa/p;)Lab/d;", "Lkotlin/Function3;", "", "d", "(Lab/d;LKa/q;)Lab/d;", "b", "(Lab/e;)V", "cause", "c", "(Lab/e;LKa/q;Ljava/lang/Throwable;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class k {

    /* JADX INFO: compiled from: Emitters.kt */
    @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {212}, m = "invokeSafely$FlowKt__EmittersKt")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a<T> extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14858j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f14859k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f14860l;

        a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14859k = obj;
            this.f14860l |= Integer.MIN_VALUE;
            return k.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/k$b", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f14861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f14862b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {110, 117, 124}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a extends d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            /* synthetic */ Object f14863j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f14864k;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f14866m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f14867n;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f14863j = obj;
                this.f14864k |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(d dVar, q qVar) {
            this.f14861a = dVar;
            this.f14862b = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p012ab.d
        public Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
            a aVar;
            n nVar;
            n nVar2;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f14864k;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f14864k = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f14863j;
            Object objF = Da.b.f();
            int i11 = aVar.f14864k;
            try {
                try {
                    if (i11 == 0) {
                        s.b(obj);
                        d dVar = this.f14861a;
                        aVar.f14866m = this;
                        aVar.f14867n = eVar;
                        aVar.f14864k = 1;
                        if (dVar.collect(eVar, aVar) != objF) {
                        }
                        return objF;
                    }
                    if (i11 != 1) {
                        if (i11 == 2) {
                            Throwable th = (Throwable) aVar.f14866m;
                            s.b(obj);
                            throw th;
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        nVar2 = (n) aVar.f14866m;
                        try {
                            s.b(obj);
                            nVar2.releaseIntercepted();
                            return G.f62060a;
                        } catch (Throwable th2) {
                            th = th2;
                            nVar2.releaseIntercepted();
                            throw th;
                        }
                    }
                    eVar = (e) aVar.f14867n;
                    this = (b) aVar.f14866m;
                    s.b(obj);
                    q qVar = this.f14862b;
                    aVar.f14866m = nVar;
                    aVar.f14867n = null;
                    aVar.f14864k = 3;
                    r.c(6);
                    Object objInvoke = qVar.invoke(nVar, null, aVar);
                    r.c(7);
                    if (objInvoke != objF) {
                        nVar2 = nVar;
                        nVar2.releaseIntercepted();
                        return G.f62060a;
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
                C c10 = new C(th4);
                q qVar2 = bVar.f14862b;
                aVar.f14866m = th4;
                aVar.f14867n = null;
                aVar.f14864k = 2;
                if (k.c(c10, qVar2, th4, aVar) != objF) {
                    throw th4;
                }
            }
            return objF;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ab/k$c", "Lab/d;", "Lab/e;", "collector", "Lza/G;", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f14868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f14869b;

        @f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {112, 116}, m = "collect")
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a extends d {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            /* synthetic */ Object f14870j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            int f14871k;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            Object f14873m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            Object f14874n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            Object f14875o;

            public a(e eVar) {
                super(eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f14870j = obj;
                this.f14871k |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(p pVar, d dVar) {
            this.f14868a = pVar;
            this.f14869b = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r5.collect(r6, r0) == r1) goto L27;
         */
        @Override // p012ab.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(e<? super T> eVar, e<? super G> eVar2) throws Throwable {
            a aVar;
            n nVar;
            c<T> cVar;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f14871k;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f14871k = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f14870j;
            Object objF = Da.b.f();
            int i11 = aVar.f14871k;
            if (i11 != 0) {
                if (i11 == 1) {
                    nVar = (n) aVar.f14875o;
                    eVar = (e) aVar.f14874n;
                    cVar = (c) aVar.f14873m;
                    try {
                        s.b(obj);
                        nVar.releaseIntercepted();
                        d dVar = cVar.f14869b;
                        aVar.f14873m = null;
                        aVar.f14874n = null;
                        aVar.f14875o = null;
                        aVar.f14871k = 2;
                    } catch (Throwable th) {
                        th = th;
                        nVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.f62060a;
            }
            s.b(obj);
            n nVar2 = new n(eVar, aVar.getContext());
            try {
                p pVar = this.f14868a;
                aVar.f14873m = this;
                aVar.f14874n = eVar;
                aVar.f14875o = nVar2;
                aVar.f14871k = 1;
                r.c(6);
                Object objInvoke = pVar.invoke(nVar2, aVar);
                r.c(7);
                if (objInvoke != objF) {
                    cVar = this;
                    nVar = nVar2;
                    nVar.releaseIntercepted();
                    d dVar2 = cVar.f14869b;
                    aVar.f14873m = null;
                    aVar.f14874n = null;
                    aVar.f14875o = null;
                    aVar.f14871k = 2;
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
            int i10 = aVar.f14860l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f14860l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.f14859k;
        Object objF = Da.b.f();
        int i11 = aVar.f14860l;
        try {
            if (i11 == 0) {
                s.b(obj);
                aVar.f14858j = th;
                aVar.f14860l = 1;
                if (qVar.invoke(eVar, th, aVar) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f14858j;
                s.b(obj);
            }
            return G.f62060a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                C5826e.a(th2, th);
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
