package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d82 extends ec2 implements fv3 {
    public static final d82 b = new d82();

    public d82() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        wi4 wi4Var = (wi4) obj;
        byte[] bArr = (byte[]) obj2;
        vc0.j(wi4Var, "$this$processRequest");
        vc0.j(bArr, "proto");
        em3 em3VarS = em3.s(bArr);
        m53 m53Var = wi4Var.a;
        rp3 rp3VarA = us4.b;
        if (rp3VarA == null) {
            synchronized (us4.class) {
                try {
                    rp3VarA = us4.b;
                    if (rp3VarA == null) {
                        xu2 xu2VarA = rp3.a();
                        xu2VarA.c = xe3.UNARY;
                        xu2VarA.d = rp3.b("games.services.GeoStorage", "QueryGeoData");
                        xu2VarA.g = true;
                        em3 em3VarU = em3.u();
                        lj ljVar = n4.a;
                        xu2VarA.a = new x76(em3VarU);
                        xu2VarA.b = new x76(a74.t());
                        rp3VarA = xu2VarA.a();
                        us4.b = rp3VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a74 a74Var = (a74) w14.c(m53Var, rp3VarA, wi4Var.b, em3VarS);
        vc0.i(a74Var, "queryGeoData(QueryGeoDataRequest.parseFrom(proto))");
        return a74Var;
    }
}
