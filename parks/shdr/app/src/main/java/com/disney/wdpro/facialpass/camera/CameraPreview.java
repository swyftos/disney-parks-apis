package com.disney.wdpro.facialpass.camera;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import com.disney.wdpro.facialpass.service.models.Size;
import com.disney.wdpro.facialpass.ui.views.FacialCapturedView;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CameraPreview extends ViewGroup implements SurfaceHolder.Callback {
    private SmartCamera camera;
    private Context context;
    private FacialCapturedView facialCapturedView;
    private boolean isStartRequested;
    private boolean isSurfaceAvailable;
    private StartPreviewListener startPreviewListener;
    private SurfaceHolder surfaceHolder;
    private SurfaceView surfaceView;

    public interface StartPreviewListener {
        void onFail();
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
        this.isStartRequested = false;
        this.isSurfaceAvailable = false;
        SurfaceView surfaceView = new SurfaceView(context);
        this.surfaceView = surfaceView;
        SurfaceHolder holder = surfaceView.getHolder();
        this.surfaceHolder = holder;
        holder.addCallback(this);
        addView(this.surfaceView);
    }

    private boolean isPortraitMode() {
        int i = this.context.getResources().getConfiguration().orientation;
        return i != 2 && i == 1;
    }

    private void startPreview() throws IOException, RuntimeException {
        if (this.isStartRequested && this.isSurfaceAvailable) {
            this.camera.start(this.surfaceView.getHolder());
            requestLayout();
            this.isStartRequested = false;
        }
    }

    public void addFacialPreview() {
        FacialCapturedView facialCapturedView = getFacialCapturedView();
        this.facialCapturedView = facialCapturedView;
        facialCapturedView.setVisibility(0);
        if (this.facialCapturedView.getParent() == null) {
            addView(this.facialCapturedView);
        }
    }

    public Rect convertViewRectToCameraPreview(Rect rect) {
        float f;
        float f2;
        int width = getWidth();
        int height = getHeight();
        int rotationDegrees = this.camera.getRotationDegrees();
        int width2 = this.camera.getPreviewSize().getWidth();
        int height2 = this.camera.getPreviewSize().getHeight();
        if (rotationDegrees == 90 || rotationDegrees == 270) {
            f = height2 / width;
            f2 = width2;
        } else {
            f = width2 / width;
            f2 = height2;
        }
        float f3 = f2 / height;
        if (f < f3) {
            f3 = f;
        }
        Rect rect2 = new Rect((int) ((rect.left * f3) + 0.5f), (int) ((rect.top * f3) + 0.5f), (int) ((rect.right * f3) + 0.5f), (int) ((rect.bottom * f3) + 0.5f));
        if (rotationDegrees == 90) {
            return new Rect(rect2.top, height2 - rect2.right, rect2.bottom, height2 - rect2.left);
        }
        if (rotationDegrees != 180) {
            return rotationDegrees != 270 ? rect2 : new Rect(width2 - rect2.bottom, rect2.left, width2 - rect2.top, rect2.right);
        }
        return new Rect(width2 - rect2.right, height2 - rect2.bottom, width2 - rect2.left, height2 - rect2.top);
    }

    public FacialCapturedView getFacialCapturedView() {
        if (this.facialCapturedView == null) {
            FacialCapturedView facialCapturedView = new FacialCapturedView(getContext());
            this.facialCapturedView = facialCapturedView;
            facialCapturedView.layout(0, 0, getWidth(), getHeight());
        }
        return this.facialCapturedView;
    }

    public SmartCamera getSmartCamera() {
        return this.camera;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Size previewSize;
        SmartCamera smartCamera = this.camera;
        if (smartCamera == null || (previewSize = smartCamera.getPreviewSize()) == null) {
            return;
        }
        int width = previewSize.getWidth();
        int height = previewSize.getHeight();
        if (isPortraitMode()) {
            width = height;
            height = width;
        }
        int i5 = i3 - i;
        int i6 = i4 - i2;
        float f = i5;
        float f2 = i6;
        float f3 = width / height;
        if (Float.compare(f / f2, f3) <= 0) {
            i5 = (int) (f2 * f3);
        } else {
            i6 = (int) (f / f3);
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            getChildAt(i7).layout(0, 0, i5, i6);
        }
        try {
            startPreview();
        } catch (Exception unused) {
            if (this.startPreviewListener != null) {
                this.startPreviewListener.onFail();
            }
        }
    }

    public void release() {
        if (this.camera != null) {
            this.surfaceHolder.removeCallback(this);
            this.camera.release();
            this.camera.setOnPreviewFrameCallback(null);
            this.camera = null;
        }
    }

    public void removeFacialPreview() {
        FacialCapturedView facialCapturedView = this.facialCapturedView;
        if (facialCapturedView != null) {
            facialCapturedView.clearPreviewBitmap();
            this.facialCapturedView.setVisibility(8);
        }
    }

    public void setStartPreviewListener(StartPreviewListener startPreviewListener) {
        this.startPreviewListener = startPreviewListener;
    }

    public void start(SmartCamera smartCamera) throws IOException, RuntimeException {
        if (smartCamera == null) {
            stop();
        }
        this.camera = smartCamera;
        if (smartCamera != null) {
            this.isStartRequested = true;
            startPreview();
        }
    }

    public void stop() {
        SmartCamera smartCamera = this.camera;
        if (smartCamera != null) {
            smartCamera.stop();
            this.camera.setOnPreviewFrameCallback(null);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.isSurfaceAvailable = true;
        try {
            startPreview();
        } catch (Exception unused) {
            if (this.startPreviewListener != null) {
                this.startPreviewListener.onFail();
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.isSurfaceAvailable = false;
    }
}
