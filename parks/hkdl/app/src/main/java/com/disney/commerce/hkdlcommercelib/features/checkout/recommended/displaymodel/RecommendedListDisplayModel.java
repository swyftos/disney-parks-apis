package com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel;

import com.couchbase.lite.internal.core.C4Constants;
import j70.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedListDisplayModel;", C4Constants.LogDomain.DEFAULT, "backgroundColorRes", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "recommendedItemDisplayModelList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModel;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBackgroundColorRes", "()I", "getTitle", "()Ljava/lang/String;", "getTitleContentDescription", "getRecommendedItemDisplayModelList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RecommendedListDisplayModel {
    public static final int $stable = 8;
    private final int backgroundColorRes;
    private final List<RecommendedItemDisplayModel> recommendedItemDisplayModelList;
    private final String title;
    private final String titleContentDescription;

    public RecommendedListDisplayModel(int i, String str, String str2, List<RecommendedItemDisplayModel> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(list, "recommendedItemDisplayModelList");
        this.backgroundColorRes = i;
        this.title = str;
        this.titleContentDescription = str2;
        this.recommendedItemDisplayModelList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecommendedListDisplayModel copy$default(RecommendedListDisplayModel recommendedListDisplayModel, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recommendedListDisplayModel.backgroundColorRes;
        }
        if ((i2 & 2) != 0) {
            str = recommendedListDisplayModel.title;
        }
        if ((i2 & 4) != 0) {
            str2 = recommendedListDisplayModel.titleContentDescription;
        }
        if ((i2 & 8) != 0) {
            list = recommendedListDisplayModel.recommendedItemDisplayModelList;
        }
        return recommendedListDisplayModel.copy(i, str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public final List<RecommendedItemDisplayModel> component4() {
        return this.recommendedItemDisplayModelList;
    }

    public final RecommendedListDisplayModel copy(int backgroundColorRes, String title, String titleContentDescription, List<RecommendedItemDisplayModel> recommendedItemDisplayModelList) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(recommendedItemDisplayModelList, "recommendedItemDisplayModelList");
        return new RecommendedListDisplayModel(backgroundColorRes, title, titleContentDescription, recommendedItemDisplayModelList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendedListDisplayModel)) {
            return false;
        }
        RecommendedListDisplayModel recommendedListDisplayModel = (RecommendedListDisplayModel) other;
        return this.backgroundColorRes == recommendedListDisplayModel.backgroundColorRes && Intrinsics.areEqual(this.title, recommendedListDisplayModel.title) && Intrinsics.areEqual(this.titleContentDescription, recommendedListDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.recommendedItemDisplayModelList, recommendedListDisplayModel.recommendedItemDisplayModelList);
    }

    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final List<RecommendedItemDisplayModel> getRecommendedItemDisplayModelList() {
        return this.recommendedItemDisplayModelList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.backgroundColorRes) * 31) + this.title.hashCode()) * 31;
        String str = this.titleContentDescription;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.recommendedItemDisplayModelList.hashCode();
    }

    public String toString() {
        return "RecommendedListDisplayModel(backgroundColorRes=" + this.backgroundColorRes + ", title=" + this.title + ", titleContentDescription=" + this.titleContentDescription + ", recommendedItemDisplayModelList=" + this.recommendedItemDisplayModelList + ")";
    }

    public /* synthetic */ RecommendedListDisplayModel(int i, String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? c.hyperion_cool_gray_000 : i, str, (i2 & 4) != 0 ? null : str2, list);
    }
}
