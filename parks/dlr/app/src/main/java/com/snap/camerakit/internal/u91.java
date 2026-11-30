package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u91 {
    public final Object[] a;
    public Object[] b;
    public int c;

    public u91() {
        Object[] objArr = new Object[5];
        this.a = objArr;
        this.b = objArr;
    }

    public final void a(wz0 wz0Var) {
        Object obj;
        for (Object[] objArr = this.a; objArr != null; objArr = objArr[4]) {
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (wz0Var.b(obj)) {
                    return;
                }
            }
        }
    }

    public final void b(Object obj) {
        int i = this.c;
        if (i == 4) {
            Object[] objArr = new Object[5];
            this.b[4] = objArr;
            this.b = objArr;
            i = 0;
        }
        this.b[i] = obj;
        this.c = i + 1;
    }

    public final boolean c(pi0 pi0Var) {
        Object obj;
        Object[] objArr = this.a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i = 0; i < 4 && (obj = objArr[i]) != null; i++) {
                if (obj == l.COMPLETE) {
                    pi0Var.a();
                    return true;
                }
                if (obj instanceof ps5) {
                    pi0Var.a(((ps5) obj).a);
                    return true;
                }
                if (obj instanceof q26) {
                    pi0Var.d(((q26) obj).a);
                } else {
                    pi0Var.a(obj);
                }
            }
            objArr = objArr[4];
        }
    }
}
