package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r8 extends sn {
    public static final r7[] c = new r7[0];
    public static final r7[] d = new r7[0];
    public final AtomicReference a = new AtomicReference(d);
    public Throwable b;

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (this.a.get() == c) {
            p4Var.b();
        }
    }

    @Override // hk0.qo
    public final void n(rm rmVar) {
        r7[] r7VarArr;
        r7[] r7VarArr2;
        r7 r7Var = new r7(rmVar, this);
        rmVar.a(r7Var);
        do {
            r7VarArr = (r7[]) this.a.get();
            if (r7VarArr == c) {
                Throwable th = this.b;
                if (th != null) {
                    rmVar.onError(th);
                    return;
                } else {
                    rmVar.onComplete();
                    return;
                }
            }
            int length = r7VarArr.length;
            r7VarArr2 = new r7[length + 1];
            System.arraycopy(r7VarArr, 0, r7VarArr2, 0, length);
            r7VarArr2[length] = r7Var;
        } while (!a0.d1.a(this.a, r7VarArr, r7VarArr2));
        if (r7Var.get()) {
            p(r7Var);
        }
    }

    @Override // hk0.rm
    public final void onComplete() {
        Object obj = this.a.get();
        Object obj2 = c;
        if (obj == obj2) {
            return;
        }
        r7[] r7VarArr = (r7[]) this.a.getAndSet(obj2);
        for (r7 r7Var : r7VarArr) {
            if (!r7Var.get()) {
                r7Var.a.onComplete();
            }
        }
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        cc.a(th, "onError called with a null Throwable.");
        Object obj = this.a.get();
        Object obj2 = c;
        if (obj == obj2) {
            w.f(th);
            return;
        }
        this.b = th;
        r7[] r7VarArr = (r7[]) this.a.getAndSet(obj2);
        for (r7 r7Var : r7VarArr) {
            if (r7Var.get()) {
                w.f(th);
            } else {
                r7Var.a.onError(th);
            }
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        cc.a(obj, "onNext called with a null value.");
        for (r7 r7Var : (r7[]) this.a.get()) {
            if (!r7Var.get()) {
                r7Var.a.onNext(obj);
            }
        }
    }

    public final void p(r7 r7Var) {
        r7[] r7VarArr;
        r7[] r7VarArr2;
        do {
            r7VarArr = (r7[]) this.a.get();
            if (r7VarArr == c || r7VarArr == d) {
                return;
            }
            int length = r7VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (r7VarArr[i] == r7Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                r7VarArr2 = d;
            } else {
                r7[] r7VarArr3 = new r7[length - 1];
                System.arraycopy(r7VarArr, 0, r7VarArr3, 0, i);
                System.arraycopy(r7VarArr, i + 1, r7VarArr3, i, (length - i) - 1);
                r7VarArr2 = r7VarArr3;
            }
        } while (!a0.d1.a(this.a, r7VarArr, r7VarArr2));
    }
}
