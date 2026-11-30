package lm0;

import a0.d1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum b implements im0.b {
    DISPOSED;

    public static boolean dispose(AtomicReference<im0.b> atomicReference) {
        im0.b andSet;
        im0.b bVar = atomicReference.get();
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

    public static boolean isDisposed(im0.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean replace(AtomicReference<im0.b> atomicReference, im0.b bVar) {
        im0.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!d1.a(atomicReference, bVar2, bVar));
        return true;
    }

    public static void reportDisposableSet() {
        sm0.a.l(new jm0.d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<im0.b> atomicReference, im0.b bVar) {
        im0.b bVar2;
        do {
            bVar2 = atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!d1.a(atomicReference, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<im0.b> atomicReference, im0.b bVar) {
        mm0.b.c(bVar, "d is null");
        if (d1.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean trySet(AtomicReference<im0.b> atomicReference, im0.b bVar) {
        if (d1.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }

    public static boolean validate(im0.b bVar, im0.b bVar2) {
        if (bVar2 == null) {
            sm0.a.l(new NullPointerException("next is null"));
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

    @Override // im0.b
    public void dispose() {
    }
}
