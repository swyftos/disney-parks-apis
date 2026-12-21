package p275v0;

import Ka.p;
import p012ab.d;
import p091gb.g;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: SingleProcessCoordinator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lv0/B;", "Lv0/s;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "T", "Lkotlin/Function1;", "LCa/e;", "", "block", "c", "(LKa/l;LCa/e;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "e", "(LKa/p;LCa/e;)Ljava/lang/Object;", "", "a", "(LCa/e;)Ljava/lang/Object;", "d", "Ljava/lang/String;", "Lgb/a;", "b", "Lgb/a;", "mutex", "Lv0/b;", "Lv0/b;", "version", "Lab/d;", "Lza/G;", "Lab/d;", "()Lab/d;", "updateNotifications", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class B implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String filePath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p091gb.a mutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C5342b version;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d<G> updateNotifications;

    /* JADX INFO: compiled from: SingleProcessCoordinator.kt */
    @f(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {66, 41}, m = "lock")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a<T> extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f56819k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f56820l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f56822n;

        a(Ca.e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56820l = obj;
            this.f56822n |= Integer.MIN_VALUE;
            return B.this.c(null, this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessCoordinator.kt */
    @f(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", l = {50}, m = "tryLock")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class b<T> extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f56823j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f56824k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f56825l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f56827n;

        b(Ca.e<? super b> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f56825l = obj;
            this.f56827n |= Integer.MIN_VALUE;
            return B.this.e(null, this);
        }
    }

    /* JADX INFO: compiled from: SingleProcessCoordinator.kt */
    @f(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lab/e;", "Lza/G;", "<anonymous>", "(Lab/e;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class c extends l implements p<p012ab.e<? super G>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f56828j;

        c(Ca.e<? super c> eVar) {
            super(2, eVar);
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p012ab.e<? super G> eVar, Ca.e<? super G> eVar2) {
            return ((c) create(eVar, eVar2)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            return new c(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f56828j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return G.f62060a;
        }
    }

    public B(String filePath) {
        C4448t.f(filePath, "filePath");
        this.filePath = filePath;
        this.mutex = g.b(false, 1, null);
        this.version = new C5342b(0);
        this.updateNotifications = p012ab.f.m(new c(null));
    }

    @Override // p275v0.s
    public Object a(Ca.e<? super Integer> eVar) {
        return p144kotlin.coroutines.jvm.internal.b.b(this.version.b());
    }

    @Override // p275v0.s
    public d<G> b() {
        return this.updateNotifications;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [v0.B] */
    /* JADX WARN: Type inference failed for: r6v1, types: [gb.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4, types: [gb.a] */
    @Override // p275v0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object c(Ka.l<? super Ca.e<? super T>, ? extends Object> lVar, Ca.e<? super T> eVar) {
        a aVar;
        p091gb.a aVar2;
        p091gb.a aVar3;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f56822n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f56822n = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objInvoke = aVar.f56820l;
        Object objF = Da.b.f();
        int i11 = aVar.f56822n;
        try {
            if (i11 == 0) {
                s.b(objInvoke);
                aVar2 = this.mutex;
                aVar.f56818j = lVar;
                aVar.f56819k = aVar2;
                aVar.f56822n = 1;
                if (aVar2.d(null, aVar) != objF) {
                }
                aVar3 = aVar2;
                return objF;
            }
            if (i11 == 1) {
                p091gb.a aVar4 = (p091gb.a) aVar.f56819k;
                lVar = (Ka.l) aVar.f56818j;
                s.b(objInvoke);
                aVar3 = aVar4;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p091gb.a aVar5 = (p091gb.a) aVar.f56818j;
                s.b(objInvoke);
                this = aVar5;
            }
            this.g(null);
            return objInvoke;
            aVar3 = aVar2;
            aVar.f56818j = aVar3;
            aVar.f56819k = null;
            aVar.f56822n = 2;
            objInvoke = lVar.invoke(aVar);
            this = aVar3;
        } catch (Throwable th) {
            this.g(null);
            throw th;
        }
    }

    @Override // p275v0.s
    public Object d(Ca.e<? super Integer> eVar) {
        return p144kotlin.coroutines.jvm.internal.b.b(this.version.d());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p275v0.s
    public <T> Object e(p<? super Boolean, ? super Ca.e<? super T>, ? extends Object> pVar, Ca.e<? super T> eVar) throws Throwable {
        b bVar;
        p091gb.a aVar;
        boolean z10;
        Throwable th;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f56827n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f56827n = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f56825l;
        Object objF = Da.b.f();
        int i11 = bVar.f56827n;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = bVar.f56824k;
            aVar = (p091gb.a) bVar.f56823j;
            try {
                s.b(obj);
                if (z10) {
                    aVar.g(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    aVar.g(null);
                }
                throw th;
            }
        }
        s.b(obj);
        p091gb.a aVar2 = this.mutex;
        boolean zE = aVar2.e(null);
        try {
            Boolean boolA = p144kotlin.coroutines.jvm.internal.b.a(zE);
            bVar.f56823j = aVar2;
            bVar.f56824k = zE;
            bVar.f56827n = 1;
            Object objInvoke = pVar.invoke(boolA, bVar);
            if (objInvoke == objF) {
                return objF;
            }
            aVar = aVar2;
            z10 = zE;
            obj = objInvoke;
            if (z10) {
                aVar.g(null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            z10 = zE;
            th = th3;
            if (z10) {
                aVar.g(null);
            }
            throw th;
        }
    }
}
