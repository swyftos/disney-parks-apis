package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.PreferenceCenterRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PreferenceCenterViewModelFactory implements ViewModelProvider.Factory {
    private final PreferenceCenterRepository preferenceCenterRepository;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    public PreferenceCenterViewModelFactory(PreferenceCenterRepository preferenceCenterRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        this.preferenceCenterRepository = preferenceCenterRepository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (PreferenceCenterViewModel.class.isAssignableFrom(modelClass)) {
            return new PreferenceCenterViewModel(this.preferenceCenterRepository, this.refreshSchedulerLiveData, this.shipConnectivityLiveData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
