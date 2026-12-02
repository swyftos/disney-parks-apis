package com.disney.cruise.disneycruise.feature.menu.view;

import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
