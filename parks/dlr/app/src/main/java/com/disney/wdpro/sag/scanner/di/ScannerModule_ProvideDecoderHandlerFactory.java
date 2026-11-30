package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.scanner.decoder.DecoderActivityHandler;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerModule_ProvideDecoderHandlerFactory implements e<DecoderActivityHandler> {
    private final j<CameraManager> cameraManagerProvider;
    private final ScannerModule module;

    private ScannerModule_ProvideDecoderHandlerFactory(ScannerModule scannerModule, j<CameraManager> jVar) {
        this.module = scannerModule;
        this.cameraManagerProvider = jVar;
    }

    public static ScannerModule_ProvideDecoderHandlerFactory create(ScannerModule scannerModule, j<CameraManager> jVar) {
        return new ScannerModule_ProvideDecoderHandlerFactory(scannerModule, jVar);
    }

    public static DecoderActivityHandler provideDecoderHandler(ScannerModule scannerModule, CameraManager cameraManager) {
        return (DecoderActivityHandler) i.e(scannerModule.provideDecoderHandler(cameraManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DecoderActivityHandler m284get() {
        return provideDecoderHandler(this.module, (CameraManager) this.cameraManagerProvider.get());
    }
}
