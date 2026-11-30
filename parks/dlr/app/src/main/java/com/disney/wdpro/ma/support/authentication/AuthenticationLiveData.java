package com.disney.wdpro.ma.support.authentication;

import androidx.lifecycle.m0;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/AuthenticationLiveData;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", "Lcom/squareup/otto/StickyEventBus;", "bus", "<init>", "(Lcom/squareup/otto/StickyEventBus;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onActive", "()V", "onInactive", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "event", "onLoggedInEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "onLoggedOutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "Lcom/squareup/otto/StickyEventBus;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AuthenticationLiveData extends m0<AuthenticationEvent> {

    @NotNull
    private final StickyEventBus bus;

    @Inject
    public AuthenticationLiveData(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        this.bus = stickyEventBus;
    }

    protected void onActive() {
        this.bus.register(this);
    }

    protected void onInactive() {
        this.bus.unregister(this);
    }

    @Subscribe
    public final void onLoggedInEvent(@NotNull ProfileManager.LoginDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        postValue(AuthenticationEvent.GuestLoggedIn.INSTANCE);
    }

    @Subscribe
    public final void onLoggedOutEvent(@NotNull ProfileManager.LogoutDataEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        postValue(AuthenticationEvent.GuestLoggedOut.INSTANCE);
    }
}
