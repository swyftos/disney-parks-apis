package com.disney.hkdlprofile.profile.apimodels;

import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/disney/hkdlprofile/profile/apimodels/Card;", "", "guestType", "", UXProxyConstants.FlowControl.TYPE_KEY, "validUntilDateTime", UXProxyConstants.SemanticAction.STATUS_KEY, "cardFaceMappings", "Lcom/disney/hkdlprofile/profile/apimodels/CardFaceMappings;", "cardFace", "tier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlprofile/profile/apimodels/CardFaceMappings;Ljava/lang/String;Ljava/lang/String;)V", "getGuestType", "()Ljava/lang/String;", "getType", "getValidUntilDateTime", "getStatus", "getCardFaceMappings", "()Lcom/disney/hkdlprofile/profile/apimodels/CardFaceMappings;", "getCardFace", "getTier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Card {
    private final String cardFace;
    private final CardFaceMappings cardFaceMappings;
    private final String guestType;
    private final String status;
    private final String tier;
    private final String type;
    private final String validUntilDateTime;

    public Card(String str, String str2, String str3, String str4, CardFaceMappings cardFaceMappings, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, "guestType");
        Intrinsics.checkNotNullParameter(str2, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(str4, UXProxyConstants.SemanticAction.STATUS_KEY);
        Intrinsics.checkNotNullParameter(cardFaceMappings, "cardFaceMappings");
        Intrinsics.checkNotNullParameter(str5, "cardFace");
        Intrinsics.checkNotNullParameter(str6, "tier");
        this.guestType = str;
        this.type = str2;
        this.validUntilDateTime = str3;
        this.status = str4;
        this.cardFaceMappings = cardFaceMappings;
        this.cardFace = str5;
        this.tier = str6;
    }

    public static /* synthetic */ Card copy$default(Card card, String str, String str2, String str3, String str4, CardFaceMappings cardFaceMappings, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = card.guestType;
        }
        if ((i & 2) != 0) {
            str2 = card.type;
        }
        if ((i & 4) != 0) {
            str3 = card.validUntilDateTime;
        }
        if ((i & 8) != 0) {
            str4 = card.status;
        }
        if ((i & 16) != 0) {
            cardFaceMappings = card.cardFaceMappings;
        }
        if ((i & 32) != 0) {
            str5 = card.cardFace;
        }
        if ((i & 64) != 0) {
            str6 = card.tier;
        }
        String str7 = str5;
        String str8 = str6;
        CardFaceMappings cardFaceMappings2 = cardFaceMappings;
        String str9 = str3;
        return card.copy(str, str2, str9, str4, cardFaceMappings2, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestType() {
        return this.guestType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidUntilDateTime() {
        return this.validUntilDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CardFaceMappings getCardFaceMappings() {
        return this.cardFaceMappings;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCardFace() {
        return this.cardFace;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    public final Card copy(String guestType, String type, String validUntilDateTime, String status, CardFaceMappings cardFaceMappings, String cardFace, String tier) {
        Intrinsics.checkNotNullParameter(guestType, "guestType");
        Intrinsics.checkNotNullParameter(type, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(status, UXProxyConstants.SemanticAction.STATUS_KEY);
        Intrinsics.checkNotNullParameter(cardFaceMappings, "cardFaceMappings");
        Intrinsics.checkNotNullParameter(cardFace, "cardFace");
        Intrinsics.checkNotNullParameter(tier, "tier");
        return new Card(guestType, type, validUntilDateTime, status, cardFaceMappings, cardFace, tier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Card)) {
            return false;
        }
        Card card = (Card) other;
        return Intrinsics.areEqual(this.guestType, card.guestType) && Intrinsics.areEqual(this.type, card.type) && Intrinsics.areEqual(this.validUntilDateTime, card.validUntilDateTime) && Intrinsics.areEqual(this.status, card.status) && Intrinsics.areEqual(this.cardFaceMappings, card.cardFaceMappings) && Intrinsics.areEqual(this.cardFace, card.cardFace) && Intrinsics.areEqual(this.tier, card.tier);
    }

    public final String getCardFace() {
        return this.cardFace;
    }

    public final CardFaceMappings getCardFaceMappings() {
        return this.cardFaceMappings;
    }

    public final String getGuestType() {
        return this.guestType;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTier() {
        return this.tier;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValidUntilDateTime() {
        return this.validUntilDateTime;
    }

    public int hashCode() {
        int iHashCode = ((this.guestType.hashCode() * 31) + this.type.hashCode()) * 31;
        String str = this.validUntilDateTime;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31) + this.cardFaceMappings.hashCode()) * 31) + this.cardFace.hashCode()) * 31) + this.tier.hashCode();
    }

    public String toString() {
        return "Card(guestType=" + this.guestType + ", type=" + this.type + ", validUntilDateTime=" + this.validUntilDateTime + ", status=" + this.status + ", cardFaceMappings=" + this.cardFaceMappings + ", cardFace=" + this.cardFace + ", tier=" + this.tier + ")";
    }
}
