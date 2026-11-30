package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/CollectImageStatus;", "Ljava/io/Serializable;", "isCollect", "", "isPlayAnimation", "collectTip", "", "unCollectTip", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getCollectTip", "()Ljava/lang/String;", "getUnCollectTip", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectImageStatus implements Serializable {
    private final String collectTip;
    private final boolean isCollect;
    private final boolean isPlayAnimation;
    private final String unCollectTip;

    public CollectImageStatus(boolean z, boolean z2, String str, String str2) {
        this.isCollect = z;
        this.isPlayAnimation = z2;
        this.collectTip = str;
        this.unCollectTip = str2;
    }

    public static /* synthetic */ CollectImageStatus copy$default(CollectImageStatus collectImageStatus, boolean z, boolean z2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = collectImageStatus.isCollect;
        }
        if ((i & 2) != 0) {
            z2 = collectImageStatus.isPlayAnimation;
        }
        if ((i & 4) != 0) {
            str = collectImageStatus.collectTip;
        }
        if ((i & 8) != 0) {
            str2 = collectImageStatus.unCollectTip;
        }
        return collectImageStatus.copy(z, z2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCollect() {
        return this.isCollect;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPlayAnimation() {
        return this.isPlayAnimation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollectTip() {
        return this.collectTip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnCollectTip() {
        return this.unCollectTip;
    }

    public final CollectImageStatus copy(boolean isCollect, boolean isPlayAnimation, String collectTip, String unCollectTip) {
        return new CollectImageStatus(isCollect, isPlayAnimation, collectTip, unCollectTip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectImageStatus)) {
            return false;
        }
        CollectImageStatus collectImageStatus = (CollectImageStatus) other;
        return this.isCollect == collectImageStatus.isCollect && this.isPlayAnimation == collectImageStatus.isPlayAnimation && Intrinsics.areEqual(this.collectTip, collectImageStatus.collectTip) && Intrinsics.areEqual(this.unCollectTip, collectImageStatus.unCollectTip);
    }

    public final String getCollectTip() {
        return this.collectTip;
    }

    public final String getUnCollectTip() {
        return this.unCollectTip;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isCollect) * 31) + Boolean.hashCode(this.isPlayAnimation)) * 31;
        String str = this.collectTip;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.unCollectTip;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isCollect() {
        return this.isCollect;
    }

    public final boolean isPlayAnimation() {
        return this.isPlayAnimation;
    }

    public String toString() {
        return "CollectImageStatus(isCollect=" + this.isCollect + ", isPlayAnimation=" + this.isPlayAnimation + ", collectTip=" + this.collectTip + ", unCollectTip=" + this.unCollectTip + ")";
    }
}
