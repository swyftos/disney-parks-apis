package com.disney.wdpro.support.barcode;

import com.disney.wdpro.scanner.zxing.client.managers.ScanAreaManagerImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoOverlayScanManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/barcode/NoOverlayScanManager;", "Lcom/disney/wdpro/scanner/zxing/client/managers/ScanAreaManagerImpl;", "()V", "showScanAreaOverlay", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NoOverlayScanManager extends ScanAreaManagerImpl {
    public boolean showScanAreaOverlay() {
        return false;
    }
}
