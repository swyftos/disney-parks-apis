package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManagerImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory implements Factory<MbleCoreManager> {
    private final Provider<MbleCoreManagerImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory(MbleCoreModule module, Provider<MbleCoreManagerImpl> implProvider) {
        this.module = module;
        this.implProvider = implProvider;
    }

    @Override // javax.inject.Provider
    public MbleCoreManager get() {
        return providesMbleCoreManager$magic_ble_core_lib_release(this.module, this.implProvider.get());
    }

    public static MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule module, Provider<MbleCoreManagerImpl> implProvider) {
        return new MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory(module, implProvider);
    }

    public static MbleCoreManager providesMbleCoreManager$magic_ble_core_lib_release(MbleCoreModule instance, MbleCoreManagerImpl impl) {
        return (MbleCoreManager) Preconditions.checkNotNullFromProvides(instance.providesMbleCoreManager$magic_ble_core_lib_release(impl));
    }
}
