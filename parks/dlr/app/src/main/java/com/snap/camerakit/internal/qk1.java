package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qk1 extends ec2 implements hx {
    public final /* synthetic */ rq4 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ w83 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ hx f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk1(rq4 rq4Var, hc hcVar, w83 w83Var, Object obj, hx hxVar) {
        super(1);
        this.b = rq4Var;
        this.c = hcVar;
        this.d = w83Var;
        this.e = obj;
        this.f = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((LSCoreManagerWrapper) obj, "$this$post");
        if (!d04.a((gc0) this.b.get())) {
            this.c.a();
            int i = 0;
            try {
                Object objD = this.d.d(this.e);
                this.f.a(objD);
                this.b.a(objD);
            } catch (Throwable th) {
                this.f.a(i);
                throw th;
            }
        }
        return u92.a;
    }
}
