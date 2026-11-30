package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.httpclient.h;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideCustomGsonDecoderFactory implements e<h.a> {
    private final ScanAndGoDataModule module;

    private ScanAndGoDataModule_ProvideCustomGsonDecoderFactory(ScanAndGoDataModule scanAndGoDataModule) {
        this.module = scanAndGoDataModule;
    }

    public static ScanAndGoDataModule_ProvideCustomGsonDecoderFactory create(ScanAndGoDataModule scanAndGoDataModule) {
        return new ScanAndGoDataModule_ProvideCustomGsonDecoderFactory(scanAndGoDataModule);
    }

    public static h.a provideCustomGsonDecoder(ScanAndGoDataModule scanAndGoDataModule) {
        return (h.a) i.e(scanAndGoDataModule.provideCustomGsonDecoder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public h.a m172get() {
        return provideCustomGsonDecoder(this.module);
    }
}
