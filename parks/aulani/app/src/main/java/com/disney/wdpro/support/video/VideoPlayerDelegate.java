package com.disney.wdpro.support.video;

import android.content.Intent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoPlayerDelegate.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J$\u0010\r\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016J,\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010H\u0016¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "", "enableCueAlert", "", "enable", "", "extractVideoContent", "Lcom/disney/wdpro/support/video/VideoContentData;", "intent", "Landroid/content/Intent;", "isCueAlertEnabled", "startDownloadingVideo", "stopDownloadingVideo", "trackAction", "", "analyticsContext", "", "trackStateWithSTEM", "trackState", "simpleName", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface VideoPlayerDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY = "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY";

    /* JADX INFO: compiled from: VideoPlayerDelegate.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static VideoContentData extractVideoContent(VideoPlayerDelegate videoPlayerDelegate, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            return null;
        }

        public static void startDownloadingVideo(VideoPlayerDelegate videoPlayerDelegate) {
        }

        public static void stopDownloadingVideo(VideoPlayerDelegate videoPlayerDelegate) {
        }

        public static void trackAction(VideoPlayerDelegate videoPlayerDelegate, String str, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(str, "trackAction");
            Intrinsics.checkNotNullParameter(map, "analyticsContext");
        }

        public static void trackStateWithSTEM(VideoPlayerDelegate videoPlayerDelegate, String str, String str2, Map<String, String> map) {
            Intrinsics.checkNotNullParameter(str, "trackState");
            Intrinsics.checkNotNullParameter(str2, "simpleName");
            Intrinsics.checkNotNullParameter(map, "analyticsContext");
        }
    }

    void enableCueAlert(boolean enable);

    VideoContentData extractVideoContent(Intent intent);

    boolean isCueAlertEnabled();

    void startDownloadingVideo();

    void stopDownloadingVideo();

    void trackAction(String trackAction, Map<String, String> analyticsContext);

    void trackStateWithSTEM(String trackState, String simpleName, Map<String, String> analyticsContext);

    /* JADX INFO: compiled from: VideoPlayerDelegate.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/video/VideoPlayerDelegate$Companion;", "", "()V", "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY = "PREF_VIDEO_ROTATION_CUE_ALERT_ENABLED_KEY";

        private Companion() {
        }
    }
}
