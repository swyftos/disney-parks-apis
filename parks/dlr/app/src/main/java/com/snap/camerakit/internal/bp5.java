package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bp5 extends ec2 implements hx {
    public final /* synthetic */ rq4 b;
    public final /* synthetic */ hc c;
    public final /* synthetic */ q00 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ hx f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp5(rq4 rq4Var, hc hcVar, q00 q00Var, Object obj, hx hxVar) {
        super(1);
        this.b = rq4Var;
        this.c = hcVar;
        this.d = q00Var;
        this.e = obj;
        this.f = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j((LSCoreManagerWrapper) obj, "$this$post");
        if (!d04.a((gc0) this.b.get())) {
            this.c.a();
            d30 d30Var = d30.a;
            try {
                Set setD = this.d.d(this.e);
                this.f.a(setD);
                this.b.a(setD);
            } catch (Throwable th) {
                this.f.a(d30Var);
                throw th;
            }
        }
        return u92.a;
    }
}
