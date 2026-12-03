package gc;

import Tb.f;
import ac.g;
import fc.d;
import fc.e;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a {
    private static final AtomicReference<a> d = new AtomicReference<>();
    private final f a;
    private final f b;
    private final f c;

    private a() {
        e eVarE = d.b().e();
        f fVarG = eVarE.g();
        if (fVarG != null) {
            this.a = fVarG;
        } else {
            this.a = e.a();
        }
        f fVarI = eVarE.i();
        if (fVarI != null) {
            this.b = fVarI;
        } else {
            this.b = e.c();
        }
        f fVarJ = eVarE.j();
        if (fVarJ != null) {
            this.c = fVarJ;
        } else {
            this.c = e.e();
        }
    }

    public static f a() {
        return b().a;
    }

    private static a b() {
        while (true) {
            AtomicReference<a> atomicReference = d;
            a aVar = atomicReference.get();
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            if (O.d.a(atomicReference, (Object) null, aVar2)) {
                return aVar2;
            }
            aVar2.d();
        }
    }

    public static f c() {
        return b().b;
    }

    synchronized void d() {
        try {
            Object obj = this.a;
            if (obj instanceof g) {
                ((g) obj).shutdown();
            }
            Object obj2 = this.b;
            if (obj2 instanceof g) {
                ((g) obj2).shutdown();
            }
            Object obj3 = this.c;
            if (obj3 instanceof g) {
                ((g) obj3).shutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
