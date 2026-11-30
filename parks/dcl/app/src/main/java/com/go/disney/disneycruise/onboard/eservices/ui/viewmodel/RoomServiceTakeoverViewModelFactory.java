package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceTakeoverRepository;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceTakeoverViewModelFactory implements ViewModelProvider.Factory {
    private final EservicesMetricsAnalytics analytics;
    private final RoomServiceTakeoverRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public RoomServiceTakeoverViewModelFactory(RoomServiceTakeoverRepository roomServiceTakeoverRepository, EservicesMetricsAnalytics eservicesMetricsAnalytics) {
        this.repository = roomServiceTakeoverRepository;
        this.analytics = eservicesMetricsAnalytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public RoomServiceTakeoverViewModel create(Class cls) {
        if (RoomServiceTakeoverViewModel.class.isAssignableFrom(cls)) {
            return new RoomServiceTakeoverViewModel(this.repository, this.analytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
