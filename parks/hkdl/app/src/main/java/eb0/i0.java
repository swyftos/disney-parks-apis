package eb0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class i0 {
    private static final AtomicReference a = new AtomicReference(null);

    static h0 a() {
        return (h0) a.get();
    }

    public static void b(h0 h0Var) {
        AtomicReference atomicReference = a;
        while (!androidx.camera.view.i.a(atomicReference, (Object) null, h0Var) && atomicReference.get() == null) {
        }
    }
}
