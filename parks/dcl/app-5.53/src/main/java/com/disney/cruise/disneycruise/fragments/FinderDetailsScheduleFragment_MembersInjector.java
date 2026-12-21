package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.go.disney.disneycruise.cache.GuestData;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FinderDetailsScheduleFragment_MembersInjector implements MembersInjector<FinderDetailsScheduleFragment> {
    public static void injectAuthenticationStatusViewModelFactory(FinderDetailsScheduleFragment instance, AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory) {
        instance.authenticationStatusViewModelFactory = authenticationStatusViewModelFactory;
    }

    public static void injectGuestData(FinderDetailsScheduleFragment instance, GuestData guestData) {
        instance.guestData = guestData;
    }
}
