package com.disney.id.android.services;

import com.disney.id.android.Session;
import com.disney.id.android.tracker.Tracker;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class GuestControllerResponseInterceptor_MembersInjector implements MembersInjector<GuestControllerResponseInterceptor> {
    private final Provider<Session> sessionProvider;
    private final Provider<Tracker> trackerProvider;

    public GuestControllerResponseInterceptor_MembersInjector(Provider<Tracker> provider, Provider<Session> provider2) {
        this.trackerProvider = provider;
        this.sessionProvider = provider2;
    }

    public static MembersInjector<GuestControllerResponseInterceptor> create(Provider<Tracker> provider, Provider<Session> provider2) {
        return new GuestControllerResponseInterceptor_MembersInjector(provider, provider2);
    }

    public void injectMembers(GuestControllerResponseInterceptor guestControllerResponseInterceptor) {
        injectTracker(guestControllerResponseInterceptor, (Tracker) this.trackerProvider.get());
        injectSession(guestControllerResponseInterceptor, DoubleCheck.lazy(this.sessionProvider));
    }

    public static void injectTracker(GuestControllerResponseInterceptor guestControllerResponseInterceptor, Tracker tracker) {
        guestControllerResponseInterceptor.tracker = tracker;
    }

    public static void injectSession(GuestControllerResponseInterceptor guestControllerResponseInterceptor, Lazy<Session> lazy) {
        guestControllerResponseInterceptor.session = lazy;
    }
}
