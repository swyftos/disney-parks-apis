package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferAccessibility;", C4Constants.LogDomain.DEFAULT, "selectionContentDescription", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "subtitleContentDescription", "emptyContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSelectionContentDescription", "()Ljava/lang/String;", "getTitleContentDescription", "getSubtitleContentDescription", "getEmptyContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountOfferAccessibility {
    public static final int $stable = 0;
    private final String emptyContentDescription;
    private final String selectionContentDescription;
    private final String subtitleContentDescription;
    private final String titleContentDescription;

    public DiscountOfferAccessibility() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ DiscountOfferAccessibility copy$default(DiscountOfferAccessibility discountOfferAccessibility, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = discountOfferAccessibility.selectionContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = discountOfferAccessibility.titleContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = discountOfferAccessibility.subtitleContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = discountOfferAccessibility.emptyContentDescription;
        }
        return discountOfferAccessibility.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSelectionContentDescription() {
        return this.selectionContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmptyContentDescription() {
        return this.emptyContentDescription;
    }

    public final DiscountOfferAccessibility copy(String selectionContentDescription, String titleContentDescription, String subtitleContentDescription, String emptyContentDescription) {
        return new DiscountOfferAccessibility(selectionContentDescription, titleContentDescription, subtitleContentDescription, emptyContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountOfferAccessibility)) {
            return false;
        }
        DiscountOfferAccessibility discountOfferAccessibility = (DiscountOfferAccessibility) other;
        return Intrinsics.areEqual(this.selectionContentDescription, discountOfferAccessibility.selectionContentDescription) && Intrinsics.areEqual(this.titleContentDescription, discountOfferAccessibility.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, discountOfferAccessibility.subtitleContentDescription) && Intrinsics.areEqual(this.emptyContentDescription, discountOfferAccessibility.emptyContentDescription);
    }

    public final String getEmptyContentDescription() {
        return this.emptyContentDescription;
    }

    public final String getSelectionContentDescription() {
        return this.selectionContentDescription;
    }

    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.selectionContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitleContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.emptyContentDescription;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "DiscountOfferAccessibility(selectionContentDescription=" + this.selectionContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ", emptyContentDescription=" + this.emptyContentDescription + ")";
    }

    public DiscountOfferAccessibility(String str, String str2, String str3, String str4) {
        this.selectionContentDescription = str;
        this.titleContentDescription = str2;
        this.subtitleContentDescription = str3;
        this.emptyContentDescription = str4;
    }

    public /* synthetic */ DiscountOfferAccessibility(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
