package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.storage.account.AccountAccess;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideAccountAccessFactory implements Factory<AccountAccess> {
    private final Provider<Context> appContextProvider;
    private final DIModule module;

    private DIModule_ProvideAccountAccessFactory(DIModule module, Provider<Context> appContextProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AccountAccess m345get() {
        return provideAccountAccess(this.module, (Context) this.appContextProvider.get());
    }

    public static DIModule_ProvideAccountAccessFactory create(DIModule module, Provider<Context> appContextProvider) {
        return new DIModule_ProvideAccountAccessFactory(module, appContextProvider);
    }

    public static AccountAccess provideAccountAccess(DIModule instance, Context appContext) {
        return (AccountAccess) Preconditions.checkNotNullFromProvides(instance.provideAccountAccess(appContext));
    }
}
