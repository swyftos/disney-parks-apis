package com.disney.id.android.services;

import com.disney.id.android.Session;
import com.disney.id.android.tracker.Tracker;
import im0.a;
import im0.b;
import javax.inject.Provider;
import jm0.d;

/* JADX INFO: loaded from: classes32.dex */
public final class GuestControllerResponseInterceptor_MembersInjector implements b<GuestControllerResponseInterceptor> {
    private final Provider<Session> sessionProvider;
    private final Provider<Tracker> trackerProvider;

    public GuestControllerResponseInterceptor_MembersInjector(Provider<Tracker> provider, Provider<Session> provider2) {
        this.trackerProvider = provider;
        this.sessionProvider = provider2;
    }

    public static b<GuestControllerResponseInterceptor> create(Provider<Tracker> provider, Provider<Session> provider2) {
        return new GuestControllerResponseInterceptor_MembersInjector(provider, provider2);
    }

    public static void injectSession(GuestControllerResponseInterceptor guestControllerResponseInterceptor, a<Session> aVar) {
        guestControllerResponseInterceptor.session = aVar;
    }

    public static void injectTracker(GuestControllerResponseInterceptor guestControllerResponseInterceptor, Tracker tracker) {
        guestControllerResponseInterceptor.tracker = tracker;
    }

    public void injectMembers(GuestControllerResponseInterceptor guestControllerResponseInterceptor) {
        injectTracker(guestControllerResponseInterceptor, (Tracker) this.trackerProvider.get());
        injectSession(guestControllerResponseInterceptor, d.b(this.sessionProvider));
    }
}
