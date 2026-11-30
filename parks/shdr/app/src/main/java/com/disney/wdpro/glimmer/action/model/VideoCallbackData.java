package com.disney.wdpro.glimmer.action.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/glimmer/action/model/VideoCallbackData;", "", ParkLibAnalyticsConstants.SKIP, "", "<init>", "(Z)V", "getSkip", "()Z", "setSkip", "component1", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VideoCallbackData {
    private boolean skip;

    public VideoCallbackData(boolean z) {
        this.skip = z;
    }

    public static /* synthetic */ VideoCallbackData copy$default(VideoCallbackData videoCallbackData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = videoCallbackData.skip;
        }
        return videoCallbackData.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSkip() {
        return this.skip;
    }

    public final VideoCallbackData copy(boolean skip) {
        return new VideoCallbackData(skip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VideoCallbackData) && this.skip == ((VideoCallbackData) other).skip;
    }

    public final boolean getSkip() {
        return this.skip;
    }

    public int hashCode() {
        return Boolean.hashCode(this.skip);
    }

    public final void setSkip(boolean z) {
        this.skip = z;
    }

    public String toString() {
        return "VideoCallbackData(skip=" + this.skip + ")";
    }
}
