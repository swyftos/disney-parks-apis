package com.go.disney.disneycruise.onboard.ui.globaleagle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegistrationState;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
public class GlobalEagleViewModel extends ViewModel {
    private final GlobalEagleRepository globalEagleRepository;
    private RemoteConfig remoteConfig;

    public GlobalEagleViewModel(GlobalEagleRepository globalEagleRepository, RemoteConfig remoteConfig) {
        this.globalEagleRepository = globalEagleRepository;
        this.remoteConfig = remoteConfig;
    }

    public LiveData<GlobalEagleRegistrationState> getRegistrationStateLiveData() {
        return this.globalEagleRepository.getRegistrationStateLiveData();
    }

    public void executeRegistrationProcess() {
        executeRegistrationProcess(false);
    }

    public void executeRegistrationProcess(boolean forced) {
        if (this.remoteConfig.isGlobalEagleToggleEnabled()) {
            this.globalEagleRepository.executeRegistrationProcess(forced);
        }
    }
}
