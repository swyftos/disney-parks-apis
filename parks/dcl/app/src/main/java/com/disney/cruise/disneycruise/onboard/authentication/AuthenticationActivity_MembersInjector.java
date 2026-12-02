package com.disney.cruise.disneycruise.onboard.authentication;

import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AuthenticationActivity_MembersInjector implements MembersInjector<AuthenticationActivity> {
    public static void injectViewModelFactory(AuthenticationActivity instance, AuthenticationMainViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
