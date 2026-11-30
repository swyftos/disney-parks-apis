package com.disney.wdpro.mstemplate.engine.observer;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.meicam.sdk.NvsTimeline;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u001a\u0010\u0014\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J4\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u001d\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010#\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010$\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010%\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010&\u001a\u00020!H\u0016J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0012H\u0016J\u0010\u0010)\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u001a\u0010*\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010+\u001a\u00020!H\u0016J,\u0010,\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0016J,\u00101\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u00062"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/observer/EngineCallbackObserver;", "", "<init>", "()V", "callbackFromTag", "", "getCallbackFromTag", "()Ljava/lang/String;", "setCallbackFromTag", "(Ljava/lang/String;)V", "isActive", "", "()Z", "onCompileProgress", "", "nvsTimeline", "Lcom/meicam/sdk/NvsTimeline;", NotificationCompat.CATEGORY_PROGRESS, "", "onCompileFinished", "onCompileCompleted", "isCanceled", "onCompileCompleted3", "timeline", "isHardwareEncoder", "errorType", "stringInfo", "flags", "onCompileFailed", "onImageGrabbedArrived", "bitmap", "Landroid/graphics/Bitmap;", "time", "", "onPlaybackPreloadingCompletion", "onPlaybackStopped", "onPlaybackEOF", "onPlaybackTimelinePosition", "timestamp", "onStreamingEngineStateChanged", "state", "onFirstVideoFramePresented", "onSeekingTimelinePosition", "timeStamp", "onFinishAssetPackageInstallation", "packageId", "filePath", "packageType", "error", "onFinishAssetPackageUpgrading", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class EngineCallbackObserver {
    private String callbackFromTag;

    public final String getCallbackFromTag() {
        return this.callbackFromTag;
    }

    public abstract boolean isActive();

    public void onCompileCompleted(NvsTimeline nvsTimeline, boolean isCanceled) {
    }

    public void onCompileCompleted3(NvsTimeline timeline, boolean isHardwareEncoder, int errorType, String stringInfo, int flags) {
    }

    public void onCompileFailed(NvsTimeline nvsTimeline) {
    }

    public final void onCompileFinished(NvsTimeline nvsTimeline) {
    }

    public void onCompileProgress(NvsTimeline nvsTimeline, int progress) {
    }

    public void onFinishAssetPackageInstallation(String packageId, String filePath, int packageType, int error) {
    }

    public void onFinishAssetPackageUpgrading(String packageId, String filePath, int packageType, int error) {
    }

    public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
    }

    public void onImageGrabbedArrived(Bitmap bitmap, long time) {
    }

    public void onPlaybackEOF(NvsTimeline nvsTimeline) {
    }

    public void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
    }

    public void onPlaybackStopped(NvsTimeline nvsTimeline) {
    }

    public void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long timestamp) {
    }

    public void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long timeStamp) {
    }

    public void onStreamingEngineStateChanged(int state) {
    }

    public final void setCallbackFromTag(String str) {
        this.callbackFromTag = str;
    }
}
