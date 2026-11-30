package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacialPassSuccessData;", "Ljava/io/Serializable;", "standard", "", FacialPassConstants.AgeGroup.DISABLED, FacialPassConstants.AgeGroup.SENIOR, "child", "highLight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStandard", "()Ljava/lang/String;", "getDisabled", "getSenior", "getChild", "getHighLight", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacialPassSuccessData implements Serializable {
    private final String child;
    private final String disabled;
    private final String highLight;
    private final String senior;
    private final String standard;

    public FacialPassSuccessData(String standard, String disabled, String senior, String child, String highLight) {
        Intrinsics.checkNotNullParameter(standard, "standard");
        Intrinsics.checkNotNullParameter(disabled, "disabled");
        Intrinsics.checkNotNullParameter(senior, "senior");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(highLight, "highLight");
        this.standard = standard;
        this.disabled = disabled;
        this.senior = senior;
        this.child = child;
        this.highLight = highLight;
    }

    public static /* synthetic */ FacialPassSuccessData copy$default(FacialPassSuccessData facialPassSuccessData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = facialPassSuccessData.standard;
        }
        if ((i & 2) != 0) {
            str2 = facialPassSuccessData.disabled;
        }
        if ((i & 4) != 0) {
            str3 = facialPassSuccessData.senior;
        }
        if ((i & 8) != 0) {
            str4 = facialPassSuccessData.child;
        }
        if ((i & 16) != 0) {
            str5 = facialPassSuccessData.highLight;
        }
        String str6 = str5;
        String str7 = str3;
        return facialPassSuccessData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStandard() {
        return this.standard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenior() {
        return this.senior;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChild() {
        return this.child;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHighLight() {
        return this.highLight;
    }

    public final FacialPassSuccessData copy(String standard, String disabled, String senior, String child, String highLight) {
        Intrinsics.checkNotNullParameter(standard, "standard");
        Intrinsics.checkNotNullParameter(disabled, "disabled");
        Intrinsics.checkNotNullParameter(senior, "senior");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(highLight, "highLight");
        return new FacialPassSuccessData(standard, disabled, senior, child, highLight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacialPassSuccessData)) {
            return false;
        }
        FacialPassSuccessData facialPassSuccessData = (FacialPassSuccessData) other;
        return Intrinsics.areEqual(this.standard, facialPassSuccessData.standard) && Intrinsics.areEqual(this.disabled, facialPassSuccessData.disabled) && Intrinsics.areEqual(this.senior, facialPassSuccessData.senior) && Intrinsics.areEqual(this.child, facialPassSuccessData.child) && Intrinsics.areEqual(this.highLight, facialPassSuccessData.highLight);
    }

    public final String getChild() {
        return this.child;
    }

    public final String getDisabled() {
        return this.disabled;
    }

    public final String getHighLight() {
        return this.highLight;
    }

    public final String getSenior() {
        return this.senior;
    }

    public final String getStandard() {
        return this.standard;
    }

    public int hashCode() {
        return (((((((this.standard.hashCode() * 31) + this.disabled.hashCode()) * 31) + this.senior.hashCode()) * 31) + this.child.hashCode()) * 31) + this.highLight.hashCode();
    }

    public String toString() {
        return "FacialPassSuccessData(standard=" + this.standard + ", disabled=" + this.disabled + ", senior=" + this.senior + ", child=" + this.child + ", highLight=" + this.highLight + ")";
    }
}
