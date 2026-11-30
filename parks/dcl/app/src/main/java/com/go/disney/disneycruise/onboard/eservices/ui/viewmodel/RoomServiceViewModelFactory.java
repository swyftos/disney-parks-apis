package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class RoomServiceViewModelFactory implements ViewModelProvider.Factory {
    private final RoomServiceRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public RoomServiceViewModelFactory(RoomServiceRepository roomServiceRepository) {
        this.repository = roomServiceRepository;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public RoomServiceViewModel create(Class cls) {
        if (RoomServiceViewModel.class.isAssignableFrom(cls)) {
            return new RoomServiceViewModel(this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
