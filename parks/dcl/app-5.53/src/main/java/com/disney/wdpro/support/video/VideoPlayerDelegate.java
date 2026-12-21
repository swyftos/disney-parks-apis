package com.disney.wdpro.support.video;

import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoPlayerDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\b\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tH\u0016¢\u0006\u0004\b\b\u0010\fJ3\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0014H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "", "Landroid/content/Intent;", "intent", "Lcom/disney/wdpro/support/video/VideoContentData;", "extractVideoContent", "(Landroid/content/Intent;)Lcom/disney/wdpro/support/video/VideoContentData;", "", "trackAction", "", "analyticsContext", "", "(Ljava/lang/String;Ljava/util/Map;)V", "trackState", "simpleName", "trackStateWithSTEM", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "startDownloadingVideo", "()V", "stopDownloadingVideo", "", "isCueAlertEnabled", "()Z", "enable", "enableCueAlert", "(Z)V", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface VideoPlayerDelegate {

    /* JADX INFO: compiled from: VideoPlayerDelegate.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        public static void startDownloadingVideo(VideoPlayerDelegate videoPlayerDelegate) {
        }

        public static void stopDownloadingVideo(VideoPlayerDelegate videoPlayerDelegate) {
        }
    }

    void enableCueAlert(boolean enable);

    VideoContentData extractVideoContent(Intent intent);

    boolean isCueAlertEnabled();

    void startDownloadingVideo();

    void stopDownloadingVideo();

    void trackAction(String trackAction, Map<String, String> analyticsContext);

    void trackStateWithSTEM(String trackState, String simpleName, Map<String, String> analyticsContext);
}
