package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class ProfileUIModule_ProvideUserDataStorageFactory implements e<UserDataStorage> {
    private final j<Context> contextProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideUserDataStorageFactory(ProfileUIModule profileUIModule, j<Context> jVar) {
        this.module = profileUIModule;
        this.contextProvider = jVar;
    }

    public static ProfileUIModule_ProvideUserDataStorageFactory create(ProfileUIModule profileUIModule, j<Context> jVar) {
        return new ProfileUIModule_ProvideUserDataStorageFactory(profileUIModule, jVar);
    }

    public static UserDataStorage provideUserDataStorage(ProfileUIModule profileUIModule, Context context) {
        return (UserDataStorage) i.e(profileUIModule.provideUserDataStorage(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserDataStorage m520get() {
        return provideUserDataStorage(this.module, (Context) this.contextProvider.get());
    }
}
