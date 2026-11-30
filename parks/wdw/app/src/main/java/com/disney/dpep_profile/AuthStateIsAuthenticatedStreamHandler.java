package com.disney.dpep_profile;

import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0019H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/dpep_profile/AuthStateIsAuthenticatedStreamHandler;", "Lcom/disney/dpep_profile/IsAuthenticatedStreamHandler;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "TAG", C4Constants.LogDomain.DEFAULT, "pigeonSink", "Lcom/disney/dpep_profile/PigeonEventSink;", C4Constants.LogDomain.DEFAULT, "mainHandler", "Landroid/os/Handler;", "onListen", C4Constants.LogDomain.DEFAULT, "p0", C4Constants.LogDomain.DEFAULT, "sink", "onCancel", "onLoginEvent", "event", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "onLogoutEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AuthStateIsAuthenticatedStreamHandler extends IsAuthenticatedStreamHandler {

    @NotNull
    private final String TAG;

    @Nullable
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final StickyEventBus eventBus;

    @NotNull
    private final Handler mainHandler;

    @Nullable
    private PigeonEventSink<Boolean> pigeonSink;

    public AuthStateIsAuthenticatedStreamHandler(@NotNull StickyEventBus stickyEventBus, @Nullable AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "eventBus");
        this.eventBus = stickyEventBus;
        this.authenticationManager = authenticationManager;
        this.TAG = "AuthStateIsAuthenticatedStreamHandler";
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLoginEvent$lambda$0(AuthStateIsAuthenticatedStreamHandler authStateIsAuthenticatedStreamHandler) {
        PigeonEventSink<Boolean> pigeonEventSink = authStateIsAuthenticatedStreamHandler.pigeonSink;
        if (pigeonEventSink != null) {
            pigeonEventSink.success(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLogoutEvent$lambda$0(AuthStateIsAuthenticatedStreamHandler authStateIsAuthenticatedStreamHandler) {
        PigeonEventSink<Boolean> pigeonEventSink = authStateIsAuthenticatedStreamHandler.pigeonSink;
        if (pigeonEventSink != null) {
            pigeonEventSink.success(Boolean.FALSE);
        }
    }

    @Override // com.disney.dpep_profile.IsAuthenticatedStreamHandler, com.disney.dpep_profile.DxProfileApiPigeonEventChannelWrapper
    public void onCancel(@Nullable Object p0) {
        try {
            this.eventBus.unregister(this);
        } catch (Exception e) {
            e.getMessage();
        }
        this.pigeonSink = null;
    }

    @Override // com.disney.dpep_profile.IsAuthenticatedStreamHandler, com.disney.dpep_profile.DxProfileApiPigeonEventChannelWrapper
    public void onListen(@Nullable Object p0, @NotNull PigeonEventSink<Boolean> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.pigeonSink = sink;
        try {
            this.eventBus.register(this);
            AuthenticationManager authenticationManager = this.authenticationManager;
            sink.success(Boolean.valueOf(authenticationManager != null ? authenticationManager.isUserAuthenticated() : false));
        } catch (Exception e) {
            e.getMessage();
            sink.error("BUS_REGISTER_ERROR", "Failed to register to event bus: " + e.getMessage(), null);
        }
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.isSuccess();
        this.mainHandler.post(new Runnable() { // from class: com.disney.dpep_profile.a
            @Override // java.lang.Runnable
            public final void run() {
                AuthStateIsAuthenticatedStreamHandler.onLoginEvent$lambda$0(this.a);
            }
        });
    }

    @Subscribe
    public final void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.isSuccess();
        this.mainHandler.post(new Runnable() { // from class: com.disney.dpep_profile.b
            @Override // java.lang.Runnable
            public final void run() {
                AuthStateIsAuthenticatedStreamHandler.onLogoutEvent$lambda$0(this.a);
            }
        });
    }
}
