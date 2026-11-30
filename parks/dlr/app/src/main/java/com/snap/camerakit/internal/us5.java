package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class us5 extends ec2 implements hc {
    public final /* synthetic */ v26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us5(v26 v26Var) {
        super(0);
        this.b = v26Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        j2 j2VarS;
        nk4 nk4VarE;
        byte[] bArr = this.b.b;
        try {
            j2VarS = j2.s(bArr);
        } catch (hr1 e) {
            fu0.a.d("ExtensionOperationalMetric", e, "Failure trying to decode OperationalMetric from: " + bArr, new Object[0]);
            j2VarS = null;
        }
        return Long.valueOf((j2VarS == null || (nk4VarE = j2VarS.E()) == null) ? -1L : (((long) nk4VarE.w()) / 1000000) + (nk4VarE.x() * 1000));
    }
}
