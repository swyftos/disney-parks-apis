package com.disney.commerce.hkdlcommercelib.features.productdetail;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jk\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/PoiInformationDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "imageUrl", C4Constants.LogDomain.DEFAULT, "title", "name", "subtitle", "imageViewContentDescription", "tvLocationTextViewContentDescription", "tvTitleTextViewContentDescription", "tvDurationsTextViewContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImageUrl", "()Ljava/lang/CharSequence;", "getTitle", "getName", "getSubtitle", "getImageViewContentDescription", "getTvLocationTextViewContentDescription", "getTvTitleTextViewContentDescription", "getTvDurationsTextViewContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PoiInformationDisplayModel {
    public static final int $stable = 8;
    private final String id;
    private final CharSequence imageUrl;
    private final String imageViewContentDescription;
    private final CharSequence name;
    private final CharSequence subtitle;
    private final CharSequence title;
    private final String tvDurationsTextViewContentDescription;
    private final String tvLocationTextViewContentDescription;
    private final String tvTitleTextViewContentDescription;

    public PoiInformationDisplayModel(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "imageViewContentDescription");
        Intrinsics.checkNotNullParameter(str3, "tvLocationTextViewContentDescription");
        Intrinsics.checkNotNullParameter(str4, "tvTitleTextViewContentDescription");
        Intrinsics.checkNotNullParameter(str5, "tvDurationsTextViewContentDescription");
        this.id = str;
        this.imageUrl = charSequence;
        this.title = charSequence2;
        this.name = charSequence3;
        this.subtitle = charSequence4;
        this.imageViewContentDescription = str2;
        this.tvLocationTextViewContentDescription = str3;
        this.tvTitleTextViewContentDescription = str4;
        this.tvDurationsTextViewContentDescription = str5;
    }

    public static /* synthetic */ PoiInformationDisplayModel copy$default(PoiInformationDisplayModel poiInformationDisplayModel, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = poiInformationDisplayModel.id;
        }
        if ((i & 2) != 0) {
            charSequence = poiInformationDisplayModel.imageUrl;
        }
        if ((i & 4) != 0) {
            charSequence2 = poiInformationDisplayModel.title;
        }
        if ((i & 8) != 0) {
            charSequence3 = poiInformationDisplayModel.name;
        }
        if ((i & 16) != 0) {
            charSequence4 = poiInformationDisplayModel.subtitle;
        }
        if ((i & 32) != 0) {
            str2 = poiInformationDisplayModel.imageViewContentDescription;
        }
        if ((i & 64) != 0) {
            str3 = poiInformationDisplayModel.tvLocationTextViewContentDescription;
        }
        if ((i & 128) != 0) {
            str4 = poiInformationDisplayModel.tvTitleTextViewContentDescription;
        }
        if ((i & 256) != 0) {
            str5 = poiInformationDisplayModel.tvDurationsTextViewContentDescription;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence2;
        return poiInformationDisplayModel.copy(str, charSequence, charSequence6, charSequence3, charSequence5, str8, str9, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageViewContentDescription() {
        return this.imageViewContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTvLocationTextViewContentDescription() {
        return this.tvLocationTextViewContentDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTvTitleTextViewContentDescription() {
        return this.tvTitleTextViewContentDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTvDurationsTextViewContentDescription() {
        return this.tvDurationsTextViewContentDescription;
    }

    public final PoiInformationDisplayModel copy(String id, CharSequence imageUrl, CharSequence title, CharSequence name, CharSequence subtitle, String imageViewContentDescription, String tvLocationTextViewContentDescription, String tvTitleTextViewContentDescription, String tvDurationsTextViewContentDescription) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(imageViewContentDescription, "imageViewContentDescription");
        Intrinsics.checkNotNullParameter(tvLocationTextViewContentDescription, "tvLocationTextViewContentDescription");
        Intrinsics.checkNotNullParameter(tvTitleTextViewContentDescription, "tvTitleTextViewContentDescription");
        Intrinsics.checkNotNullParameter(tvDurationsTextViewContentDescription, "tvDurationsTextViewContentDescription");
        return new PoiInformationDisplayModel(id, imageUrl, title, name, subtitle, imageViewContentDescription, tvLocationTextViewContentDescription, tvTitleTextViewContentDescription, tvDurationsTextViewContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiInformationDisplayModel)) {
            return false;
        }
        PoiInformationDisplayModel poiInformationDisplayModel = (PoiInformationDisplayModel) other;
        return Intrinsics.areEqual(this.id, poiInformationDisplayModel.id) && Intrinsics.areEqual(this.imageUrl, poiInformationDisplayModel.imageUrl) && Intrinsics.areEqual(this.title, poiInformationDisplayModel.title) && Intrinsics.areEqual(this.name, poiInformationDisplayModel.name) && Intrinsics.areEqual(this.subtitle, poiInformationDisplayModel.subtitle) && Intrinsics.areEqual(this.imageViewContentDescription, poiInformationDisplayModel.imageViewContentDescription) && Intrinsics.areEqual(this.tvLocationTextViewContentDescription, poiInformationDisplayModel.tvLocationTextViewContentDescription) && Intrinsics.areEqual(this.tvTitleTextViewContentDescription, poiInformationDisplayModel.tvTitleTextViewContentDescription) && Intrinsics.areEqual(this.tvDurationsTextViewContentDescription, poiInformationDisplayModel.tvDurationsTextViewContentDescription);
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence getImageUrl() {
        return this.imageUrl;
    }

    public final String getImageViewContentDescription() {
        return this.imageViewContentDescription;
    }

    public final CharSequence getName() {
        return this.name;
    }

    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final String getTvDurationsTextViewContentDescription() {
        return this.tvDurationsTextViewContentDescription;
    }

    public final String getTvLocationTextViewContentDescription() {
        return this.tvLocationTextViewContentDescription;
    }

    public final String getTvTitleTextViewContentDescription() {
        return this.tvTitleTextViewContentDescription;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        CharSequence charSequence = this.imageUrl;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.title;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.name;
        int iHashCode4 = (iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        CharSequence charSequence4 = this.subtitle;
        return ((((((((iHashCode4 + (charSequence4 != null ? charSequence4.hashCode() : 0)) * 31) + this.imageViewContentDescription.hashCode()) * 31) + this.tvLocationTextViewContentDescription.hashCode()) * 31) + this.tvTitleTextViewContentDescription.hashCode()) * 31) + this.tvDurationsTextViewContentDescription.hashCode();
    }

    public String toString() {
        String str = this.id;
        CharSequence charSequence = this.imageUrl;
        CharSequence charSequence2 = this.title;
        CharSequence charSequence3 = this.name;
        CharSequence charSequence4 = this.subtitle;
        return "PoiInformationDisplayModel(id=" + str + ", imageUrl=" + ((Object) charSequence) + ", title=" + ((Object) charSequence2) + ", name=" + ((Object) charSequence3) + ", subtitle=" + ((Object) charSequence4) + ", imageViewContentDescription=" + this.imageViewContentDescription + ", tvLocationTextViewContentDescription=" + this.tvLocationTextViewContentDescription + ", tvTitleTextViewContentDescription=" + this.tvTitleTextViewContentDescription + ", tvDurationsTextViewContentDescription=" + this.tvDurationsTextViewContentDescription + ")";
    }
}
