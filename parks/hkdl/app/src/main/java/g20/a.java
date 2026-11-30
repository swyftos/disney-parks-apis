package g20;

import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.google.common.collect.u1;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class a implements AuthenticatorListener {
    private final StickyEventBus bus;
    private final b20.b finderConfiguration;

    /* JADX INFO: renamed from: g20.a$a, reason: collision with other inner class name */
    public static class C0042a {
    }

    @Inject
    public a(StickyEventBus stickyEventBus, b20.b bVar) {
        this.bus = stickyEventBus;
        this.finderConfiguration = bVar;
    }

    public void onNewUserData() {
    }

    public void showSignIn() {
        this.bus.postSticky(new C0042a(), u1.g(new String[]{"com.disney.wdpro.httpclient.authentication.signInEvent"}));
    }
}
