package com.disney.wdpro.mstemplate.engine;

import android.graphics.Bitmap;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable;
import com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObserver;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u001f\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/EngineCallbackManager;", "", "<init>", "()V", "mCallbackObservable", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObservable;", "setStreamingContextCallback", "", "setImageGrabberCallback", "registerCallbackObserver", "observer", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "unregisterCallbackObserver", "mCompileCallback", "Lcom/meicam/sdk/NvsStreamingContext$CompileCallback;", "mCompileCallback2", "Lcom/meicam/sdk/NvsStreamingContext$CompileCallback2;", "mCompileCallback3", "Lcom/meicam/sdk/NvsStreamingContext$CompileCallback3;", "mImageGrabberCallback", "Lcom/meicam/sdk/NvsStreamingContext$ImageGrabberCallback;", "mPlaybackCallback", "Lcom/meicam/sdk/NvsStreamingContext$PlaybackCallback;", "mPlaybackCallback2", "Lcom/meicam/sdk/NvsStreamingContext$PlaybackCallback2;", "mStreamingEngineCallback", "Lcom/meicam/sdk/NvsStreamingContext$StreamingEngineCallback;", "mStreamingSeekingCallback", "Lcom/meicam/sdk/NvsStreamingContext$SeekingCallback;", "mAssetPackageManagerCallback", "Lcom/meicam/sdk/NvsAssetPackageManager$AssetPackageManagerCallback;", "init", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EngineCallbackManager {
    public static final EngineCallbackManager INSTANCE = new EngineCallbackManager();
    private static final EngineCallbackObservable mCallbackObservable = new EngineCallbackObservable();
    private static final NvsStreamingContext.CompileCallback mCompileCallback = new NvsStreamingContext.CompileCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$mCompileCallback$1
        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public void onCompileFailed(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onCompileFailed(nvsTimeline);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public void onCompileFinished(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onCompileFinished(nvsTimeline);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            EngineCallbackManager.mCallbackObservable.onCompileProgress(nvsTimeline, i);
        }
    };
    private static final NvsStreamingContext.CompileCallback2 mCompileCallback2 = new NvsStreamingContext.CompileCallback2() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$$ExternalSyntheticLambda0
        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
            EngineCallbackManager.mCompileCallback2$lambda$1(nvsTimeline, z);
        }
    };
    private static final NvsStreamingContext.CompileCallback3 mCompileCallback3 = new NvsStreamingContext.CompileCallback3() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$$ExternalSyntheticLambda1
        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback3
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z, int i, String str, int i2) {
            EngineCallbackManager.mCompileCallback3$lambda$2(nvsTimeline, z, i, str, i2);
        }
    };
    private static final NvsStreamingContext.ImageGrabberCallback mImageGrabberCallback = new NvsStreamingContext.ImageGrabberCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$$ExternalSyntheticLambda2
        @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallback
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
            EngineCallbackManager.mImageGrabberCallback$lambda$3(bitmap, j);
        }
    };
    private static final NvsStreamingContext.PlaybackCallback mPlaybackCallback = new NvsStreamingContext.PlaybackCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$mPlaybackCallback$1
        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public void onPlaybackEOF(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onPlaybackEOF(nvsTimeline);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onPlaybackPreloadingCompletion(nvsTimeline);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public void onPlaybackStopped(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onPlaybackStopped(nvsTimeline);
        }
    };
    private static final NvsStreamingContext.PlaybackCallback2 mPlaybackCallback2 = new NvsStreamingContext.PlaybackCallback2() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$$ExternalSyntheticLambda3
        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback2
        public final void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
            EngineCallbackManager.mPlaybackCallback2$lambda$4(nvsTimeline, j);
        }
    };
    private static final NvsStreamingContext.StreamingEngineCallback mStreamingEngineCallback = new NvsStreamingContext.StreamingEngineCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$mStreamingEngineCallback$1
        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
            EngineCallbackManager.mCallbackObservable.onFirstVideoFramePresented(nvsTimeline);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public void onStreamingEngineStateChanged(int state) {
            EngineCallbackManager.mCallbackObservable.onStreamingEngineStateChanged(state);
        }
    };
    private static final NvsStreamingContext.SeekingCallback mStreamingSeekingCallback = new NvsStreamingContext.SeekingCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$$ExternalSyntheticLambda4
        @Override // com.meicam.sdk.NvsStreamingContext.SeekingCallback
        public final void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
            EngineCallbackManager.mStreamingSeekingCallback$lambda$5(nvsTimeline, j);
        }
    };
    private static final NvsAssetPackageManager.AssetPackageManagerCallback mAssetPackageManagerCallback = new NvsAssetPackageManager.AssetPackageManagerCallback() { // from class: com.disney.wdpro.mstemplate.engine.EngineCallbackManager$mAssetPackageManagerCallback$1
        public void onFinishAssetPackageInstallation(String s, String s1, int i, int i1) {
            EngineCallbackManager.mCallbackObservable.onFinishAssetPackageInstallation(s, s1, i, i1);
        }

        public void onFinishAssetPackageUpgrading(String assetPackageId, String assetPackageFilePath, int assetPackageType, int error) {
            Intrinsics.checkNotNullParameter(assetPackageId, "assetPackageId");
            Intrinsics.checkNotNullParameter(assetPackageFilePath, "assetPackageFilePath");
            EngineCallbackManager.mCallbackObservable.onFinishAssetPackageUpgrading(assetPackageId, assetPackageFilePath, assetPackageType, error);
        }
    };

    private EngineCallbackManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mCompileCallback2$lambda$1(NvsTimeline nvsTimeline, boolean z) {
        mCallbackObservable.onCompileCompleted(nvsTimeline, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mCompileCallback3$lambda$2(NvsTimeline nvsTimeline, boolean z, int i, String str, int i2) {
        mCallbackObservable.onCompileCompleted3(nvsTimeline, z, i, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mImageGrabberCallback$lambda$3(Bitmap bitmap, long j) {
        mCallbackObservable.onImageGrabbedArrived(bitmap, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mPlaybackCallback2$lambda$4(NvsTimeline nvsTimeline, long j) {
        mCallbackObservable.onPlaybackTimelinePosition(nvsTimeline, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mStreamingSeekingCallback$lambda$5(NvsTimeline nvsTimeline, long j) {
        mCallbackObservable.onSeekingTimelinePosition(nvsTimeline, j);
    }

    private final void setStreamingContextCallback() {
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        nvsStreamingContext.setCompileCallback(mCompileCallback);
        nvsStreamingContext.setCompileCallback2(mCompileCallback2);
        nvsStreamingContext.setCompileCallback3(mCompileCallback3);
        nvsStreamingContext.setImageGrabberCallback(mImageGrabberCallback);
        nvsStreamingContext.setPlaybackCallback(mPlaybackCallback);
        nvsStreamingContext.setPlaybackCallback2(mPlaybackCallback2);
        nvsStreamingContext.setStreamingEngineCallback(mStreamingEngineCallback);
        nvsStreamingContext.setSeekingCallback(mStreamingSeekingCallback);
        nvsStreamingContext.getAssetPackageManager().setCallbackInterface(mAssetPackageManagerCallback);
    }

    public final void init() {
        setStreamingContextCallback();
    }

    public final void registerCallbackObserver(EngineCallbackObserver observer) {
        try {
            mCallbackObservable.registerObserver(observer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setImageGrabberCallback() {
        NvsStreamingContext.getInstance().setImageGrabberCallback(mImageGrabberCallback);
    }

    public final void unregisterCallbackObserver(EngineCallbackObserver observer) {
        try {
            mCallbackObservable.unregisterObserver(observer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
