package com.disney.wdpro.mmdp.api.di;

import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.mmdp.api.DigitalPassImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDigitalPassModule_ProvideDigitalPass$mmdp_api_releaseFactory implements e<DigitalPass> {
    private final j<DigitalPassImpl> digitalPassImplProvider;
    private final MmdpDigitalPassModule module;

    private MmdpDigitalPassModule_ProvideDigitalPass$mmdp_api_releaseFactory(MmdpDigitalPassModule mmdpDigitalPassModule, j<DigitalPassImpl> jVar) {
        this.module = mmdpDigitalPassModule;
        this.digitalPassImplProvider = jVar;
    }

    public static MmdpDigitalPassModule_ProvideDigitalPass$mmdp_api_releaseFactory create(MmdpDigitalPassModule mmdpDigitalPassModule, j<DigitalPassImpl> jVar) {
        return new MmdpDigitalPassModule_ProvideDigitalPass$mmdp_api_releaseFactory(mmdpDigitalPassModule, jVar);
    }

    public static DigitalPass provideDigitalPass$mmdp_api_release(MmdpDigitalPassModule mmdpDigitalPassModule, DigitalPassImpl digitalPassImpl) {
        return (DigitalPass) i.e(mmdpDigitalPassModule.provideDigitalPass$mmdp_api_release(digitalPassImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DigitalPass m12get() {
        return provideDigitalPass$mmdp_api_release(this.module, (DigitalPassImpl) this.digitalPassImplProvider.get());
    }
}
