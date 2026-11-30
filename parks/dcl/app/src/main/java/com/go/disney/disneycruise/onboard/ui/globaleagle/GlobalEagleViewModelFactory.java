package com.go.disney.disneycruise.onboard.ui.globaleagle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalEagleViewModelFactory implements ViewModelProvider.Factory {
    private final GlobalEagleRepository globalEagleRepository;
    private RemoteConfig remoteConfig;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public GlobalEagleViewModelFactory(GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        this.globalEagleRepository = globalEagleRepository;
        this.remoteConfig = remoteConfig;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public GlobalEagleViewModel create(Class modelClass) {
        if (GlobalEagleViewModel.class.isAssignableFrom(modelClass)) {
            return new GlobalEagleViewModel(this.globalEagleRepository, this.remoteConfig);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
