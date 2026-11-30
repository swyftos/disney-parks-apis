package com.disney.wdpro.facialpass.service.models;

import android.content.Context;
import android.graphics.Rect;
import com.disney.wdpro.facialpass.ui.views.OverlayView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CameraLensArea {
    private int cameraHeightProportion;
    private float cameraMarginTopProportion;
    private float cameraScreenHeightProportion;
    private float cameraScreenWidthProportion;
    private int cameraWidthProportion;
    private int previewHight;
    private int previewWidth;

    public static class CameraLensAreaBuilder {
        private int cameraHeightOverWidthRatio;
        private float cameraMarginTopOverScreenHeightRatio;
        private float cameraOverlayHeightOverScreenHeightRatio;
        private float cameraOverlayWidthOverScreenWidthRatio;
        private int cameraWidthOverHeightRatio;
        private int previewHight;
        private int previewWidth;

        public CameraLensArea build() {
            return new CameraLensArea(this);
        }

        public CameraLensAreaBuilder buildCameraDesignMarginTopProportion(float f) {
            this.cameraMarginTopOverScreenHeightRatio = f;
            return this;
        }

        public CameraLensAreaBuilder buildCameraDesignProportion(int i, int i2) {
            this.cameraWidthOverHeightRatio = i;
            this.cameraHeightOverWidthRatio = i2;
            return this;
        }

        public CameraLensAreaBuilder buildProviewHolder(OverlayView.OverlayHolder overlayHolder) {
            this.previewWidth = overlayHolder.overlayWidth;
            this.previewHight = overlayHolder.overlayHeight;
            return this;
        }

        public CameraLensAreaBuilder buildScreenDesignProportion(float f, float f2) {
            this.cameraOverlayWidthOverScreenWidthRatio = f;
            this.cameraOverlayHeightOverScreenHeightRatio = f2;
            return this;
        }
    }

    private CameraLensArea(CameraLensAreaBuilder cameraLensAreaBuilder) {
        this.previewWidth = cameraLensAreaBuilder.previewWidth;
        this.previewHight = cameraLensAreaBuilder.previewHight;
        this.cameraWidthProportion = cameraLensAreaBuilder.cameraWidthOverHeightRatio;
        this.cameraHeightProportion = cameraLensAreaBuilder.cameraHeightOverWidthRatio;
        this.cameraScreenWidthProportion = cameraLensAreaBuilder.cameraOverlayWidthOverScreenWidthRatio;
        this.cameraMarginTopProportion = cameraLensAreaBuilder.cameraMarginTopOverScreenHeightRatio;
        this.cameraScreenHeightProportion = cameraLensAreaBuilder.cameraOverlayHeightOverScreenHeightRatio;
    }

    private int getViewFinerRectTop(Context context, int i, int i2) {
        return 2 == i ? (int) ((this.previewHight - i2) * this.cameraMarginTopProportion) : ((context.getResources().getDisplayMetrics().heightPixels - i2) / 2) - (i2 / 2);
    }

    private int getViewFinerRectWidth(Context context, int i) {
        if (2 == i) {
            return (int) (this.previewWidth * this.cameraScreenWidthProportion);
        }
        return this.previewWidth - (((int) ((context.getResources().getDisplayMetrics().density * 16.0f) + 0.5f)) * 2);
    }

    public Rect getCameraLensArea(Context context, int i) {
        int i2 = this.cameraWidthProportion;
        int i3 = this.cameraHeightProportion;
        float f = i2 / i3;
        int i4 = this.previewWidth;
        int i5 = this.previewHight;
        if (f >= i4 / i5) {
            int viewFinerRectWidth = getViewFinerRectWidth(context, i);
            int i6 = (viewFinerRectWidth / this.cameraWidthProportion) * this.cameraHeightProportion;
            int i7 = (this.previewWidth - viewFinerRectWidth) / 2;
            int viewFinerRectTop = getViewFinerRectTop(context, i, i6);
            return new Rect(i7, viewFinerRectTop, viewFinerRectWidth + i7, i6 + viewFinerRectTop);
        }
        int i8 = (int) (i5 * this.cameraScreenHeightProportion);
        int i9 = (i8 / i3) * i2;
        int i10 = (i4 - i9) / 2;
        int i11 = (int) ((i5 - i8) * this.cameraMarginTopProportion);
        return new Rect(i10, i11, i9 + i10, i8 + i11);
    }
}
