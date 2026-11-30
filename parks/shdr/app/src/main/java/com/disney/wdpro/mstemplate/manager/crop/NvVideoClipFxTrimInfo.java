package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/NvVideoClipFxTrimInfo;", "", "inPoint", "", "outPoint", "<init>", "(JJ)V", "getInPoint", "()J", "getOutPoint", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NvVideoClipFxTrimInfo {
    private final long inPoint;
    private final long outPoint;

    public NvVideoClipFxTrimInfo(long j, long j2) {
        this.inPoint = j;
        this.outPoint = j2;
    }

    public static /* synthetic */ NvVideoClipFxTrimInfo copy$default(NvVideoClipFxTrimInfo nvVideoClipFxTrimInfo, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = nvVideoClipFxTrimInfo.inPoint;
        }
        if ((i & 2) != 0) {
            j2 = nvVideoClipFxTrimInfo.outPoint;
        }
        return nvVideoClipFxTrimInfo.copy(j, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInPoint() {
        return this.inPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getOutPoint() {
        return this.outPoint;
    }

    public final NvVideoClipFxTrimInfo copy(long inPoint, long outPoint) {
        return new NvVideoClipFxTrimInfo(inPoint, outPoint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NvVideoClipFxTrimInfo)) {
            return false;
        }
        NvVideoClipFxTrimInfo nvVideoClipFxTrimInfo = (NvVideoClipFxTrimInfo) other;
        return this.inPoint == nvVideoClipFxTrimInfo.inPoint && this.outPoint == nvVideoClipFxTrimInfo.outPoint;
    }

    public final long getInPoint() {
        return this.inPoint;
    }

    public final long getOutPoint() {
        return this.outPoint;
    }

    public int hashCode() {
        return (Long.hashCode(this.inPoint) * 31) + Long.hashCode(this.outPoint);
    }

    public String toString() {
        return "NvVideoClipFxTrimInfo(inPoint=" + this.inPoint + ", outPoint=" + this.outPoint + ")";
    }
}
