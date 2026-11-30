package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010)\u001a\u00020*H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "assets", "", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "genieIntro", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;", "common", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "selectGuest", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "eligibleExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent;", "reviewDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "orderConfirmed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "parkSelect", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent;", "legalDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieLegalDetailsV2RawContent;", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent;Ljava/util/Map;)V", "getGenieIntro", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent;", "getCommon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "getSelectGuest", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieSelectGuestV2RawContent;", "getEligibleExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent;", "getReviewDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "getOrderConfirmed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "getParkSelect", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent;", "getLegalDetails", "()Ljava/util/Map;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSGeniePlusV2Document extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final OrionGenieCommonV2RawContent common;

    @Nullable
    private final OrionGenieEligibleExperiencesV2RawContent eligibleExperiences;

    @Nullable
    private final OrionGenieIntroV2RawContent genieIntro;

    @Nullable
    private final Map<String, OrionGenieLegalDetailsV2RawContent> legalDetails;

    @Nullable
    private final OrionGenieOrderConfirmedV2RawContent orderConfirmed;

    @Nullable
    private final OrionGenieParkSelectV2RawContent parkSelect;

    @Nullable
    private final OrionGenieReviewDetailsV2RawContent reviewDetails;

    @Nullable
    private final OrionGenieSelectGuestV2RawContent selectGuest;

    public OrionCMSGeniePlusV2Document(@Nullable Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, @Nullable OrionGenieIntroV2RawContent orionGenieIntroV2RawContent, @Nullable OrionGenieCommonV2RawContent orionGenieCommonV2RawContent, @Nullable OrionGenieSelectGuestV2RawContent orionGenieSelectGuestV2RawContent, @Nullable OrionGenieEligibleExperiencesV2RawContent orionGenieEligibleExperiencesV2RawContent, @Nullable OrionGenieReviewDetailsV2RawContent orionGenieReviewDetailsV2RawContent, @Nullable OrionGenieOrderConfirmedV2RawContent orionGenieOrderConfirmedV2RawContent, @Nullable OrionGenieParkSelectV2RawContent orionGenieParkSelectV2RawContent, @Nullable Map<String, OrionGenieLegalDetailsV2RawContent> map2) {
        super(map, (Map) null, 2, (DefaultConstructorMarker) null);
        this.genieIntro = orionGenieIntroV2RawContent;
        this.common = orionGenieCommonV2RawContent;
        this.selectGuest = orionGenieSelectGuestV2RawContent;
        this.eligibleExperiences = orionGenieEligibleExperiencesV2RawContent;
        this.reviewDetails = orionGenieReviewDetailsV2RawContent;
        this.orderConfirmed = orionGenieOrderConfirmedV2RawContent;
        this.parkSelect = orionGenieParkSelectV2RawContent;
        this.legalDetails = map2;
    }

    @Nullable
    public final OrionGenieCommonV2RawContent getCommon() {
        return this.common;
    }

    @Nullable
    public final OrionGenieEligibleExperiencesV2RawContent getEligibleExperiences() {
        return this.eligibleExperiences;
    }

    @Nullable
    public final OrionGenieIntroV2RawContent getGenieIntro() {
        return this.genieIntro;
    }

    @Nullable
    public final Map<String, OrionGenieLegalDetailsV2RawContent> getLegalDetails() {
        return this.legalDetails;
    }

    @Nullable
    public final OrionGenieOrderConfirmedV2RawContent getOrderConfirmed() {
        return this.orderConfirmed;
    }

    @Nullable
    public final OrionGenieParkSelectV2RawContent getParkSelect() {
        return this.parkSelect;
    }

    @Nullable
    public final OrionGenieReviewDetailsV2RawContent getReviewDetails() {
        return this.reviewDetails;
    }

    @Nullable
    public final OrionGenieSelectGuestV2RawContent getSelectGuest() {
        return this.selectGuest;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
