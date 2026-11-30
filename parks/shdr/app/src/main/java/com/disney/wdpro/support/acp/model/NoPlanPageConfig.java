package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003Ju\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/support/acp/model/NoPlanPageConfig;", "Ljava/io/Serializable;", UIProperty.backgroundImage, "", "backgroundAnimation", "chooseTemplateButtonText", "createPlanButtonText", "titleImage", "subTitleImage", "topAreaAnimation", "topAreaImage", "allPlanIcon", "Lcom/disney/wdpro/support/acp/model/AllPlanIcon;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/AllPlanIcon;)V", "getBackgroundImage", "()Ljava/lang/String;", "getBackgroundAnimation", "getChooseTemplateButtonText", "getCreatePlanButtonText", "getTitleImage", "getSubTitleImage", "getTopAreaAnimation", "getTopAreaImage", "getAllPlanIcon", "()Lcom/disney/wdpro/support/acp/model/AllPlanIcon;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NoPlanPageConfig implements Serializable {
    private final AllPlanIcon allPlanIcon;
    private final String backgroundAnimation;
    private final String backgroundImage;
    private final String chooseTemplateButtonText;
    private final String createPlanButtonText;
    private final String subTitleImage;
    private final String titleImage;
    private final String topAreaAnimation;
    private final String topAreaImage;

    public NoPlanPageConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AllPlanIcon allPlanIcon) {
        this.backgroundImage = str;
        this.backgroundAnimation = str2;
        this.chooseTemplateButtonText = str3;
        this.createPlanButtonText = str4;
        this.titleImage = str5;
        this.subTitleImage = str6;
        this.topAreaAnimation = str7;
        this.topAreaImage = str8;
        this.allPlanIcon = allPlanIcon;
    }

    public static /* synthetic */ NoPlanPageConfig copy$default(NoPlanPageConfig noPlanPageConfig, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AllPlanIcon allPlanIcon, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noPlanPageConfig.backgroundImage;
        }
        if ((i & 2) != 0) {
            str2 = noPlanPageConfig.backgroundAnimation;
        }
        if ((i & 4) != 0) {
            str3 = noPlanPageConfig.chooseTemplateButtonText;
        }
        if ((i & 8) != 0) {
            str4 = noPlanPageConfig.createPlanButtonText;
        }
        if ((i & 16) != 0) {
            str5 = noPlanPageConfig.titleImage;
        }
        if ((i & 32) != 0) {
            str6 = noPlanPageConfig.subTitleImage;
        }
        if ((i & 64) != 0) {
            str7 = noPlanPageConfig.topAreaAnimation;
        }
        if ((i & 128) != 0) {
            str8 = noPlanPageConfig.topAreaImage;
        }
        if ((i & 256) != 0) {
            allPlanIcon = noPlanPageConfig.allPlanIcon;
        }
        String str9 = str8;
        AllPlanIcon allPlanIcon2 = allPlanIcon;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return noPlanPageConfig.copy(str, str2, str13, str4, str12, str10, str11, str9, allPlanIcon2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundAnimation() {
        return this.backgroundAnimation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChooseTemplateButtonText() {
        return this.chooseTemplateButtonText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCreatePlanButtonText() {
        return this.createPlanButtonText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitleImage() {
        return this.titleImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTitleImage() {
        return this.subTitleImage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTopAreaAnimation() {
        return this.topAreaAnimation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTopAreaImage() {
        return this.topAreaImage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AllPlanIcon getAllPlanIcon() {
        return this.allPlanIcon;
    }

    public final NoPlanPageConfig copy(String backgroundImage, String backgroundAnimation, String chooseTemplateButtonText, String createPlanButtonText, String titleImage, String subTitleImage, String topAreaAnimation, String topAreaImage, AllPlanIcon allPlanIcon) {
        return new NoPlanPageConfig(backgroundImage, backgroundAnimation, chooseTemplateButtonText, createPlanButtonText, titleImage, subTitleImage, topAreaAnimation, topAreaImage, allPlanIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoPlanPageConfig)) {
            return false;
        }
        NoPlanPageConfig noPlanPageConfig = (NoPlanPageConfig) other;
        return Intrinsics.areEqual(this.backgroundImage, noPlanPageConfig.backgroundImage) && Intrinsics.areEqual(this.backgroundAnimation, noPlanPageConfig.backgroundAnimation) && Intrinsics.areEqual(this.chooseTemplateButtonText, noPlanPageConfig.chooseTemplateButtonText) && Intrinsics.areEqual(this.createPlanButtonText, noPlanPageConfig.createPlanButtonText) && Intrinsics.areEqual(this.titleImage, noPlanPageConfig.titleImage) && Intrinsics.areEqual(this.subTitleImage, noPlanPageConfig.subTitleImage) && Intrinsics.areEqual(this.topAreaAnimation, noPlanPageConfig.topAreaAnimation) && Intrinsics.areEqual(this.topAreaImage, noPlanPageConfig.topAreaImage) && Intrinsics.areEqual(this.allPlanIcon, noPlanPageConfig.allPlanIcon);
    }

    public final AllPlanIcon getAllPlanIcon() {
        return this.allPlanIcon;
    }

    public final String getBackgroundAnimation() {
        return this.backgroundAnimation;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getChooseTemplateButtonText() {
        return this.chooseTemplateButtonText;
    }

    public final String getCreatePlanButtonText() {
        return this.createPlanButtonText;
    }

    public final String getSubTitleImage() {
        return this.subTitleImage;
    }

    public final String getTitleImage() {
        return this.titleImage;
    }

    public final String getTopAreaAnimation() {
        return this.topAreaAnimation;
    }

    public final String getTopAreaImage() {
        return this.topAreaImage;
    }

    public int hashCode() {
        String str = this.backgroundImage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backgroundAnimation;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chooseTemplateButtonText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.createPlanButtonText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.titleImage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTitleImage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.topAreaAnimation;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.topAreaImage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        AllPlanIcon allPlanIcon = this.allPlanIcon;
        return iHashCode8 + (allPlanIcon != null ? allPlanIcon.hashCode() : 0);
    }

    public String toString() {
        return "NoPlanPageConfig(backgroundImage=" + this.backgroundImage + ", backgroundAnimation=" + this.backgroundAnimation + ", chooseTemplateButtonText=" + this.chooseTemplateButtonText + ", createPlanButtonText=" + this.createPlanButtonText + ", titleImage=" + this.titleImage + ", subTitleImage=" + this.subTitleImage + ", topAreaAnimation=" + this.topAreaAnimation + ", topAreaImage=" + this.topAreaImage + ", allPlanIcon=" + this.allPlanIcon + ")";
    }
}
