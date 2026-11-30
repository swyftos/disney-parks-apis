package com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Jd\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "title", "content", "imageUrl", "plusButtonRes", C4Constants.LogDomain.DEFAULT, "selectButtonLabel", "isButtonDimmed", C4Constants.LogDomain.DEFAULT, "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModelAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModelAccessibility;)V", "getId", "()Ljava/lang/String;", "getTitle", "getContent", "getImageUrl", "getPlusButtonRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSelectButtonLabel", "()Z", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModelAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModelAccessibility;)Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedItemDisplayModel;", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RecommendedItemDisplayModel {
    public static final int $stable = 0;
    private final RecommendedItemDisplayModelAccessibility accessibility;
    private final String content;
    private final String id;
    private final String imageUrl;
    private final boolean isButtonDimmed;
    private final Integer plusButtonRes;
    private final String selectButtonLabel;
    private final String title;

    public RecommendedItemDisplayModel(String str, String str2, String str3, String str4, Integer num, String str5, boolean z, RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "content");
        Intrinsics.checkNotNullParameter(str4, "imageUrl");
        this.id = str;
        this.title = str2;
        this.content = str3;
        this.imageUrl = str4;
        this.plusButtonRes = num;
        this.selectButtonLabel = str5;
        this.isButtonDimmed = z;
        this.accessibility = recommendedItemDisplayModelAccessibility;
    }

    public static /* synthetic */ RecommendedItemDisplayModel copy$default(RecommendedItemDisplayModel recommendedItemDisplayModel, String str, String str2, String str3, String str4, Integer num, String str5, boolean z, RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommendedItemDisplayModel.id;
        }
        if ((i & 2) != 0) {
            str2 = recommendedItemDisplayModel.title;
        }
        if ((i & 4) != 0) {
            str3 = recommendedItemDisplayModel.content;
        }
        if ((i & 8) != 0) {
            str4 = recommendedItemDisplayModel.imageUrl;
        }
        if ((i & 16) != 0) {
            num = recommendedItemDisplayModel.plusButtonRes;
        }
        if ((i & 32) != 0) {
            str5 = recommendedItemDisplayModel.selectButtonLabel;
        }
        if ((i & 64) != 0) {
            z = recommendedItemDisplayModel.isButtonDimmed;
        }
        if ((i & 128) != 0) {
            recommendedItemDisplayModelAccessibility = recommendedItemDisplayModel.accessibility;
        }
        boolean z2 = z;
        RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility2 = recommendedItemDisplayModelAccessibility;
        Integer num2 = num;
        String str6 = str5;
        return recommendedItemDisplayModel.copy(str, str2, str3, str4, num2, str6, z2, recommendedItemDisplayModelAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getPlusButtonRes() {
        return this.plusButtonRes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectButtonLabel() {
        return this.selectButtonLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsButtonDimmed() {
        return this.isButtonDimmed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RecommendedItemDisplayModelAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final RecommendedItemDisplayModel copy(String id, String title, String content, String imageUrl, Integer plusButtonRes, String selectButtonLabel, boolean isButtonDimmed, RecommendedItemDisplayModelAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new RecommendedItemDisplayModel(id, title, content, imageUrl, plusButtonRes, selectButtonLabel, isButtonDimmed, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendedItemDisplayModel)) {
            return false;
        }
        RecommendedItemDisplayModel recommendedItemDisplayModel = (RecommendedItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, recommendedItemDisplayModel.id) && Intrinsics.areEqual(this.title, recommendedItemDisplayModel.title) && Intrinsics.areEqual(this.content, recommendedItemDisplayModel.content) && Intrinsics.areEqual(this.imageUrl, recommendedItemDisplayModel.imageUrl) && Intrinsics.areEqual(this.plusButtonRes, recommendedItemDisplayModel.plusButtonRes) && Intrinsics.areEqual(this.selectButtonLabel, recommendedItemDisplayModel.selectButtonLabel) && this.isButtonDimmed == recommendedItemDisplayModel.isButtonDimmed && Intrinsics.areEqual(this.accessibility, recommendedItemDisplayModel.accessibility);
    }

    public final RecommendedItemDisplayModelAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Integer getPlusButtonRes() {
        return this.plusButtonRes;
    }

    public final String getSelectButtonLabel() {
        return this.selectButtonLabel;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.content.hashCode()) * 31) + this.imageUrl.hashCode()) * 31;
        Integer num = this.plusButtonRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.selectButtonLabel;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isButtonDimmed)) * 31;
        RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility = this.accessibility;
        return iHashCode3 + (recommendedItemDisplayModelAccessibility != null ? recommendedItemDisplayModelAccessibility.hashCode() : 0);
    }

    public final boolean isButtonDimmed() {
        return this.isButtonDimmed;
    }

    public String toString() {
        return "RecommendedItemDisplayModel(id=" + this.id + ", title=" + this.title + ", content=" + this.content + ", imageUrl=" + this.imageUrl + ", plusButtonRes=" + this.plusButtonRes + ", selectButtonLabel=" + this.selectButtonLabel + ", isButtonDimmed=" + this.isButtonDimmed + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ RecommendedItemDisplayModel(String str, String str2, String str3, String str4, Integer num, String str5, boolean z, RecommendedItemDisplayModelAccessibility recommendedItemDisplayModelAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? false : z, recommendedItemDisplayModelAccessibility);
    }
}
