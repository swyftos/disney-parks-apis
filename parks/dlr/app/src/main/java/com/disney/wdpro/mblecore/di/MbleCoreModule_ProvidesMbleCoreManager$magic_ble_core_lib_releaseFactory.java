package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory implements e<MbleCoreManager> {
    private final j<MbleCoreManagerImpl> implProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory(MbleCoreModule mbleCoreModule, j<MbleCoreManagerImpl> jVar) {
        this.module = mbleCoreModule;
        this.implProvider = jVar;
    }

    public static MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory create(MbleCoreModule mbleCoreModule, j<MbleCoreManagerImpl> jVar) {
        return new MbleCoreModule_ProvidesMbleCoreManager$magic_ble_core_lib_releaseFactory(mbleCoreModule, jVar);
    }

    public static MbleCoreManager providesMbleCoreManager$magic_ble_core_lib_release(MbleCoreModule mbleCoreModule, MbleCoreManagerImpl mbleCoreManagerImpl) {
        return (MbleCoreManager) i.e(mbleCoreModule.providesMbleCoreManager$magic_ble_core_lib_release(mbleCoreManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreManager m58get() {
        return providesMbleCoreManager$magic_ble_core_lib_release(this.module, (MbleCoreManagerImpl) this.implProvider.get());
    }
}
