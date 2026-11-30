package com.disney.wdpro.ma.detail.ui.errors;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSErrorBanners;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0010\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016R\u0018\u0010\u0002\u001a\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepositoryImpl;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "errorBanners", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;", "getErrorBanners", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;", "getGeneralErrorContent", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessage;", "getCancelEntitlementsFailureErrorContent", "getEntitlementDetailsFailureErrorContent", "getEntitlementInformationOutOfDateErrorContent", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsErrorMessageContentRepositoryImpl implements MADetailsErrorMessageContentRepository {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Inject
    public MADetailsErrorMessageContentRepositoryImpl(@NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.dynamicData = magicAccessDynamicData;
    }

    private final MADetailCMSErrorBanners getErrorBanners() {
        MADetailCMSCommon common;
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        if (mADetailCMSDocument == null || (common = mADetailCMSDocument.getCommon()) == null) {
            return null;
        }
        return common.getErrorBanners();
    }

    @Override // com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorMessageContentRepository
    @NotNull
    public MADetailsErrorMessage getCancelEntitlementsFailureErrorContent() {
        String cancelErrorTitle;
        String cancelErrorMessage;
        MADetailCMSErrorBanners errorBanners = getErrorBanners();
        if (errorBanners == null || (cancelErrorTitle = errorBanners.getCancelErrorTitle()) == null) {
            cancelErrorTitle = "Something went wrong";
        }
        MADetailCMSErrorBanners errorBanners2 = getErrorBanners();
        if (errorBanners2 == null || (cancelErrorMessage = errorBanners2.getCancelErrorMessage()) == null) {
            cancelErrorMessage = "Unable to Cancel.  Please try again.";
        }
        return new MADetailsErrorMessage(cancelErrorTitle, cancelErrorMessage);
    }

    @Override // com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorMessageContentRepository
    @NotNull
    public MADetailsErrorMessage getEntitlementDetailsFailureErrorContent() {
        String detailsErrorTitle;
        String detailsErrorMessage;
        MADetailCMSErrorBanners errorBanners = getErrorBanners();
        if (errorBanners == null || (detailsErrorTitle = errorBanners.getDetailsErrorTitle()) == null) {
            detailsErrorTitle = "Something Went Wrong";
        }
        MADetailCMSErrorBanners errorBanners2 = getErrorBanners();
        if (errorBanners2 == null || (detailsErrorMessage = errorBanners2.getDetailsErrorMessage()) == null) {
            detailsErrorMessage = "We're having trouble loading this screen.";
        }
        return new MADetailsErrorMessage(detailsErrorTitle, detailsErrorMessage);
    }

    @Override // com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorMessageContentRepository
    @NotNull
    public MADetailsErrorMessage getEntitlementInformationOutOfDateErrorContent() {
        String outOfDateErrorTitle;
        String outOfDateErrorMessage;
        MADetailCMSErrorBanners errorBanners = getErrorBanners();
        if (errorBanners == null || (outOfDateErrorTitle = errorBanners.getOutOfDateErrorTitle()) == null) {
            outOfDateErrorTitle = "Something Went Wrong";
        }
        MADetailCMSErrorBanners errorBanners2 = getErrorBanners();
        if (errorBanners2 == null || (outOfDateErrorMessage = errorBanners2.getOutOfDateErrorMessage()) == null) {
            outOfDateErrorMessage = "The information is out of date. Please update it.";
        }
        return new MADetailsErrorMessage(outOfDateErrorTitle, outOfDateErrorMessage);
    }

    @Override // com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorMessageContentRepository
    @NotNull
    public MADetailsErrorMessage getGeneralErrorContent() {
        String loadingScreenErrorTitle;
        String loadingScreenErrorMessage;
        MADetailCMSErrorBanners errorBanners = getErrorBanners();
        if (errorBanners == null || (loadingScreenErrorTitle = errorBanners.getLoadingScreenErrorTitle()) == null) {
            loadingScreenErrorTitle = "Something went wrong";
        }
        MADetailCMSErrorBanners errorBanners2 = getErrorBanners();
        if (errorBanners2 == null || (loadingScreenErrorMessage = errorBanners2.getLoadingScreenErrorMessage()) == null) {
            loadingScreenErrorMessage = "Unable to load information. Please try again.";
        }
        return new MADetailsErrorMessage(loadingScreenErrorTitle, loadingScreenErrorMessage);
    }
}
