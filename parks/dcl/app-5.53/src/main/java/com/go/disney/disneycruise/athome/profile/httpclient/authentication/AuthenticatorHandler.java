package com.go.disney.disneycruise.athome.profile.httpclient.authentication;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.google.common.collect.Sets;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AuthenticatorHandler implements AuthenticatorListener {
    private final StickyEventBus bus;

    public static class DisplaySignInScreenEvent {
    }

    @Inject
    AuthenticatorHandler(StickyEventBus bus) {
        this.bus = bus;
    }

    public void onNewUserData() {
        DLog.d("Configuring Sync Adapter", new Object[0]);
    }

    public void showSignIn() {
        DLog.d("showSignIn called.", new Object[0]);
        this.bus.postSticky(new DisplaySignInScreenEvent(), Sets.newHashSet(new String[]{AuthenticatorConstants.SIGN_IN_STICKY_EVENT}));
    }
}
