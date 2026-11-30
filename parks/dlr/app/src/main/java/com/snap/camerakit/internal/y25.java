package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class y25 {
    public static final ub1 b = new ub1("internal:health-checking-config");
    public static final qg2 c = new qg2();
    public static final ub1 d = new ub1("internal:has-health-check-producer-listener");
    public static final ub1 e = new ub1("io.grpc.IS_PETIOLE_POLICY");
    public int a;

    public abstract lg2 a(u64 u64Var);

    public void b() {
    }

    public abstract void c(lg2 lg2Var);

    public abstract void d();

    public void e(u64 u64Var) {
        int i = this.a;
        this.a = i + 1;
        if (i == 0) {
            a(u64Var);
        }
        this.a = 0;
    }
}
