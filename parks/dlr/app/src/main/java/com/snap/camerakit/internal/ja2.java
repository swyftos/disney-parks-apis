package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ja2 {
    public abstract String a();

    public abstract byte[] b();

    public abstract String c();

    public abstract Map d();

    public abstract tb0 e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.core.UriDataHandler.Response");
        ja2 ja2Var = (ja2) obj;
        return vc0.f(e(), ja2Var.e()) && vc0.f(g(), ja2Var.g()) && vc0.f(c(), ja2Var.c()) && f() == ja2Var.f() && Arrays.equals(b(), ja2Var.b()) && vc0.f(a(), ja2Var.a()) && vc0.f(d(), ja2Var.d());
    }

    public abstract int f();

    public abstract String g();

    public final int hashCode() {
        return d().hashCode() + ((a().hashCode() + ((Arrays.hashCode(b()) + ((f() + ((c().hashCode() + ((g().hashCode() + (e().a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String string;
        if (b().length < 2048) {
            string = Arrays.toString(b());
            vc0.i(string, "toString(this)");
        } else {
            string = "{byte[" + b().length + "]}";
        }
        return "Response(requestId=" + e() + ", uri='" + g() + "', description='" + c() + "', responseCode=" + f() + ", data=" + string + ", contentType='" + a() + "', metadata=" + d() + ')';
    }
}
