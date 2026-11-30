package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e60 extends cg0 {
    public final ku3 d;

    public e60(ku3 ku3Var, Object[] objArr) {
        super(objArr);
        this.d = ku3Var;
    }

    @Override // com.snap.camerakit.internal.cg0
    public final void c() {
        Object[] objArr = this.a;
        int length = objArr.length;
        ku3 ku3Var = this.d;
        for (int i = this.b; i != length; i++) {
            if (this.c) {
                return;
            }
            Object obj = objArr[i];
            if (obj == null) {
                ku3Var.a((Throwable) new NullPointerException(ax3.a("The element at index ", i, " is null")));
                return;
            }
            ku3Var.a(obj);
        }
        if (this.c) {
            return;
        }
        ku3Var.a();
    }

    @Override // com.snap.camerakit.internal.cg0
    public final void d(long j) {
        Object[] objArr = this.a;
        int length = objArr.length;
        int i = this.b;
        ku3 ku3Var = this.d;
        do {
            long j2 = 0;
            while (true) {
                if (j2 == j || i == length) {
                    if (i == length) {
                        if (this.c) {
                            return;
                        }
                        ku3Var.a();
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
                        ku3Var.a((Throwable) new NullPointerException(ax3.a("The element at index ", i, " is null")));
                        return;
                    } else {
                        ku3Var.a(obj);
                        j2++;
                        i++;
                    }
                }
            }
            this.b = i;
            j = addAndGet(-j2);
        } while (j != 0);
    }
}
