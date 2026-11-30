package com.go.disney.disneycruise.video;

import android.content.Intent;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.util.JSONUtil;
import com.disney.wdpro.support.video.VideoContentData;
import com.disney.wdpro.support.video.VideoPlayerDelegate;
import com.go.disney.disneycruise.braze.BrazeNewRelicAnalytics;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.JsonSyntaxException;
import java.io.Serializable;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DclVideoPlayerDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0016J$\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0016J,\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/video/DclVideoPlayerDelegate;", "Lcom/disney/wdpro/support/video/VideoPlayerDelegate;", "videoPlayerAnalytics", "Lcom/go/disney/disneycruise/video/VideoPlayerAnalytics;", "brazeNewRelicAnalytics", "Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/video/VideoPlayerAnalytics;Lcom/go/disney/disneycruise/braze/BrazeNewRelicAnalytics;)V", "enableCueAlert", "", "enable", "", "extractVideoContent", "Lcom/disney/wdpro/support/video/VideoContentData;", "intent", "Landroid/content/Intent;", "isCueAlertEnabled", "trackAction", "", "analyticsContext", "", "trackStateWithSTEM", "trackState", "simpleName", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DclVideoPlayerDelegate implements VideoPlayerDelegate {
    private final BrazeNewRelicAnalytics brazeNewRelicAnalytics;
    private final VideoPlayerAnalytics videoPlayerAnalytics;
    public static final int $stable = 8;

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public boolean isCueAlertEnabled() {
        return true;
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public void startDownloadingVideo() {
        VideoPlayerDelegate.DefaultImpls.startDownloadingVideo(this);
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public void stopDownloadingVideo() {
        VideoPlayerDelegate.DefaultImpls.stopDownloadingVideo(this);
    }

    @Inject
    public DclVideoPlayerDelegate(VideoPlayerAnalytics videoPlayerAnalytics, BrazeNewRelicAnalytics brazeNewRelicAnalytics) {
        Intrinsics.checkNotNullParameter(videoPlayerAnalytics, "videoPlayerAnalytics");
        Intrinsics.checkNotNullParameter(brazeNewRelicAnalytics, "brazeNewRelicAnalytics");
        this.videoPlayerAnalytics = videoPlayerAnalytics;
        this.brazeNewRelicAnalytics = brazeNewRelicAnalytics;
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public void enableCueAlert(boolean enable) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public VideoContentData extractVideoContent(Intent intent) {
        String stringExtra;
        String videoURL;
        String campaignCode;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("push_notification_data");
        VideoContentData videoContentData = null;
        DclPushNotificationData dclPushNotificationData = serializableExtra instanceof DclPushNotificationData ? (DclPushNotificationData) serializableExtra : null;
        if (dclPushNotificationData == null || (stringExtra = dclPushNotificationData.getContent()) == null) {
            stringExtra = intent.getStringExtra("actionContentKey");
        }
        if (stringExtra != null) {
            try {
                videoContentData = (VideoContentData) JSONUtil.deserialize(stringExtra, VideoContentData.class);
            } catch (JsonSyntaxException e) {
                DLog.e("JsonSyntaxException: " + e.getMessage(), new Object[0]);
                this.brazeNewRelicAnalytics.trackVideoJsonFormatError();
            }
        }
        if (videoContentData != null && ((videoURL = videoContentData.getVideoURL()) == null || videoURL.length() == 0 || (campaignCode = videoContentData.getCampaignCode()) == null || campaignCode.length() == 0)) {
            this.brazeNewRelicAnalytics.trackMissingRequireAttributes();
        }
        return videoContentData;
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public void trackAction(String trackAction, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        Map<String, String> mutableMap = MapsKt.toMutableMap(analyticsContext);
        String str = mutableMap.get("Screen.variant");
        if (str != null) {
            mutableMap.put(AnalyticsConstants.PAGE_VARIANT, str);
            mutableMap.remove("Screen.variant");
        }
        this.videoPlayerAnalytics.trackAction(trackAction, mutableMap);
    }

    @Override // com.disney.wdpro.support.video.VideoPlayerDelegate
    public void trackStateWithSTEM(String trackState, String simpleName, Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        if (StringsKt.contains$default((CharSequence) trackState, (CharSequence) "content/InAppVideo", false, 2, (Object) null)) {
            trackState = "athome/content/InAppVideo";
        }
        this.videoPlayerAnalytics.trackState(trackState, analyticsContext);
    }
}
