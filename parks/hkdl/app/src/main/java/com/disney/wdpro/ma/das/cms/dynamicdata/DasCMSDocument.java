package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u00106\u001a\u000207H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", "", "name", "assets", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "common", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "primaryGuest", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "selectGuest", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "jam", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "review", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "legalDetails", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "cancelParty", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "finder", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "details", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;", "experienceTypes", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;)V", "getVersion", "()Ljava/lang/String;", "getName", "getCommon", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "getSelectGuest", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "getJam", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "getReview", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "getLegalDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "getCancelParty", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "getFinder", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "getDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;", "getExperienceTypes", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasCMSDocument extends MAAssetDocument implements MagicAccessDocumentValidation {
    private final CancelParty cancelParty;
    private final CommonContent common;
    private final DetailsContent details;
    private final ExperienceTypesContent experienceTypes;
    private final FdsFinder finder;
    private final JamDocument jam;
    private final RawLegalDetailsContent legalDetails;
    private final String name;
    private final PrimaryGuest primaryGuest;
    private final Review review;
    private final SelectGuest selectGuest;
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasCMSDocument(String str, String str2, Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, CommonContent commonContent, PrimaryGuest primaryGuest, SelectGuest selectGuest, JamDocument jamDocument, Review review, RawLegalDetailsContent rawLegalDetailsContent, CancelParty cancelParty, FdsFinder fdsFinder, DetailsContent detailsContent, ExperienceTypesContent experienceTypesContent) {
        super(map, null, 2, null);
        Intrinsics.checkNotNullParameter(fdsFinder, "finder");
        this.version = str;
        this.name = str2;
        this.common = commonContent;
        this.primaryGuest = primaryGuest;
        this.selectGuest = selectGuest;
        this.jam = jamDocument;
        this.review = review;
        this.legalDetails = rawLegalDetailsContent;
        this.cancelParty = cancelParty;
        this.finder = fdsFinder;
        this.details = detailsContent;
        this.experienceTypes = experienceTypesContent;
    }

    public final CancelParty getCancelParty() {
        return this.cancelParty;
    }

    public final CommonContent getCommon() {
        return this.common;
    }

    public final DetailsContent getDetails() {
        return this.details;
    }

    public final ExperienceTypesContent getExperienceTypes() {
        return this.experienceTypes;
    }

    public final FdsFinder getFinder() {
        return this.finder;
    }

    public final JamDocument getJam() {
        return this.jam;
    }

    public final RawLegalDetailsContent getLegalDetails() {
        return this.legalDetails;
    }

    public final String getName() {
        return this.name;
    }

    public final PrimaryGuest getPrimaryGuest() {
        return this.primaryGuest;
    }

    public final Review getReview() {
        return this.review;
    }

    public final SelectGuest getSelectGuest() {
        return this.selectGuest;
    }

    public final String getVersion() {
        return this.version;
    }

    public MagicAccessDocumentValidation.ValidationResult isValid() {
        SelectGuest selectGuest = this.selectGuest;
        if ((selectGuest != null ? selectGuest.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("selectGuest");
        }
        JamDocument jamDocument = this.jam;
        if ((jamDocument != null ? jamDocument.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("jam");
        }
        Review review = this.review;
        if ((review != null ? review.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("review");
        }
        RawLegalDetailsContent rawLegalDetailsContent = this.legalDetails;
        return (rawLegalDetailsContent != null ? rawLegalDetailsContent.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed ? new MagicAccessDocumentValidation.ValidationResult.Failed("legalDetails") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
