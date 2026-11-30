package com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class ShipTipsViewModelFactory implements ViewModelProvider.Factory {
    private final ShipTipsRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public ShipTipsViewModelFactory(ShipTipsRepository repository) {
        this.repository = repository;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (ShipTipsViewModel.class.isAssignableFrom(modelClass)) {
            return new ShipTipsViewModel(this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
