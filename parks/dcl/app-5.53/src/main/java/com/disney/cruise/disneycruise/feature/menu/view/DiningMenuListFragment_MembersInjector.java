package com.disney.cruise.disneycruise.feature.menu.view;

import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DiningMenuListFragment_MembersInjector implements MembersInjector<DiningMenuListFragment> {
    public static void injectRemoteConfig(DiningMenuListFragment instance, RemoteConfig remoteConfig) {
        instance.remoteConfig = remoteConfig;
    }

    public static void injectMyPlansAnalytics(DiningMenuListFragment instance, MyPlansAnalytics myPlansAnalytics) {
        instance.myPlansAnalytics = myPlansAnalytics;
    }

    public static void injectRepository(DiningMenuListFragment instance, DiningMenuListRepository repository) {
        instance.repository = repository;
    }
}
