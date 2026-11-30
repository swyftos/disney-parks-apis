package com.disney.wdpro.paymentsui.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.l;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.zxing.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class ViewfinderView extends View {
    protected static final long ANIMATION_DELAY = 80;
    protected static final int CURRENT_POINT_OPACITY = 160;
    protected static final int MAX_RESULT_POINTS = 20;
    protected static final int POINT_SIZE = 6;
    protected static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    protected static final String TAG = "ViewfinderView";
    protected CameraPreview cameraPreview;
    protected Rect framingRect;
    protected final int laserColor;
    protected boolean laserVisibility;
    protected List<t> lastPossibleResultPoints;
    protected int maskColor;
    protected final Paint paint;
    protected List<t> possibleResultPoints;
    protected DpayBarcodeSize previewSize;
    protected Bitmap resultBitmap;
    protected final int resultColor;
    protected final int resultPointColor;
    protected int scannerAlpha;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l.zxing_finder);
        this.maskColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_viewfinder_mask, resources.getColor(com.disney.wdpro.b.payment_scanner_mask_color));
        this.resultColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_result_view, resources.getColor(com.disney.wdpro.b.payment_scanner_result_color));
        this.laserColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_viewfinder_laser, resources.getColor(com.disney.wdpro.b.white));
        this.resultPointColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_possible_result_points, resources.getColor(com.disney.wdpro.b.payment_custom_possible_result_points));
        this.laserVisibility = typedArrayObtainStyledAttributes.getBoolean(l.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.scannerAlpha = 0;
        this.possibleResultPoints = new ArrayList(MAX_RESULT_POINTS);
        this.lastPossibleResultPoints = new ArrayList(MAX_RESULT_POINTS);
    }

    public void addPossibleResultPoint(t tVar) {
        if (this.possibleResultPoints.size() < MAX_RESULT_POINTS) {
            this.possibleResultPoints.add(tVar);
        }
    }

    public void drawResultBitmap(Bitmap bitmap) {
        this.resultBitmap = bitmap;
        invalidate();
    }

    public void drawViewfinder() {
        Bitmap bitmap = this.resultBitmap;
        this.resultBitmap = null;
        if (bitmap != null) {
            bitmap.recycle();
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        DpayBarcodeSize dpayBarcodeSize;
        refreshSizes();
        Rect rect = this.framingRect;
        if (rect == null || (dpayBarcodeSize = this.previewSize) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.paint.setColor(this.resultBitmap != null ? this.resultColor : this.maskColor);
        float f = width;
        canvas.drawRect(ActionSheetAnimator.FINAL_POSITION_ZERO, ActionSheetAnimator.FINAL_POSITION_ZERO, f, rect.top, this.paint);
        canvas.drawRect(ActionSheetAnimator.FINAL_POSITION_ZERO, rect.top, rect.left, rect.bottom + 1, this.paint);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.paint);
        canvas.drawRect(ActionSheetAnimator.FINAL_POSITION_ZERO, rect.bottom + 1, f, height, this.paint);
        if (this.resultBitmap != null) {
            this.paint.setAlpha(CURRENT_POINT_OPACITY);
            canvas.drawBitmap(this.resultBitmap, (Rect) null, rect, this.paint);
            return;
        }
        if (this.laserVisibility) {
            this.paint.setColor(this.laserColor);
            Paint paint = this.paint;
            int[] iArr = SCANNER_ALPHA;
            paint.setAlpha(iArr[this.scannerAlpha]);
            this.scannerAlpha = (this.scannerAlpha + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.paint);
        }
        float width2 = getWidth() / dpayBarcodeSize.width;
        float height2 = getHeight() / dpayBarcodeSize.height;
        if (!this.lastPossibleResultPoints.isEmpty()) {
            this.paint.setAlpha(80);
            this.paint.setColor(this.resultPointColor);
            for (t tVar : this.lastPossibleResultPoints) {
                canvas.drawCircle((int) (tVar.c() * width2), (int) (tVar.d() * height2), 3.0f, this.paint);
            }
            this.lastPossibleResultPoints.clear();
        }
        if (!this.possibleResultPoints.isEmpty()) {
            this.paint.setAlpha(CURRENT_POINT_OPACITY);
            this.paint.setColor(this.resultPointColor);
            for (t tVar2 : this.possibleResultPoints) {
                canvas.drawCircle((int) (tVar2.c() * width2), (int) (tVar2.d() * height2), 6.0f, this.paint);
            }
            List<t> list = this.possibleResultPoints;
            List<t> list2 = this.lastPossibleResultPoints;
            this.possibleResultPoints = list2;
            this.lastPossibleResultPoints = list;
            list2.clear();
        }
        postInvalidateDelayed(ANIMATION_DELAY, rect.left - 6, rect.top - 6, rect.right + POINT_SIZE, rect.bottom + POINT_SIZE);
    }

    protected void refreshSizes() {
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview == null) {
            return;
        }
        Rect framingRect = cameraPreview.getFramingRect();
        DpayBarcodeSize previewSize = this.cameraPreview.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.framingRect = framingRect;
        this.previewSize = previewSize;
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.cameraPreview = cameraPreview;
        cameraPreview.addStateListener(new CameraPreview.StateListener() { // from class: com.disney.wdpro.paymentsui.barcodescanner.ViewfinderView.1
            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void cameraClosed() {
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void cameraError(Exception exc) {
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewSized() {
                ViewfinderView.this.refreshSizes();
                ViewfinderView.this.invalidate();
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewStarted() {
            }

            @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.StateListener
            public void previewStopped() {
            }
        });
    }

    public void setLaserVisibility(boolean z) {
        this.laserVisibility = z;
    }

    public void setMaskColor(int i) {
        this.maskColor = i;
    }
}
