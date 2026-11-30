package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0006\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "purchased", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2PurchasedRaw;", "notPurchased", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionGeniePurchasedV2BannerRawContent;", "commonMappedKeys", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2PurchasedRaw;Ljava/util/Map;Ljava/util/Map;)V", "getPurchased", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2PurchasedRaw;", "getNotPurchased", "()Ljava/util/Map;", "getCommonMappedKeys", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSBannerGeniePlusV2Document extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final Map<String, String> commonMappedKeys;

    @SerializedName("NOT_PURCHASED")
    @Nullable
    private final Map<String, OrionGeniePurchasedV2BannerRawContent> notPurchased;

    @SerializedName("PURCHASED")
    @Nullable
    private final OrionCMSBannerGeniePlusV2PurchasedRaw purchased;

    public OrionCMSBannerGeniePlusV2Document(@Nullable OrionCMSBannerGeniePlusV2PurchasedRaw orionCMSBannerGeniePlusV2PurchasedRaw, @Nullable Map<String, OrionGeniePurchasedV2BannerRawContent> map, @Nullable Map<String, String> map2) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        this.purchased = orionCMSBannerGeniePlusV2PurchasedRaw;
        this.notPurchased = map;
        this.commonMappedKeys = map2;
    }

    @Nullable
    public final Map<String, String> getCommonMappedKeys() {
        return this.commonMappedKeys;
    }

    @Nullable
    public final Map<String, OrionGeniePurchasedV2BannerRawContent> getNotPurchased() {
        return this.notPurchased;
    }

    @Nullable
    public final OrionCMSBannerGeniePlusV2PurchasedRaw getPurchased() {
        return this.purchased;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
