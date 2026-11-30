package y30;

import com.disney.wdpro.httpclient.authentication.g;
import com.google.common.collect.t2;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class a implements g {
    public static final String SIGN_IN_STICKY_EVENT = "com.disney.wdpro.httpclient.authentication.signInEvent";
    private static final long SYNC_FREQUENCY = 3600;
    private final StickyEventBus bus;
    private final com.disney.wdpro.park.finder.b finderConfiguration;

    /* JADX INFO: renamed from: y30.a$a, reason: collision with other inner class name */
    public static class C0041a {
    }

    @Inject
    public a(StickyEventBus stickyEventBus, com.disney.wdpro.park.finder.b bVar) {
        this.bus = stickyEventBus;
        this.finderConfiguration = bVar;
    }

    public void onNewUserData() {
    }

    public void showSignIn() {
        this.bus.postSticky(new C0041a(), t2.j(new String[]{SIGN_IN_STICKY_EVENT}));
    }
}
