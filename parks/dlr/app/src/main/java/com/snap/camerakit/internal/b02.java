package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b02 extends ec2 implements hx {
    public final /* synthetic */ rq4 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ ip3 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ hx f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b02(rq4 rq4Var, hc hcVar, ip3 ip3Var, Object obj, hx hxVar) {
        super(1);
        this.b = rq4Var;
        this.c = hcVar;
        this.d = ip3Var;
        this.e = obj;
        this.f = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((LSCoreManagerWrapper) obj, "$this$post");
        if (!d04.a((gc0) this.b.get())) {
            this.c.a();
            qe3 qe3Var = qe3.a;
            try {
                l65 l65VarD = this.d.d(this.e);
                this.f.a(l65VarD);
                this.b.a(l65VarD);
            } catch (Throwable th) {
                this.f.a(qe3Var);
                throw th;
            }
        }
        return u92.a;
    }
}
