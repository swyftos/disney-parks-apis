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
import i30.k;
import java.util.ArrayList;
import java.util.List;
import pm.l;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class ViewfinderView extends View {
    protected static final int[] SCANNER_ALPHA = {0, 64, 128, 192, 255, 192, 128, 64};
    protected CameraPreview cameraPreview;
    protected Rect framingRect;
    protected final int laserColor;
    protected boolean laserVisibility;
    protected List<s> lastPossibleResultPoints;
    protected int maskColor;
    protected final Paint paint;
    protected List<s> possibleResultPoints;
    protected k previewSize;
    protected Bitmap resultBitmap;
    protected final int resultColor;
    protected final int resultPointColor;
    protected int scannerAlpha;

    class a implements CameraPreview.f {
        a() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void a() {
            ViewfinderView.this.b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void b() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void d() {
        }

        @Override // com.disney.wdpro.paymentsui.barcodescanner.CameraPreview.f
        public void e() {
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, l.zxing_finder);
        this.maskColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_viewfinder_mask, resources.getColor(pm.b.payment_scanner_mask_color));
        this.resultColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_result_view, resources.getColor(pm.b.payment_scanner_result_color));
        this.laserColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_viewfinder_laser, resources.getColor(pm.b.white));
        this.resultPointColor = typedArrayObtainStyledAttributes.getColor(l.zxing_finder_zxing_possible_result_points, resources.getColor(pm.b.payment_custom_possible_result_points));
        this.laserVisibility = typedArrayObtainStyledAttributes.getBoolean(l.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.scannerAlpha = 0;
        this.possibleResultPoints = new ArrayList(20);
        this.lastPossibleResultPoints = new ArrayList(20);
    }

    public void a(s sVar) {
        if (this.possibleResultPoints.size() < 20) {
            this.possibleResultPoints.add(sVar);
        }
    }

    protected void b() {
        CameraPreview cameraPreview = this.cameraPreview;
        if (cameraPreview == null) {
            return;
        }
        Rect framingRect = cameraPreview.getFramingRect();
        k previewSize = this.cameraPreview.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.framingRect = framingRect;
        this.previewSize = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        k kVar;
        b();
        Rect rect = this.framingRect;
        if (rect == null || (kVar = this.previewSize) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.paint.setColor(this.resultBitmap != null ? this.resultColor : this.maskColor);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.paint);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.paint);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.paint);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.paint);
        if (this.resultBitmap != null) {
            this.paint.setAlpha(160);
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
        float width2 = getWidth() / kVar.width;
        float height2 = getHeight() / kVar.height;
        if (!this.lastPossibleResultPoints.isEmpty()) {
            this.paint.setAlpha(80);
            this.paint.setColor(this.resultPointColor);
            for (s sVar : this.lastPossibleResultPoints) {
                canvas.drawCircle((int) (sVar.c() * width2), (int) (sVar.d() * height2), 3.0f, this.paint);
            }
            this.lastPossibleResultPoints.clear();
        }
        if (!this.possibleResultPoints.isEmpty()) {
            this.paint.setAlpha(160);
            this.paint.setColor(this.resultPointColor);
            for (s sVar2 : this.possibleResultPoints) {
                canvas.drawCircle((int) (sVar2.c() * width2), (int) (sVar2.d() * height2), 6.0f, this.paint);
            }
            List<s> list = this.possibleResultPoints;
            List<s> list2 = this.lastPossibleResultPoints;
            this.possibleResultPoints = list2;
            this.lastPossibleResultPoints = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.cameraPreview = cameraPreview;
        cameraPreview.i(new a());
    }

    public void setLaserVisibility(boolean z) {
        this.laserVisibility = z;
    }

    public void setMaskColor(int i) {
        this.maskColor = i;
    }
}
