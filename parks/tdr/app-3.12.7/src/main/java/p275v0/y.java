package p275v0;

import Da.b;
import Xa.C2086z;
import Xa.InterfaceC2082x;
import p091gb.g;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¤@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lv0/y;", "", "<init>", "()V", "Lza/G;", "b", "(LCa/e;)Ljava/lang/Object;", "a", "c", "Lgb/a;", "Lgb/a;", "runMutex", "LXa/x;", "LXa/x;", "didRun", "datastore-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p091gb.a runMutex = g.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2082x<G> didRun = C2086z.b(null, 1, null);

    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @f(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {544, 497}, m = "runIfNeeded")
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f57061j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f57062k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f57063l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f57065n;

        a(Ca.e<? super a> eVar) {
            super(eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f57063l = obj;
            this.f57065n |= Integer.MIN_VALUE;
            return y.this.c(this);
        }
    }

    public final Object a(Ca.e<? super G> eVar) {
        Object objL0 = this.didRun.L0(eVar);
        return objL0 == b.f() ? objL0 : G.f62060a;
    }

    protected abstract Object b(Ca.e<? super G> eVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Ca.e<? super G> eVar) throws Throwable {
        a aVar;
        p091gb.a aVar2;
        Throwable th;
        p091gb.a aVar3;
        y yVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f57065n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57065n = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f57063l;
        Object objF = b.f();
        int i11 = aVar.f57065n;
        try {
            if (i11 == 0) {
                s.b(obj);
                if (this.didRun.h()) {
                    return G.f62060a;
                }
                aVar2 = this.runMutex;
                aVar.f57061j = this;
                aVar.f57062k = aVar2;
                aVar.f57065n = 1;
                if (aVar2.d(null, aVar) != objF) {
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (p091gb.a) aVar.f57062k;
                yVar = (y) aVar.f57061j;
                try {
                    s.b(obj);
                    InterfaceC2082x<G> interfaceC2082x = yVar.didRun;
                    G g10 = G.f62060a;
                    interfaceC2082x.X(g10);
                    aVar3.g(null);
                    return g10;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3.g(null);
                    throw th;
                }
            }
            p091gb.a aVar4 = (p091gb.a) aVar.f57062k;
            y yVar2 = (y) aVar.f57061j;
            s.b(obj);
            aVar2 = aVar4;
            this = yVar2;
            if (this.didRun.h()) {
                G g11 = G.f62060a;
                aVar2.g(null);
                return g11;
            }
            aVar.f57061j = this;
            aVar.f57062k = aVar2;
            aVar.f57065n = 2;
            if (this.b(aVar) != objF) {
                yVar = this;
                aVar3 = aVar2;
                InterfaceC2082x<G> interfaceC2082x2 = yVar.didRun;
                G g12 = G.f62060a;
                interfaceC2082x2.X(g12);
                aVar3.g(null);
                return g12;
            }
            return objF;
        } catch (Throwable th3) {
            p091gb.a aVar5 = aVar2;
            th = th3;
            aVar3 = aVar5;
            aVar3.g(null);
            throw th;
        }
    }
}
