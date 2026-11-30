package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/PremierPassBanner;", "", "guestIds", "", "", "productContentId", "parkIds", "modifiableProduct", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerModifiableProduct;", "productId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerModifiableProduct;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getProductContentId", "()Ljava/lang/String;", "getParkIds", "getModifiableProduct", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/LightningLanePurchasedBannerModifiableProduct;", "getProductId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierPassBanner {

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final LightningLanePurchasedBannerModifiableProduct modifiableProduct;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    public PremierPassBanner(@Nullable List<String> list, @Nullable String str, @Nullable List<String> list2, @Nullable LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct, @Nullable String str2) {
        this.guestIds = list;
        this.productContentId = str;
        this.parkIds = list2;
        this.modifiableProduct = lightningLanePurchasedBannerModifiableProduct;
        this.productId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PremierPassBanner copy$default(PremierPassBanner premierPassBanner, List list, String str, List list2, LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = premierPassBanner.guestIds;
        }
        if ((i & 2) != 0) {
            str = premierPassBanner.productContentId;
        }
        if ((i & 4) != 0) {
            list2 = premierPassBanner.parkIds;
        }
        if ((i & 8) != 0) {
            lightningLanePurchasedBannerModifiableProduct = premierPassBanner.modifiableProduct;
        }
        if ((i & 16) != 0) {
            str2 = premierPassBanner.productId;
        }
        String str3 = str2;
        List list3 = list2;
        return premierPassBanner.copy(list, str, list3, lightningLanePurchasedBannerModifiableProduct, str3);
    }

    @Nullable
    public final List<String> component1() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final List<String> component3() {
        return this.parkIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LightningLanePurchasedBannerModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final PremierPassBanner copy(@Nullable List<String> guestIds, @Nullable String productContentId, @Nullable List<String> parkIds, @Nullable LightningLanePurchasedBannerModifiableProduct modifiableProduct, @Nullable String productId) {
        return new PremierPassBanner(guestIds, productContentId, parkIds, modifiableProduct, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierPassBanner)) {
            return false;
        }
        PremierPassBanner premierPassBanner = (PremierPassBanner) other;
        return Intrinsics.areEqual(this.guestIds, premierPassBanner.guestIds) && Intrinsics.areEqual(this.productContentId, premierPassBanner.productContentId) && Intrinsics.areEqual(this.parkIds, premierPassBanner.parkIds) && Intrinsics.areEqual(this.modifiableProduct, premierPassBanner.modifiableProduct) && Intrinsics.areEqual(this.productId, premierPassBanner.productId);
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final LightningLanePurchasedBannerModifiableProduct getModifiableProduct() {
        return this.modifiableProduct;
    }

    @Nullable
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    @Nullable
    public final String getProductContentId() {
        return this.productContentId;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        List<String> list = this.guestIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.productContentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.parkIds;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        LightningLanePurchasedBannerModifiableProduct lightningLanePurchasedBannerModifiableProduct = this.modifiableProduct;
        int iHashCode4 = (iHashCode3 + (lightningLanePurchasedBannerModifiableProduct == null ? 0 : lightningLanePurchasedBannerModifiableProduct.hashCode())) * 31;
        String str2 = this.productId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierPassBanner(guestIds=" + this.guestIds + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", modifiableProduct=" + this.modifiableProduct + ", productId=" + this.productId + ")";
    }
}
