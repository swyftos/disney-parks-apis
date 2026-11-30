package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes32.dex */
public final class SWIDController_MembersInjector implements im0.b<SWIDController> {
    private final Provider<LocalStorage> storageProvider;

    public SWIDController_MembersInjector(Provider<LocalStorage> provider) {
        this.storageProvider = provider;
    }

    public static im0.b<SWIDController> create(Provider<LocalStorage> provider) {
        return new SWIDController_MembersInjector(provider);
    }

    public static void injectStorage(SWIDController sWIDController, LocalStorage localStorage) {
        sWIDController.storage = localStorage;
    }

    public void injectMembers(SWIDController sWIDController) {
        injectStorage(sWIDController, (LocalStorage) this.storageProvider.get());
    }
}
