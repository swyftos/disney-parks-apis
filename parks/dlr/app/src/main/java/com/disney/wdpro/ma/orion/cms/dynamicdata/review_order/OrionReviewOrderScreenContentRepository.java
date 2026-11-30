package com.disney.wdpro.ma.orion.cms.dynamicdata.review_order;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0010j\b\u0012\u0004\u0012\u00020\u0002`\u0011H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "dynamicDataDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "commonContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent;", "reviewContentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "getScreenContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewOrderScreenContentRepository implements OrionScreenContentRepository<OrionReviewOrderScreenContent> {

    @NotNull
    private final ModelMapper<CommonContent, OrionCommonContent> commonContentMapper;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> dynamicDataDao;

    @NotNull
    private final ModelMapper<ReviewOrder, OrionReviewOrderContent> reviewContentMapper;

    @Inject
    public OrionReviewOrderScreenContentRepository(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, @NotNull ModelMapper<CommonContent, OrionCommonContent> modelMapper, @NotNull ModelMapper<ReviewOrder, OrionReviewOrderContent> modelMapper2) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicDataDao");
        Intrinsics.checkNotNullParameter(modelMapper, "commonContentMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "reviewContentMapper");
        this.dynamicDataDao = magicAccessDynamicData;
        this.commonContentMapper = modelMapper;
        this.reviewContentMapper = modelMapper2;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository
    @NotNull
    public Result<OrionReviewOrderScreenContent> getScreenContent() {
        CommonContent common;
        ReviewOrder reviewOrder;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "common", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCMSDocument orionCMSDocument2 = (OrionCMSDocument) this.dynamicDataDao.getDocument();
        if (orionCMSDocument2 == null || (reviewOrder = orionCMSDocument2.getReviewOrder()) == null) {
            return new Result.Failure(new MagicAccessDocumentFieldsNotFoundException(this.dynamicDataDao.getDocumentId(), "reviewOrder", (String) null, 4, (DefaultConstructorMarker) null));
        }
        OrionCommonContent orionCommonContent = (OrionCommonContent) this.commonContentMapper.map(common);
        OrionReviewOrderContent orionReviewOrderContent = (OrionReviewOrderContent) this.reviewContentMapper.map(reviewOrder);
        Map mutableMap = MapsKt.toMutableMap(orionCommonContent.getYourParty().getState());
        mutableMap.put(OrionYourPartySection.INELIGIBLE_TO_BOOK_KEY, orionReviewOrderContent.getIneligibleToBookState());
        OrionYourPartySection orionYourPartySectionCopy$default = OrionYourPartySection.copy$default(orionCommonContent.getYourParty(), null, null, null, MapsKt.toMap(mutableMap), 7, null);
        TextWithAccessibility screenTitle = orionReviewOrderContent.getScreenTitle();
        TextWithAccessibility productType = orionReviewOrderContent.getProductType();
        String heightRequirementAccessibility = orionReviewOrderContent.getHeightRequirementAccessibility();
        String operationalDateToday = common.getOperationalDateToday();
        if (operationalDateToday == null) {
            operationalDateToday = "Today";
        }
        return new Result.Success(new OrionReviewOrderScreenContent(screenTitle, productType, heightRequirementAccessibility, operationalDateToday, orionReviewOrderContent.getTotalPriceAccessibility(), orionReviewOrderContent.getValidDateText(), orionReviewOrderContent.getPricePerGuestText(), orionReviewOrderContent.getArriveBetween(), orionReviewOrderContent.getFlexProductTypeText(), orionCommonContent.getExpeditedAccess().getProductGroupText(), orionReviewOrderContent.getIndividualLightningLaneProductTitle(), orionReviewOrderContent.getGeniePlusPurchaseProductTitle(), orionReviewOrderContent.getGeniePlusLightningLaneProductTitle(), orionCommonContent.getExpeditedAccess().getIncludedWithGeniePlus(), orionReviewOrderContent.getFlexBookingAfterPurchase(), orionReviewOrderContent.getImportantDetailsLink(), orionReviewOrderContent.getOfferTime(), orionCommonContent.getOtherPlans(), orionReviewOrderContent.getPartySectionTitle(), orionYourPartySectionCopy$default, orionReviewOrderContent.getLegalDisclaimer(), orionReviewOrderContent.getContinueButton(), orionReviewOrderContent.getOfferNotAvailableError(), orionReviewOrderContent.getFailedToLoadAnythingError(), orionReviewOrderContent.getSoldOutError(), orionReviewOrderContent.getErrorBanners(), orionReviewOrderContent.getIneligibleReasons()));
    }
}
