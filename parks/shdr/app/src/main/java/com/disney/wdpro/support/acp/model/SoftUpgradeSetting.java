package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/acp/model/SoftUpgradeSetting;", "Ljava/io/Serializable;", "minAppVersionForAndroid", "", "softUpgradePageTitle", "softUpgradeNoticeContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMinAppVersionForAndroid", "()Ljava/lang/String;", "getSoftUpgradePageTitle", "getSoftUpgradeNoticeContent", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SoftUpgradeSetting implements Serializable {
    private final String minAppVersionForAndroid;
    private final String softUpgradeNoticeContent;
    private final String softUpgradePageTitle;

    public SoftUpgradeSetting(String minAppVersionForAndroid, String softUpgradePageTitle, String softUpgradeNoticeContent) {
        Intrinsics.checkNotNullParameter(minAppVersionForAndroid, "minAppVersionForAndroid");
        Intrinsics.checkNotNullParameter(softUpgradePageTitle, "softUpgradePageTitle");
        Intrinsics.checkNotNullParameter(softUpgradeNoticeContent, "softUpgradeNoticeContent");
        this.minAppVersionForAndroid = minAppVersionForAndroid;
        this.softUpgradePageTitle = softUpgradePageTitle;
        this.softUpgradeNoticeContent = softUpgradeNoticeContent;
    }

    public static /* synthetic */ SoftUpgradeSetting copy$default(SoftUpgradeSetting softUpgradeSetting, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = softUpgradeSetting.minAppVersionForAndroid;
        }
        if ((i & 2) != 0) {
            str2 = softUpgradeSetting.softUpgradePageTitle;
        }
        if ((i & 4) != 0) {
            str3 = softUpgradeSetting.softUpgradeNoticeContent;
        }
        return softUpgradeSetting.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMinAppVersionForAndroid() {
        return this.minAppVersionForAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSoftUpgradePageTitle() {
        return this.softUpgradePageTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSoftUpgradeNoticeContent() {
        return this.softUpgradeNoticeContent;
    }

    public final SoftUpgradeSetting copy(String minAppVersionForAndroid, String softUpgradePageTitle, String softUpgradeNoticeContent) {
        Intrinsics.checkNotNullParameter(minAppVersionForAndroid, "minAppVersionForAndroid");
        Intrinsics.checkNotNullParameter(softUpgradePageTitle, "softUpgradePageTitle");
        Intrinsics.checkNotNullParameter(softUpgradeNoticeContent, "softUpgradeNoticeContent");
        return new SoftUpgradeSetting(minAppVersionForAndroid, softUpgradePageTitle, softUpgradeNoticeContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftUpgradeSetting)) {
            return false;
        }
        SoftUpgradeSetting softUpgradeSetting = (SoftUpgradeSetting) other;
        return Intrinsics.areEqual(this.minAppVersionForAndroid, softUpgradeSetting.minAppVersionForAndroid) && Intrinsics.areEqual(this.softUpgradePageTitle, softUpgradeSetting.softUpgradePageTitle) && Intrinsics.areEqual(this.softUpgradeNoticeContent, softUpgradeSetting.softUpgradeNoticeContent);
    }

    public final String getMinAppVersionForAndroid() {
        return this.minAppVersionForAndroid;
    }

    public final String getSoftUpgradeNoticeContent() {
        return this.softUpgradeNoticeContent;
    }

    public final String getSoftUpgradePageTitle() {
        return this.softUpgradePageTitle;
    }

    public int hashCode() {
        return (((this.minAppVersionForAndroid.hashCode() * 31) + this.softUpgradePageTitle.hashCode()) * 31) + this.softUpgradeNoticeContent.hashCode();
    }

    public String toString() {
        return "SoftUpgradeSetting(minAppVersionForAndroid=" + this.minAppVersionForAndroid + ", softUpgradePageTitle=" + this.softUpgradePageTitle + ", softUpgradeNoticeContent=" + this.softUpgradeNoticeContent + ")";
    }
}
