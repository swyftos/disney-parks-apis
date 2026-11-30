package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c43 {
    public static du2 a(Object obj) {
        sm1 sm1Var = (sm1) obj;
        du2 du2Var = sm1Var.unknownFields;
        if (du2Var != du2.f) {
            return du2Var;
        }
        du2 du2VarF = du2.f();
        sm1Var.unknownFields = du2VarF;
        return du2VarF;
    }

    public static void b(Object obj, Object obj2) {
        ((sm1) obj).unknownFields = (du2) obj2;
    }

    public static boolean c(Object obj, qc4 qc4Var) throws hr1 {
        int i = qc4Var.b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            qc4Var.h(0);
            ((du2) obj).d(i2 << 3, Long.valueOf(qc4Var.a.q()));
            return true;
        }
        if (i3 == 1) {
            qc4Var.h(1);
            ((du2) obj).d((i2 << 3) | 1, Long.valueOf(qc4Var.a.n()));
            return true;
        }
        if (i3 == 2) {
            qc4Var.h(2);
            ((du2) obj).d((i2 << 3) | 2, qc4Var.a.i());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                int i4 = hr1.b;
                throw new dh1();
            }
            qc4Var.h(5);
            ((du2) obj).d((i2 << 3) | 5, Integer.valueOf(qc4Var.a.m()));
            return true;
        }
        du2 du2VarF = du2.f();
        int i5 = i2 << 3;
        int i6 = i5 | 4;
        while (qc4Var.a() != Integer.MAX_VALUE && c(du2VarF, qc4Var)) {
        }
        if (i6 != qc4Var.b) {
            throw new hr1("Protocol message end-group tag did not match expected tag.");
        }
        du2VarF.e = false;
        ((du2) obj).d(i5 | 3, du2VarF);
        return true;
    }

    public static void d(Object obj) {
        ((sm1) obj).unknownFields.e = false;
    }
}
