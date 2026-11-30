package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class co1 extends ec2 implements fv3 {
    public static final co1 b = new co1();

    public co1() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        wi4 wi4Var = (wi4) obj;
        byte[] bArr = (byte[]) obj2;
        vc0.j(wi4Var, "$this$processRequest");
        vc0.j(bArr, "proto");
        bt4 bt4VarS = bt4.s(bArr);
        m53 m53Var = wi4Var.a;
        rp3 rp3VarA = us4.a;
        if (rp3VarA == null) {
            synchronized (us4.class) {
                try {
                    rp3VarA = us4.a;
                    if (rp3VarA == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("games.services.GeoStorage", "ReadGeoData");
                        xu2VarA.g = true;
                        bt4 bt4VarU = bt4.u();
                        lj ljVar = n4.a;
                        xu2VarA.a = new x76(bt4VarU);
                        xu2VarA.b = new x76(bd5.t());
                        rp3VarA = xu2VarA.a();
                        us4.a = rp3VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        bd5 bd5Var = (bd5) w14.c(m53Var, rp3VarA, wi4Var.b, bt4VarS);
        vc0.i(bd5Var, "readGeoData(ReadGeoDataRequest.parseFrom(proto))");
        return bd5Var;
    }
}
