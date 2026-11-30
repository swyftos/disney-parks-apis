package com.disney.wdpro.sag.scanner.di;

import com.disney.wdpro.sag.scanner.camera.CameraManager;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerModule_ProvideCameraManager$scan_and_go_lib_releaseFactory implements e<CameraManager> {
    private final ScannerModule module;

    private ScannerModule_ProvideCameraManager$scan_and_go_lib_releaseFactory(ScannerModule scannerModule) {
        this.module = scannerModule;
    }

    public static ScannerModule_ProvideCameraManager$scan_and_go_lib_releaseFactory create(ScannerModule scannerModule) {
        return new ScannerModule_ProvideCameraManager$scan_and_go_lib_releaseFactory(scannerModule);
    }

    public static CameraManager provideCameraManager$scan_and_go_lib_release(ScannerModule scannerModule) {
        return (CameraManager) i.e(scannerModule.provideCameraManager$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CameraManager m283get() {
        return provideCameraManager$scan_and_go_lib_release(this.module);
    }
}
