package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jc\u0010\u001c\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/PremierPassBanner;", "", EADetailsManagerImpl.GUEST_IDS, "", "", "productContentId", "parkIds", "modifiableProducts", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePurchasedBannerModifiableProduct;", "domainFeatures", "productId", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePurchasedBannerModifiableProduct;Ljava/util/List;Ljava/lang/String;)V", "getGuestIds", "()Ljava/util/List;", "getProductContentId", "()Ljava/lang/String;", "getParkIds", "getModifiableProducts", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainLightningLanePurchasedBannerModifiableProduct;", "getDomainFeatures", "getProductId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PremierPassBanner {

    @Nullable
    private final List<String> domainFeatures;

    @Nullable
    private final List<String> guestIds;

    @Nullable
    private final DomainLightningLanePurchasedBannerModifiableProduct modifiableProducts;

    @Nullable
    private final List<String> parkIds;

    @Nullable
    private final String productContentId;

    @Nullable
    private final String productId;

    public PremierPassBanner(@Nullable List<String> list, @Nullable String str, @Nullable List<String> list2, @Nullable DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct, @Nullable List<String> list3, @Nullable String str2) {
        this.guestIds = list;
        this.productContentId = str;
        this.parkIds = list2;
        this.modifiableProducts = domainLightningLanePurchasedBannerModifiableProduct;
        this.domainFeatures = list3;
        this.productId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PremierPassBanner copy$default(PremierPassBanner premierPassBanner, List list, String str, List list2, DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct, List list3, String str2, int i, Object obj) {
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
            domainLightningLanePurchasedBannerModifiableProduct = premierPassBanner.modifiableProducts;
        }
        if ((i & 16) != 0) {
            list3 = premierPassBanner.domainFeatures;
        }
        if ((i & 32) != 0) {
            str2 = premierPassBanner.productId;
        }
        List list4 = list3;
        String str3 = str2;
        return premierPassBanner.copy(list, str, list2, domainLightningLanePurchasedBannerModifiableProduct, list4, str3);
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
    public final DomainLightningLanePurchasedBannerModifiableProduct getModifiableProducts() {
        return this.modifiableProducts;
    }

    @Nullable
    public final List<String> component5() {
        return this.domainFeatures;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final PremierPassBanner copy(@Nullable List<String> guestIds, @Nullable String productContentId, @Nullable List<String> parkIds, @Nullable DomainLightningLanePurchasedBannerModifiableProduct modifiableProducts, @Nullable List<String> domainFeatures, @Nullable String productId) {
        return new PremierPassBanner(guestIds, productContentId, parkIds, modifiableProducts, domainFeatures, productId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierPassBanner)) {
            return false;
        }
        PremierPassBanner premierPassBanner = (PremierPassBanner) other;
        return Intrinsics.areEqual(this.guestIds, premierPassBanner.guestIds) && Intrinsics.areEqual(this.productContentId, premierPassBanner.productContentId) && Intrinsics.areEqual(this.parkIds, premierPassBanner.parkIds) && Intrinsics.areEqual(this.modifiableProducts, premierPassBanner.modifiableProducts) && Intrinsics.areEqual(this.domainFeatures, premierPassBanner.domainFeatures) && Intrinsics.areEqual(this.productId, premierPassBanner.productId);
    }

    @Nullable
    public final List<String> getDomainFeatures() {
        return this.domainFeatures;
    }

    @Nullable
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    public final DomainLightningLanePurchasedBannerModifiableProduct getModifiableProducts() {
        return this.modifiableProducts;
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
        DomainLightningLanePurchasedBannerModifiableProduct domainLightningLanePurchasedBannerModifiableProduct = this.modifiableProducts;
        int iHashCode4 = (iHashCode3 + (domainLightningLanePurchasedBannerModifiableProduct == null ? 0 : domainLightningLanePurchasedBannerModifiableProduct.hashCode())) * 31;
        List<String> list3 = this.domainFeatures;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str2 = this.productId;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PremierPassBanner(guestIds=" + this.guestIds + ", productContentId=" + this.productContentId + ", parkIds=" + this.parkIds + ", modifiableProducts=" + this.modifiableProducts + ", domainFeatures=" + this.domainFeatures + ", productId=" + this.productId + ")";
    }
}
