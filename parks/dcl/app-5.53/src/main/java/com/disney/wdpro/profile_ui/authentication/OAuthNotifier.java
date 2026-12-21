package com.disney.wdpro.profile_ui.authentication;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OAuthNotifier.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;)V", "", "notifySubscribersLogIn", "()V", "notifySubscribersLogOut", "", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "listeners", "Ljava/util/List;", "Builder", "SubscriberThread", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OAuthNotifier {
    private final List<OAuthListener> listeners;

    public /* synthetic */ OAuthNotifier(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private OAuthNotifier(Builder builder) {
        this.listeners = builder.getListeners$profile_ui_release();
    }

    public final void notifySubscribersLogIn() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "LOG_IN_ACTION").start();
        }
    }

    public final void notifySubscribersLogOut() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), "LOG_OUT_ACTION").start();
        }
    }

    /* JADX INFO: compiled from: OAuthNotifier.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;", "", "()V", "listeners", "", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "getListeners$profile_ui_release", "()Ljava/util/List;", "addOAuthListener", "listener", "build", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Builder {
        private final List<OAuthListener> listeners = new ArrayList();

        public final List<OAuthListener> getListeners$profile_ui_release() {
            return this.listeners;
        }

        public final Builder addOAuthListener(OAuthListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listeners.add(listener);
            return this;
        }

        public final OAuthNotifier build() {
            return new OAuthNotifier(this, null);
        }
    }

    /* JADX INFO: compiled from: OAuthNotifier.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$SubscriberThread;", "Ljava/lang/Thread;", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "listener", "", "action", "<init>", "(Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;Ljava/lang/String;)V", "", "run", "()V", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "Ljava/lang/String;", "", "isLoggedIn", "Z", "Lcom/disney/wdpro/profile_ui/authentication/TrustLevel;", "trustLevel", "Lcom/disney/wdpro/profile_ui/authentication/TrustLevel;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nOAuthNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OAuthNotifier.kt\ncom/disney/wdpro/profile_ui/authentication/OAuthNotifier$SubscriberThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public static final class SubscriberThread extends Thread {
        private final String action;
        private boolean isLoggedIn;
        private final OAuthListener listener;
        private TrustLevel trustLevel;

        public SubscriberThread(OAuthListener oAuthListener, String str) {
            Intrinsics.checkNotNullParameter(oAuthListener, "listener");
            Intrinsics.checkNotNullParameter(str, "action");
            this.listener = oAuthListener;
            this.action = str;
            this.trustLevel = TrustLevel.Anonymous;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String str = this.action;
            switch (str.hashCode()) {
                case -756941726:
                    if (str.equals("LOG_OUT_ACTION")) {
                        this.listener.onLogout();
                        break;
                    }
                    break;
                case 279260760:
                    if (str.equals("STARTUP_ACTION")) {
                        this.listener.onStartup(this.isLoggedIn, this.trustLevel);
                        break;
                    }
                    break;
                case 599279413:
                    if (str.equals("LOG_IN_ACTION")) {
                        this.listener.onLogin();
                        break;
                    }
                    break;
                case 776244963:
                    if (str.equals("LOG_OUT_FROM_CURRENT_APP_ACTION")) {
                        this.listener.onLogoutFromCurrentApp();
                        break;
                    }
                    break;
            }
        }
    }
}
