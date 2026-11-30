package com.disney.commerce.hkdlcommercelib.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/ListingsInfo;", C4Constants.LogDomain.DEFAULT, "listingsId", C4Constants.LogDomain.DEFAULT, "preselectedSectionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getListingsId", "()Ljava/lang/String;", "getPreselectedSectionId", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ListingsInfo {
    public static final int $stable = 0;
    private final String listingsId;
    private final String preselectedSectionId;

    public ListingsInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "listingsId");
        this.listingsId = str;
        this.preselectedSectionId = str2;
    }

    public static /* synthetic */ ListingsInfo copy$default(ListingsInfo listingsInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = listingsInfo.listingsId;
        }
        if ((i & 2) != 0) {
            str2 = listingsInfo.preselectedSectionId;
        }
        return listingsInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreselectedSectionId() {
        return this.preselectedSectionId;
    }

    public final ListingsInfo copy(String listingsId, String preselectedSectionId) {
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new ListingsInfo(listingsId, preselectedSectionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingsInfo)) {
            return false;
        }
        ListingsInfo listingsInfo = (ListingsInfo) other;
        return Intrinsics.areEqual(this.listingsId, listingsInfo.listingsId) && Intrinsics.areEqual(this.preselectedSectionId, listingsInfo.preselectedSectionId);
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public final String getPreselectedSectionId() {
        return this.preselectedSectionId;
    }

    public int hashCode() {
        int iHashCode = this.listingsId.hashCode() * 31;
        String str = this.preselectedSectionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ListingsInfo(listingsId=" + this.listingsId + ", preselectedSectionId=" + this.preselectedSectionId + ")";
    }

    public /* synthetic */ ListingsInfo(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
