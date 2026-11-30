package com.disney.hkdlprofile.hkdlauthentication;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HKDLOAuthNotifier {
    private List<OAuthListener> listeners;

    public static class Builder {
        private List<OAuthListener> listeners = new ArrayList();

        public Builder addOAuthListener(OAuthListener oAuthListener) {
            this.listeners.add(oAuthListener);
            return this;
        }

        public HKDLOAuthNotifier build() {
            return new HKDLOAuthNotifier(this);
        }
    }

    static class SubscriberThread extends Thread {
        static final String LOG_IN_ACTION = "LOG_IN_ACTION";
        static final String LOG_OUT_ACTION = "LOG_OUT_ACTION";
        static final String LOG_OUT_FROM_CURRENT_APP_ACTION = "LOG_OUT_FROM_CURRENT_APP_ACTION";
        static final String STARTUP_ACTION = "STARTUP_ACTION";
        private final String action;
        private OAuthListener listener;
        private Boolean isLoggedIn = Boolean.FALSE;
        private TrustLevel trustLevel = TrustLevel.Anonymous;

        SubscriberThread(OAuthListener oAuthListener, String str) {
            this.listener = oAuthListener;
            this.action = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (LOG_IN_ACTION.equals(this.action)) {
                this.listener.onLogin();
                return;
            }
            if (STARTUP_ACTION.equals(this.action)) {
                this.listener.onStartUp(this.isLoggedIn, this.trustLevel);
            } else if (LOG_OUT_ACTION.equals(this.action)) {
                this.listener.onLogout();
            } else if (LOG_OUT_FROM_CURRENT_APP_ACTION.equals(this.action)) {
                this.listener.onLogoutFromCurrentApp();
            }
        }

        SubscriberThread withIsLoggedIn(Boolean bool) {
            this.isLoggedIn = bool;
            return this;
        }

        SubscriberThread withTrustLevel(TrustLevel trustLevel) {
            this.trustLevel = trustLevel;
            return this;
        }
    }

    public void notifySubscribersLogIn() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "LOG_IN_ACTION").start();
        }
    }

    public void notifySubscribersLogOut() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "LOG_OUT_ACTION").start();
        }
    }

    public void notifySubscribersLogOutFromCurrentApp() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "LOG_OUT_FROM_CURRENT_APP_ACTION").start();
        }
    }

    public void notifySubscribersStartUp(Boolean bool, TrustLevel trustLevel) {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "STARTUP_ACTION").withIsLoggedIn(bool).withTrustLevel(trustLevel).start();
        }
    }

    private HKDLOAuthNotifier(Builder builder) {
        this.listeners = builder.listeners;
    }
}
