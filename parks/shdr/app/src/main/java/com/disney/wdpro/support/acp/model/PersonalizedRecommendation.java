package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J{\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/acp/model/PersonalizedRecommendation;", "Ljava/io/Serializable;", "toggleOn", "", "personalization", "", "title", "description", "recommendOpenedPopupToggleOn", "recommendOpenedPopupTitle", "recommendOpenedPopupContent", "recommendClosedPopupToggleOn", "recommendClosedPopupTitle", "recommendClosedPopupContent", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getToggleOn", "()Z", "getPersonalization", "()Ljava/lang/String;", "getTitle", "getDescription", "getRecommendOpenedPopupToggleOn", "getRecommendOpenedPopupTitle", "getRecommendOpenedPopupContent", "getRecommendClosedPopupToggleOn", "getRecommendClosedPopupTitle", "getRecommendClosedPopupContent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PersonalizedRecommendation implements Serializable {
    private final String description;
    private final String personalization;
    private final String recommendClosedPopupContent;
    private final String recommendClosedPopupTitle;
    private final boolean recommendClosedPopupToggleOn;
    private final String recommendOpenedPopupContent;
    private final String recommendOpenedPopupTitle;
    private final boolean recommendOpenedPopupToggleOn;
    private final String title;
    private final boolean toggleOn;

    public PersonalizedRecommendation(boolean z, String str, String str2, String str3, boolean z2, String str4, String str5, boolean z3, String str6, String str7) {
        this.toggleOn = z;
        this.personalization = str;
        this.title = str2;
        this.description = str3;
        this.recommendOpenedPopupToggleOn = z2;
        this.recommendOpenedPopupTitle = str4;
        this.recommendOpenedPopupContent = str5;
        this.recommendClosedPopupToggleOn = z3;
        this.recommendClosedPopupTitle = str6;
        this.recommendClosedPopupContent = str7;
    }

    public static /* synthetic */ PersonalizedRecommendation copy$default(PersonalizedRecommendation personalizedRecommendation, boolean z, String str, String str2, String str3, boolean z2, String str4, String str5, boolean z3, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            z = personalizedRecommendation.toggleOn;
        }
        if ((i & 2) != 0) {
            str = personalizedRecommendation.personalization;
        }
        if ((i & 4) != 0) {
            str2 = personalizedRecommendation.title;
        }
        if ((i & 8) != 0) {
            str3 = personalizedRecommendation.description;
        }
        if ((i & 16) != 0) {
            z2 = personalizedRecommendation.recommendOpenedPopupToggleOn;
        }
        if ((i & 32) != 0) {
            str4 = personalizedRecommendation.recommendOpenedPopupTitle;
        }
        if ((i & 64) != 0) {
            str5 = personalizedRecommendation.recommendOpenedPopupContent;
        }
        if ((i & 128) != 0) {
            z3 = personalizedRecommendation.recommendClosedPopupToggleOn;
        }
        if ((i & 256) != 0) {
            str6 = personalizedRecommendation.recommendClosedPopupTitle;
        }
        if ((i & 512) != 0) {
            str7 = personalizedRecommendation.recommendClosedPopupContent;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        boolean z4 = z3;
        boolean z5 = z2;
        String str11 = str4;
        return personalizedRecommendation.copy(z, str, str2, str3, z5, str11, str10, z4, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRecommendClosedPopupContent() {
        return this.recommendClosedPopupContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPersonalization() {
        return this.personalization;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getRecommendOpenedPopupToggleOn() {
        return this.recommendOpenedPopupToggleOn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRecommendOpenedPopupTitle() {
        return this.recommendOpenedPopupTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRecommendOpenedPopupContent() {
        return this.recommendOpenedPopupContent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getRecommendClosedPopupToggleOn() {
        return this.recommendClosedPopupToggleOn;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRecommendClosedPopupTitle() {
        return this.recommendClosedPopupTitle;
    }

    public final PersonalizedRecommendation copy(boolean toggleOn, String personalization, String title, String description, boolean recommendOpenedPopupToggleOn, String recommendOpenedPopupTitle, String recommendOpenedPopupContent, boolean recommendClosedPopupToggleOn, String recommendClosedPopupTitle, String recommendClosedPopupContent) {
        return new PersonalizedRecommendation(toggleOn, personalization, title, description, recommendOpenedPopupToggleOn, recommendOpenedPopupTitle, recommendOpenedPopupContent, recommendClosedPopupToggleOn, recommendClosedPopupTitle, recommendClosedPopupContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizedRecommendation)) {
            return false;
        }
        PersonalizedRecommendation personalizedRecommendation = (PersonalizedRecommendation) other;
        return this.toggleOn == personalizedRecommendation.toggleOn && Intrinsics.areEqual(this.personalization, personalizedRecommendation.personalization) && Intrinsics.areEqual(this.title, personalizedRecommendation.title) && Intrinsics.areEqual(this.description, personalizedRecommendation.description) && this.recommendOpenedPopupToggleOn == personalizedRecommendation.recommendOpenedPopupToggleOn && Intrinsics.areEqual(this.recommendOpenedPopupTitle, personalizedRecommendation.recommendOpenedPopupTitle) && Intrinsics.areEqual(this.recommendOpenedPopupContent, personalizedRecommendation.recommendOpenedPopupContent) && this.recommendClosedPopupToggleOn == personalizedRecommendation.recommendClosedPopupToggleOn && Intrinsics.areEqual(this.recommendClosedPopupTitle, personalizedRecommendation.recommendClosedPopupTitle) && Intrinsics.areEqual(this.recommendClosedPopupContent, personalizedRecommendation.recommendClosedPopupContent);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPersonalization() {
        return this.personalization;
    }

    public final String getRecommendClosedPopupContent() {
        return this.recommendClosedPopupContent;
    }

    public final String getRecommendClosedPopupTitle() {
        return this.recommendClosedPopupTitle;
    }

    public final boolean getRecommendClosedPopupToggleOn() {
        return this.recommendClosedPopupToggleOn;
    }

    public final String getRecommendOpenedPopupContent() {
        return this.recommendOpenedPopupContent;
    }

    public final String getRecommendOpenedPopupTitle() {
        return this.recommendOpenedPopupTitle;
    }

    public final boolean getRecommendOpenedPopupToggleOn() {
        return this.recommendOpenedPopupToggleOn;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getToggleOn() {
        return this.toggleOn;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.toggleOn) * 31;
        String str = this.personalization;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.recommendOpenedPopupToggleOn)) * 31;
        String str4 = this.recommendOpenedPopupTitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recommendOpenedPopupContent;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.recommendClosedPopupToggleOn)) * 31;
        String str6 = this.recommendClosedPopupTitle;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.recommendClosedPopupContent;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "PersonalizedRecommendation(toggleOn=" + this.toggleOn + ", personalization=" + this.personalization + ", title=" + this.title + ", description=" + this.description + ", recommendOpenedPopupToggleOn=" + this.recommendOpenedPopupToggleOn + ", recommendOpenedPopupTitle=" + this.recommendOpenedPopupTitle + ", recommendOpenedPopupContent=" + this.recommendOpenedPopupContent + ", recommendClosedPopupToggleOn=" + this.recommendClosedPopupToggleOn + ", recommendClosedPopupTitle=" + this.recommendClosedPopupTitle + ", recommendClosedPopupContent=" + this.recommendClosedPopupContent + ")";
    }
}
