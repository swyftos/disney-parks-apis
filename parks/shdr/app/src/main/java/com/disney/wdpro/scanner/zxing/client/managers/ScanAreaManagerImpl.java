package com.disney.wdpro.scanner.zxing.client.managers;

import android.graphics.Point;
import android.graphics.Rect;
import com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager;
import com.google.zxing.client.android.R$drawable;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ScanAreaManagerImpl implements ScanAreaManager {
    protected static final int MAX_FRAME_HEIGHT = 675;
    protected static final int MAX_FRAME_WIDTH = 1200;
    protected static final int MIN_FRAME_HEIGHT = 120;
    protected static final int MIN_FRAME_WIDTH = 120;
    private final String TAG;
    private Rect framingRect;
    protected final float percentHeight;
    protected final float percentWidth;

    public ScanAreaManagerImpl() {
        this.TAG = getClass().getSimpleName();
        this.percentHeight = 1.0f;
        this.percentWidth = 0.91f;
    }

    public ScanAreaManagerImpl(float f, float f2) {
        this.TAG = getClass().getSimpleName();
        this.percentWidth = f;
        this.percentHeight = f2;
    }

    protected static int findDesiredDimensionInRange(int i, float f, int i2, int i3) throws IllegalArgumentException {
        int i4 = (int) (f * i);
        if (i4 >= i2) {
            return i4 > i3 ? i3 : i4;
        }
        throw new IllegalArgumentException("The requested scan area dimension has hit the minimal allowed value! The used ScanAreaManager doesn't accept such small scan area! Please increase the dimension or use a different ScanAreaManager");
    }

    private int findDesiredScanAreaHeight(int i) {
        return findDesiredDimensionInRange(i, this.percentHeight, 120, MAX_FRAME_HEIGHT);
    }

    private int findDesiredScanAreaWidth(int i) {
        return findDesiredDimensionInRange(i, this.percentWidth, 120, MAX_FRAME_WIDTH);
    }

    @Override // com.disney.wdpro.scanner.zxing.client.interfaces.ScanAreaManager
    public int getScanAreaBackgroundDrawable() {
        return R$drawable.scanner_frame;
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
                int i = (point.x - iFindDesiredScanAreaWidth) / 2;
                int i2 = (point.y - iFindDesiredScanAreaHeight) / 2;
                this.framingRect = new Rect(i, i2, iFindDesiredScanAreaWidth + i, iFindDesiredScanAreaHeight + i2);
                Objects.toString(this.framingRect);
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
