package com.disney.wdpro.scanner.zxing.client.managers;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import ne0.b;

/* JADX INFO: loaded from: classes27.dex */
@Instrumented
public class ScanAreaManagerImpl implements ScanAreaManager {
    protected static final int MAX_FRAME_HEIGHT = 1440;
    protected static final int MAX_FRAME_WIDTH = 2560;
    protected static final int MIN_FRAME_HEIGHT = 120;
    protected static final int MIN_FRAME_WIDTH = 120;
    protected static final int PADDING = 32;
    private static int offSet;
    private final String TAG = getClass().getSimpleName();
    private Rect framingRect;

    public ScanAreaManagerImpl() {
        offSet = (int) TypedValue.applyDimension(1, 32.0f, Resources.getSystem().getDisplayMetrics());
    }

    protected static int findDesiredDimensionInRange(int i, int i2, int i3) throws IllegalArgumentException {
        int i4 = i - offSet;
        if (i4 >= i2) {
            return i4 > i3 ? i3 : i4;
        }
        throw new IllegalArgumentException("The requested scan area dimension has hit the minimal allowed value! The used ScanAreaManager doesn't accept such small scan area! Please increase the dimension or use a different ScanAreaManager");
    }

    private int findDesiredScanAreaHeight(int i) throws IllegalArgumentException {
        return findDesiredDimensionInRange(i, 120, MAX_FRAME_HEIGHT);
    }

    private int findDesiredScanAreaWidth(int i) throws IllegalArgumentException {
        return findDesiredDimensionInRange(i, 120, MAX_FRAME_WIDTH);
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
    public int getScanAreaBackgroundDrawable() {
        return b.scanner_frame;
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
    public boolean isScanAreaOrientationAware() {
        return true;
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
    public synchronized Rect setAndGetScanAreaRect(Point point) throws IllegalArgumentException {
        try {
            if (this.framingRect == null) {
                if (point == null) {
                    return null;
                }
                int iFindDesiredScanAreaWidth = findDesiredScanAreaWidth(point.x);
                int iFindDesiredScanAreaHeight = findDesiredScanAreaHeight(point.y);
                int i = offSet;
                this.framingRect = new Rect(i, i, iFindDesiredScanAreaWidth, iFindDesiredScanAreaHeight);
                LogInstrumentation.d(this.TAG, "Calculated scanning rect: " + this.framingRect);
            }
            return this.framingRect;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
    public boolean showScanAreaOverlay() {
        return true;
    }
}
