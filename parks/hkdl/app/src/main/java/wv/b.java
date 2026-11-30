package wv;

import com.disney.wdpro.facility.dto.DashSecureAuthResponseDTO;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.d0;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0012"}, d2 = {"Lwv/b;", "Lcom/disney/wdpro/dash/dash_secure/a;", "Lep/j;", "couchBaseEnvironment", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lep/j;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "getSessionId", "()Ljava/lang/String;", "Lep/j;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements com.disney.wdpro.dash.dash_secure.a {
    private final AuthenticationManager authenticationManager;
    private final j couchBaseEnvironment;
    private final l httpApiClient;

    @Inject
    public b(j jVar, l lVar, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(jVar, "couchBaseEnvironment");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.couchBaseEnvironment = jVar;
        this.httpApiClient = lVar;
        this.authenticationManager = authenticationManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, d0 d0Var) {
        if (d0Var != null) {
            d0Var.k("X-Guest-Token", str);
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.a
    public String getSessionId() throws IOException {
        final String authZJwtToken = this.authenticationManager.getAuthZJwtToken();
        if (authZJwtToken == null) {
            throw new IOException("Authentication token is null. Cannot proceed with session request.");
        }
        f0 f0VarI = this.httpApiClient.i(this.couchBaseEnvironment.getPrivateSessionUrl(), DashSecureAuthResponseDTO.class).w(new e0() { // from class: wv.a
            @Override // com.disney.wdpro.httpclient.e0
            public final void intercept(d0 d0Var) {
                b.b(authZJwtToken, d0Var);
            }
        }).f("dash-secure-auth/v1/session").c().m().i();
        if (f0VarI.d() == 403) {
            throw new IOException("403 Forbidden: Guest User Token is not valid");
        }
        try {
            return ((DashSecureAuthResponseDTO) f0VarI.c()).getSession_id();
        } catch (Exception e) {
            throw new IOException("Failed to get session_id: " + e.getMessage(), e);
        }
    }
}
