package hk0;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n3 implements ck {
    public final String a;
    public final /* synthetic */ o7 b;

    public n3(o7 o7Var, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.b = o7Var;
        this.a = name;
    }

    @Override // hk0.ck
    public final void a(p4 d) {
        Intrinsics.checkNotNullParameter(d, "d");
        m3 m3Var = this.b.e;
        q2 message = new q2(this);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.b.w.a(d);
    }

    @Override // hk0.ck
    public final void onComplete() {
    }

    @Override // hk0.ck
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        m3 m3Var = this.b.e;
        r1 message = new r1(this, e);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.b.P.add(e);
        o7 o7Var = this.b;
        StringBuilder sb = new StringBuilder("Async mode exception: ");
        sb.append(e != null ? Log.getStackTraceString(e) : null);
        o7Var.h(new mf(sb.toString(), e));
    }
}
