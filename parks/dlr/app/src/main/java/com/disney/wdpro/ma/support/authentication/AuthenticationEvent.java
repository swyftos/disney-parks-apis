package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "GuestLoggedIn", "GuestLoggedOut", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent$GuestLoggedIn;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent$GuestLoggedOut;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AuthenticationEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent$GuestLoggedIn;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", "<init>", "()V", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GuestLoggedIn extends AuthenticationEvent {

        @NotNull
        public static final GuestLoggedIn INSTANCE = new GuestLoggedIn();

        private GuestLoggedIn() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent$GuestLoggedOut;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", "<init>", "()V", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GuestLoggedOut extends AuthenticationEvent {

        @NotNull
        public static final GuestLoggedOut INSTANCE = new GuestLoggedOut();

        private GuestLoggedOut() {
            super(null);
        }
    }

    public /* synthetic */ AuthenticationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AuthenticationEvent() {
    }
}
