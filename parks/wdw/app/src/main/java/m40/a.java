package m40;

import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.google.common.collect.w2;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes22.dex */
public class a implements AuthenticatorListener {
    public static final String SIGN_IN_STICKY_EVENT = "com.disney.wdpro.httpclient.authentication.signInEvent";
    private static final long SYNC_FREQUENCY = 3600;
    private final StickyEventBus bus;
    private final com.disney.wdpro.park.finder.b finderConfiguration;

    /* JADX INFO: renamed from: m40.a$a, reason: collision with other inner class name */
    public static class C0040a {
    }

    @Inject
    public a(StickyEventBus stickyEventBus, com.disney.wdpro.park.finder.b bVar) {
        this.bus = stickyEventBus;
        this.finderConfiguration = bVar;
    }

    public void onNewUserData() {
    }

    public void showSignIn() {
        this.bus.postSticky(new C0040a(), w2.j(new String[]{SIGN_IN_STICKY_EVENT}));
    }
}
