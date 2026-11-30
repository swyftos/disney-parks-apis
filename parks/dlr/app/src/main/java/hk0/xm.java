package hk0;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xm extends AtomicReference {
    public final void a(fq0.b bVar) {
        cb cbVar = cc.a;
        Throwable th = (Throwable) get();
        cb cbVar2 = cc.a;
        if (th != cbVar2) {
            th = (Throwable) getAndSet(cbVar2);
        }
        if (th == null) {
            bVar.onComplete();
        } else if (th != cbVar2) {
            bVar.onError(th);
        }
    }

    public final void b(ck ckVar) {
        cb cbVar = cc.a;
        Throwable th = (Throwable) get();
        cb cbVar2 = cc.a;
        if (th != cbVar2) {
            th = (Throwable) getAndSet(cbVar2);
        }
        if (th == null) {
            ckVar.onComplete();
        } else if (th != cbVar2) {
            ckVar.onError(th);
        }
    }

    public final boolean c(Throwable th) {
        Throwable th2;
        cb cbVar = cc.a;
        do {
            th2 = (Throwable) get();
            if (th2 == cc.a) {
                return false;
            }
        } while (!a0.d1.a(this, th2, th2 == null ? th : new e8(Arrays.asList(th2, th))));
        return true;
    }

    public final boolean d(Throwable th) {
        if (c(th)) {
            return true;
        }
        w.f(th);
        return false;
    }
}
