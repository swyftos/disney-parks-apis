package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class t extends SurfaceView implements SurfaceHolder.Callback2 {
    protected r a;

    public t(Context context) {
        super(context);
        a(context, s.a.OPENGL_ES, true);
    }

    protected void a(Context context, s.a aVar, boolean z) {
        if (this.a != null) {
            return;
        }
        this.a = a(aVar, z, context);
        getHolder().addCallback(this);
    }

    public Bitmap captureImageFromSurface(int i, int i2, int i3, int i4, Object obj, Bitmap.Config config) {
        return this.a.captureImageFromSurface(i, i2, i3, i4, obj, config);
    }

    public int getDebugFlags() {
        return this.a.getDebugFlags();
    }

    public r getRenderControl() {
        return this.a;
    }

    public int getRenderMode() {
        return this.a.getRenderMode();
    }

    public s.a getViewType() {
        r rVar = this.a;
        return rVar != null ? rVar.getViewType() : s.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.onAttachedToWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.a.onPause();
    }

    public void onResume() {
        this.a.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.a.queueEvent(runnable);
    }

    public void requestRender() {
        this.a.requestRender();
    }

    public void setDebugFlags(int i) {
        this.a.setDebugFlags(i);
    }

    public void setRenderMode(int i) {
        this.a.setRenderMode(i);
    }

    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        this.a.setRenderer(surfaceRenderer);
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.surfaceChanged(surfaceHolder, i, i2, i3);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.a.surfaceCreated(surfaceHolder);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.a.surfaceDestroyed(surfaceHolder);
    }

    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.a.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public t(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, s.a.OPENGL_ES, true);
    }

    public t(Context context, s.a aVar) {
        super(context);
        a(context, aVar, true);
    }

    protected r a(s.a aVar, boolean z, Context context) {
        return s.a(this, aVar, z, context);
    }

    public t(Context context, s.a aVar, boolean z) {
        super(context);
        a(context, aVar, z);
    }

    public t(Context context, boolean z) {
        super(context);
        a(context, s.a.OPENGL_ES, z);
    }
}
