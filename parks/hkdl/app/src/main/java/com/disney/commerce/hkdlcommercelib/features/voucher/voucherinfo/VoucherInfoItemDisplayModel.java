package com.disney.commerce.hkdlcommercelib.features.voucher.voucherinfo;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoItemDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "iconRes", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "label", "voucherInfoCheckboxItemDisplayModelList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/voucherinfo/VoucherInfoCheckboxItemDisplayModel;", "headerContentDescription", "<init>", "(Ljava/lang/String;ILjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIconRes", "()I", "getTitle", "()Ljava/lang/CharSequence;", "getLabel", "getVoucherInfoCheckboxItemDisplayModelList", "()Ljava/util/List;", "getHeaderContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherInfoItemDisplayModel {
    public static final int $stable = 8;
    private final String headerContentDescription;
    private final int iconRes;
    private final String id;
    private final CharSequence label;
    private final CharSequence title;
    private final List<VoucherInfoCheckboxItemDisplayModel> voucherInfoCheckboxItemDisplayModelList;

    public VoucherInfoItemDisplayModel(String str, int i, CharSequence charSequence, CharSequence charSequence2, List<VoucherInfoCheckboxItemDisplayModel> list, String str2) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(list, "voucherInfoCheckboxItemDisplayModelList");
        Intrinsics.checkNotNullParameter(str2, "headerContentDescription");
        this.id = str;
        this.iconRes = i;
        this.title = charSequence;
        this.label = charSequence2;
        this.voucherInfoCheckboxItemDisplayModelList = list;
        this.headerContentDescription = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoucherInfoItemDisplayModel copy$default(VoucherInfoItemDisplayModel voucherInfoItemDisplayModel, String str, int i, CharSequence charSequence, CharSequence charSequence2, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = voucherInfoItemDisplayModel.id;
        }
        if ((i2 & 2) != 0) {
            i = voucherInfoItemDisplayModel.iconRes;
        }
        if ((i2 & 4) != 0) {
            charSequence = voucherInfoItemDisplayModel.title;
        }
        if ((i2 & 8) != 0) {
            charSequence2 = voucherInfoItemDisplayModel.label;
        }
        if ((i2 & 16) != 0) {
            list = voucherInfoItemDisplayModel.voucherInfoCheckboxItemDisplayModelList;
        }
        if ((i2 & 32) != 0) {
            str2 = voucherInfoItemDisplayModel.headerContentDescription;
        }
        List list2 = list;
        String str3 = str2;
        return voucherInfoItemDisplayModel.copy(str, i, charSequence, charSequence2, list2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    public final List<VoucherInfoCheckboxItemDisplayModel> component5() {
        return this.voucherInfoCheckboxItemDisplayModelList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeaderContentDescription() {
        return this.headerContentDescription;
    }

    public final VoucherInfoItemDisplayModel copy(String id, int iconRes, CharSequence title, CharSequence label, List<VoucherInfoCheckboxItemDisplayModel> voucherInfoCheckboxItemDisplayModelList, String headerContentDescription) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(voucherInfoCheckboxItemDisplayModelList, "voucherInfoCheckboxItemDisplayModelList");
        Intrinsics.checkNotNullParameter(headerContentDescription, "headerContentDescription");
        return new VoucherInfoItemDisplayModel(id, iconRes, title, label, voucherInfoCheckboxItemDisplayModelList, headerContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherInfoItemDisplayModel)) {
            return false;
        }
        VoucherInfoItemDisplayModel voucherInfoItemDisplayModel = (VoucherInfoItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, voucherInfoItemDisplayModel.id) && this.iconRes == voucherInfoItemDisplayModel.iconRes && Intrinsics.areEqual(this.title, voucherInfoItemDisplayModel.title) && Intrinsics.areEqual(this.label, voucherInfoItemDisplayModel.label) && Intrinsics.areEqual(this.voucherInfoCheckboxItemDisplayModelList, voucherInfoItemDisplayModel.voucherInfoCheckboxItemDisplayModelList) && Intrinsics.areEqual(this.headerContentDescription, voucherInfoItemDisplayModel.headerContentDescription);
    }

    public final String getHeaderContentDescription() {
        return this.headerContentDescription;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final List<VoucherInfoCheckboxItemDisplayModel> getVoucherInfoCheckboxItemDisplayModelList() {
        return this.voucherInfoCheckboxItemDisplayModelList;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Integer.hashCode(this.iconRes)) * 31;
        CharSequence charSequence = this.title;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.label;
        return ((((iHashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0)) * 31) + this.voucherInfoCheckboxItemDisplayModelList.hashCode()) * 31) + this.headerContentDescription.hashCode();
    }

    public String toString() {
        String str = this.id;
        int i = this.iconRes;
        CharSequence charSequence = this.title;
        CharSequence charSequence2 = this.label;
        return "VoucherInfoItemDisplayModel(id=" + str + ", iconRes=" + i + ", title=" + ((Object) charSequence) + ", label=" + ((Object) charSequence2) + ", voucherInfoCheckboxItemDisplayModelList=" + this.voucherInfoCheckboxItemDisplayModelList + ", headerContentDescription=" + this.headerContentDescription + ")";
    }

    public /* synthetic */ VoucherInfoItemDisplayModel(String str, int i, CharSequence charSequence, CharSequence charSequence2, List list, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? R.drawable.icon_voucher : i, (i2 & 4) != 0 ? null : charSequence, (i2 & 8) != 0 ? null : charSequence2, list, str2);
    }
}
