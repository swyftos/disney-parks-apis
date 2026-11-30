package com.disney.wdpro.tangram_ui.progress_banner.data;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/tangram_ui/progress_banner/data/ProgressBannerViewData;", "", "currentPosition", "", "<init>", "(I)V", "getCurrentPosition", "()I", "setCurrentPosition", "reset", "", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProgressBannerViewData {
    private int currentPosition;

    public ProgressBannerViewData() {
        this(0, 1, null);
    }

    public ProgressBannerViewData(int i) {
        this.currentPosition = i;
    }

    public /* synthetic */ ProgressBannerViewData(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i);
    }

    public static /* synthetic */ ProgressBannerViewData copy$default(ProgressBannerViewData progressBannerViewData, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = progressBannerViewData.currentPosition;
        }
        return progressBannerViewData.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final ProgressBannerViewData copy(int currentPosition) {
        return new ProgressBannerViewData(currentPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProgressBannerViewData) && this.currentPosition == ((ProgressBannerViewData) other).currentPosition;
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public int hashCode() {
        return Integer.hashCode(this.currentPosition);
    }

    public final void reset() {
        this.currentPosition = 1;
    }

    public final void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public String toString() {
        return "ProgressBannerViewData(currentPosition=" + this.currentPosition + ")";
    }
}
