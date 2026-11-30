package com.disney.wdpro.scanner.zxing.client.interfaces;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ScanAreaManager {
    int getScanAreaBackgroundDrawable();

    boolean isScanAreaOrientationAware();

    Rect setAndGetScanAreaRect(Point point);

    boolean showScanAreaOverlay();
}
