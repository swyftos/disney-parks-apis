package pv;

import com.disney.hkdlprofile.hkdlauthentication.OAuthListener;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lpv/b0;", "Lcom/disney/hkdlprofile/hkdlauthentication/OAuthListener;", "Lzo/b;", "screenReporter", "<init>", "(Lzo/b;)V", "", "onNewUserData", "()V", "showSignIn", "onLogin", "onLogout", "onLogoutFromCurrentApp", "Lzo/b;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements OAuthListener {
    private final zo.b screenReporter;

    @Inject
    public b0(zo.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "screenReporter");
        this.screenReporter = bVar;
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogin() {
        this.screenReporter.onLogin();
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogout() {
        this.screenReporter.onLogout();
    }

    @Override // com.disney.hkdlprofile.hkdlauthentication.OAuthListener
    public void onLogoutFromCurrentApp() {
        this.screenReporter.onLogout();
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onNewUserData() {
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showSignIn() {
    }
}
