package com.disney.hkdlcore.di;

import com.disney.wdpro.httpclient.h;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideDecoderFactory implements e<h> {
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideDecoderFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        this.module = hKDLCoreSampleEnvironmentModule;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideDecoderFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return new HKDLCoreSampleEnvironmentModule_ProvideDecoderFactory(hKDLCoreSampleEnvironmentModule);
    }

    public static h provideDecoder(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return (h) i.e(hKDLCoreSampleEnvironmentModule.provideDecoder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public h m311get() {
        return provideDecoder(this.module);
    }
}
