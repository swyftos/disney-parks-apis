package com.disney.wdpro.ma.detail.ui.errors;

import com.disney.wdpro.ma.support.banner.BannerContent;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\f\u0010\n\u001a\u00020\b*\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "errorMessagesContentRepository", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessageContentRepository;)V", "getBannerContentForMessageType", "Lcom/disney/wdpro/ma/support/banner/BannerContent;", "errorType", "toBannerErrorContent", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorMessage;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsErrorBannerMsgsDataSource implements BannerMessagesDataSource<MADetailsErrors> {

    @NotNull
    private final MADetailsErrorMessageContentRepository errorMessagesContentRepository;

    @Inject
    public MADetailsErrorBannerMsgsDataSource(@NotNull MADetailsErrorMessageContentRepository mADetailsErrorMessageContentRepository) {
        Intrinsics.checkNotNullParameter(mADetailsErrorMessageContentRepository, "errorMessagesContentRepository");
        this.errorMessagesContentRepository = mADetailsErrorMessageContentRepository;
    }

    private final BannerContent toBannerErrorContent(MADetailsErrorMessage mADetailsErrorMessage) {
        return new BannerContent(mADetailsErrorMessage.getTitle(), mADetailsErrorMessage.getMessage());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public BannerContent getBannerContentForMessageType(@NotNull MADetailsErrors errorType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        if (errorType instanceof MADetailsErrors.General) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getGeneralErrorContent());
        }
        if (errorType instanceof MADetailsErrors.CancelEntitlementsFailure) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getCancelEntitlementsFailureErrorContent());
        }
        if (errorType instanceof MADetailsErrors.EntitlementsRetrievalFailure) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getEntitlementDetailsFailureErrorContent());
        }
        if (errorType instanceof MADetailsErrors.EntitlementDataOutOfDateFailure) {
            return toBannerErrorContent(this.errorMessagesContentRepository.getEntitlementInformationOutOfDateErrorContent());
        }
        throw new NoWhenBranchMatchedException();
    }
}
