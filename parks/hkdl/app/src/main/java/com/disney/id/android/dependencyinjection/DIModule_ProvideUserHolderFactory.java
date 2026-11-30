package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.user.UserHolder;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideUserHolderFactory implements e<UserHolder> {
    private final DIModule module;

    private DIModule_ProvideUserHolderFactory(DIModule dIModule) {
        this.module = dIModule;
    }

    public static DIModule_ProvideUserHolderFactory create(DIModule dIModule) {
        return new DIModule_ProvideUserHolderFactory(dIModule);
    }

    public static UserHolder provideUserHolder(DIModule dIModule) {
        return (UserHolder) i.e(dIModule.provideUserHolder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserHolder m212get() {
        return provideUserHolder(this.module);
    }
}
