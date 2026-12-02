package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class FinderDetailsScheduleFragment_MembersInjector implements MembersInjector<FinderDetailsScheduleFragment> {
    public static void injectAuthenticationStatusViewModelFactory(FinderDetailsScheduleFragment instance, AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory) {
        instance.authenticationStatusViewModelFactory = authenticationStatusViewModelFactory;
    }

    public static void injectGuestData(FinderDetailsScheduleFragment instance, GuestData guestData) {
        instance.guestData = guestData;
    }
}
