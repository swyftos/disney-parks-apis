package com.disney.wdpro.commerce.admissionsoverview.mvp.models;

import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0011JÄ\u0001\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u0011R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b*\u0010\u0011R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b+\u0010\u0011R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b,\u0010\u0011R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b-\u0010\u0011R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b.\u0010\u0011R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b/\u0010\u0011R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b0\u0010\u0011R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b1\u0010\u0011R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b2\u0010\u0011¨\u00063"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewMedia;", "Ljava/io/Serializable;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "heroImageXxxhdpi", "heroImageXxhdpi", "heroImageXhdpi", "heroImageHdpi", "heroImageMdpi", "bannerAdXxxhdpi", "bannerAdXxhdpi", "bannerAdXhdpi", "bannerAdHdpi", "bannerAdMdpi", "<init>", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)V", "component1", "()Lcom/google/common/base/p;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/google/common/base/p;)Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/AdmissionsOverviewMedia;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/common/base/p;", "getHeroImageXxxhdpi", "getHeroImageXxhdpi", "getHeroImageXhdpi", "getHeroImageHdpi", "getHeroImageMdpi", "getBannerAdXxxhdpi", "getBannerAdXxhdpi", "getBannerAdXhdpi", "getBannerAdHdpi", "getBannerAdMdpi", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AdmissionsOverviewMedia implements Serializable {

    @SerializedName("bannerAd-android-hdpi")
    @Nullable
    private final p<MediaItem> bannerAdHdpi;

    @SerializedName("bannerAd-android-mdpi")
    @Nullable
    private final p<MediaItem> bannerAdMdpi;

    @SerializedName("bannerAd-android-xhdpi")
    @Nullable
    private final p<MediaItem> bannerAdXhdpi;

    @SerializedName("bannerAd-android-xxhdpi")
    @Nullable
    private final p<MediaItem> bannerAdXxhdpi;

    @SerializedName("bannerAd-android-xxxhdpi")
    @Nullable
    private final p<MediaItem> bannerAdXxxhdpi;

    @SerializedName("heroImage-android-hdpi")
    @Nullable
    private final p<MediaItem> heroImageHdpi;

    @SerializedName("heroImage-android-mdpi")
    @Nullable
    private final p<MediaItem> heroImageMdpi;

    @SerializedName("heroImage-android-xhdpi")
    @Nullable
    private final p<MediaItem> heroImageXhdpi;

    @SerializedName("heroImage-android-xxhdpi")
    @Nullable
    private final p<MediaItem> heroImageXxhdpi;

    @SerializedName("heroImage-android-xxxhdpi")
    @Nullable
    private final p<MediaItem> heroImageXxxhdpi;

    public AdmissionsOverviewMedia() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdmissionsOverviewMedia copy$default(AdmissionsOverviewMedia admissionsOverviewMedia, p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, p pVar10, int i, Object obj) {
        if ((i & 1) != 0) {
            pVar = admissionsOverviewMedia.heroImageXxxhdpi;
        }
        if ((i & 2) != 0) {
            pVar2 = admissionsOverviewMedia.heroImageXxhdpi;
        }
        if ((i & 4) != 0) {
            pVar3 = admissionsOverviewMedia.heroImageXhdpi;
        }
        if ((i & 8) != 0) {
            pVar4 = admissionsOverviewMedia.heroImageHdpi;
        }
        if ((i & 16) != 0) {
            pVar5 = admissionsOverviewMedia.heroImageMdpi;
        }
        if ((i & 32) != 0) {
            pVar6 = admissionsOverviewMedia.bannerAdXxxhdpi;
        }
        if ((i & 64) != 0) {
            pVar7 = admissionsOverviewMedia.bannerAdXxhdpi;
        }
        if ((i & 128) != 0) {
            pVar8 = admissionsOverviewMedia.bannerAdXhdpi;
        }
        if ((i & 256) != 0) {
            pVar9 = admissionsOverviewMedia.bannerAdHdpi;
        }
        if ((i & 512) != 0) {
            pVar10 = admissionsOverviewMedia.bannerAdMdpi;
        }
        p pVar11 = pVar9;
        p pVar12 = pVar10;
        p pVar13 = pVar7;
        p pVar14 = pVar8;
        p pVar15 = pVar5;
        p pVar16 = pVar6;
        return admissionsOverviewMedia.copy(pVar, pVar2, pVar3, pVar4, pVar15, pVar16, pVar13, pVar14, pVar11, pVar12);
    }

    @Nullable
    public final p<MediaItem> component1() {
        return this.heroImageXxxhdpi;
    }

    @Nullable
    public final p<MediaItem> component10() {
        return this.bannerAdMdpi;
    }

    @Nullable
    public final p<MediaItem> component2() {
        return this.heroImageXxhdpi;
    }

    @Nullable
    public final p<MediaItem> component3() {
        return this.heroImageXhdpi;
    }

    @Nullable
    public final p<MediaItem> component4() {
        return this.heroImageHdpi;
    }

    @Nullable
    public final p<MediaItem> component5() {
        return this.heroImageMdpi;
    }

    @Nullable
    public final p<MediaItem> component6() {
        return this.bannerAdXxxhdpi;
    }

    @Nullable
    public final p<MediaItem> component7() {
        return this.bannerAdXxhdpi;
    }

    @Nullable
    public final p<MediaItem> component8() {
        return this.bannerAdXhdpi;
    }

    @Nullable
    public final p<MediaItem> component9() {
        return this.bannerAdHdpi;
    }

    @NotNull
    public final AdmissionsOverviewMedia copy(@Nullable p<MediaItem> heroImageXxxhdpi, @Nullable p<MediaItem> heroImageXxhdpi, @Nullable p<MediaItem> heroImageXhdpi, @Nullable p<MediaItem> heroImageHdpi, @Nullable p<MediaItem> heroImageMdpi, @Nullable p<MediaItem> bannerAdXxxhdpi, @Nullable p<MediaItem> bannerAdXxhdpi, @Nullable p<MediaItem> bannerAdXhdpi, @Nullable p<MediaItem> bannerAdHdpi, @Nullable p<MediaItem> bannerAdMdpi) {
        return new AdmissionsOverviewMedia(heroImageXxxhdpi, heroImageXxhdpi, heroImageXhdpi, heroImageHdpi, heroImageMdpi, bannerAdXxxhdpi, bannerAdXxhdpi, bannerAdXhdpi, bannerAdHdpi, bannerAdMdpi);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdmissionsOverviewMedia)) {
            return false;
        }
        AdmissionsOverviewMedia admissionsOverviewMedia = (AdmissionsOverviewMedia) other;
        return Intrinsics.areEqual(this.heroImageXxxhdpi, admissionsOverviewMedia.heroImageXxxhdpi) && Intrinsics.areEqual(this.heroImageXxhdpi, admissionsOverviewMedia.heroImageXxhdpi) && Intrinsics.areEqual(this.heroImageXhdpi, admissionsOverviewMedia.heroImageXhdpi) && Intrinsics.areEqual(this.heroImageHdpi, admissionsOverviewMedia.heroImageHdpi) && Intrinsics.areEqual(this.heroImageMdpi, admissionsOverviewMedia.heroImageMdpi) && Intrinsics.areEqual(this.bannerAdXxxhdpi, admissionsOverviewMedia.bannerAdXxxhdpi) && Intrinsics.areEqual(this.bannerAdXxhdpi, admissionsOverviewMedia.bannerAdXxhdpi) && Intrinsics.areEqual(this.bannerAdXhdpi, admissionsOverviewMedia.bannerAdXhdpi) && Intrinsics.areEqual(this.bannerAdHdpi, admissionsOverviewMedia.bannerAdHdpi) && Intrinsics.areEqual(this.bannerAdMdpi, admissionsOverviewMedia.bannerAdMdpi);
    }

    @Nullable
    public final p<MediaItem> getBannerAdHdpi() {
        return this.bannerAdHdpi;
    }

    @Nullable
    public final p<MediaItem> getBannerAdMdpi() {
        return this.bannerAdMdpi;
    }

    @Nullable
    public final p<MediaItem> getBannerAdXhdpi() {
        return this.bannerAdXhdpi;
    }

    @Nullable
    public final p<MediaItem> getBannerAdXxhdpi() {
        return this.bannerAdXxhdpi;
    }

    @Nullable
    public final p<MediaItem> getBannerAdXxxhdpi() {
        return this.bannerAdXxxhdpi;
    }

    @Nullable
    public final p<MediaItem> getHeroImageHdpi() {
        return this.heroImageHdpi;
    }

    @Nullable
    public final p<MediaItem> getHeroImageMdpi() {
        return this.heroImageMdpi;
    }

    @Nullable
    public final p<MediaItem> getHeroImageXhdpi() {
        return this.heroImageXhdpi;
    }

    @Nullable
    public final p<MediaItem> getHeroImageXxhdpi() {
        return this.heroImageXxhdpi;
    }

    @Nullable
    public final p<MediaItem> getHeroImageXxxhdpi() {
        return this.heroImageXxxhdpi;
    }

    public int hashCode() {
        p<MediaItem> pVar = this.heroImageXxxhdpi;
        int iHashCode = (pVar == null ? 0 : pVar.hashCode()) * 31;
        p<MediaItem> pVar2 = this.heroImageXxhdpi;
        int iHashCode2 = (iHashCode + (pVar2 == null ? 0 : pVar2.hashCode())) * 31;
        p<MediaItem> pVar3 = this.heroImageXhdpi;
        int iHashCode3 = (iHashCode2 + (pVar3 == null ? 0 : pVar3.hashCode())) * 31;
        p<MediaItem> pVar4 = this.heroImageHdpi;
        int iHashCode4 = (iHashCode3 + (pVar4 == null ? 0 : pVar4.hashCode())) * 31;
        p<MediaItem> pVar5 = this.heroImageMdpi;
        int iHashCode5 = (iHashCode4 + (pVar5 == null ? 0 : pVar5.hashCode())) * 31;
        p<MediaItem> pVar6 = this.bannerAdXxxhdpi;
        int iHashCode6 = (iHashCode5 + (pVar6 == null ? 0 : pVar6.hashCode())) * 31;
        p<MediaItem> pVar7 = this.bannerAdXxhdpi;
        int iHashCode7 = (iHashCode6 + (pVar7 == null ? 0 : pVar7.hashCode())) * 31;
        p<MediaItem> pVar8 = this.bannerAdXhdpi;
        int iHashCode8 = (iHashCode7 + (pVar8 == null ? 0 : pVar8.hashCode())) * 31;
        p<MediaItem> pVar9 = this.bannerAdHdpi;
        int iHashCode9 = (iHashCode8 + (pVar9 == null ? 0 : pVar9.hashCode())) * 31;
        p<MediaItem> pVar10 = this.bannerAdMdpi;
        return iHashCode9 + (pVar10 != null ? pVar10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdmissionsOverviewMedia(heroImageXxxhdpi=" + this.heroImageXxxhdpi + ", heroImageXxhdpi=" + this.heroImageXxhdpi + ", heroImageXhdpi=" + this.heroImageXhdpi + ", heroImageHdpi=" + this.heroImageHdpi + ", heroImageMdpi=" + this.heroImageMdpi + ", bannerAdXxxhdpi=" + this.bannerAdXxxhdpi + ", bannerAdXxhdpi=" + this.bannerAdXxhdpi + ", bannerAdXhdpi=" + this.bannerAdXhdpi + ", bannerAdHdpi=" + this.bannerAdHdpi + ", bannerAdMdpi=" + this.bannerAdMdpi + ")";
    }

    public AdmissionsOverviewMedia(@Nullable p<MediaItem> pVar, @Nullable p<MediaItem> pVar2, @Nullable p<MediaItem> pVar3, @Nullable p<MediaItem> pVar4, @Nullable p<MediaItem> pVar5, @Nullable p<MediaItem> pVar6, @Nullable p<MediaItem> pVar7, @Nullable p<MediaItem> pVar8, @Nullable p<MediaItem> pVar9, @Nullable p<MediaItem> pVar10) {
        this.heroImageXxxhdpi = pVar;
        this.heroImageXxhdpi = pVar2;
        this.heroImageXhdpi = pVar3;
        this.heroImageHdpi = pVar4;
        this.heroImageMdpi = pVar5;
        this.bannerAdXxxhdpi = pVar6;
        this.bannerAdXxhdpi = pVar7;
        this.bannerAdXhdpi = pVar8;
        this.bannerAdHdpi = pVar9;
        this.bannerAdMdpi = pVar10;
    }

    public /* synthetic */ AdmissionsOverviewMedia(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, p pVar6, p pVar7, p pVar8, p pVar9, p pVar10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pVar, (i & 2) != 0 ? null : pVar2, (i & 4) != 0 ? null : pVar3, (i & 8) != 0 ? null : pVar4, (i & 16) != 0 ? null : pVar5, (i & 32) != 0 ? null : pVar6, (i & 64) != 0 ? null : pVar7, (i & 128) != 0 ? null : pVar8, (i & 256) != 0 ? null : pVar9, (i & 512) != 0 ? null : pVar10);
    }
}
