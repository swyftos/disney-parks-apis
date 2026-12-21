package com.go.disney.disneycruise.onboard.ui.globaleagle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GlobalEagleViewModelFactory implements ViewModelProvider.Factory {
    private final GlobalEagleRepository globalEagleRepository;
    private RemoteConfig remoteConfig;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    public GlobalEagleViewModelFactory(GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        this.globalEagleRepository = globalEagleRepository;
        this.remoteConfig = remoteConfig;
    }

    public GlobalEagleViewModel create(Class modelClass) {
        if (GlobalEagleViewModel.class.isAssignableFrom(modelClass)) {
            return new GlobalEagleViewModel(this.globalEagleRepository, this.remoteConfig);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
