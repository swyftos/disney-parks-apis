package com.go.disney.disneycruise.onboard.legacyfolio.ui;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class FolioViewModelFactory implements ViewModelProvider.Factory {
    private final FolioMetricsAnalytics folioMetricsAnalytics;
    private final FolioRepository folioRepository;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public FolioViewModelFactory(FolioRepository folioRepository, ShipConnectivityLiveData shipConnectivityLiveData, FolioMetricsAnalytics folioMetricsAnalytics) {
        this.folioRepository = folioRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.folioMetricsAnalytics = folioMetricsAnalytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (FolioViewModel.class.isAssignableFrom(modelClass)) {
            return new FolioViewModel(this.folioRepository, this.shipConnectivityLiveData, this.folioMetricsAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
