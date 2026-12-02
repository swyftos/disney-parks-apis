package com.disney.cruise.disneycruise.onboard.authentication;

import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class AuthenticationFragment_MembersInjector implements MembersInjector<AuthenticationFragment> {
    public static void injectRemoteConfig(AuthenticationFragment instance, RemoteConfig remoteConfig) {
        instance.remoteConfig = remoteConfig;
    }

    public static void injectAuthenticationViewModelFactory(AuthenticationFragment instance, AuthenticationViewModelFactory authenticationViewModelFactory) {
        instance.authenticationViewModelFactory = authenticationViewModelFactory;
    }

    public static void injectLoadAtHomeDataViewModelFactory(AuthenticationFragment instance, LoadAtHomeDataViewModelFactory loadAtHomeDataViewModelFactory) {
        instance.loadAtHomeDataViewModelFactory = loadAtHomeDataViewModelFactory;
    }
}
