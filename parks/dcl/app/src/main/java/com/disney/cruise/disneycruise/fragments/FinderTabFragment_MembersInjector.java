package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class FinderTabFragment_MembersInjector implements MembersInjector<FinderTabFragment> {
    public static void injectAuthenticationStatusViewModelFactory(FinderTabFragment instance, AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory) {
        instance.authenticationStatusViewModelFactory = authenticationStatusViewModelFactory;
    }
}
