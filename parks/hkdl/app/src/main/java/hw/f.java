package hw;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<e> {
    private final j<AuthenticationManager> authenticationManagerProvider;

    private f(j<AuthenticationManager> jVar) {
        this.authenticationManagerProvider = jVar;
    }

    public static f a(j<AuthenticationManager> jVar) {
        return new f(jVar);
    }

    public static e c(AuthenticationManager authenticationManager) {
        return new e(authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
