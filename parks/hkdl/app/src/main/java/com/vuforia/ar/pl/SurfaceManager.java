package com.vuforia.ar.pl;

import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class SurfaceManager {
    private static final String MODULENAME = "SurfaceManager";
    Camera1_Preview.CameraCacheInfo cciForSurface;
    boolean renderWhenDirtyEnabled = false;
    GLSurfaceView glSurfaceView = null;
    int glSurfaceViewChildPosition = 0;
    View cameraSurfaceParentView = null;
    Lock viewLock = new ReentrantLock();
    Lock addSurfaceLock = new ReentrantLock();

    private boolean applyRenderWhenDirty() {
        GLSurfaceView gLSurfaceView = this.glSurfaceView;
        if (gLSurfaceView == null) {
            return false;
        }
        gLSurfaceView.setRenderMode(!this.renderWhenDirtyEnabled ? 1 : 0);
        return true;
    }

    private GLSurfaceView searchForGLSurfaceView(View view) {
        this.glSurfaceViewChildPosition = 0;
        try {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            GLSurfaceView gLSurfaceViewSearchForGLSurfaceView = null;
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof GLSurfaceView) {
                    GLSurfaceView gLSurfaceView = (GLSurfaceView) childAt;
                    this.glSurfaceViewChildPosition = i;
                    return gLSurfaceView;
                }
                if ((childAt instanceof ViewGroup) && (gLSurfaceViewSearchForGLSurfaceView = searchForGLSurfaceView(childAt)) != null) {
                    return gLSurfaceViewSearchForGLSurfaceView;
                }
            }
            return gLSurfaceViewSearchForGLSurfaceView;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupCameraSurface(Camera1_Preview.CameraCacheInfo cameraCacheInfo) {
        CameraSurface cameraSurface = cameraCacheInfo.surface;
        if (cameraSurface == null) {
            Activity activityFromNative = SystemTools.getActivityFromNative();
            if (activityFromNative == null) {
                return;
            } else {
                cameraCacheInfo.surface = new CameraSurface(activityFromNative);
            }
        } else if (cameraSurface.getParent() != null && ViewGroup.class.isInstance(cameraCacheInfo.surface.getParent())) {
            ((ViewGroup) cameraCacheInfo.surface.getParent()).removeView(cameraCacheInfo.surface);
        }
        cameraCacheInfo.surface.setCamera(cameraCacheInfo.camera);
    }

    public boolean addCameraSurface(Camera1_Preview.CameraCacheInfo cameraCacheInfo) {
        Activity activityFromNative = SystemTools.getActivityFromNative();
        boolean z = false;
        if (activityFromNative == null) {
            return false;
        }
        this.cciForSurface = cameraCacheInfo;
        this.viewLock.lock();
        try {
            activityFromNative.runOnUiThread(new Runnable() { // from class: com.vuforia.ar.pl.SurfaceManager.1
                @Override // java.lang.Runnable
                public void run() {
                    SurfaceManager.this.addSurfaceLock.lock();
                    SurfaceManager.this.retrieveGLSurfaceView();
                    try {
                        SurfaceManager surfaceManager = SurfaceManager.this;
                        surfaceManager.setupCameraSurface(surfaceManager.cciForSurface);
                        SurfaceManager surfaceManager2 = SurfaceManager.this;
                        ((ViewGroup) surfaceManager2.cameraSurfaceParentView).addView(surfaceManager2.cciForSurface.surface, surfaceManager2.glSurfaceViewChildPosition + 1, new FrameLayout.LayoutParams(-1, -1));
                        SurfaceManager.this.cciForSurface.surface.setVisibility(0);
                    } catch (Exception unused) {
                    } finally {
                        SurfaceManager.this.addSurfaceLock.unlock();
                    }
                }
            });
            this.viewLock.unlock();
        } catch (Exception unused) {
            this.viewLock.unlock();
            z = true;
        } catch (Throwable th) {
            this.viewLock.unlock();
            throw th;
        }
        return !z;
    }

    public void requestRender() {
        GLSurfaceView gLSurfaceView = this.glSurfaceView;
        if (gLSurfaceView != null) {
            gLSurfaceView.requestRender();
        }
    }

    public boolean retrieveGLSurfaceView() {
        try {
            Activity activityFromNative = SystemTools.getActivityFromNative();
            if (activityFromNative == null) {
                return false;
            }
            View decorView = activityFromNative.getWindow().getDecorView();
            GLSurfaceView gLSurfaceViewSearchForGLSurfaceView = searchForGLSurfaceView(decorView);
            this.glSurfaceView = gLSurfaceViewSearchForGLSurfaceView;
            if (gLSurfaceViewSearchForGLSurfaceView == null) {
                this.cameraSurfaceParentView = decorView;
            } else {
                this.cameraSurfaceParentView = (View) gLSurfaceViewSearchForGLSurfaceView.getParent();
            }
            return this.glSurfaceView != null;
        } catch (Exception unused) {
        }
    }

    public boolean setEnableRenderWhenDirty(boolean z) {
        this.renderWhenDirtyEnabled = z;
        return applyRenderWhenDirty();
    }
}
