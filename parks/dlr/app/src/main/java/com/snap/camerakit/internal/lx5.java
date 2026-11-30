package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lx5 implements pq2 {
    public static final lx5 a = new lx5();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        n8 n8Var;
        zr1 zr1Var;
        t72 t72Var = (t72) obj;
        vc0.j(t72Var, "it");
        if (!(t72Var instanceof qn1)) {
            if (t72Var instanceof kd1) {
                return um3.a;
            }
            if (!(t72Var instanceof qx1)) {
                throw new vh3();
            }
            qx1 qx1Var = (qx1) t72Var;
            return new r74(qx1Var.a, qx1Var.b);
        }
        qn1 qn1Var = (qn1) t72Var;
        String str = qn1Var.a;
        int i = qn1Var.b;
        int i2 = qn1Var.c;
        int i3 = z80.a[qn1Var.d.ordinal()];
        if (i3 == 1) {
            n8Var = n8.Text;
        } else if (i3 == 2) {
            n8Var = n8.Number;
        } else if (i3 == 3) {
            n8Var = n8.Phone;
        } else {
            if (i3 != 4) {
                throw new vh3();
            }
            n8Var = n8.Url;
        }
        n8 n8Var2 = n8Var;
        switch (z80.b[qn1Var.e.ordinal()]) {
            case 1:
                zr1Var = zr1.Done;
                break;
            case 2:
                zr1Var = zr1.Go;
                break;
            case 3:
                zr1Var = zr1.Next;
                break;
            case 4:
                zr1Var = zr1.Return;
                break;
            case 5:
                zr1Var = zr1.Search;
                break;
            case 6:
                zr1Var = zr1.Send;
                break;
            default:
                throw new vh3();
        }
        return new yw3(str, i, i2, n8Var2, zr1Var, qn1Var.f);
    }
}
