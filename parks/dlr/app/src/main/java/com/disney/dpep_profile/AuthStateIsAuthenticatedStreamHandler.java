package com.disney.dpep_profile;

import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/dpep_profile/AuthStateIsAuthenticatedStreamHandler;", "Lcom/disney/dpep_profile/IsAuthenticatedStreamHandler;", "Lcom/squareup/otto/StickyEventBus;", "eventBus", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "p0", "Lcom/disney/dpep_profile/PigeonEventSink;", "", "sink", "", "onListen", "(Ljava/lang/Object;Lcom/disney/dpep_profile/PigeonEventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "event", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "TAG", "Ljava/lang/String;", "pigeonSink", "Lcom/disney/dpep_profile/PigeonEventSink;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "dpep_profile_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AuthStateIsAuthenticatedStreamHandler extends IsAuthenticatedStreamHandler {

    @NotNull
    private final String TAG;

    @Nullable
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final StickyEventBus eventBus;

    @NotNull
    private final Handler mainHandler;

    @Nullable
    private PigeonEventSink<Boolean> pigeonSink;

    public AuthStateIsAuthenticatedStreamHandler(@NotNull StickyEventBus stickyEventBus, @Nullable com.disney.wdpro.httpclient.authentication.f fVar) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "eventBus");
        this.eventBus = stickyEventBus;
        this.authenticationManager = fVar;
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
            com.disney.wdpro.httpclient.authentication.f fVar = this.authenticationManager;
            sink.success(Boolean.valueOf(fVar != null ? fVar.isUserAuthenticated() : false));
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
