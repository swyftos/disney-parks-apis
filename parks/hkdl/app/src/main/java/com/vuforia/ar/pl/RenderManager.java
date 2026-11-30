package com.vuforia.ar.pl;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class RenderManager {
    private static final int AR_RENDERING_MODE_CONTINUOUS = 2;
    private static final int AR_RENDERING_MODE_DISABLED = 1;
    private static final int AR_RENDERING_MODE_SYNC_WITH_CAMERA = 4;
    private static final int AR_RENDERING_MODE_UNKNOWN = 0;
    private static final int AR_RENDERING_MODE_WHENDIRTY = 3;
    private static final String MODULENAME = "RenderManager";
    private static int viewId;
    ScheduledFuture<?> fixedFrameRateRunnerTask;
    ScheduledFuture<?> renderRequestWatcherTask;
    SurfaceManager surfaceManager;
    long delayMS = 0;
    long minMS = 0;
    long maxMS = 0;
    int renderMode = 2;
    ScheduledThreadPoolExecutor timer = new ScheduledThreadPoolExecutor(1);
    boolean synchronousMode = false;
    AtomicBoolean renderRequestServiced = new AtomicBoolean(false);
    AtomicBoolean renderRequested = new AtomicBoolean(false);

    private final class FixedFrameRateRunner implements Runnable {
        private FixedFrameRateRunner() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SurfaceManager surfaceManager;
            if (RenderManager.this.renderRequestServiced.getAndSet(false) || (surfaceManager = RenderManager.this.surfaceManager) == null) {
                return;
            }
            surfaceManager.requestRender();
            RenderManager renderManager = RenderManager.this;
            if (renderManager.synchronousMode || renderManager.renderRequestWatcherTask.isCancelled()) {
                return;
            }
            RenderManager.this.renderRequestWatcherTask.cancel(false);
        }
    }

    private final class RenderRequestWatcher implements Runnable {
        private RenderRequestWatcher() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SurfaceManager surfaceManager;
            if (!RenderManager.this.renderRequested.compareAndSet(true, false) || (surfaceManager = RenderManager.this.surfaceManager) == null) {
                return;
            }
            surfaceManager.requestRender();
            RenderManager.this.renderRequestServiced.set(true);
            RenderManager renderManager = RenderManager.this;
            if (renderManager.fixedFrameRateRunnerTask == null) {
                renderManager.fixedFrameRateRunnerTask = renderManager.timer.scheduleAtFixedRate(new FixedFrameRateRunner(), 0L, RenderManager.this.delayMS, TimeUnit.MILLISECONDS);
            }
        }
    }

    public RenderManager(SurfaceManager surfaceManager) {
        this.surfaceManager = surfaceManager;
    }

    public boolean canSetRenderMode() {
        boolean zRetrieveGLSurfaceView = this.surfaceManager.retrieveGLSurfaceView();
        if (!zRetrieveGLSurfaceView) {
            DebugLog.LOGD(MODULENAME, "Could not retrieve a valid GLSurfaceView in view hierarchy, therefore cannot set any render mode");
        }
        return zRetrieveGLSurfaceView;
    }

    public int getRenderMode() {
        return this.renderMode;
    }

    public boolean requestRender() {
        if (this.renderMode == 4) {
            SurfaceManager surfaceManager = this.surfaceManager;
            if (surfaceManager != null) {
                surfaceManager.requestRender();
            }
        } else {
            this.renderRequested.set(true);
        }
        return true;
    }

    public boolean setRenderFpsLimits(boolean z, int i, int i2) {
        this.synchronousMode = z;
        if (i == 0 || i2 == 0) {
            SystemTools.setSystemErrorCode(2);
            return false;
        }
        long j = i > 1000 ? 1L : 1000 / ((long) i);
        this.minMS = j;
        long j2 = i2 <= 1000 ? 1000 / ((long) i2) : 1L;
        this.maxMS = j2;
        if (this.renderMode != 3) {
            return true;
        }
        if (!z) {
            j = j2;
        }
        if (j == this.delayMS) {
            return true;
        }
        this.delayMS = j;
        startTimer();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    public boolean setRenderMode(int i) {
        boolean enableRenderWhenDirty;
        boolean enableRenderWhenDirty2;
        SurfaceManager surfaceManager = this.surfaceManager;
        if (surfaceManager == null) {
            SystemTools.setSystemErrorCode(6);
            return false;
        }
        surfaceManager.retrieveGLSurfaceView();
        if (i == 1) {
            enableRenderWhenDirty = this.surfaceManager.setEnableRenderWhenDirty(true);
            if (enableRenderWhenDirty) {
                if (i != 1 || i == 4) {
                    shutdownTimer();
                } else if (i != this.renderMode || this.timer.isShutdown()) {
                    long j = this.synchronousMode ? this.minMS : this.maxMS;
                    if (j != 0) {
                        this.delayMS = j;
                        startTimer();
                    }
                }
            }
            enableRenderWhenDirty2 = enableRenderWhenDirty;
        } else if (i != 2) {
            if (i != 3 && i != 4) {
                SystemTools.setSystemErrorCode(2);
                return false;
            }
            enableRenderWhenDirty = this.surfaceManager.setEnableRenderWhenDirty(true);
            if (enableRenderWhenDirty) {
                if (i != 1) {
                    shutdownTimer();
                } else {
                    shutdownTimer();
                }
            }
            enableRenderWhenDirty2 = enableRenderWhenDirty;
        } else {
            enableRenderWhenDirty2 = this.surfaceManager.setEnableRenderWhenDirty(false);
            if (enableRenderWhenDirty2) {
                shutdownTimer();
            }
        }
        if (enableRenderWhenDirty2) {
            this.renderMode = i;
            return enableRenderWhenDirty2;
        }
        SystemTools.setSystemErrorCode(6);
        return enableRenderWhenDirty2;
    }

    void shutdownTimer() {
        if (this.timer.isShutdown()) {
            return;
        }
        this.timer.shutdown();
    }

    void startTimer() {
        if (this.timer.isShutdown()) {
            this.timer = new ScheduledThreadPoolExecutor(1);
        }
        ScheduledFuture<?> scheduledFuture = this.fixedFrameRateRunnerTask;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.fixedFrameRateRunnerTask.cancel(true);
        }
        ScheduledFuture<?> scheduledFuture2 = this.renderRequestWatcherTask;
        if (scheduledFuture2 != null && !scheduledFuture2.isCancelled()) {
            this.renderRequestWatcherTask.cancel(true);
        }
        this.fixedFrameRateRunnerTask = null;
        this.renderRequestWatcherTask = null;
        long j = this.delayMS;
        this.renderRequestWatcherTask = this.timer.scheduleWithFixedDelay(new RenderRequestWatcher(), 0L, j < 4 ? 1L : j / 4, TimeUnit.MILLISECONDS);
    }
}
