package com.go.disney.disneycruise.onboard.eservices.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.eservices.data.RoomServiceRepository;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class RoomServiceViewModelFactory implements ViewModelProvider.Factory {
    private final RoomServiceRepository repository;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public RoomServiceViewModelFactory(RoomServiceRepository roomServiceRepository) {
        this.repository = roomServiceRepository;
    }

    public RoomServiceViewModel create(Class cls) {
        if (RoomServiceViewModel.class.isAssignableFrom(cls)) {
            return new RoomServiceViewModel(this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
