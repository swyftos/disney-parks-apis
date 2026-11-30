package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/CommonConfiguration;", "Ljava/io/Serializable;", "promptMessageForDSP", "", "iconPictureForDSP", "landingPageLinkForDSP", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPromptMessageForDSP", "()Ljava/lang/String;", "getIconPictureForDSP", "getLandingPageLinkForDSP", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CommonConfiguration implements Serializable {
    private final String iconPictureForDSP;
    private final String landingPageLinkForDSP;
    private final String promptMessageForDSP;

    public CommonConfiguration() {
        this(null, null, null, 7, null);
    }

    public CommonConfiguration(String str, String str2, String str3) {
        this.promptMessageForDSP = str;
        this.iconPictureForDSP = str2;
        this.landingPageLinkForDSP = str3;
    }

    public /* synthetic */ CommonConfiguration(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ CommonConfiguration copy$default(CommonConfiguration commonConfiguration, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = commonConfiguration.promptMessageForDSP;
        }
        if ((i & 2) != 0) {
            str2 = commonConfiguration.iconPictureForDSP;
        }
        if ((i & 4) != 0) {
            str3 = commonConfiguration.landingPageLinkForDSP;
        }
        return commonConfiguration.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPromptMessageForDSP() {
        return this.promptMessageForDSP;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconPictureForDSP() {
        return this.iconPictureForDSP;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLandingPageLinkForDSP() {
        return this.landingPageLinkForDSP;
    }

    public final CommonConfiguration copy(String promptMessageForDSP, String iconPictureForDSP, String landingPageLinkForDSP) {
        return new CommonConfiguration(promptMessageForDSP, iconPictureForDSP, landingPageLinkForDSP);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonConfiguration)) {
            return false;
        }
        CommonConfiguration commonConfiguration = (CommonConfiguration) other;
        return Intrinsics.areEqual(this.promptMessageForDSP, commonConfiguration.promptMessageForDSP) && Intrinsics.areEqual(this.iconPictureForDSP, commonConfiguration.iconPictureForDSP) && Intrinsics.areEqual(this.landingPageLinkForDSP, commonConfiguration.landingPageLinkForDSP);
    }

    public final String getIconPictureForDSP() {
        return this.iconPictureForDSP;
    }

    public final String getLandingPageLinkForDSP() {
        return this.landingPageLinkForDSP;
    }

    public final String getPromptMessageForDSP() {
        return this.promptMessageForDSP;
    }

    public int hashCode() {
        String str = this.promptMessageForDSP;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconPictureForDSP;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.landingPageLinkForDSP;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CommonConfiguration(promptMessageForDSP=" + this.promptMessageForDSP + ", iconPictureForDSP=" + this.iconPictureForDSP + ", landingPageLinkForDSP=" + this.landingPageLinkForDSP + ")";
    }
}
