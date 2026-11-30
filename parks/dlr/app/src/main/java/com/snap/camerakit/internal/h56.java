package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h56 extends ec2 implements hx {
    public final /* synthetic */ qz1 b;
    public final /* synthetic */ c70 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h56(qz1 qz1Var, c70 c70Var) {
        super(1);
        this.b = qz1Var;
        this.c = c70Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        String strA;
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        qz1 qz1Var = this.b;
        kw0 kw0Var = qz1Var.d;
        gr grVar = qz1Var.e;
        i06 i06Var = grVar instanceof i06 ? (i06) grVar : null;
        String str = Utils.Str.EMPTY_STRING;
        if (i06Var == null || (strA = i06Var.a()) == null) {
            strA = Utils.Str.EMPTY_STRING;
        }
        String str2 = this.b.b.a;
        String strA2 = b61.a(kw0Var);
        if (strA2 != null) {
            str = strA2;
        }
        lSCoreManagerWrapper.provideRemoteAsset(str2, str, strA);
        this.c.g.a(strA.length() > 0 ? new cu2(this.b.b, kw0Var) : new tj2(this.b.b, kw0Var));
        return u92.a;
    }
}
