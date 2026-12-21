package com.disney.id.android.services;

import com.disney.id.android.Session;
import com.disney.id.android.tracker.Tracker;
import dagger.Lazy;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GuestControllerResponseInterceptor_MembersInjector implements MembersInjector<GuestControllerResponseInterceptor> {
    public static void injectTracker(GuestControllerResponseInterceptor guestControllerResponseInterceptor, Tracker tracker) {
        guestControllerResponseInterceptor.tracker = tracker;
    }

    public static void injectSession(GuestControllerResponseInterceptor guestControllerResponseInterceptor, Lazy<Session> lazy) {
        guestControllerResponseInterceptor.session = lazy;
    }
}
