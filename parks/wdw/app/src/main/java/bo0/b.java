package bo0;

import a0.d1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public enum b implements yn0.b {
    DISPOSED;

    public static boolean dispose(AtomicReference<yn0.b> atomicReference) {
        yn0.b andSet;
        yn0.b bVar = atomicReference.get();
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

    public static boolean isDisposed(yn0.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean replace(AtomicReference<yn0.b> atomicReference, yn0.b bVar) {
        yn0.b bVar2;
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
        io0.a.l(new zn0.d("Disposable already set!"));
    }

    public static boolean set(AtomicReference<yn0.b> atomicReference, yn0.b bVar) {
        yn0.b bVar2;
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

    public static boolean setOnce(AtomicReference<yn0.b> atomicReference, yn0.b bVar) {
        co0.b.c(bVar, "d is null");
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

    public static boolean trySet(AtomicReference<yn0.b> atomicReference, yn0.b bVar) {
        if (d1.a(atomicReference, (Object) null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }

    public static boolean validate(yn0.b bVar, yn0.b bVar2) {
        if (bVar2 == null) {
            io0.a.l(new NullPointerException("next is null"));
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

    @Override // yn0.b
    public void dispose() {
    }
}
