package Vb;

import O.d;
import Tb.f;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference<a> f12398b = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12399a;

    private a() {
        f fVarB = Ub.a.a().b().b();
        if (fVarB != null) {
            this.f12399a = fVarB;
        } else {
            this.f12399a = new b(Looper.getMainLooper());
        }
    }

    private static a a() {
        AtomicReference<a> atomicReference;
        a aVar;
        do {
            atomicReference = f12398b;
            a aVar2 = atomicReference.get();
            if (aVar2 != null) {
                return aVar2;
            }
            aVar = new a();
        } while (!d.a(atomicReference, null, aVar));
        return aVar;
    }

    public static f b() {
        return a().f12399a;
    }
}
