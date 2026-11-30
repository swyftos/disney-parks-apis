package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo.VoucherInfoEntryPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/VoucherInfoPrerequisite;", C4Constants.LogDomain.DEFAULT, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "voucherList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;Ljava/lang/String;Ljava/util/List;)V", "getEntryPoint", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoEntryPoint;", "getListingId", "()Ljava/lang/String;", "getVoucherList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherInfoPrerequisite {
    public static final int $stable = 8;
    private final VoucherInfoEntryPoint entryPoint;
    private final String listingId;
    private final List<VoucherEntity> voucherList;

    public VoucherInfoPrerequisite(VoucherInfoEntryPoint voucherInfoEntryPoint, String str, List<VoucherEntity> list) {
        Intrinsics.checkNotNullParameter(voucherInfoEntryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        Intrinsics.checkNotNullParameter(str, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        this.entryPoint = voucherInfoEntryPoint;
        this.listingId = str;
        this.voucherList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoucherInfoPrerequisite copy$default(VoucherInfoPrerequisite voucherInfoPrerequisite, VoucherInfoEntryPoint voucherInfoEntryPoint, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            voucherInfoEntryPoint = voucherInfoPrerequisite.entryPoint;
        }
        if ((i & 2) != 0) {
            str = voucherInfoPrerequisite.listingId;
        }
        if ((i & 4) != 0) {
            list = voucherInfoPrerequisite.voucherList;
        }
        return voucherInfoPrerequisite.copy(voucherInfoEntryPoint, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoucherInfoEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getListingId() {
        return this.listingId;
    }

    public final List<VoucherEntity> component3() {
        return this.voucherList;
    }

    public final VoucherInfoPrerequisite copy(VoucherInfoEntryPoint entryPoint, String listingId, List<VoucherEntity> voucherList) {
        Intrinsics.checkNotNullParameter(entryPoint, VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        return new VoucherInfoPrerequisite(entryPoint, listingId, voucherList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherInfoPrerequisite)) {
            return false;
        }
        VoucherInfoPrerequisite voucherInfoPrerequisite = (VoucherInfoPrerequisite) other;
        return Intrinsics.areEqual(this.entryPoint, voucherInfoPrerequisite.entryPoint) && Intrinsics.areEqual(this.listingId, voucherInfoPrerequisite.listingId) && Intrinsics.areEqual(this.voucherList, voucherInfoPrerequisite.voucherList);
    }

    public final VoucherInfoEntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public final List<VoucherEntity> getVoucherList() {
        return this.voucherList;
    }

    public int hashCode() {
        int iHashCode = ((this.entryPoint.hashCode() * 31) + this.listingId.hashCode()) * 31;
        List<VoucherEntity> list = this.voucherList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "VoucherInfoPrerequisite(entryPoint=" + this.entryPoint + ", listingId=" + this.listingId + ", voucherList=" + this.voucherList + ")";
    }

    public /* synthetic */ VoucherInfoPrerequisite(VoucherInfoEntryPoint voucherInfoEntryPoint, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(voucherInfoEntryPoint, str, (i & 4) != 0 ? null : list);
    }
}
