package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class FinderViewModelFactory implements ViewModelProvider.Factory {
    private final Application application;
    private final FinderAnalytics finderAnalytics;
    private final FinderRepository finderRepository;
    private final RemoteConfig remoteConfig;
    private final RoomServiceRepository roomServiceRepository;
    private final OnBoardDclRouter router;

    public FinderViewModelFactory(Application application, RoomServiceRepository roomServiceRepository, FinderAnalytics finderAnalytics, FinderRepository finderRepository, RemoteConfig remoteConfig, OnBoardDclRouter router) {
        this.application = application;
        this.roomServiceRepository = roomServiceRepository;
        this.finderAnalytics = finderAnalytics;
        this.finderRepository = finderRepository;
        this.remoteConfig = remoteConfig;
        this.router = router;
    }

    public FinderViewModel create(Class modelClass) {
        return new FinderViewModel(this.application, this.roomServiceRepository, this.finderAnalytics, this.finderRepository, this.remoteConfig, this.router);
    }
}
