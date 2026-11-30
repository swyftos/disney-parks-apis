package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ms2 extends ec2 implements fv3 {
    public static final ms2 b = new ms2();

    public ms2() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        gb3 gb3Var = (gb3) obj;
        byte[] bArr = (byte[]) obj2;
        vc0.j(gb3Var, "$this$processRequest");
        vc0.j(bArr, "proto");
        fj4 fj4VarS = fj4.s(bArr);
        m53 m53Var = gb3Var.a;
        rp3 rp3VarA = fm3.a;
        if (rp3VarA == null) {
            synchronized (fm3.class) {
                try {
                    rp3VarA = fm3.a;
                    if (rp3VarA == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("snapchat.lenses.LocationMarkerMetadataProvider", "LocationMarkerMetadata");
                        xu2VarA.g = true;
                        fj4 fj4VarU = fj4.u();
                        lj ljVar = n4.a;
                        xu2VarA.a = new x76(fj4VarU);
                        xu2VarA.b = new x76(cd5.t());
                        rp3VarA = xu2VarA.a();
                        fm3.a = rp3VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cd5 cd5Var = (cd5) w14.c(m53Var, rp3VarA, gb3Var.b, fj4VarS);
        vc0.i(cd5Var, "locationMarkerMetadata(L…Request.parseFrom(proto))");
        return cd5Var;
    }
}
