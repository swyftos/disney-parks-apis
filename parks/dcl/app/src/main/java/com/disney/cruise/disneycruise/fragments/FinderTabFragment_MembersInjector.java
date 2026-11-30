package com.disney.cruise.disneycruise.fragments;

import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class FinderTabFragment_MembersInjector implements MembersInjector<FinderTabFragment> {
    public static void injectAuthenticationStatusViewModelFactory(FinderTabFragment instance, AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory) {
        instance.authenticationStatusViewModelFactory = authenticationStatusViewModelFactory;
    }
}
