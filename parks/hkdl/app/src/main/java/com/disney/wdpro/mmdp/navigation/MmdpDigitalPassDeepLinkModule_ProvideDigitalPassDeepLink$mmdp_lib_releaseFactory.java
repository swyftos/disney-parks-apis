package com.disney.wdpro.mmdp.navigation;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.x;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDigitalPassDeepLinkModule_ProvideDigitalPassDeepLink$mmdp_lib_releaseFactory implements e<x> {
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

    public static x provideDigitalPassDeepLink$mmdp_lib_release(MmdpDigitalPassDeepLinkModule mmdpDigitalPassDeepLinkModule, Context context, MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase) {
        return (x) i.e(mmdpDigitalPassDeepLinkModule.provideDigitalPassDeepLink$mmdp_lib_release(context, mmdpIsDigitalPassEnabledForAppVersionUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public x m251get() {
        return provideDigitalPassDeepLink$mmdp_lib_release(this.module, (Context) this.contextProvider.get(), (MmdpIsDigitalPassEnabledForAppVersionUseCase) this.isDigitalPassEnabledForAppVersionProvider.get());
    }
}
