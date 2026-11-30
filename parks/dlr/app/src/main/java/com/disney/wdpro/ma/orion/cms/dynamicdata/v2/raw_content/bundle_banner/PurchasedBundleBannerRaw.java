package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J=\u0010\u000e\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PurchasedBundleBannerRaw;", "", "purchased", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/BundleBannerRawContent;", "notPurchased", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getPurchased", "()Ljava/util/Map;", "getNotPurchased", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PurchasedBundleBannerRaw {

    @SerializedName("NOT_PURCHASED")
    @Nullable
    private final Map<String, BundleBannerRawContent> notPurchased;

    @SerializedName("PURCHASED")
    @Nullable
    private final Map<String, BundleBannerRawContent> purchased;

    public PurchasedBundleBannerRaw(@Nullable Map<String, BundleBannerRawContent> map, @Nullable Map<String, BundleBannerRawContent> map2) {
        this.purchased = map;
        this.notPurchased = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchasedBundleBannerRaw copy$default(PurchasedBundleBannerRaw purchasedBundleBannerRaw, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = purchasedBundleBannerRaw.purchased;
        }
        if ((i & 2) != 0) {
            map2 = purchasedBundleBannerRaw.notPurchased;
        }
        return purchasedBundleBannerRaw.copy(map, map2);
    }

    @Nullable
    public final Map<String, BundleBannerRawContent> component1() {
        return this.purchased;
    }

    @Nullable
    public final Map<String, BundleBannerRawContent> component2() {
        return this.notPurchased;
    }

    @NotNull
    public final PurchasedBundleBannerRaw copy(@Nullable Map<String, BundleBannerRawContent> purchased, @Nullable Map<String, BundleBannerRawContent> notPurchased) {
        return new PurchasedBundleBannerRaw(purchased, notPurchased);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchasedBundleBannerRaw)) {
            return false;
        }
        PurchasedBundleBannerRaw purchasedBundleBannerRaw = (PurchasedBundleBannerRaw) other;
        return Intrinsics.areEqual(this.purchased, purchasedBundleBannerRaw.purchased) && Intrinsics.areEqual(this.notPurchased, purchasedBundleBannerRaw.notPurchased);
    }

    @Nullable
    public final Map<String, BundleBannerRawContent> getNotPurchased() {
        return this.notPurchased;
    }

    @Nullable
    public final Map<String, BundleBannerRawContent> getPurchased() {
        return this.purchased;
    }

    public int hashCode() {
        Map<String, BundleBannerRawContent> map = this.purchased;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, BundleBannerRawContent> map2 = this.notPurchased;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PurchasedBundleBannerRaw(purchased=" + this.purchased + ", notPurchased=" + this.notPurchased + ")";
    }
}
