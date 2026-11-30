package wm0;

import androidx.camera.view.i;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public enum b implements tm0.b {
    DISPOSED;

    public static boolean dispose(AtomicReference<tm0.b> atomicReference) {
        tm0.b andSet;
        tm0.b bVar = atomicReference.get();
        b bVar2 = DISPOSED;
        if (bVar == bVar2 || (andSet = atomicReference.getAndSet(bVar2)) == bVar2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(tm0.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean replace(AtomicReference<tm0.b> atomicReference, tm0.b bVar) {
        tm0.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!i.a(atomicReference, bVar2, bVar));
        return true;
    }

    public static void reportDisposableSet() {
        dn0.a.l(new um0.d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<tm0.b> atomicReference, tm0.b bVar) {
        tm0.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!i.a(atomicReference, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<tm0.b> atomicReference, tm0.b bVar) {
        xm0.b.c(bVar, "d is null");
        if (i.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<tm0.b> atomicReference, tm0.b bVar) {
        if (i.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }

    public static boolean validate(tm0.b bVar, tm0.b bVar2) {
        if (bVar2 == null) {
            dn0.a.l(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        reportDisposableSet();
        return false;
    }

    public boolean isDisposed() {
        return true;
    }

    @Override // tm0.b
    public void dispose() {
    }
}
