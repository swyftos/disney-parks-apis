package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "llEntranceBanner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/LLEntranceBannerRaw;", "multiPass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/MultiPassRawContent;", "premier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PremierRawContent;", "cta", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/LLEntranceBannerRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/MultiPassRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PremierRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;)V", "getLlEntranceBanner", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/LLEntranceBannerRaw;", "getMultiPass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/MultiPassRawContent;", "getPremier", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/PremierRawContent;", "getCta", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/CtaBundleRaw;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSBundleBannerDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final CtaBundleRaw cta;

    @SerializedName("LL_ENTRANCE_BANNER")
    @Nullable
    private final LLEntranceBannerRaw llEntranceBanner;

    @Nullable
    private final MultiPassRawContent multiPass;

    @Nullable
    private final PremierRawContent premier;

    public OrionCMSBundleBannerDocument(@Nullable LLEntranceBannerRaw lLEntranceBannerRaw, @Nullable MultiPassRawContent multiPassRawContent, @Nullable PremierRawContent premierRawContent, @Nullable CtaBundleRaw ctaBundleRaw) {
        super((Map) null, (Map) null, 2, (DefaultConstructorMarker) null);
        this.llEntranceBanner = lLEntranceBannerRaw;
        this.multiPass = multiPassRawContent;
        this.premier = premierRawContent;
        this.cta = ctaBundleRaw;
    }

    @Nullable
    public final CtaBundleRaw getCta() {
        return this.cta;
    }

    @Nullable
    public final LLEntranceBannerRaw getLlEntranceBanner() {
        return this.llEntranceBanner;
    }

    @Nullable
    public final MultiPassRawContent getMultiPass() {
        return this.multiPass;
    }

    @Nullable
    public final PremierRawContent getPremier() {
        return this.premier;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
