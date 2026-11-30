package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipEntitlementSectionDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "toggleOnAllLabel", "toggleOnAllCheckboxRes", C4Constants.LogDomain.DEFAULT, "itemList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "emptyLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getToggleOnAllLabel", "getToggleOnAllCheckboxRes", "()I", "getItemList", "()Ljava/util/List;", "getEmptyLabel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MembershipEntitlementSectionDisplayModel {
    public static final int $stable = 8;
    private final String emptyLabel;
    private final List<DiscountItemDisplayModel> itemList;
    private final String title;
    private final int toggleOnAllCheckboxRes;
    private final String toggleOnAllLabel;

    public MembershipEntitlementSectionDisplayModel(String str, String str2, int i, List<DiscountItemDisplayModel> list, String str3) {
        this.title = str;
        this.toggleOnAllLabel = str2;
        this.toggleOnAllCheckboxRes = i;
        this.itemList = list;
        this.emptyLabel = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MembershipEntitlementSectionDisplayModel copy$default(MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel, String str, String str2, int i, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = membershipEntitlementSectionDisplayModel.title;
        }
        if ((i2 & 2) != 0) {
            str2 = membershipEntitlementSectionDisplayModel.toggleOnAllLabel;
        }
        if ((i2 & 4) != 0) {
            i = membershipEntitlementSectionDisplayModel.toggleOnAllCheckboxRes;
        }
        if ((i2 & 8) != 0) {
            list = membershipEntitlementSectionDisplayModel.itemList;
        }
        if ((i2 & 16) != 0) {
            str3 = membershipEntitlementSectionDisplayModel.emptyLabel;
        }
        String str4 = str3;
        int i3 = i;
        return membershipEntitlementSectionDisplayModel.copy(str, str2, i3, list, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToggleOnAllLabel() {
        return this.toggleOnAllLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getToggleOnAllCheckboxRes() {
        return this.toggleOnAllCheckboxRes;
    }

    public final List<DiscountItemDisplayModel> component4() {
        return this.itemList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmptyLabel() {
        return this.emptyLabel;
    }

    public final MembershipEntitlementSectionDisplayModel copy(String title, String toggleOnAllLabel, int toggleOnAllCheckboxRes, List<DiscountItemDisplayModel> itemList, String emptyLabel) {
        return new MembershipEntitlementSectionDisplayModel(title, toggleOnAllLabel, toggleOnAllCheckboxRes, itemList, emptyLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MembershipEntitlementSectionDisplayModel)) {
            return false;
        }
        MembershipEntitlementSectionDisplayModel membershipEntitlementSectionDisplayModel = (MembershipEntitlementSectionDisplayModel) other;
        return Intrinsics.areEqual(this.title, membershipEntitlementSectionDisplayModel.title) && Intrinsics.areEqual(this.toggleOnAllLabel, membershipEntitlementSectionDisplayModel.toggleOnAllLabel) && this.toggleOnAllCheckboxRes == membershipEntitlementSectionDisplayModel.toggleOnAllCheckboxRes && Intrinsics.areEqual(this.itemList, membershipEntitlementSectionDisplayModel.itemList) && Intrinsics.areEqual(this.emptyLabel, membershipEntitlementSectionDisplayModel.emptyLabel);
    }

    public final String getEmptyLabel() {
        return this.emptyLabel;
    }

    public final List<DiscountItemDisplayModel> getItemList() {
        return this.itemList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getToggleOnAllCheckboxRes() {
        return this.toggleOnAllCheckboxRes;
    }

    public final String getToggleOnAllLabel() {
        return this.toggleOnAllLabel;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.toggleOnAllLabel;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.toggleOnAllCheckboxRes)) * 31;
        List<DiscountItemDisplayModel> list = this.itemList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.emptyLabel;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MembershipEntitlementSectionDisplayModel(title=" + this.title + ", toggleOnAllLabel=" + this.toggleOnAllLabel + ", toggleOnAllCheckboxRes=" + this.toggleOnAllCheckboxRes + ", itemList=" + this.itemList + ", emptyLabel=" + this.emptyLabel + ")";
    }

    public /* synthetic */ MembershipEntitlementSectionDisplayModel(String str, String str2, int i, List list, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? R.drawable.icon_checkbox_unselected : i, list, str3);
    }
}
