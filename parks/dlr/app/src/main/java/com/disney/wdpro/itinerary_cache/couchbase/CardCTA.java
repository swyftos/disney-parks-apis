package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CardCTA;", "Ljava/io/Serializable;", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "displayMessageCheckmark", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "primaryCTAAction", "primaryCTATitle", "value", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getDisplayMessageCheckmark", "()Z", "getPrimaryCTAAction", "getPrimaryCTATitle", "getValue", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardCTA implements Serializable {
    private final boolean displayMessageCheckmark;

    @Nullable
    private final String message;

    @Nullable
    private final String primaryCTAAction;

    @Nullable
    private final String primaryCTATitle;

    @Nullable
    private final String value;

    public CardCTA(@Nullable String str, boolean z, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.message = str;
        this.displayMessageCheckmark = z;
        this.primaryCTAAction = str2;
        this.primaryCTATitle = str3;
        this.value = str4;
    }

    public static /* synthetic */ CardCTA copy$default(CardCTA cardCTA, String str, boolean z, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardCTA.message;
        }
        if ((i & 2) != 0) {
            z = cardCTA.displayMessageCheckmark;
        }
        if ((i & 4) != 0) {
            str2 = cardCTA.primaryCTAAction;
        }
        if ((i & 8) != 0) {
            str3 = cardCTA.primaryCTATitle;
        }
        if ((i & 16) != 0) {
            str4 = cardCTA.value;
        }
        String str5 = str4;
        String str6 = str2;
        return cardCTA.copy(str, z, str6, str3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisplayMessageCheckmark() {
        return this.displayMessageCheckmark;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final CardCTA copy(@Nullable String message, boolean displayMessageCheckmark, @Nullable String primaryCTAAction, @Nullable String primaryCTATitle, @Nullable String value) {
        return new CardCTA(message, displayMessageCheckmark, primaryCTAAction, primaryCTATitle, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardCTA)) {
            return false;
        }
        CardCTA cardCTA = (CardCTA) other;
        return Intrinsics.areEqual(this.message, cardCTA.message) && this.displayMessageCheckmark == cardCTA.displayMessageCheckmark && Intrinsics.areEqual(this.primaryCTAAction, cardCTA.primaryCTAAction) && Intrinsics.areEqual(this.primaryCTATitle, cardCTA.primaryCTATitle) && Intrinsics.areEqual(this.value, cardCTA.value);
    }

    public final boolean getDisplayMessageCheckmark() {
        return this.displayMessageCheckmark;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getPrimaryCTAAction() {
        return this.primaryCTAAction;
    }

    @Nullable
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.displayMessageCheckmark)) * 31;
        String str2 = this.primaryCTAAction;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryCTATitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardCTA(message=" + this.message + ", displayMessageCheckmark=" + this.displayMessageCheckmark + ", primaryCTAAction=" + this.primaryCTAAction + ", primaryCTATitle=" + this.primaryCTATitle + ", value=" + this.value + ")";
    }

    public /* synthetic */ CardCTA(String str, boolean z, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, str3, str4);
    }
}
