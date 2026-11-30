package com.disney.id.android.dependencyinjection;

import com.disney.id.android.core.user.UserHolder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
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
    public UserHolder m107get() {
        return provideUserHolder(this.module);
    }
}
