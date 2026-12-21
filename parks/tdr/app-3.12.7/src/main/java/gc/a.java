package gc;

import Tb.f;
import ac.g;
import fc.d;
import fc.e;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReference<a> f33827d = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f33828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f33829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f33830c;

    private a() {
        e eVarE = d.b().e();
        f fVarG = eVarE.g();
        if (fVarG != null) {
            this.f33828a = fVarG;
        } else {
            this.f33828a = e.a();
        }
        f fVarI = eVarE.i();
        if (fVarI != null) {
            this.f33829b = fVarI;
        } else {
            this.f33829b = e.c();
        }
        f fVarJ = eVarE.j();
        if (fVarJ != null) {
            this.f33830c = fVarJ;
        } else {
            this.f33830c = e.e();
        }
    }

    public static f a() {
        return b().f33828a;
    }

    private static a b() {
        while (true) {
            AtomicReference<a> atomicReference = f33827d;
            a aVar = atomicReference.get();
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            if (O.d.a(atomicReference, null, aVar2)) {
                return aVar2;
            }
            aVar2.d();
        }
    }

    public static f c() {
        return b().f33829b;
    }

    synchronized void d() {
        try {
            Object obj = this.f33828a;
            if (obj instanceof g) {
                ((g) obj).shutdown();
            }
            Object obj2 = this.f33829b;
            if (obj2 instanceof g) {
                ((g) obj2).shutdown();
            }
            Object obj3 = this.f33830c;
            if (obj3 instanceof g) {
                ((g) obj3).shutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
