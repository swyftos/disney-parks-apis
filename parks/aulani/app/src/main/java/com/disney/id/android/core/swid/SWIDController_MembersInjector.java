package com.disney.id.android.core.swid;

import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SWIDController_MembersInjector implements MembersInjector<SWIDController> {
    private final Provider<LocalStorage> unsecureStorageProvider;

    private SWIDController_MembersInjector(Provider<LocalStorage> unsecureStorageProvider) {
        this.unsecureStorageProvider = unsecureStorageProvider;
    }

    public static MembersInjector<SWIDController> create(Provider<LocalStorage> unsecureStorageProvider) {
        return new SWIDController_MembersInjector(unsecureStorageProvider);
    }

    public void injectMembers(SWIDController instance) {
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(SWIDController instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }
}
