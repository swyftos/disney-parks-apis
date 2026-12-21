package W7;

import Ca.e;
import Ka.p;
import Xa.C2047f;
import Xa.C2057k;
import Xa.K;
import Xa.L;
import Xa.M;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: ParallelTaskRunner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00062\"\u0010\u000b\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u0007H\u0096@¢\u0006\u0004\b\f\u0010\rJ`\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f0\u0007\"\u0004\b\u0000\u0010\u00062\"\u0010\u000b\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b0\u00072\u0016\u0010\u0011\u001a\u0012\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0004\u0012\u00020\u00100\bH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LW7/b;", "LW7/d;", "LXa/K;", "dispatcher", "<init>", "(LXa/K;)V", "T", "", "Lkotlin/Function1;", "LCa/e;", "", "tasks", "b", "(Ljava/util/List;LCa/e;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lza/G;", "onException", "a", "(Ljava/util/List;LKa/l;LCa/e;)Ljava/lang/Object;", "LXa/K;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final K dispatcher;

    /* JADX INFO: compiled from: ParallelTaskRunner.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.CoroutineParallelTaskRunner", f = "ParallelTaskRunner.kt", l = {74}, m = "runAll")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a<T> extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f12757j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f12759l;

        a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f12757j = obj;
            this.f12759l |= Integer.MIN_VALUE;
            return b.this.b(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: W7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParallelTaskRunner.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.CoroutineParallelTaskRunner$runAll$results$1", f = "ParallelTaskRunner.kt", l = {85}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LXa/L;", "", "Lza/r;", "<anonymous>", "(LXa/L;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    static final class C0148b<T> extends l implements p<L, e<? super List<? extends r<? extends T>>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12760j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f12761k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<Ka.l<e<? super T>, Object>> f12762l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b f12763m;

        /* JADX INFO: renamed from: W7.b$b$a */
        /* JADX INFO: compiled from: ParallelTaskRunner.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.CoroutineParallelTaskRunner$runAll$results$1$1$1", f = "ParallelTaskRunner.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LXa/L;", "Lza/r;", "<anonymous>", "(LXa/L;)Lza/r;"}, k = 3, mv = {2, 1, 0})
        static final class a extends l implements p<L, e<? super r<? extends T>>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f12764j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Ka.l<e<? super T>, Object> f12765k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Ka.l<? super e<? super T>, ? extends Object> lVar, e<? super a> eVar) {
                super(2, eVar);
                this.f12765k = lVar;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.f12765k, eVar);
            }

            @Override // Ka.p
            public final Object invoke(L l10, e<? super r<? extends T>> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objB;
                Object objF = Da.b.f();
                int i10 = this.f12764j;
                try {
                    if (i10 == 0) {
                        s.b(obj);
                        r.Companion companion = r.INSTANCE;
                        Ka.l<e<? super T>, Object> lVar = this.f12765k;
                        this.f12764j = 1;
                        obj = lVar.invoke(this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        s.b(obj);
                    }
                    objB = r.b(obj);
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    r.Companion companion2 = r.INSTANCE;
                    objB = r.b(s.a(e11));
                }
                return r.a(objB);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0148b(List<? extends Ka.l<? super e<? super T>, ? extends Object>> list, b bVar, e<? super C0148b> eVar) {
            super(2, eVar);
            this.f12762l = list;
            this.f12763m = bVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            C0148b c0148b = new C0148b(this.f12762l, this.f12763m, eVar);
            c0148b.f12761k = obj;
            return c0148b;
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super List<? extends r<? extends T>>> eVar) {
            return ((C0148b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f12760j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            L l10 = (L) this.f12761k;
            List<Ka.l<e<? super T>, Object>> list = this.f12762l;
            b bVar = this.f12763m;
            ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C2057k.b(l10, bVar.dispatcher, null, new a((Ka.l) it.next(), null), 2, null));
            }
            this.f12760j = 1;
            Object objA = C2047f.a(arrayList, this);
            return objA == objF ? objF : objA;
        }
    }

    /* JADX INFO: compiled from: ParallelTaskRunner.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.CoroutineParallelTaskRunner$runAllIgnoreException$2", f = "ParallelTaskRunner.kt", l = {113}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LXa/L;", "", "Ljava/lang/Exception;", "<anonymous>", "(LXa/L;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements p<L, e<? super List<? extends Exception>>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12766j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f12767k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ List<Ka.l<e<? super T>, Object>> f12768l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ b f12769m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Ka.l<Exception, G> f12770n;

        /* JADX INFO: compiled from: ParallelTaskRunner.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.domain.loading.coroutines.CoroutineParallelTaskRunner$runAllIgnoreException$2$1$1", f = "ParallelTaskRunner.kt", l = {101}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Ljava/lang/Exception;", "<anonymous>", "(LXa/L;)Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0})
        static final class a extends l implements p<L, e<? super Exception>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f12771j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Ka.l<e<? super T>, Object> f12772k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Ka.l<Exception, G> f12773l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Ka.l<? super e<? super T>, ? extends Object> lVar, Ka.l<? super Exception, G> lVar2, e<? super a> eVar) {
                super(2, eVar);
                this.f12772k = lVar;
                this.f12773l = lVar2;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(Object obj, e<?> eVar) {
                return new a(this.f12772k, this.f12773l, eVar);
            }

            @Override // Ka.p
            public final Object invoke(L l10, e<? super Exception> eVar) {
                return ((a) create(l10, eVar)).invokeSuspend(G.f62060a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to W7.b$c$a for r3v7 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // p144kotlin.coroutines.jvm.internal.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = Da.b.f()
                    int r1 = r3.f12771j
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    p337za.s.b(r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L36
                    goto L27
                Lf:
                    r4 = move-exception
                    goto L29
                L11:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L19:
                    p337za.s.b(r4)
                    Ka.l<Ca.e<? super T>, java.lang.Object> r4 = r3.f12772k     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L36
                    r3.f12771j = r2     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L36
                    java.lang.Object r3 = r4.invoke(r3)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L36
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    r3 = 0
                    return r3
                L29:
                    boolean r0 = jp.tokyodisneyresort.portalapp.utils.Q.i(r4)
                    if (r0 != 0) goto L35
                    Ka.l<java.lang.Exception, za.G> r3 = r3.f12773l
                    r3.invoke(r4)
                    return r4
                L35:
                    throw r4
                L36:
                    r3 = move-exception
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: W7.b.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(List<? extends Ka.l<? super e<? super T>, ? extends Object>> list, b bVar, Ka.l<? super Exception, G> lVar, e<? super c> eVar) {
            super(2, eVar);
            this.f12768l = list;
            this.f12769m = bVar;
            this.f12770n = lVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            c cVar = new c(this.f12768l, this.f12769m, this.f12770n, eVar);
            cVar.f12767k = obj;
            return cVar;
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super List<? extends Exception>> eVar) {
            return ((c) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = Da.b.f();
            int i10 = this.f12766j;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return obj;
            }
            s.b(obj);
            L l10 = (L) this.f12767k;
            Collection collection = this.f12768l;
            b bVar = this.f12769m;
            Ka.l<Exception, G> lVar = this.f12770n;
            ArrayList arrayList = new ArrayList(C4423q.v(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(C2057k.b(l10, bVar.dispatcher, null, new a((Ka.l) it.next(), lVar, null), 2, null));
            }
            this.f12766j = 1;
            Object objA = C2047f.a(arrayList, this);
            return objA == objF ? objF : objA;
        }
    }

    public b(K dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    @Override // W7.d
    public <T> Object a(List<? extends Ka.l<? super e<? super T>, ? extends Object>> list, Ka.l<? super Exception, G> lVar, e<? super List<? extends Exception>> eVar) {
        return M.b(new c(list, this, lVar, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // W7.d
    public <T> Object b(List<? extends Ka.l<? super e<? super T>, ? extends Object>> list, e<? super List<? extends T>> eVar) throws Throwable {
        a aVar;
        Throwable thE;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f12759l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f12759l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objB = aVar.f12757j;
        Object objF = Da.b.f();
        int i11 = aVar.f12759l;
        r rVar = null;
        if (i11 == 0) {
            s.b(objB);
            C0148b c0148b = new C0148b(list, this, null);
            aVar.f12759l = 1;
            objB = M.b(c0148b, aVar);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objB);
        }
        List list2 = (List) objB;
        for (T t10 : list2) {
            if (r.g(((r) t10).getValue())) {
                rVar = t10;
                break;
            }
        }
        r rVar2 = rVar;
        if (rVar2 != null && (thE = r.e(rVar2.getValue())) != null) {
            throw thE;
        }
        ArrayList arrayList = new ArrayList(C4423q.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Object value = ((r) it.next()).getValue();
            s.b(value);
            arrayList.add(value);
        }
        return arrayList;
    }
}
