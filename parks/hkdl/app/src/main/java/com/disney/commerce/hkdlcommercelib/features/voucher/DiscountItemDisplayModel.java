package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0001HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0017J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jv\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0006HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00061"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "iconRes", "iconPlaceholderRes", C4Constants.LogDomain.DEFAULT, "title", "tagLabel", "subtitle", "removeLabel", "offerDisplayList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferDisplayModel;", "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemAccessibility;)V", "getId", "()Ljava/lang/String;", "getIconRes", "()Ljava/lang/Object;", "getIconPlaceholderRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitle", "getTagLabel", "getSubtitle", "getRemoveLabel", "getOfferDisplayList", "()Ljava/util/List;", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemAccessibility;)Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountItemDisplayModel {
    public static final int $stable = 8;
    private final DiscountItemAccessibility accessibility;
    private final Integer iconPlaceholderRes;
    private final Object iconRes;
    private final String id;
    private final List<DiscountOfferDisplayModel> offerDisplayList;
    private final String removeLabel;
    private final String subtitle;
    private final String tagLabel;
    private final String title;

    public DiscountItemDisplayModel(String str, Object obj, Integer num, String str2, String str3, String str4, String str5, List<DiscountOfferDisplayModel> list, DiscountItemAccessibility discountItemAccessibility) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(obj, "iconRes");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str4, "subtitle");
        Intrinsics.checkNotNullParameter(list, "offerDisplayList");
        this.id = str;
        this.iconRes = obj;
        this.iconPlaceholderRes = num;
        this.title = str2;
        this.tagLabel = str3;
        this.subtitle = str4;
        this.removeLabel = str5;
        this.offerDisplayList = list;
        this.accessibility = discountItemAccessibility;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DiscountItemDisplayModel copy$default(DiscountItemDisplayModel discountItemDisplayModel, String str, Object obj, Integer num, String str2, String str3, String str4, String str5, List list, DiscountItemAccessibility discountItemAccessibility, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = discountItemDisplayModel.id;
        }
        if ((i & 2) != 0) {
            obj = discountItemDisplayModel.iconRes;
        }
        if ((i & 4) != 0) {
            num = discountItemDisplayModel.iconPlaceholderRes;
        }
        if ((i & 8) != 0) {
            str2 = discountItemDisplayModel.title;
        }
        if ((i & 16) != 0) {
            str3 = discountItemDisplayModel.tagLabel;
        }
        if ((i & 32) != 0) {
            str4 = discountItemDisplayModel.subtitle;
        }
        if ((i & 64) != 0) {
            str5 = discountItemDisplayModel.removeLabel;
        }
        if ((i & 128) != 0) {
            list = discountItemDisplayModel.offerDisplayList;
        }
        if ((i & 256) != 0) {
            discountItemAccessibility = discountItemDisplayModel.accessibility;
        }
        List list2 = list;
        DiscountItemAccessibility discountItemAccessibility2 = discountItemAccessibility;
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Integer num2 = num;
        return discountItemDisplayModel.copy(str, obj, num2, str2, str8, str6, str7, list2, discountItemAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTagLabel() {
        return this.tagLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRemoveLabel() {
        return this.removeLabel;
    }

    public final List<DiscountOfferDisplayModel> component8() {
        return this.offerDisplayList;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DiscountItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final DiscountItemDisplayModel copy(String id, Object iconRes, Integer iconPlaceholderRes, String title, String tagLabel, String subtitle, String removeLabel, List<DiscountOfferDisplayModel> offerDisplayList, DiscountItemAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(iconRes, "iconRes");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(offerDisplayList, "offerDisplayList");
        return new DiscountItemDisplayModel(id, iconRes, iconPlaceholderRes, title, tagLabel, subtitle, removeLabel, offerDisplayList, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountItemDisplayModel)) {
            return false;
        }
        DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, discountItemDisplayModel.id) && Intrinsics.areEqual(this.iconRes, discountItemDisplayModel.iconRes) && Intrinsics.areEqual(this.iconPlaceholderRes, discountItemDisplayModel.iconPlaceholderRes) && Intrinsics.areEqual(this.title, discountItemDisplayModel.title) && Intrinsics.areEqual(this.tagLabel, discountItemDisplayModel.tagLabel) && Intrinsics.areEqual(this.subtitle, discountItemDisplayModel.subtitle) && Intrinsics.areEqual(this.removeLabel, discountItemDisplayModel.removeLabel) && Intrinsics.areEqual(this.offerDisplayList, discountItemDisplayModel.offerDisplayList) && Intrinsics.areEqual(this.accessibility, discountItemDisplayModel.accessibility);
    }

    public final DiscountItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final Integer getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    public final Object getIconRes() {
        return this.iconRes;
    }

    public final String getId() {
        return this.id;
    }

    public final List<DiscountOfferDisplayModel> getOfferDisplayList() {
        return this.offerDisplayList;
    }

    public final String getRemoveLabel() {
        return this.removeLabel;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTagLabel() {
        return this.tagLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.iconRes.hashCode()) * 31;
        Integer num = this.iconPlaceholderRes;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str = this.tagLabel;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.subtitle.hashCode()) * 31;
        String str2 = this.removeLabel;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.offerDisplayList.hashCode()) * 31;
        DiscountItemAccessibility discountItemAccessibility = this.accessibility;
        return iHashCode4 + (discountItemAccessibility != null ? discountItemAccessibility.hashCode() : 0);
    }

    public String toString() {
        return "DiscountItemDisplayModel(id=" + this.id + ", iconRes=" + this.iconRes + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ", title=" + this.title + ", tagLabel=" + this.tagLabel + ", subtitle=" + this.subtitle + ", removeLabel=" + this.removeLabel + ", offerDisplayList=" + this.offerDisplayList + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ DiscountItemDisplayModel(String str, Object obj, Integer num, String str2, String str3, String str4, String str5, List list, DiscountItemAccessibility discountItemAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, obj, (i & 4) != 0 ? null : num, str2, (i & 16) != 0 ? null : str3, str4, str5, list, (i & 256) != 0 ? null : discountItemAccessibility);
    }
}
