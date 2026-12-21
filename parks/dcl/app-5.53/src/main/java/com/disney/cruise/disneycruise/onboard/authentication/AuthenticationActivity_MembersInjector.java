package com.disney.cruise.disneycruise.onboard.authentication;

import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class AuthenticationActivity_MembersInjector implements MembersInjector<AuthenticationActivity> {
    public static void injectViewModelFactory(AuthenticationActivity instance, AuthenticationMainViewModelFactory viewModelFactory) {
        instance.viewModelFactory = viewModelFactory;
    }
}
