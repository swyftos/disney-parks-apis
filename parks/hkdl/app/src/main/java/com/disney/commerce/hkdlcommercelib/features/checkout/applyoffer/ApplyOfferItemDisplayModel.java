package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferItemDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ApplyOfferItemDisplayModel {
    public static final int $stable = 0;
    private final String subtitle;
    private final String title;

    public ApplyOfferItemDisplayModel(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "title");
        this.title = str;
        this.subtitle = str2;
    }

    public static /* synthetic */ ApplyOfferItemDisplayModel copy$default(ApplyOfferItemDisplayModel applyOfferItemDisplayModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applyOfferItemDisplayModel.title;
        }
        if ((i & 2) != 0) {
            str2 = applyOfferItemDisplayModel.subtitle;
        }
        return applyOfferItemDisplayModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final ApplyOfferItemDisplayModel copy(String title, String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new ApplyOfferItemDisplayModel(title, subtitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyOfferItemDisplayModel)) {
            return false;
        }
        ApplyOfferItemDisplayModel applyOfferItemDisplayModel = (ApplyOfferItemDisplayModel) other;
        return Intrinsics.areEqual(this.title, applyOfferItemDisplayModel.title) && Intrinsics.areEqual(this.subtitle, applyOfferItemDisplayModel.subtitle);
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ApplyOfferItemDisplayModel(title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }
}
