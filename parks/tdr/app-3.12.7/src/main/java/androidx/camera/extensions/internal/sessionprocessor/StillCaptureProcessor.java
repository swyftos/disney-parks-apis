package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p261u.O;
import p300x.e0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class StillCaptureProcessor {
    private static final String TAG = "StillCaptureProcessor";
    private static final long UNSPECIFIED_TIMESTAMP = -1;
    N.b mCaptureOutputSurface;
    final CaptureProcessorImpl mCaptureProcessorImpl;
    private boolean mIsPostviewConfigured;
    final c mCaptureResultImageMatcher = new c();
    final Object mLock = new Object();
    HashMap<Integer, Pair<d, TotalCaptureResult>> mCaptureResults = new HashMap<>();
    OnCaptureResultCallback mOnCaptureResultCallback = null;
    TotalCaptureResult mSourceCaptureResult = null;
    boolean mIsClosed = false;
    long mTimeStampForOutputImage = UNSPECIFIED_TIMESTAMP;

    interface OnCaptureResultCallback {
        void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list);

        void onCaptureProcessProgressed(int i10);

        void onError(Exception exc);

        void onProcessCompleted();
    }

    StillCaptureProcessor(CaptureProcessorImpl captureProcessorImpl, Surface surface, Size size, e0 e0Var, boolean z10) {
        this.mCaptureProcessorImpl = captureProcessorImpl;
        N.b bVar = new N.b(surface, size, z10);
        this.mCaptureOutputSurface = bVar;
        captureProcessorImpl.onOutputSurface(bVar.c(), 35);
        captureProcessorImpl.onImageFormatUpdate(35);
        this.mIsPostviewConfigured = e0Var != null;
        if (e0Var != null) {
            L.e eVar = L.e.f5090e;
            if (L.b.c(eVar) && L.c.d(eVar)) {
                p146l0.h.a(e0Var.b() == 35);
                captureProcessorImpl.onResolutionUpdate(size, e0Var.c());
                captureProcessorImpl.onPostviewOutputSurface(e0Var.d());
                return;
            }
        }
        captureProcessorImpl.onResolutionUpdate(size);
    }

    public static /* synthetic */ void a(StillCaptureProcessor stillCaptureProcessor, List list, OnCaptureResultCallback onCaptureResultCallback, boolean z10, d dVar, TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (stillCaptureProcessor.mLock) {
            try {
                if (stillCaptureProcessor.mIsClosed) {
                    dVar.b();
                    O.a(TAG, "Ignore image in closed state");
                    return;
                }
                O.a(TAG, "onImageReferenceIncoming  captureStageId=" + i10);
                stillCaptureProcessor.mCaptureResults.put(Integer.valueOf(i10), new Pair<>(dVar, totalCaptureResult));
                O.a(TAG, "mCaptureResult has capture stage Id: " + stillCaptureProcessor.mCaptureResults.keySet());
                if (stillCaptureProcessor.mCaptureResults.keySet().containsAll(list)) {
                    stillCaptureProcessor.process(stillCaptureProcessor.mCaptureResults, onCaptureResultCallback, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$1(boolean z10, HashMap map, final OnCaptureResultCallback onCaptureResultCallback) {
        synchronized (this.mLock) {
            try {
                try {
                    try {
                        if (this.mIsClosed) {
                            O.a(TAG, "Ignore process() in closed state.");
                            O.a(TAG, "CaptureProcessorImpl.process() finish");
                            OnCaptureResultCallback onCaptureResultCallback2 = this.mOnCaptureResultCallback;
                            if (onCaptureResultCallback2 != null) {
                                onCaptureResultCallback2.onProcessCompleted();
                                this.mOnCaptureResultCallback = null;
                            }
                            clearCaptureResults();
                            return;
                        }
                        O.a(TAG, "CaptureProcessorImpl.process() begin");
                        L.e eVar = L.e.f5090e;
                        if (L.c.d(eVar) && L.b.c(eVar) && z10 && this.mIsPostviewConfigured) {
                            this.mCaptureProcessorImpl.processWithPostview(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.1
                                public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                                    onCaptureResultCallback.onCaptureCompleted(j10, list);
                                }

                                public void onCaptureProcessProgressed(int i10) {
                                    onCaptureResultCallback.onCaptureProcessProgressed(i10);
                                }
                            }, p326z.a.a());
                        } else {
                            L.e eVar2 = L.e.f5089d;
                            if (L.c.d(eVar2) && L.b.c(eVar2)) {
                                this.mCaptureProcessorImpl.process(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.2
                                    public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                                        onCaptureResultCallback.onCaptureCompleted(j10, list);
                                    }

                                    public void onCaptureProcessProgressed(int i10) {
                                        onCaptureResultCallback.onCaptureProcessProgressed(i10);
                                    }
                                }, p326z.a.a());
                            } else {
                                this.mCaptureProcessorImpl.process(map);
                            }
                        }
                        O.a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback3 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback3 != null) {
                            onCaptureResultCallback3.onProcessCompleted();
                            this.mOnCaptureResultCallback = null;
                        }
                        clearCaptureResults();
                    } catch (Exception e10) {
                        O.d(TAG, "mCaptureProcessorImpl.process exception ", e10);
                        this.mOnCaptureResultCallback = null;
                        if (onCaptureResultCallback != null) {
                            onCaptureResultCallback.onError(e10);
                        }
                        O.a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback4 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback4 != null) {
                            onCaptureResultCallback4.onProcessCompleted();
                            this.mOnCaptureResultCallback = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Throwable th2) {
                O.a(TAG, "CaptureProcessorImpl.process() finish");
                OnCaptureResultCallback onCaptureResultCallback5 = this.mOnCaptureResultCallback;
                if (onCaptureResultCallback5 != null) {
                    onCaptureResultCallback5.onProcessCompleted();
                    this.mOnCaptureResultCallback = null;
                }
                clearCaptureResults();
                throw th2;
            }
        }
    }

    void clearCaptureResults() {
        synchronized (this.mLock) {
            try {
                Iterator<Pair<d, TotalCaptureResult>> it = this.mCaptureResults.values().iterator();
                while (it.hasNext()) {
                    ((d) it.next().first).b();
                }
                this.mCaptureResults.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void close() {
        synchronized (this.mLock) {
            O.a(TAG, "Close the StillCaptureProcessor");
            this.mIsClosed = true;
            clearCaptureResults();
            this.mCaptureResultImageMatcher.e();
            this.mCaptureResultImageMatcher.d();
            this.mCaptureOutputSurface.b();
        }
    }

    void notifyCaptureResult(TotalCaptureResult totalCaptureResult, int i10) {
        Long l10;
        this.mCaptureResultImageMatcher.c(totalCaptureResult, i10);
        if (this.mTimeStampForOutputImage == UNSPECIFIED_TIMESTAMP && (l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP)) != null) {
            long jLongValue = l10.longValue();
            this.mTimeStampForOutputImage = jLongValue;
            this.mCaptureOutputSurface.d(jLongValue);
        }
        synchronized (this.mLock) {
            try {
                if (this.mSourceCaptureResult == null) {
                    this.mSourceCaptureResult = totalCaptureResult;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void notifyImage(d dVar) {
        this.mCaptureResultImageMatcher.g(dVar);
    }

    void process(Map<Integer, Pair<d, TotalCaptureResult>> map, final OnCaptureResultCallback onCaptureResultCallback, final boolean z10) {
        final HashMap map2 = new HashMap();
        synchronized (this.mLock) {
            try {
                for (Integer num : map.keySet()) {
                    Pair<d, TotalCaptureResult> pair = map.get(num);
                    map2.put(num, new Pair(((d) pair.first).get(), (TotalCaptureResult) pair.second));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p326z.a.c().execute(new Runnable() { // from class: androidx.camera.extensions.internal.sessionprocessor.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f17010a.lambda$process$1(z10, map2, onCaptureResultCallback);
            }
        });
    }

    void startCapture(final boolean z10, final List<Integer> list, final OnCaptureResultCallback onCaptureResultCallback) {
        O.a(TAG, "Start the capture: enablePostview=" + z10);
        this.mTimeStampForOutputImage = UNSPECIFIED_TIMESTAMP;
        synchronized (this.mLock) {
            p146l0.h.j(!this.mIsClosed, "StillCaptureProcessor is closed. Can't invoke startCapture()");
            this.mOnCaptureResultCallback = onCaptureResultCallback;
            clearCaptureResults();
        }
        this.mCaptureResultImageMatcher.d();
        this.mCaptureResultImageMatcher.l(new c.a() { // from class: androidx.camera.extensions.internal.sessionprocessor.i
            @Override // androidx.camera.extensions.internal.sessionprocessor.c.a
            public final void a(d dVar, TotalCaptureResult totalCaptureResult, int i10) {
                StillCaptureProcessor.a(this.f17014a, list, onCaptureResultCallback, z10, dVar, totalCaptureResult, i10);
            }
        });
    }
}
