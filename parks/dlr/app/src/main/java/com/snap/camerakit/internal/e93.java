package com.snap.camerakit.internal;

import com.looksery.sdk.listener.PersistenceListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e93 implements PersistenceListener {
    public final /* synthetic */ au3 a;

    public e93(au3 au3Var) {
        this.a = au3Var;
    }

    public final void requestRestore(String str) {
        vc0.j(str, "id");
        fu0.a.a("DefaultPersistenceProcessor", "requestRestore, id: [" + str + ']', new Object[0]);
        this.a.b.a(new x2(new tb0(str)));
    }

    public final void requestSave(String str, byte[] bArr) {
        vc0.j(str, "id");
        if (bArr == null) {
            bArr = x84.a;
        }
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("requestSave, id: ");
        sb.append(str);
        sb.append(", data: [");
        sb.append(bArr);
        sb.append("] of size: [");
        r90Var.a("DefaultPersistenceProcessor", uh0.a(sb, bArr.length, ']'), new Object[0]);
        this.a.b.a(new wc(new tb0(str), bArr));
    }
}
