package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s65 implements pq2 {
    public final /* synthetic */ com.snap.camerakit.a.a a;

    public s65(com.snap.camerakit.a.a aVar) {
        this.a = aVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final kz4 a(ur0 ur0Var) {
        vc0.j(ur0Var, "optionalProcessor");
        final rw4 rw4Var = new rw4(this.a);
        return (kz4) ur0Var.a(new v2() { // from class: com.snap.camerakit.internal.r65
            @Override // com.snap.camerakit.internal.v2
            public final Object a(Object obj) {
                return s65.a(rw4Var, obj);
            }
        }).c(u40.a);
    }

    public static final ep4 a(hx hxVar, Object obj) {
        vc0.j(hxVar, "$tmp0");
        return (ep4) hxVar.a(obj);
    }
}
