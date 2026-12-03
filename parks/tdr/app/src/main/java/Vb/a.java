package Vb;

import O.d;
import Tb.f;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a {
    private static final AtomicReference<a> b = new AtomicReference<>();
    private final f a;

    private a() {
        f fVarB = Ub.a.a().b().b();
        if (fVarB != null) {
            this.a = fVarB;
        } else {
            this.a = new b(Looper.getMainLooper());
        }
    }

    private static a a() {
        AtomicReference<a> atomicReference;
        a aVar;
        do {
            atomicReference = b;
            a aVar2 = atomicReference.get();
            if (aVar2 != null) {
                return aVar2;
            }
            aVar = new a();
        } while (!d.a(atomicReference, (Object) null, aVar));
        return aVar;
    }

    public static f b() {
        return a().a;
    }
}
