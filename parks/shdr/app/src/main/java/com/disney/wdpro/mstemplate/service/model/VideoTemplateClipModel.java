package com.disney.wdpro.mstemplate.service.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClipModel;", "", "videoRequestId", "", "clips", "", "Lcom/disney/wdpro/mstemplate/service/model/VideoTemplateClip;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getVideoRequestId", "()Ljava/lang/String;", "setVideoRequestId", "(Ljava/lang/String;)V", "getClips", "()Ljava/util/List;", "setClips", "(Ljava/util/List;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoTemplateClipModel {
    private List<VideoTemplateClip> clips;
    private String videoRequestId;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoTemplateClipModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public VideoTemplateClipModel(String str, List<VideoTemplateClip> list) {
        this.videoRequestId = str;
        this.clips = list;
    }

    public /* synthetic */ VideoTemplateClipModel(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoTemplateClipModel copy$default(VideoTemplateClipModel videoTemplateClipModel, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoTemplateClipModel.videoRequestId;
        }
        if ((i & 2) != 0) {
            list = videoTemplateClipModel.clips;
        }
        return videoTemplateClipModel.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoRequestId() {
        return this.videoRequestId;
    }

    public final List<VideoTemplateClip> component2() {
        return this.clips;
    }

    public final VideoTemplateClipModel copy(String videoRequestId, List<VideoTemplateClip> clips) {
        return new VideoTemplateClipModel(videoRequestId, clips);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoTemplateClipModel)) {
            return false;
        }
        VideoTemplateClipModel videoTemplateClipModel = (VideoTemplateClipModel) other;
        return Intrinsics.areEqual(this.videoRequestId, videoTemplateClipModel.videoRequestId) && Intrinsics.areEqual(this.clips, videoTemplateClipModel.clips);
    }

    public final List<VideoTemplateClip> getClips() {
        return this.clips;
    }

    public final String getVideoRequestId() {
        return this.videoRequestId;
    }

    public int hashCode() {
        String str = this.videoRequestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<VideoTemplateClip> list = this.clips;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setClips(List<VideoTemplateClip> list) {
        this.clips = list;
    }

    public final void setVideoRequestId(String str) {
        this.videoRequestId = str;
    }

    public String toString() {
        return "VideoTemplateClipModel(videoRequestId=" + this.videoRequestId + ", clips=" + this.clips + ")";
    }
}
