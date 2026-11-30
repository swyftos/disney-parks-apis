package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactory;
import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesModule_ProvideManagePassesViewFactory$mmdp_lib_releaseFactory implements e<MmdpManagePassesViewFactory> {
    private final j<MmdpManagePassesViewFactoryImpl> factoryProvider;
    private final MmdpManagePassesModule module;

    private MmdpManagePassesModule_ProvideManagePassesViewFactory$mmdp_lib_releaseFactory(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpManagePassesViewFactoryImpl> jVar) {
        this.module = mmdpManagePassesModule;
        this.factoryProvider = jVar;
    }

    public static MmdpManagePassesModule_ProvideManagePassesViewFactory$mmdp_lib_releaseFactory create(MmdpManagePassesModule mmdpManagePassesModule, j<MmdpManagePassesViewFactoryImpl> jVar) {
        return new MmdpManagePassesModule_ProvideManagePassesViewFactory$mmdp_lib_releaseFactory(mmdpManagePassesModule, jVar);
    }

    public static MmdpManagePassesViewFactory provideManagePassesViewFactory$mmdp_lib_release(MmdpManagePassesModule mmdpManagePassesModule, MmdpManagePassesViewFactoryImpl mmdpManagePassesViewFactoryImpl) {
        return (MmdpManagePassesViewFactory) i.e(mmdpManagePassesModule.provideManagePassesViewFactory$mmdp_lib_release(mmdpManagePassesViewFactoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesViewFactory m242get() {
        return provideManagePassesViewFactory$mmdp_lib_release(this.module, (MmdpManagePassesViewFactoryImpl) this.factoryProvider.get());
    }
}
