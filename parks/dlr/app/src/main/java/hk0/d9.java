package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum d9 implements p4 {
    DISPOSED;

    public static void a(AtomicReference atomicReference) {
        p4 p4Var;
        p4 p4Var2 = (p4) atomicReference.get();
        d9 d9Var = DISPOSED;
        if (p4Var2 == d9Var || (p4Var = (p4) atomicReference.getAndSet(d9Var)) == d9Var || p4Var == null) {
            return;
        }
        p4Var.b();
    }

    @Override // hk0.p4
    public final void b() {
    }

    public static boolean a(p4 p4Var) {
        return p4Var == DISPOSED;
    }

    public static boolean b(AtomicReference atomicReference, p4 p4Var) {
        Objects.requireNonNull(p4Var, "d is null");
        if (a0.d1.a(atomicReference, (Object) null, p4Var)) {
            return true;
        }
        p4Var.b();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        w.f(new b5("Disposable already set!"));
        return false;
    }

    public static boolean a(AtomicReference atomicReference, p4 p4Var) {
        p4 p4Var2;
        do {
            p4Var2 = (p4) atomicReference.get();
            if (p4Var2 == DISPOSED) {
                if (p4Var == null) {
                    return false;
                }
                p4Var.b();
                return false;
            }
        } while (!a0.d1.a(atomicReference, p4Var2, p4Var));
        return true;
    }

    public static boolean a(p4 p4Var, p4 p4Var2) {
        if (p4Var2 == null) {
            w.f(new NullPointerException("next is null"));
            return false;
        }
        if (p4Var == null) {
            return true;
        }
        p4Var2.b();
        w.f(new b5("Disposable already set!"));
        return false;
    }
}
