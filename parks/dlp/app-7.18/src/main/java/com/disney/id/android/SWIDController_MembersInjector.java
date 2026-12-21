package com.disney.id.android;

import com.disney.id.android.localdata.LocalStorage;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class SWIDController_MembersInjector implements MembersInjector<SWIDController> {
    private final Provider storageProvider;

    public SWIDController_MembersInjector(Provider<LocalStorage> provider) {
        this.storageProvider = provider;
    }

    public static MembersInjector<SWIDController> create(Provider<LocalStorage> provider) {
        return new SWIDController_MembersInjector(provider);
    }

    public void injectMembers(SWIDController sWIDController) {
        injectStorage(sWIDController, (LocalStorage) this.storageProvider.get());
    }

    @InjectedFieldSignature("com.disney.id.android.SWIDController.storage")
    public static void injectStorage(SWIDController sWIDController, LocalStorage localStorage) {
        sWIDController.storage = localStorage;
    }
}
