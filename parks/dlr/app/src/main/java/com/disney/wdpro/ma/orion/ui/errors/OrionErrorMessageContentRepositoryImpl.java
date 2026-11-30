package com.disney.wdpro.ma.orion.ui.errors;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CancelParty;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PartySelection;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "documentDao", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "getGeneralErrorContent", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "getPartyLimitReachedError", "partySize", "", "getEligibilityRetrievalFailureError", "getBasketCreationError", "getPartySelectionUnableToDisplayError", "getCancelEntitlementsFailureError", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionErrorMessageContentRepositoryImpl implements OrionErrorMessageContentRepository {
    public static final int $stable = 8;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> documentDao;

    @Inject
    public OrionErrorMessageContentRepositoryImpl(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "documentDao");
        this.documentDao = magicAccessDynamicData;
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getBasketCreationError() throws OrionDocumentFieldsNotFoundException {
        ReviewOrder reviewOrder;
        ReviewOrder.ErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (reviewOrder = orionCMSDocument.getReviewOrder()) == null || (errorBanners = reviewOrder.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new OrionErrorMessage(errorBanners.getUnableToLoadSomeInformationBannerTitle(), errorBanners.getUnableToLoadSomeInformationBannerMessage());
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getCancelEntitlementsFailureError() throws OrionDocumentFieldsNotFoundException {
        CancelParty cancelParty;
        CancelParty.ErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (cancelParty = orionCMSDocument.getCancelParty()) == null || (errorBanners = cancelParty.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new OrionErrorMessage(errorBanners.getCancelFailureTitle(), errorBanners.getCancelFailureMessage());
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getEligibilityRetrievalFailureError() throws OrionDocumentFieldsNotFoundException {
        PartySelection selectGuest;
        PartySelection.ErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (selectGuest = orionCMSDocument.getSelectGuest()) == null || (errorBanners = selectGuest.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new OrionErrorMessage(errorBanners.getEligibilityFailureTitle(), errorBanners.getEligibilityFailureMessage());
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getGeneralErrorContent() throws OrionDocumentFieldsNotFoundException {
        CommonContent common;
        CommonContent.CommonErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (errorBanners = common.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new OrionErrorMessage(errorBanners.getLoadingScreenErrorTitle(), errorBanners.getLoadingScreenErrorMessage());
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getPartyLimitReachedError(int partySize) throws OrionDocumentFieldsNotFoundException {
        PartySelection selectGuest;
        PartySelection.ErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (selectGuest = orionCMSDocument.getSelectGuest()) == null || (errorBanners = selectGuest.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        String maxPartySelectedMessage = errorBanners.getMaxPartySelectedMessage();
        return new OrionErrorMessage(null, maxPartySelectedMessage != null ? StringsKt.replace$default(maxPartySelectedMessage, "{max}", String.valueOf(partySize), false, 4, (Object) null) : null);
    }

    @Override // com.disney.wdpro.ma.orion.ui.errors.OrionErrorMessageContentRepository
    @NotNull
    public OrionErrorMessage getPartySelectionUnableToDisplayError() throws OrionDocumentFieldsNotFoundException {
        PartySelection selectGuest;
        PartySelection.ErrorBanners errorBanners;
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.documentDao.getDocument();
        if (orionCMSDocument == null || (selectGuest = orionCMSDocument.getSelectGuest()) == null || (errorBanners = selectGuest.getErrorBanners()) == null) {
            throw new OrionDocumentFieldsNotFoundException(this.documentDao.getDocumentId(), "<init>", null, 4, null);
        }
        return new OrionErrorMessage(errorBanners.getUnableToDisplayMessage(), errorBanners.getUnableToDisplayMessage());
    }
}
