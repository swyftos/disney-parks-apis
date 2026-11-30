package com.disney.wdpro.mstemplate.engine.observer;

import android.database.Observable;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.meicam.sdk.NvsTimeline;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J2\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0010J\u0010\u0010\u001a\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u001b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\"\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010#\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010$\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010%\u001a\u00020 J\u000e\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0010J\u0010\u0010(\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010)\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010*\u001a\u00020 J*\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0010J*\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\u00062\b\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u00065"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObservable;", "Landroid/database/Observable;", "Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "<init>", "()V", "callbackFromTag", "", "getCallbackFromTag", "()Ljava/lang/String;", "setCallbackFromTag", "(Ljava/lang/String;)V", "onCompileProgress", "", "nvsTimeline", "Lcom/meicam/sdk/NvsTimeline;", NotificationCompat.CATEGORY_PROGRESS, "", "onCompileCompleted", "isCanceled", "", "onCompileCompleted3", "timeline", "isHardwareEncoder", "errorType", "stringInfo", "flags", "onCompileFailed", "onCompileFinished", "onImageGrabbedArrived", "bitmap", "Landroid/graphics/Bitmap;", "time", "", "onPlaybackPreloadingCompletion", "onPlaybackStopped", "onPlaybackEOF", "onPlaybackTimelinePosition", "timestamp", "onStreamingEngineStateChanged", "state", "onFirstVideoFramePresented", "onSeekingTimelinePosition", "timeStamp", "onFinishAssetPackageInstallation", "s", "s1", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "i1", "onFinishAssetPackageUpgrading", "assetPackageId", "assetPackageFilePath", "assetPackageType", "error", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EngineCallbackObservable extends Observable<EngineCallbackObserver> {
    private String callbackFromTag;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompileCompleted$lambda$1(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline, boolean z) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onCompileCompleted(nvsTimeline, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompileCompleted3$lambda$2(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline, boolean z, int i, String str, int i2) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onCompileCompleted3(nvsTimeline, z, i, str, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompileFailed$lambda$3(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onCompileFailed(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompileFinished$lambda$4(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onCompileFinished(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCompileProgress$lambda$0(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline, int i) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onCompileProgress(nvsTimeline, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishAssetPackageInstallation$lambda$13(EngineCallbackObservable engineCallbackObservable, String str, String str2, int i, int i2) {
        int size = ((Observable) engineCallbackObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i3 = size - 1;
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) ((Observable) engineCallbackObservable).mObservers.get(size);
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onFinishAssetPackageInstallation(str, str2, i, i2);
            }
            if (i3 < 0) {
                return;
            } else {
                size = i3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishAssetPackageUpgrading$lambda$14(EngineCallbackObservable engineCallbackObservable, String str, String str2, int i, int i2) {
        int size = ((Observable) engineCallbackObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i3 = size - 1;
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) ((Observable) engineCallbackObservable).mObservers.get(size);
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onFinishAssetPackageUpgrading(str, str2, i, i2);
            }
            if (i3 < 0) {
                return;
            } else {
                size = i3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFirstVideoFramePresented$lambda$11(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onFirstVideoFramePresented(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onImageGrabbedArrived$lambda$5(EngineCallbackObservable engineCallbackObservable, Bitmap bitmap, long j) {
        int size = ((Observable) engineCallbackObservable).mObservers.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) ((Observable) engineCallbackObservable).mObservers.get(size);
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onImageGrabbedArrived(bitmap, j);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackEOF$lambda$8(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onPlaybackEOF(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackPreloadingCompletion$lambda$6(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onPlaybackPreloadingCompletion(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackStopped$lambda$7(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onPlaybackStopped(nvsTimeline);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlaybackTimelinePosition$lambda$9(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline, long j) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onPlaybackTimelinePosition(nvsTimeline, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSeekingTimelinePosition$lambda$12(EngineCallbackObservable engineCallbackObservable, NvsTimeline nvsTimeline, long j) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onSeekingTimelinePosition(nvsTimeline, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStreamingEngineStateChanged$lambda$10(EngineCallbackObservable engineCallbackObservable, int i) {
        Iterator it = ((Observable) engineCallbackObservable).mObservers.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            EngineCallbackObserver engineCallbackObserver = (EngineCallbackObserver) it.next();
            engineCallbackObserver.setCallbackFromTag(engineCallbackObservable.callbackFromTag);
            if (engineCallbackObserver.isActive()) {
                engineCallbackObserver.onStreamingEngineStateChanged(i);
            }
        }
    }

    public final String getCallbackFromTag() {
        return this.callbackFromTag;
    }

    public final void onCompileCompleted(final NvsTimeline nvsTimeline, final boolean isCanceled) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onCompileCompleted$lambda$1(this.f$0, nvsTimeline, isCanceled);
            }
        });
    }

    public final void onCompileCompleted3(final NvsTimeline timeline, final boolean isHardwareEncoder, final int errorType, final String stringInfo, final int flags) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onCompileCompleted3$lambda$2(this.f$0, timeline, isHardwareEncoder, errorType, stringInfo, flags);
            }
        });
    }

    public final void onCompileFailed(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onCompileFailed$lambda$3(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onCompileFinished(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onCompileFinished$lambda$4(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onCompileProgress(final NvsTimeline nvsTimeline, final int progress) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onCompileProgress$lambda$0(this.f$0, nvsTimeline, progress);
            }
        });
    }

    public final void onFinishAssetPackageInstallation(final String s, final String s1, final int i, final int i1) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onFinishAssetPackageInstallation$lambda$13(this.f$0, s, s1, i, i1);
            }
        });
    }

    public final void onFinishAssetPackageUpgrading(final String assetPackageId, final String assetPackageFilePath, final int assetPackageType, final int error) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onFinishAssetPackageUpgrading$lambda$14(this.f$0, assetPackageId, assetPackageFilePath, assetPackageType, error);
            }
        });
    }

    public final void onFirstVideoFramePresented(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onFirstVideoFramePresented$lambda$11(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onImageGrabbedArrived(final Bitmap bitmap, final long time) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onImageGrabbedArrived$lambda$5(this.f$0, bitmap, time);
            }
        });
    }

    public final void onPlaybackEOF(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onPlaybackEOF$lambda$8(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onPlaybackPreloadingCompletion(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onPlaybackPreloadingCompletion$lambda$6(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onPlaybackStopped(final NvsTimeline nvsTimeline) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onPlaybackStopped$lambda$7(this.f$0, nvsTimeline);
            }
        });
    }

    public final void onPlaybackTimelinePosition(final NvsTimeline nvsTimeline, final long timestamp) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onPlaybackTimelinePosition$lambda$9(this.f$0, nvsTimeline, timestamp);
            }
        });
    }

    public final void onSeekingTimelinePosition(final NvsTimeline nvsTimeline, final long timeStamp) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onSeekingTimelinePosition$lambda$12(this.f$0, nvsTimeline, timeStamp);
            }
        });
    }

    public final void onStreamingEngineStateChanged(final int state) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.observer.EngineCallbackObservable$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                EngineCallbackObservable.onStreamingEngineStateChanged$lambda$10(this.f$0, state);
            }
        });
    }

    public final void setCallbackFromTag(String str) {
        this.callbackFromTag = str;
    }
}
