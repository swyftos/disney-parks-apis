package xv;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b6 implements dl0.e<AuthEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private b6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static b6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new b6(a6Var, jVar);
    }

    public static AuthEnvironment c(a6 a6Var, jw.f fVar) {
        return (AuthEnvironment) dl0.i.e(a6Var.a(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
