package com.disney.id.android.core.swid;

import bl0.b;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class SWIDController_MembersInjector implements b<SWIDController> {
    private final j<LocalStorage> unsecureStorageProvider;

    private SWIDController_MembersInjector(j<LocalStorage> jVar) {
        this.unsecureStorageProvider = jVar;
    }

    public static b<SWIDController> create(j<LocalStorage> jVar) {
        return new SWIDController_MembersInjector(jVar);
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(SWIDController sWIDController, LocalStorage localStorage) {
        sWIDController.unsecureStorage = localStorage;
    }

    public void injectMembers(SWIDController sWIDController) {
        injectUnsecureStorage(sWIDController, (LocalStorage) this.unsecureStorageProvider.get());
    }
}
