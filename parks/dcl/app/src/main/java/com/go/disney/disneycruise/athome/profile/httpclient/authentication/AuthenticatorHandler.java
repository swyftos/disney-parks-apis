package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.google.common.collect.Sets;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class AuthenticatorHandler implements AuthenticatorListener {
    private final StickyEventBus bus;

    public static class DisplaySignInScreenEvent {
    }

    @Inject
    AuthenticatorHandler(StickyEventBus bus) {
        this.bus = bus;
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void onNewUserData() {
        DLog.d("Configuring Sync Adapter", new Object[0]);
    }

    @Override // com.disney.wdpro.httpclient.authentication.AuthenticatorListener
    public void showSignIn() {
        DLog.d("showSignIn called.", new Object[0]);
        this.bus.postSticky(new DisplaySignInScreenEvent(), Sets.newHashSet(AuthenticatorConstants.SIGN_IN_STICKY_EVENT));
    }
}
