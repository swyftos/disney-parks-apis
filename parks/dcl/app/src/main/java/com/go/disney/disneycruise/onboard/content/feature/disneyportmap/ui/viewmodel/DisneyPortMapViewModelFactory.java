package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.DisneyPortMapRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import javax.inject.Inject;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class DisneyPortMapViewModelFactory implements ViewModelProvider.Factory {
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private final DisneyPortMapRepository repository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DisneyPortMapViewModelFactory(DisneyPortMapRepository repository, RefreshSchedulerLiveData refreshSchedulerLiveData, ShipConnectivityLiveData shipConnectivityLiveData) {
        this.repository = repository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (DisneyPortMapViewModel.class.isAssignableFrom(modelClass)) {
            return new DisneyPortMapViewModel(this.repository, this.refreshSchedulerLiveData, this.shipConnectivityLiveData);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
