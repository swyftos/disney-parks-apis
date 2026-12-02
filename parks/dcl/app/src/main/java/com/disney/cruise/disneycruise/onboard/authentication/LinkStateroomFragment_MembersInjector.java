package com.disney.cruise.disneycruise.onboard.authentication;

import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
