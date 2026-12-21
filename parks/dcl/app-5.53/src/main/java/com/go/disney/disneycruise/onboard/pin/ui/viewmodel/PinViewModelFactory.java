package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PinViewModelFactory implements ViewModelProvider.Factory {
    private final PinRepository pinRepository;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public PinViewModelFactory(PinRepository pinRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        this.pinRepository = pinRepository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public PinViewModel create(Class cls) {
        return new PinViewModel(this.pinRepository, this.refreshSchedulerLiveData, this.shipConnectivityLiveData);
    }
}
