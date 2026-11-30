package com.disney.wdpro.mstemplate.manager.crop;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.meicam.sdk.NvsAssetPackageManager;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/crop/SortData;", "", "inpoint", "", "des", "Lcom/meicam/sdk/NvsAssetPackageManager$NvsTemplateFootageDesc;", "<init>", "(JLcom/meicam/sdk/NvsAssetPackageManager$NvsTemplateFootageDesc;)V", "getInpoint", "()J", "setInpoint", "(J)V", "getDes", "()Lcom/meicam/sdk/NvsAssetPackageManager$NvsTemplateFootageDesc;", "setDes", "(Lcom/meicam/sdk/NvsAssetPackageManager$NvsTemplateFootageDesc;)V", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SortData {
    private NvsAssetPackageManager.NvsTemplateFootageDesc des;
    private long inpoint;

    public SortData(long j, NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc) {
        this.inpoint = j;
        this.des = nvsTemplateFootageDesc;
    }

    public static /* synthetic */ SortData copy$default(SortData sortData, long j, NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sortData.inpoint;
        }
        if ((i & 2) != 0) {
            nvsTemplateFootageDesc = sortData.des;
        }
        return sortData.copy(j, nvsTemplateFootageDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInpoint() {
        return this.inpoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NvsAssetPackageManager.NvsTemplateFootageDesc getDes() {
        return this.des;
    }

    public final SortData copy(long inpoint, NvsAssetPackageManager.NvsTemplateFootageDesc des) {
        return new SortData(inpoint, des);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortData)) {
            return false;
        }
        SortData sortData = (SortData) other;
        return this.inpoint == sortData.inpoint && Intrinsics.areEqual(this.des, sortData.des);
    }

    public final NvsAssetPackageManager.NvsTemplateFootageDesc getDes() {
        return this.des;
    }

    public final long getInpoint() {
        return this.inpoint;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.inpoint) * 31;
        NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc = this.des;
        return iHashCode + (nvsTemplateFootageDesc == null ? 0 : nvsTemplateFootageDesc.hashCode());
    }

    public final void setDes(NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc) {
        this.des = nvsTemplateFootageDesc;
    }

    public final void setInpoint(long j) {
        this.inpoint = j;
    }

    public String toString() {
        return "SortData(inpoint=" + this.inpoint + ", des=" + this.des + ")";
    }
}
