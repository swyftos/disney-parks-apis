package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class GoingAshoreInfoViewModelFactory implements ViewModelProvider.Factory {
    private final GoingAshoreInfoRepository repository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public GoingAshoreInfoViewModelFactory(GoingAshoreInfoRepository repository) {
        this.repository = repository;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (GoingAshoreInfoViewModel.class.isAssignableFrom(modelClass)) {
            return new GoingAshoreInfoViewModel(this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
