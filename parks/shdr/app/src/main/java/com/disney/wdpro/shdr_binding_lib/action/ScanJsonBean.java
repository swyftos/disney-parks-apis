package com.disney.wdpro.shdr_binding_lib.action;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/action/ScanJsonBean;", "Ljava/io/Serializable;", "entryPoint", "", "maxCountOfScan", "", ScanFragment.KEY_FEATURE, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getEntryPoint", "()Ljava/lang/String;", "getMaxCountOfScan", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFeature", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/disney/wdpro/shdr_binding_lib/action/ScanJsonBean;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScanJsonBean implements Serializable {
    private final String entryPoint;
    private final String feature;
    private final Integer maxCountOfScan;

    public ScanJsonBean() {
        this(null, null, null, 7, null);
    }

    public ScanJsonBean(String str, Integer num, String str2) {
        this.entryPoint = str;
        this.maxCountOfScan = num;
        this.feature = str2;
    }

    public /* synthetic */ ScanJsonBean(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0 : num, (i & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ ScanJsonBean copy$default(ScanJsonBean scanJsonBean, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scanJsonBean.entryPoint;
        }
        if ((i & 2) != 0) {
            num = scanJsonBean.maxCountOfScan;
        }
        if ((i & 4) != 0) {
            str2 = scanJsonBean.feature;
        }
        return scanJsonBean.copy(str, num, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntryPoint() {
        return this.entryPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxCountOfScan() {
        return this.maxCountOfScan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeature() {
        return this.feature;
    }

    public final ScanJsonBean copy(String entryPoint, Integer maxCountOfScan, String feature) {
        return new ScanJsonBean(entryPoint, maxCountOfScan, feature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanJsonBean)) {
            return false;
        }
        ScanJsonBean scanJsonBean = (ScanJsonBean) other;
        return Intrinsics.areEqual(this.entryPoint, scanJsonBean.entryPoint) && Intrinsics.areEqual(this.maxCountOfScan, scanJsonBean.maxCountOfScan) && Intrinsics.areEqual(this.feature, scanJsonBean.feature);
    }

    public final String getEntryPoint() {
        return this.entryPoint;
    }

    public final String getFeature() {
        return this.feature;
    }

    public final Integer getMaxCountOfScan() {
        return this.maxCountOfScan;
    }

    public int hashCode() {
        String str = this.entryPoint;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.maxCountOfScan;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.feature;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ScanJsonBean(entryPoint=" + this.entryPoint + ", maxCountOfScan=" + this.maxCountOfScan + ", feature=" + this.feature + ")";
    }
}
