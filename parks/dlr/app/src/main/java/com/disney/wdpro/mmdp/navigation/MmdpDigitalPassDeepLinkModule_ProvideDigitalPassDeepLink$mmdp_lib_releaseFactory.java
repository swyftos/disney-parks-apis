package com.disney.wdpro.mmdp.navigation;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpDigitalPassDeepLinkModule_ProvideDigitalPassDeepLink$mmdp_lib_releaseFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final j<MmdpIsDigitalPassEnabledForAppVersionUseCase> isDigitalPassEnabledForAppVersionProvider;
    private final MmdpDigitalPassDeepLinkModule module;

    private MmdpDigitalPassDeepLinkModule_ProvideDigitalPassDeepLink$mmdp_lib_releaseFactory(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, j<Context> jVar, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar2) {
        this.module = mmdpDigitalPassDeepLinkModule;
        this.contextProvider = jVar;
        this.isDigitalPassEnabledForAppVersionProvider = jVar2;
    }

    public static MmdpDigitalPassDeepLinkModule_ProvideDigitalPassDeepLink$mmdp_lib_releaseFactory create(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, j<Context> jVar, j<MmdpIsDigitalPassEnabledForAppVersionUseCase> jVar2) {
        return new MmdpDigitalPassDeepLinkModule_ProvideDigitalPassDeepLink$mmdp_lib_releaseFactory(mmdpDigitalPassDeepLinkModule, jVar, jVar2);
    }

    public static a0 provideDigitalPassDeepLink$mmdp_lib_release(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, Context context, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase) {
        return (a0) i.e(mmdpDigitalPassDeepLinkModule.provideDigitalPassDeepLink$mmdp_lib_release(context, mmdpIsDigitalPassEnabledForAppVersionUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m251get() {
        return provideDigitalPassDeepLink$mmdp_lib_release(this.module, (Context) this.contextProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.isDigitalPassEnabledForAppVersionProvider.get());
    }
}
