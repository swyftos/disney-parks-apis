package kp;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements dl0.e<d> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;

    private e(dl0.j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static e a(dl0.j<AuthenticationManager> jVar) {
        return new e(jVar);
    }

    public static d c(AuthenticationManager authenticationManager) {
        return new d(authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
