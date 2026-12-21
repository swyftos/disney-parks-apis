package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardTitleSubtitleViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b.\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00100\u001a\u0004\b1\u00102R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b3\u0010-R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b4\u0010-R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b5\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b6\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b7\u0010-R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010+\u001a\u0004\b8\u0010-R\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u00100\u001a\u0004\b9\u00102R\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b:\u00102R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b;\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b<\u0010-R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b=\u0010-R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b>\u0010-R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b?\u0010-R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b@\u0010-R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\bA\u0010 R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\bB\u0010 R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\bC\u0010 ¨\u0006D"}, d2 = {"Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleWithTextAppearance;", "Lcom/go/disney/disneycruise/common/model/CardTitleSubtitleViewState;", "", "title", "subtitle", "middleText", "", "titleTextAppearance", "subtitleTextAppearance", "middleTextAppearance", "", "middleTextVisibility", "titlePadding", "titlePaddingLeft", "titlePaddingRight", "titlePaddingTop", "titlePaddingBottom", "background", "splitTitleAndSubTitleForAccessibility", "markTitleAsHeading", "tittleIcon", "titleIconAppearance", "containerPaddingLeft", "containerPaddingRight", "containerPaddingTop", "containerPaddingBottom", "contentDescription", "titleContentDescription", "subTitleContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "getMiddleText", "Ljava/lang/Integer;", "getTitleTextAppearance", "()Ljava/lang/Integer;", "getSubtitleTextAppearance", "getMiddleTextAppearance", "Z", "getMiddleTextVisibility", "()Z", "getTitlePadding", "getTitlePaddingLeft", "getTitlePaddingRight", "getTitlePaddingTop", "getTitlePaddingBottom", "getBackground", "getSplitTitleAndSubTitleForAccessibility", "getMarkTitleAsHeading", "getTittleIcon", "getTitleIconAppearance", "getContainerPaddingLeft", "getContainerPaddingRight", "getContainerPaddingTop", "getContainerPaddingBottom", "getContentDescription", "getTitleContentDescription", "getSubTitleContentDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class CardTitleSubtitleWithTextAppearance extends CardTitleSubtitleViewState {
    private final Integer background;
    private final Integer containerPaddingBottom;
    private final Integer containerPaddingLeft;
    private final Integer containerPaddingRight;
    private final Integer containerPaddingTop;
    private final String contentDescription;
    private final boolean markTitleAsHeading;
    private final String middleText;
    private final Integer middleTextAppearance;
    private final boolean middleTextVisibility;
    private final boolean splitTitleAndSubTitleForAccessibility;
    private final String subTitleContentDescription;
    private final String subtitle;
    private final Integer subtitleTextAppearance;
    private final String title;
    private final String titleContentDescription;
    private final Integer titleIconAppearance;
    private final Integer titlePadding;
    private final Integer titlePaddingBottom;
    private final Integer titlePaddingLeft;
    private final Integer titlePaddingRight;
    private final Integer titlePaddingTop;
    private final Integer titleTextAppearance;
    private final String tittleIcon;

    public CardTitleSubtitleWithTextAppearance() {
        this(null, null, null, null, null, null, false, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, 16777215, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardTitleSubtitleWithTextAppearance)) {
            return false;
        }
        CardTitleSubtitleWithTextAppearance cardTitleSubtitleWithTextAppearance = (CardTitleSubtitleWithTextAppearance) other;
        return Intrinsics.areEqual(this.title, cardTitleSubtitleWithTextAppearance.title) && Intrinsics.areEqual(this.subtitle, cardTitleSubtitleWithTextAppearance.subtitle) && Intrinsics.areEqual(this.middleText, cardTitleSubtitleWithTextAppearance.middleText) && Intrinsics.areEqual(this.titleTextAppearance, cardTitleSubtitleWithTextAppearance.titleTextAppearance) && Intrinsics.areEqual(this.subtitleTextAppearance, cardTitleSubtitleWithTextAppearance.subtitleTextAppearance) && Intrinsics.areEqual(this.middleTextAppearance, cardTitleSubtitleWithTextAppearance.middleTextAppearance) && this.middleTextVisibility == cardTitleSubtitleWithTextAppearance.middleTextVisibility && Intrinsics.areEqual(this.titlePadding, cardTitleSubtitleWithTextAppearance.titlePadding) && Intrinsics.areEqual(this.titlePaddingLeft, cardTitleSubtitleWithTextAppearance.titlePaddingLeft) && Intrinsics.areEqual(this.titlePaddingRight, cardTitleSubtitleWithTextAppearance.titlePaddingRight) && Intrinsics.areEqual(this.titlePaddingTop, cardTitleSubtitleWithTextAppearance.titlePaddingTop) && Intrinsics.areEqual(this.titlePaddingBottom, cardTitleSubtitleWithTextAppearance.titlePaddingBottom) && Intrinsics.areEqual(this.background, cardTitleSubtitleWithTextAppearance.background) && this.splitTitleAndSubTitleForAccessibility == cardTitleSubtitleWithTextAppearance.splitTitleAndSubTitleForAccessibility && this.markTitleAsHeading == cardTitleSubtitleWithTextAppearance.markTitleAsHeading && Intrinsics.areEqual(this.tittleIcon, cardTitleSubtitleWithTextAppearance.tittleIcon) && Intrinsics.areEqual(this.titleIconAppearance, cardTitleSubtitleWithTextAppearance.titleIconAppearance) && Intrinsics.areEqual(this.containerPaddingLeft, cardTitleSubtitleWithTextAppearance.containerPaddingLeft) && Intrinsics.areEqual(this.containerPaddingRight, cardTitleSubtitleWithTextAppearance.containerPaddingRight) && Intrinsics.areEqual(this.containerPaddingTop, cardTitleSubtitleWithTextAppearance.containerPaddingTop) && Intrinsics.areEqual(this.containerPaddingBottom, cardTitleSubtitleWithTextAppearance.containerPaddingBottom) && Intrinsics.areEqual(this.contentDescription, cardTitleSubtitleWithTextAppearance.contentDescription) && Intrinsics.areEqual(this.titleContentDescription, cardTitleSubtitleWithTextAppearance.titleContentDescription) && Intrinsics.areEqual(this.subTitleContentDescription, cardTitleSubtitleWithTextAppearance.subTitleContentDescription);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.middleText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.titleTextAppearance;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subtitleTextAppearance;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.middleTextAppearance;
        int iHashCode6 = (((iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31) + Boolean.hashCode(this.middleTextVisibility)) * 31;
        Integer num4 = this.titlePadding;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.titlePaddingLeft;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.titlePaddingRight;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.titlePaddingTop;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.titlePaddingBottom;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.background;
        int iHashCode12 = (((((iHashCode11 + (num9 == null ? 0 : num9.hashCode())) * 31) + Boolean.hashCode(this.splitTitleAndSubTitleForAccessibility)) * 31) + Boolean.hashCode(this.markTitleAsHeading)) * 31;
        String str4 = this.tittleIcon;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num10 = this.titleIconAppearance;
        int iHashCode14 = (iHashCode13 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.containerPaddingLeft;
        int iHashCode15 = (iHashCode14 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.containerPaddingRight;
        int iHashCode16 = (iHashCode15 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.containerPaddingTop;
        int iHashCode17 = (iHashCode16 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.containerPaddingBottom;
        int iHashCode18 = (iHashCode17 + (num14 == null ? 0 : num14.hashCode())) * 31;
        String str5 = this.contentDescription;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.titleContentDescription;
        int iHashCode20 = (iHashCode19 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitleContentDescription;
        return iHashCode20 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "CardTitleSubtitleWithTextAppearance(title=" + this.title + ", subtitle=" + this.subtitle + ", middleText=" + this.middleText + ", titleTextAppearance=" + this.titleTextAppearance + ", subtitleTextAppearance=" + this.subtitleTextAppearance + ", middleTextAppearance=" + this.middleTextAppearance + ", middleTextVisibility=" + this.middleTextVisibility + ", titlePadding=" + this.titlePadding + ", titlePaddingLeft=" + this.titlePaddingLeft + ", titlePaddingRight=" + this.titlePaddingRight + ", titlePaddingTop=" + this.titlePaddingTop + ", titlePaddingBottom=" + this.titlePaddingBottom + ", background=" + this.background + ", splitTitleAndSubTitleForAccessibility=" + this.splitTitleAndSubTitleForAccessibility + ", markTitleAsHeading=" + this.markTitleAsHeading + ", tittleIcon=" + this.tittleIcon + ", titleIconAppearance=" + this.titleIconAppearance + ", containerPaddingLeft=" + this.containerPaddingLeft + ", containerPaddingRight=" + this.containerPaddingRight + ", containerPaddingTop=" + this.containerPaddingTop + ", containerPaddingBottom=" + this.containerPaddingBottom + ", contentDescription=" + this.contentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subTitleContentDescription=" + this.subTitleContentDescription + ')';
    }

    public /* synthetic */ CardTitleSubtitleWithTextAppearance(String str, String str2, String str3, Integer num, Integer num2, Integer num3, boolean z, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, boolean z2, boolean z3, String str4, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : num4, (i & 256) != 0 ? null : num5, (i & 512) != 0 ? null : num6, (i & 1024) != 0 ? null : num7, (i & 2048) != 0 ? null : num8, (i & 4096) != 0 ? null : num9, (i & 8192) != 0 ? false : z2, (i & 16384) != 0 ? false : z3, (i & 32768) != 0 ? null : str4, (i & 65536) != 0 ? null : num10, (i & 131072) != 0 ? null : num11, (i & 262144) != 0 ? null : num12, (i & 524288) != 0 ? null : num13, (i & 1048576) != 0 ? null : num14, (i & 2097152) != 0 ? null : str5, (i & 4194304) != 0 ? null : str6, (i & 8388608) != 0 ? null : str7);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getMiddleText() {
        return this.middleText;
    }

    public final Integer getTitleTextAppearance() {
        return this.titleTextAppearance;
    }

    public final Integer getSubtitleTextAppearance() {
        return this.subtitleTextAppearance;
    }

    public final Integer getMiddleTextAppearance() {
        return this.middleTextAppearance;
    }

    public final boolean getMiddleTextVisibility() {
        return this.middleTextVisibility;
    }

    public final Integer getTitlePadding() {
        return this.titlePadding;
    }

    public final Integer getTitlePaddingLeft() {
        return this.titlePaddingLeft;
    }

    public final Integer getTitlePaddingRight() {
        return this.titlePaddingRight;
    }

    public final Integer getTitlePaddingTop() {
        return this.titlePaddingTop;
    }

    public final Integer getTitlePaddingBottom() {
        return this.titlePaddingBottom;
    }

    public final Integer getBackground() {
        return this.background;
    }

    public final boolean getSplitTitleAndSubTitleForAccessibility() {
        return this.splitTitleAndSubTitleForAccessibility;
    }

    public final boolean getMarkTitleAsHeading() {
        return this.markTitleAsHeading;
    }

    public final String getTittleIcon() {
        return this.tittleIcon;
    }

    public final Integer getTitleIconAppearance() {
        return this.titleIconAppearance;
    }

    public final Integer getContainerPaddingLeft() {
        return this.containerPaddingLeft;
    }

    public final Integer getContainerPaddingRight() {
        return this.containerPaddingRight;
    }

    public final Integer getContainerPaddingTop() {
        return this.containerPaddingTop;
    }

    public final Integer getContainerPaddingBottom() {
        return this.containerPaddingBottom;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public final String getSubTitleContentDescription() {
        return this.subTitleContentDescription;
    }

    public CardTitleSubtitleWithTextAppearance(String str, String str2, String str3, Integer num, Integer num2, Integer num3, boolean z, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, boolean z2, boolean z3, String str4, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, String str5, String str6, String str7) {
        super(null);
        this.title = str;
        this.subtitle = str2;
        this.middleText = str3;
        this.titleTextAppearance = num;
        this.subtitleTextAppearance = num2;
        this.middleTextAppearance = num3;
        this.middleTextVisibility = z;
        this.titlePadding = num4;
        this.titlePaddingLeft = num5;
        this.titlePaddingRight = num6;
        this.titlePaddingTop = num7;
        this.titlePaddingBottom = num8;
        this.background = num9;
        this.splitTitleAndSubTitleForAccessibility = z2;
        this.markTitleAsHeading = z3;
        this.tittleIcon = str4;
        this.titleIconAppearance = num10;
        this.containerPaddingLeft = num11;
        this.containerPaddingRight = num12;
        this.containerPaddingTop = num13;
        this.containerPaddingBottom = num14;
        this.contentDescription = str5;
        this.titleContentDescription = str6;
        this.subTitleContentDescription = str7;
    }
}
