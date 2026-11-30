package com.disney.wdpro.support.dashboard;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010#J\t\u00102\u001a\u00020\u0012HÆ\u0003J\u009c\u0001\u00103\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DasCardListItem;", "", "headerIcon", "", "header", "Lcom/disney/wdpro/support/dashboard/Text;", "facilityName", "thumbnailUrl", "thumbnailType", "redeemAfterText", "redeemAfterTime", "registeredGuestName", "moduleCta", "Lcom/disney/wdpro/support/dashboard/CTA;", "cardID", "darkMode", "", "updatedAt", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/Boolean;J)V", "getHeaderIcon", "()Ljava/lang/String;", "getHeader", "()Lcom/disney/wdpro/support/dashboard/Text;", "getFacilityName", "getThumbnailUrl", "getThumbnailType", "getRedeemAfterText", "getRedeemAfterTime", "getRegisteredGuestName", "getModuleCta", "()Lcom/disney/wdpro/support/dashboard/CTA;", "getCardID", "getDarkMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/Boolean;J)Lcom/disney/wdpro/support/dashboard/DasCardListItem;", "equals", "other", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCardListItem {
    public static final int $stable = 8;

    @Nullable
    private final String cardID;

    @Nullable
    private final Boolean darkMode;

    @Nullable
    private final Text facilityName;

    @Nullable
    private final Text header;

    @Nullable
    private final String headerIcon;

    @Nullable
    private final CTA moduleCta;

    @Nullable
    private final Text redeemAfterText;

    @Nullable
    private final Text redeemAfterTime;

    @Nullable
    private final Text registeredGuestName;

    @Nullable
    private final String thumbnailType;

    @Nullable
    private final String thumbnailUrl;
    private final long updatedAt;

    @JsonCreator
    public DasCardListItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0L, 4095, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCardID() {
        return this.cardID;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Text getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThumbnailType() {
        return this.thumbnailType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Text getRedeemAfterText() {
        return this.redeemAfterText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Text getRedeemAfterTime() {
        return this.redeemAfterTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Text getRegisteredGuestName() {
        return this.registeredGuestName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @NotNull
    public final DasCardListItem copy(@JsonProperty("headerIcon") @Nullable String headerIcon, @JsonProperty("header") @Nullable Text header, @JsonProperty("facilityName") @Nullable Text facilityName, @JsonProperty("thumbnailUrl") @Nullable String thumbnailUrl, @JsonProperty("thumbnailType") @Nullable String thumbnailType, @JsonProperty("redeemAfterText") @Nullable Text redeemAfterText, @JsonProperty("redeemAfterTime") @Nullable Text redeemAfterTime, @JsonProperty("registeredGuestName") @Nullable Text registeredGuestName, @JsonProperty("moduleCta") @Nullable CTA moduleCta, @JsonProperty("cardID") @Nullable String cardID, @JsonProperty("darkMode") @Nullable Boolean darkMode, @JsonProperty("updatedAt") long updatedAt) {
        return new DasCardListItem(headerIcon, header, facilityName, thumbnailUrl, thumbnailType, redeemAfterText, redeemAfterTime, registeredGuestName, moduleCta, cardID, darkMode, updatedAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCardListItem)) {
            return false;
        }
        DasCardListItem dasCardListItem = (DasCardListItem) other;
        return Intrinsics.areEqual(this.headerIcon, dasCardListItem.headerIcon) && Intrinsics.areEqual(this.header, dasCardListItem.header) && Intrinsics.areEqual(this.facilityName, dasCardListItem.facilityName) && Intrinsics.areEqual(this.thumbnailUrl, dasCardListItem.thumbnailUrl) && Intrinsics.areEqual(this.thumbnailType, dasCardListItem.thumbnailType) && Intrinsics.areEqual(this.redeemAfterText, dasCardListItem.redeemAfterText) && Intrinsics.areEqual(this.redeemAfterTime, dasCardListItem.redeemAfterTime) && Intrinsics.areEqual(this.registeredGuestName, dasCardListItem.registeredGuestName) && Intrinsics.areEqual(this.moduleCta, dasCardListItem.moduleCta) && Intrinsics.areEqual(this.cardID, dasCardListItem.cardID) && Intrinsics.areEqual(this.darkMode, dasCardListItem.darkMode) && this.updatedAt == dasCardListItem.updatedAt;
    }

    @Nullable
    public final String getCardID() {
        return this.cardID;
    }

    @Nullable
    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    @Nullable
    public final Text getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final Text getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final Text getRedeemAfterText() {
        return this.redeemAfterText;
    }

    @Nullable
    public final Text getRedeemAfterTime() {
        return this.redeemAfterTime;
    }

    @Nullable
    public final Text getRegisteredGuestName() {
        return this.registeredGuestName;
    }

    @Nullable
    public final String getThumbnailType() {
        return this.thumbnailType;
    }

    @Nullable
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        String str = this.headerIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Text text = this.header;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.facilityName;
        int iHashCode3 = (iHashCode2 + (text2 == null ? 0 : text2.hashCode())) * 31;
        String str2 = this.thumbnailUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnailType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Text text3 = this.redeemAfterText;
        int iHashCode6 = (iHashCode5 + (text3 == null ? 0 : text3.hashCode())) * 31;
        Text text4 = this.redeemAfterTime;
        int iHashCode7 = (iHashCode6 + (text4 == null ? 0 : text4.hashCode())) * 31;
        Text text5 = this.registeredGuestName;
        int iHashCode8 = (iHashCode7 + (text5 == null ? 0 : text5.hashCode())) * 31;
        CTA cta = this.moduleCta;
        int iHashCode9 = (iHashCode8 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str4 = this.cardID;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.darkMode;
        return ((iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31) + Long.hashCode(this.updatedAt);
    }

    @NotNull
    public String toString() {
        return "DasCardListItem(headerIcon=" + this.headerIcon + ", header=" + this.header + ", facilityName=" + this.facilityName + ", thumbnailUrl=" + this.thumbnailUrl + ", thumbnailType=" + this.thumbnailType + ", redeemAfterText=" + this.redeemAfterText + ", redeemAfterTime=" + this.redeemAfterTime + ", registeredGuestName=" + this.registeredGuestName + ", moduleCta=" + this.moduleCta + ", cardID=" + this.cardID + ", darkMode=" + this.darkMode + ", updatedAt=" + this.updatedAt + ")";
    }

    @JsonCreator
    public DasCardListItem(@JsonProperty("headerIcon") @Nullable String str, @JsonProperty("header") @Nullable Text text, @JsonProperty("facilityName") @Nullable Text text2, @JsonProperty("thumbnailUrl") @Nullable String str2, @JsonProperty("thumbnailType") @Nullable String str3, @JsonProperty("redeemAfterText") @Nullable Text text3, @JsonProperty("redeemAfterTime") @Nullable Text text4, @JsonProperty("registeredGuestName") @Nullable Text text5, @JsonProperty("moduleCta") @Nullable CTA cta, @JsonProperty("cardID") @Nullable String str4, @JsonProperty("darkMode") @Nullable Boolean bool, @JsonProperty("updatedAt") long j) {
        this.headerIcon = str;
        this.header = text;
        this.facilityName = text2;
        this.thumbnailUrl = str2;
        this.thumbnailType = str3;
        this.redeemAfterText = text3;
        this.redeemAfterTime = text4;
        this.registeredGuestName = text5;
        this.moduleCta = cta;
        this.cardID = str4;
        this.darkMode = bool;
        this.updatedAt = j;
    }

    public /* synthetic */ DasCardListItem(String str, Text text, Text text2, String str2, String str3, Text text3, Text text4, Text text5, CTA cta, String str4, Boolean bool, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : text, (i & 4) != 0 ? null : text2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : text3, (i & 64) != 0 ? null : text4, (i & 128) != 0 ? null : text5, (i & 256) != 0 ? null : cta, (i & 512) == 0 ? str4 : null, (i & 1024) != 0 ? Boolean.FALSE : bool, (i & 2048) != 0 ? System.currentTimeMillis() : j);
    }
}
