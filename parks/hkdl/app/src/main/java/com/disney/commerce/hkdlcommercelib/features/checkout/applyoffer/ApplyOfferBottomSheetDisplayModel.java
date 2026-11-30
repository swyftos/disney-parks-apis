package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "subtitle", "optionList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetOptionItemDisplayModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getOptionList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ApplyOfferBottomSheetDisplayModel {
    public static final int $stable = 8;
    private final List<ApplyOfferBottomSheetOptionItemDisplayModel> optionList;
    private final String subtitle;
    private final String title;

    public ApplyOfferBottomSheetDisplayModel(String str, String str2, List<ApplyOfferBottomSheetOptionItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(list, "optionList");
        this.title = str;
        this.subtitle = str2;
        this.optionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApplyOfferBottomSheetDisplayModel copy$default(ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applyOfferBottomSheetDisplayModel.title;
        }
        if ((i & 2) != 0) {
            str2 = applyOfferBottomSheetDisplayModel.subtitle;
        }
        if ((i & 4) != 0) {
            list = applyOfferBottomSheetDisplayModel.optionList;
        }
        return applyOfferBottomSheetDisplayModel.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final List<ApplyOfferBottomSheetOptionItemDisplayModel> component3() {
        return this.optionList;
    }

    public final ApplyOfferBottomSheetDisplayModel copy(String title, String subtitle, List<ApplyOfferBottomSheetOptionItemDisplayModel> optionList) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(optionList, "optionList");
        return new ApplyOfferBottomSheetDisplayModel(title, subtitle, optionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyOfferBottomSheetDisplayModel)) {
            return false;
        }
        ApplyOfferBottomSheetDisplayModel applyOfferBottomSheetDisplayModel = (ApplyOfferBottomSheetDisplayModel) other;
        return Intrinsics.areEqual(this.title, applyOfferBottomSheetDisplayModel.title) && Intrinsics.areEqual(this.subtitle, applyOfferBottomSheetDisplayModel.subtitle) && Intrinsics.areEqual(this.optionList, applyOfferBottomSheetDisplayModel.optionList);
    }

    public final List<ApplyOfferBottomSheetOptionItemDisplayModel> getOptionList() {
        return this.optionList;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.optionList.hashCode();
    }

    public String toString() {
        return "ApplyOfferBottomSheetDisplayModel(title=" + this.title + ", subtitle=" + this.subtitle + ", optionList=" + this.optionList + ")";
    }
}
