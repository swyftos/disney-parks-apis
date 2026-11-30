package com.go.disney.disneycruise.onboard.pin.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.pin.data.PinRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class PinViewModelFactory implements ViewModelProvider.Factory {
    private final PinRepository pinRepository;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public PinViewModelFactory(PinRepository pinRepository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        this.pinRepository = pinRepository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public PinViewModel create(Class cls) {
        return new PinViewModel(this.pinRepository, this.refreshSchedulerLiveData, this.shipConnectivityLiveData);
    }
}
