package com.disney.wdpro.profile_ui.authentication;

import com.disney.wdpro.httpclient.authentication.model.TrustLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\nR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "", "builder", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;", "<init>", "(Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;)V", "listeners", "", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "notifySubscribersStartup", "", "isLoggedIn", "", "trustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "notifySubscribersLogIn", "notifySubscribersLogOut", "notifySubscribersLogOutFromCurrentApp", "Builder", "SubscriberThread", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OAuthNotifier {

    @NotNull
    private final List<OAuthListener> listeners;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$Builder;", "", "<init>", "()V", "listeners", "", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "getListeners$profile_ui_release", "()Ljava/util/List;", "addOAuthListener", "listener", "build", "Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final List<OAuthListener> listeners = new ArrayList();

        @NotNull
        public final Builder addOAuthListener(@NotNull OAuthListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listeners.add(listener);
            return this;
        }

        @NotNull
        public final OAuthNotifier build() {
            return new OAuthNotifier(this, null);
        }

        @NotNull
        public final List<OAuthListener> getListeners$profile_ui_release() {
            return this.listeners;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/authentication/OAuthNotifier$SubscriberThread;", "Ljava/lang/Thread;", "listener", "Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;", "action", "", "<init>", "(Lcom/disney/wdpro/profile_ui/authentication/OAuthListener;Ljava/lang/String;)V", "isLoggedIn", "", "trustLevel", "Lcom/disney/wdpro/httpclient/authentication/model/TrustLevel;", "withIsLoggedIn", "withTrustLevel", "run", "", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOAuthNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OAuthNotifier.kt\ncom/disney/wdpro/profile_ui/authentication/OAuthNotifier$SubscriberThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
    public static final class SubscriberThread extends Thread {

        @NotNull
        public static final String LOG_IN_ACTION = "LOG_IN_ACTION";

        @NotNull
        public static final String LOG_OUT_ACTION = "LOG_OUT_ACTION";

        @NotNull
        public static final String LOG_OUT_FROM_CURRENT_APP_ACTION = "LOG_OUT_FROM_CURRENT_APP_ACTION";

        @NotNull
        public static final String STARTUP_ACTION = "STARTUP_ACTION";

        @NotNull
        private final String action;
        private boolean isLoggedIn;

        @NotNull
        private final OAuthListener listener;

        @NotNull
        private TrustLevel trustLevel;

        public SubscriberThread(@NotNull OAuthListener oAuthListener, @NotNull String str) {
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
                    if (str.equals(LOG_OUT_ACTION)) {
                        this.listener.onLogout();
                        break;
                    }
                    break;
                case 279260760:
                    if (str.equals(STARTUP_ACTION)) {
                        this.listener.onStartup(this.isLoggedIn, this.trustLevel);
                        break;
                    }
                    break;
                case 599279413:
                    if (str.equals(LOG_IN_ACTION)) {
                        this.listener.onLogin();
                        break;
                    }
                    break;
                case 776244963:
                    if (str.equals(LOG_OUT_FROM_CURRENT_APP_ACTION)) {
                        this.listener.onLogoutFromCurrentApp();
                        break;
                    }
                    break;
            }
        }

        @NotNull
        public final SubscriberThread withIsLoggedIn(boolean isLoggedIn) {
            this.isLoggedIn = isLoggedIn;
            return this;
        }

        @NotNull
        public final SubscriberThread withTrustLevel(@NotNull TrustLevel trustLevel) {
            Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
            this.trustLevel = trustLevel;
            return this;
        }
    }

    public /* synthetic */ OAuthNotifier(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final void notifySubscribersLogIn() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), SubscriberThread.LOG_IN_ACTION).start();
        }
    }

    public final void notifySubscribersLogOut() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), SubscriberThread.LOG_OUT_ACTION).start();
        }
    }

    public final void notifySubscribersLogOutFromCurrentApp() {
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), SubscriberThread.LOG_OUT_FROM_CURRENT_APP_ACTION).start();
        }
    }

    public final void notifySubscribersStartup(boolean isLoggedIn, @NotNull TrustLevel trustLevel) {
        Intrinsics.checkNotNullParameter(trustLevel, "trustLevel");
        Iterator<OAuthListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            new SubscriberThread(it.next(), SubscriberThread.STARTUP_ACTION).withIsLoggedIn(isLoggedIn).withTrustLevel(trustLevel).start();
        }
    }

    private OAuthNotifier(Builder builder) {
        this.listeners = builder.getListeners$profile_ui_release();
    }
}
