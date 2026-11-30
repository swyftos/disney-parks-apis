package xv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class t1 implements dl0.e<nx.b> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final s1 module;

    private t1(s1 s1Var, dl0.j<AuthenticationManager> jVar) {
        this.module = s1Var;
        this.authenticationManagerProvider = jVar;
    }

    public static t1 a(s1 s1Var, dl0.j<AuthenticationManager> jVar) {
        return new t1(s1Var, jVar);
    }

    public static nx.b c(s1 s1Var, AuthenticationManager authenticationManager) {
        return (nx.b) dl0.i.e(s1Var.a(authenticationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public nx.b get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
