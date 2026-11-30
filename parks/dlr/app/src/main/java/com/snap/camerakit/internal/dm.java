package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dm implements mo2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ c70 b;

    public dm(String str, c70 c70Var) {
        this.a = str;
        this.b = c70Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        bw bwVar = (bw) obj;
        vc0.j(bwVar, "result");
        if (bwVar != null) {
            fu0.a.d("DefaultRemoteAssetsProcessor", bwVar.a, "Failed to upload asset ".concat(this.a), new Object[0]);
            gb2 gb2Var = this.b.a;
            a2 a2Var = new a2(this.a, Utils.Str.EMPTY_STRING, new byte[0]);
            gb2Var.getClass();
            gb2Var.d.a(gb2Var.b(a2Var));
        }
    }
}
