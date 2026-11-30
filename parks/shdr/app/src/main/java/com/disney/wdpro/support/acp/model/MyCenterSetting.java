package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/MyCenterSetting;", "Ljava/io/Serializable;", "PrivacyLegalPageTitle", "", "AboutRulesPageTitle", "LatestAppVersionAndroid", "", "LatestAppVersionGooglePlay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPrivacyLegalPageTitle", "()Ljava/lang/String;", "getAboutRulesPageTitle", "getLatestAppVersionAndroid", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLatestAppVersionGooglePlay", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/support/acp/model/MyCenterSetting;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MyCenterSetting implements Serializable {
    private final String AboutRulesPageTitle;
    private final Integer LatestAppVersionAndroid;
    private final Integer LatestAppVersionGooglePlay;
    private final String PrivacyLegalPageTitle;

    public MyCenterSetting(String str, String str2, Integer num, Integer num2) {
        this.PrivacyLegalPageTitle = str;
        this.AboutRulesPageTitle = str2;
        this.LatestAppVersionAndroid = num;
        this.LatestAppVersionGooglePlay = num2;
    }

    public static /* synthetic */ MyCenterSetting copy$default(MyCenterSetting myCenterSetting, String str, String str2, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myCenterSetting.PrivacyLegalPageTitle;
        }
        if ((i & 2) != 0) {
            str2 = myCenterSetting.AboutRulesPageTitle;
        }
        if ((i & 4) != 0) {
            num = myCenterSetting.LatestAppVersionAndroid;
        }
        if ((i & 8) != 0) {
            num2 = myCenterSetting.LatestAppVersionGooglePlay;
        }
        return myCenterSetting.copy(str, str2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrivacyLegalPageTitle() {
        return this.PrivacyLegalPageTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAboutRulesPageTitle() {
        return this.AboutRulesPageTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLatestAppVersionAndroid() {
        return this.LatestAppVersionAndroid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getLatestAppVersionGooglePlay() {
        return this.LatestAppVersionGooglePlay;
    }

    public final MyCenterSetting copy(String PrivacyLegalPageTitle, String AboutRulesPageTitle, Integer LatestAppVersionAndroid, Integer LatestAppVersionGooglePlay) {
        return new MyCenterSetting(PrivacyLegalPageTitle, AboutRulesPageTitle, LatestAppVersionAndroid, LatestAppVersionGooglePlay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyCenterSetting)) {
            return false;
        }
        MyCenterSetting myCenterSetting = (MyCenterSetting) other;
        return Intrinsics.areEqual(this.PrivacyLegalPageTitle, myCenterSetting.PrivacyLegalPageTitle) && Intrinsics.areEqual(this.AboutRulesPageTitle, myCenterSetting.AboutRulesPageTitle) && Intrinsics.areEqual(this.LatestAppVersionAndroid, myCenterSetting.LatestAppVersionAndroid) && Intrinsics.areEqual(this.LatestAppVersionGooglePlay, myCenterSetting.LatestAppVersionGooglePlay);
    }

    public final String getAboutRulesPageTitle() {
        return this.AboutRulesPageTitle;
    }

    public final Integer getLatestAppVersionAndroid() {
        return this.LatestAppVersionAndroid;
    }

    public final Integer getLatestAppVersionGooglePlay() {
        return this.LatestAppVersionGooglePlay;
    }

    public final String getPrivacyLegalPageTitle() {
        return this.PrivacyLegalPageTitle;
    }

    public int hashCode() {
        String str = this.PrivacyLegalPageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.AboutRulesPageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LatestAppVersionAndroid;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LatestAppVersionGooglePlay;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "MyCenterSetting(PrivacyLegalPageTitle=" + this.PrivacyLegalPageTitle + ", AboutRulesPageTitle=" + this.AboutRulesPageTitle + ", LatestAppVersionAndroid=" + this.LatestAppVersionAndroid + ", LatestAppVersionGooglePlay=" + this.LatestAppVersionGooglePlay + ")";
    }
}
