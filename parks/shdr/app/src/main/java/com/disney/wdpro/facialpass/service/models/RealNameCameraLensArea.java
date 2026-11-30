package com.disney.wdpro.facialpass.service.models;

import android.content.Context;
import android.graphics.Rect;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.RealNameOverlayView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RealNameCameraLensArea {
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

        public RealNameCameraLensArea build() {
            return new RealNameCameraLensArea(this);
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

        public CameraLensAreaBuilder buildProviewHolder(RealNameOverlayView.OverlayHolder overlayHolder) {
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

    private RealNameCameraLensArea(CameraLensAreaBuilder cameraLensAreaBuilder) {
        this.previewWidth = cameraLensAreaBuilder.previewWidth;
        this.previewHight = cameraLensAreaBuilder.previewHight;
        this.cameraWidthProportion = cameraLensAreaBuilder.cameraWidthOverHeightRatio;
        this.cameraHeightProportion = cameraLensAreaBuilder.cameraHeightOverWidthRatio;
        this.cameraScreenWidthProportion = cameraLensAreaBuilder.cameraOverlayWidthOverScreenWidthRatio;
        this.cameraMarginTopProportion = cameraLensAreaBuilder.cameraMarginTopOverScreenHeightRatio;
        this.cameraScreenHeightProportion = cameraLensAreaBuilder.cameraOverlayHeightOverScreenHeightRatio;
    }

    private int getViewFinerRectTop(Context context, int i, int i2) {
        return 2 == i ? (int) ((this.previewHight - i2) * this.cameraMarginTopProportion) : ((context.getResources().getDisplayMetrics().heightPixels - i2) / 2) - (i2 / 3);
    }

    private int getViewFinerRectWidth(Context context, int i) {
        if (2 == i) {
            return (int) (this.previewWidth * this.cameraScreenWidthProportion);
        }
        return this.previewWidth - (((int) ((context.getResources().getDisplayMetrics().density * 16.0f) + 0.5f)) * 2);
    }

    public Rect getCameraLensArea(Context context, int i) {
        int viewFinerRectWidth;
        int dimensionPixelSize;
        int i2;
        int i3;
        int i4;
        int dimensionPixelSize2;
        int i5 = this.cameraWidthProportion;
        int i6 = this.cameraHeightProportion;
        float f = i5 / i6;
        int i7 = this.previewWidth;
        int i8 = this.previewHight;
        if (f >= i7 / i8) {
            viewFinerRectWidth = getViewFinerRectWidth(context, i);
            i3 = (viewFinerRectWidth / this.cameraWidthProportion) * this.cameraHeightProportion;
            i2 = (this.previewWidth - viewFinerRectWidth) / 2;
            dimensionPixelSize = getViewFinerRectTop(context, i, i3);
        } else {
            int i9 = (int) (i8 * this.cameraScreenHeightProportion);
            viewFinerRectWidth = i5 * (i9 / i6);
            int i10 = (i7 - viewFinerRectWidth) / 2;
            dimensionPixelSize = (int) ((i8 - i9) * this.cameraMarginTopProportion);
            i2 = i10;
            i3 = i9;
        }
        if (i == 2) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.facial_title_height);
            i4 = this.previewWidth;
            dimensionPixelSize2 = this.previewHight - context.getResources().getDimensionPixelSize(R.dimen.camera_overlay_height);
            i2 = 0;
        } else {
            i4 = i2 + viewFinerRectWidth;
            dimensionPixelSize2 = dimensionPixelSize + i3;
        }
        return new Rect(i2, dimensionPixelSize, i4, dimensionPixelSize2);
    }
}
