package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vv extends cg0 {
    public final o91 d;

    public vv(o91 o91Var, Object[] objArr) {
        super(objArr);
        this.d = o91Var;
    }

    @Override // com.snap.camerakit.internal.cg0
    public final void c() {
        Object[] objArr = this.a;
        int length = objArr.length;
        o91 o91Var = this.d;
        for (int i = this.b; i != length; i++) {
            if (this.c) {
                return;
            }
            Object obj = objArr[i];
            if (obj == null) {
                o91Var.a((Throwable) new NullPointerException(ax3.a("The element at index ", i, " is null")));
                return;
            }
            o91Var.c(obj);
        }
        if (this.c) {
            return;
        }
        o91Var.a();
    }

    @Override // com.snap.camerakit.internal.cg0
    public final void d(long j) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int i = this.b;
        o91 o91Var = this.d;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i == length) {
                    if (i == length) {
                        if (this.c) {
                            return;
                        }
                        o91Var.a();
                        return;
                    } else {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    }
                } else {
                    if (this.c) {
                        return;
                    }
                    Object obj = objArr[i];
                    if (obj == null) {
                        o91Var.a((Throwable) new NullPointerException(ax3.a("The element at index ", i, " is null")));
                        return;
                    } else {
                        if (o91Var.c(obj)) {
                            j2++;
                        }
                        i++;
                    }
                }
            }
            this.b = i;
            j = addAndGet(-j2);
        } while (j != 0);
    }
}
