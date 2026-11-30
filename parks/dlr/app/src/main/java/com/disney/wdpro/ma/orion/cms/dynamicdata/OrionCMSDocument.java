package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.raw.HubContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.raw.TipBoardContent;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B½\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0007\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010&\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\b\u0010)\u001a\u0004\u0018\u00010*\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\b\u0010-\u001a\u0004\u0018\u00010.\u0012\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000200\u0018\u00010\u0007\u0012\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u00102\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J\b\u0010b\u001a\u00020cH\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u001f\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0007¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 \u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bO\u0010LR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0013\u0010+\u001a\u0004\u0018\u00010,¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R\u0013\u0010-\u001a\u0004\u0018\u00010.¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u001f\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000200\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b^\u0010LR\u001f\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b_\u0010LR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "version", "", "name", "assets", "", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocument$MACouchbaseAsset;", "common", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "orionLanding", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "selectGuest", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "landingIntro", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "jam", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;", "selectTime", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "reviewOrder", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "paymentConfirmed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "bookingConfirmed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "legalDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$LegalDetails;", "tipBoard", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "parksThemeConfig", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ParksThemeConfig;", "genieIntro", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument;", "cancelParty", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty;", "oneClickPurchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "paymentFullScreenLoader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "oneClickPurchaseTermsAndConditions", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;", "pamAddPayment", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "mods", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyRawContent;", "planTypes", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PlanType;", "externalLinks", "selectPricingSegment", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegments;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyRawContent;Ljava/util/Map;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegments;)V", "getVersion", "()Ljava/lang/String;", "getName", "getCommon", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "getOrionLanding", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/hub/raw/HubContent;", "getSelectGuest", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PartySelection;", "getLandingIntro", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro;", "getJam", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;", "getSelectTime", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/SelectTime;", "getReviewOrder", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "getPaymentConfirmed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "getBookingConfirmed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "getLegalDetails", "()Ljava/util/Map;", "getTipBoard", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/raw/TipBoardContent;", "getParksThemeConfig", "getGenieIntro", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument;", "getCancelParty", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty;", "getOneClickPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "getPaymentFullScreenLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentFullScreenLoader;", "getOneClickPurchaseTermsAndConditions", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchaseTermsAndConditionsRaw;", "getPamAddPayment", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PamAddPaymentRaw;", "getMods", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionModifyRawContent;", "getPlanTypes", "getExternalLinks", "getSelectPricingSegment", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PricingSegments;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSDocument extends MAAssetDocument implements MagicAccessDocumentValidation {

    @Nullable
    private final BookingConfirmed bookingConfirmed;

    @Nullable
    private final CancelParty cancelParty;

    @Nullable
    private final CommonContent common;

    @Nullable
    private final Map<String, String> externalLinks;

    @Nullable
    private final GenieIntroDocument genieIntro;

    @Nullable
    private final OrionJamDocument jam;

    @Nullable
    private final OrionLandingIntro landingIntro;

    @NotNull
    private final Map<String, ReviewOrder.LegalDetails> legalDetails;

    @Nullable
    private final OrionModifyRawContent mods;

    @Nullable
    private final String name;

    @Nullable
    private final OneClickPurchase oneClickPurchase;

    @Nullable
    private final OneClickPurchaseTermsAndConditionsRaw oneClickPurchaseTermsAndConditions;

    @Nullable
    private final HubContent orionLanding;

    @Nullable
    private final PamAddPaymentRaw pamAddPayment;

    @Nullable
    private final Map<String, ParksThemeConfig> parksThemeConfig;

    @Nullable
    private final PaymentConfirmed paymentConfirmed;

    @Nullable
    private final PaymentFullScreenLoader paymentFullScreenLoader;

    @Nullable
    private final Map<String, PlanType> planTypes;

    @Nullable
    private final ReviewOrder reviewOrder;

    @Nullable
    private final PartySelection selectGuest;

    @Nullable
    private final PricingSegments selectPricingSegment;

    @Nullable
    private final SelectTime selectTime;

    @Nullable
    private final TipBoardContent tipBoard;

    @Nullable
    private final String version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionCMSDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, ? extends MAAssetDocument.MACouchbaseAsset> map, @Nullable CommonContent commonContent, @Nullable HubContent hubContent, @Nullable PartySelection partySelection, @Nullable OrionLandingIntro orionLandingIntro, @Nullable OrionJamDocument orionJamDocument, @Nullable SelectTime selectTime, @Nullable ReviewOrder reviewOrder, @Nullable PaymentConfirmed paymentConfirmed, @Nullable BookingConfirmed bookingConfirmed, @NotNull Map<String, ReviewOrder.LegalDetails> map2, @Nullable TipBoardContent tipBoardContent, @Nullable Map<String, ParksThemeConfig> map3, @Nullable GenieIntroDocument genieIntroDocument, @Nullable CancelParty cancelParty, @Nullable OneClickPurchase oneClickPurchase, @Nullable PaymentFullScreenLoader paymentFullScreenLoader, @Nullable OneClickPurchaseTermsAndConditionsRaw oneClickPurchaseTermsAndConditionsRaw, @Nullable PamAddPaymentRaw pamAddPaymentRaw, @Nullable OrionModifyRawContent orionModifyRawContent, @Nullable Map<String, PlanType> map4, @Nullable Map<String, String> map5, @Nullable PricingSegments pricingSegments) {
        super(map, (Map) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(map2, "legalDetails");
        this.version = str;
        this.name = str2;
        this.common = commonContent;
        this.orionLanding = hubContent;
        this.selectGuest = partySelection;
        this.landingIntro = orionLandingIntro;
        this.jam = orionJamDocument;
        this.selectTime = selectTime;
        this.reviewOrder = reviewOrder;
        this.paymentConfirmed = paymentConfirmed;
        this.bookingConfirmed = bookingConfirmed;
        this.legalDetails = map2;
        this.tipBoard = tipBoardContent;
        this.parksThemeConfig = map3;
        this.genieIntro = genieIntroDocument;
        this.cancelParty = cancelParty;
        this.oneClickPurchase = oneClickPurchase;
        this.paymentFullScreenLoader = paymentFullScreenLoader;
        this.oneClickPurchaseTermsAndConditions = oneClickPurchaseTermsAndConditionsRaw;
        this.pamAddPayment = pamAddPaymentRaw;
        this.mods = orionModifyRawContent;
        this.planTypes = map4;
        this.externalLinks = map5;
        this.selectPricingSegment = pricingSegments;
    }

    @Nullable
    public final BookingConfirmed getBookingConfirmed() {
        return this.bookingConfirmed;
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
    public final Map<String, String> getExternalLinks() {
        return this.externalLinks;
    }

    @Nullable
    public final GenieIntroDocument getGenieIntro() {
        return this.genieIntro;
    }

    @Nullable
    public final OrionJamDocument getJam() {
        return this.jam;
    }

    @Nullable
    public final OrionLandingIntro getLandingIntro() {
        return this.landingIntro;
    }

    @NotNull
    public final Map<String, ReviewOrder.LegalDetails> getLegalDetails() {
        return this.legalDetails;
    }

    @Nullable
    public final OrionModifyRawContent getMods() {
        return this.mods;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final OneClickPurchase getOneClickPurchase() {
        return this.oneClickPurchase;
    }

    @Nullable
    public final OneClickPurchaseTermsAndConditionsRaw getOneClickPurchaseTermsAndConditions() {
        return this.oneClickPurchaseTermsAndConditions;
    }

    @Nullable
    public final HubContent getOrionLanding() {
        return this.orionLanding;
    }

    @Nullable
    public final PamAddPaymentRaw getPamAddPayment() {
        return this.pamAddPayment;
    }

    @Nullable
    public final Map<String, ParksThemeConfig> getParksThemeConfig() {
        return this.parksThemeConfig;
    }

    @Nullable
    public final PaymentConfirmed getPaymentConfirmed() {
        return this.paymentConfirmed;
    }

    @Nullable
    public final PaymentFullScreenLoader getPaymentFullScreenLoader() {
        return this.paymentFullScreenLoader;
    }

    @Nullable
    public final Map<String, PlanType> getPlanTypes() {
        return this.planTypes;
    }

    @Nullable
    public final ReviewOrder getReviewOrder() {
        return this.reviewOrder;
    }

    @Nullable
    public final PartySelection getSelectGuest() {
        return this.selectGuest;
    }

    @Nullable
    public final PricingSegments getSelectPricingSegment() {
        return this.selectPricingSegment;
    }

    @Nullable
    public final SelectTime getSelectTime() {
        return this.selectTime;
    }

    @Nullable
    public final TipBoardContent getTipBoard() {
        return this.tipBoard;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        OrionLandingIntro orionLandingIntro = this.landingIntro;
        if ((orionLandingIntro != null ? orionLandingIntro.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("landingIntro");
        }
        OrionJamDocument orionJamDocument = this.jam;
        if ((orionJamDocument != null ? orionJamDocument.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("jam");
        }
        if (this.legalDetails.isEmpty()) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("legalDetails");
        }
        TipBoardContent tipBoardContent = this.tipBoard;
        return (tipBoardContent != null ? tipBoardContent.isValid() : null) instanceof MagicAccessDocumentValidation.ValidationResult.Failed ? new MagicAccessDocumentValidation.ValidationResult.Failed("legalDisclaimer") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
