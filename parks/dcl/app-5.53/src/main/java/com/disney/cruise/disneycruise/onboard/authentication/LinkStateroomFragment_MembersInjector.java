package com.disney.cruise.disneycruise.onboard.authentication;

import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class LinkStateroomFragment_MembersInjector implements MembersInjector<LinkStateroomFragment> {
    public static void injectRemoteConfig(LinkStateroomFragment instance, RemoteConfig remoteConfig) {
        instance.remoteConfig = remoteConfig;
    }

    public static void injectLinkStateroomViewModelFactory(LinkStateroomFragment instance, LinkStateroomViewModelFactory linkStateroomViewModelFactory) {
        instance.linkStateroomViewModelFactory = linkStateroomViewModelFactory;
    }

    public static void injectLoadAtHomeDataViewModelFactory(LinkStateroomFragment instance, LoadAtHomeDataViewModelFactory loadAtHomeDataViewModelFactory) {
        instance.loadAtHomeDataViewModelFactory = loadAtHomeDataViewModelFactory;
    }
}
