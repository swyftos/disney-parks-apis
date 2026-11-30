package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u00106\u001a\u000207H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "name", "assets", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "common", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "primaryGuest", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "selectGuest", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "jam", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "review", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "legalDetails", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "cancelParty", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "finder", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "details", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;", "experienceTypes", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;)V", "getVersion", "()Ljava/lang/String;", "getName", "getCommon", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "getSelectGuest", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/SelectGuest;", "getJam", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/JamDocument;", "getReview", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "getLegalDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/RawLegalDetailsContent;", "getCancelParty", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "getFinder", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsFinder;", "getDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;", "getExperienceTypes", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/ExperienceTypesContent;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasCMSDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final CancelParty cancelParty;

    @Nullable
    private final CommonContent common;

    @Nullable
    private final DetailsContent details;

    @Nullable
    private final ExperienceTypesContent experienceTypes;

    @NotNull
    private final FdsFinder finder;

    @Nullable
    private final JamDocument jam;

    @Nullable
    private final RawLegalDetailsContent legalDetails;

    @Nullable
    private final String name;

    @Nullable
    private final PrimaryGuest primaryGuest;

    @Nullable
    private final Review review;

    @Nullable
    private final SelectGuest selectGuest;

    @Nullable
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasCMSDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, @Nullable CommonContent commonContent, @Nullable PrimaryGuest primaryGuest, @Nullable SelectGuest selectGuest, @Nullable JamDocument jamDocument, @Nullable Review review, @Nullable RawLegalDetailsContent rawLegalDetailsContent, @Nullable CancelParty cancelParty, @NotNull FdsFinder fdsFinder, @Nullable DetailsContent detailsContent, @Nullable ExperienceTypesContent experienceTypesContent) {
        super(map, (Map) null, 2, (DefaultConstructorMarker) null);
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

    @Nullable
    public final CancelParty getCancelParty() {
        return this.cancelParty;
    }

    @Nullable
    public final CommonContent getCommon() {
        return this.common;
    }

    @Nullable
    public final DetailsContent getDetails() {
        return this.details;
    }

    @Nullable
    public final ExperienceTypesContent getExperienceTypes() {
        return this.experienceTypes;
    }

    @NotNull
    public final FdsFinder getFinder() {
        return this.finder;
    }

    @Nullable
    public final JamDocument getJam() {
        return this.jam;
    }

    @Nullable
    public final RawLegalDetailsContent getLegalDetails() {
        return this.legalDetails;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final PrimaryGuest getPrimaryGuest() {
        return this.primaryGuest;
    }

    @Nullable
    public final Review getReview() {
        return this.review;
    }

    @Nullable
    public final SelectGuest getSelectGuest() {
        return this.selectGuest;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @NotNull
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
