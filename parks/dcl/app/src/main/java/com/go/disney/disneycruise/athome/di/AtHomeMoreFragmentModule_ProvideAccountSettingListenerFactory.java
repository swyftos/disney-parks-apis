package com.go.disney.disneycruise.athome.di;

import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory implements Factory<AccountSettingListener> {
    private final AtHomeMoreFragmentModule module;

    private AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory(AtHomeMoreFragmentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public AccountSettingListener get() {
        return provideAccountSettingListener(this.module);
    }

    public static AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory create(AtHomeMoreFragmentModule module) {
        return new AtHomeMoreFragmentModule_ProvideAccountSettingListenerFactory(module);
    }

    public static AccountSettingListener provideAccountSettingListener(AtHomeMoreFragmentModule instance) {
        return (AccountSettingListener) Preconditions.checkNotNullFromProvides(instance.provideAccountSettingListener());
    }
}
