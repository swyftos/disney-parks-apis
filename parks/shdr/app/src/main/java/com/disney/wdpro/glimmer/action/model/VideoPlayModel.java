package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/VideoPlayModel;", "", "url", "", "needControl", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getUrl", "()Ljava/lang/String;", "getNeedControl", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/glimmer/action/model/VideoPlayModel;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoPlayModel {
    private final Boolean needControl;
    private final String url;

    public VideoPlayModel(String url, Boolean bool) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.needControl = bool;
    }

    public /* synthetic */ VideoPlayModel(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ VideoPlayModel copy$default(VideoPlayModel videoPlayModel, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoPlayModel.url;
        }
        if ((i & 2) != 0) {
            bool = videoPlayModel.needControl;
        }
        return videoPlayModel.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getNeedControl() {
        return this.needControl;
    }

    public final VideoPlayModel copy(String url, Boolean needControl) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new VideoPlayModel(url, needControl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPlayModel)) {
            return false;
        }
        VideoPlayModel videoPlayModel = (VideoPlayModel) other;
        return Intrinsics.areEqual(this.url, videoPlayModel.url) && Intrinsics.areEqual(this.needControl, videoPlayModel.needControl);
    }

    public final Boolean getNeedControl() {
        return this.needControl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        Boolean bool = this.needControl;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "VideoPlayModel(url=" + this.url + ", needControl=" + this.needControl + ")";
    }
}
