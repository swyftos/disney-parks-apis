package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fk3 extends ec2 implements hx {
    public final /* synthetic */ rx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(rx rxVar) {
        super(1);
        this.b = rxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        LSCoreManagerWrapper lSCoreManagerWrapper = (LSCoreManagerWrapper) obj;
        vc0.j(lSCoreManagerWrapper, "$this$postAndAddToDispose");
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("restorePersistentStore, id: [");
        sb.append(this.b.a);
        sb.append("], data: [");
        sb.append(this.b.b);
        sb.append("] of size: [");
        r90Var.a("DefaultPersistenceProcessor", uh0.a(sb, this.b.b.length, ']'), new Object[0]);
        rx rxVar = this.b;
        lSCoreManagerWrapper.restorePersistentStore(rxVar.a.a, rxVar.b);
        return u92.a;
    }
}
