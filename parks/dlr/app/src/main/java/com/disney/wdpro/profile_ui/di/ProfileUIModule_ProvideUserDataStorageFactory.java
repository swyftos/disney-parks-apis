package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.o;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ProfileUIModule_ProvideUserDataStorageFactory implements e<o> {
    private final j<Context> contextProvider;
    private final ProfileUIModule module;

    private ProfileUIModule_ProvideUserDataStorageFactory(ProfileUIModule profileUIModule, j<Context> jVar) {
        this.module = profileUIModule;
        this.contextProvider = jVar;
    }

    public static ProfileUIModule_ProvideUserDataStorageFactory create(ProfileUIModule profileUIModule, j<Context> jVar) {
        return new ProfileUIModule_ProvideUserDataStorageFactory(profileUIModule, jVar);
    }

    public static o provideUserDataStorage(ProfileUIModule profileUIModule, Context context) {
        return (o) i.e(profileUIModule.provideUserDataStorage(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public o m520get() {
        return provideUserDataStorage(this.module, (Context) this.contextProvider.get());
    }
}
