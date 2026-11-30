package com.disney.wdpro.ma.orion.ui.errors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.banner.BannerContent;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "errorMessagesContentRepository", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "fallbackErrorMessage", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;)V", "Lcom/disney/wdpro/ma/support/banner/BannerContent;", "toBannerErrorContent", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;)Lcom/disney/wdpro/ma/support/banner/BannerContent;", "errorType", "getBannerContentForMessageType", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;)Lcom/disney/wdpro/ma/support/banner/BannerContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessageContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorMessage;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionErrorBannerMsgsDataSource implements BannerMessagesDataSource<OrionErrors> {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionErrorMessageContentRepository errorMessagesContentRepository;

    @NotNull
    private final OrionErrorMessage fallbackErrorMessage;

    @Inject
    public OrionErrorBannerMsgsDataSource(@NotNull o oVar, @NotNull OrionErrorMessageContentRepository orionErrorMessageContentRepository, @NotNull OrionErrorMessage orionErrorMessage) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionErrorMessageContentRepository, "errorMessagesContentRepository");
        Intrinsics.checkNotNullParameter(orionErrorMessage, "fallbackErrorMessage");
        this.crashHelper = oVar;
        this.errorMessagesContentRepository = orionErrorMessageContentRepository;
        this.fallbackErrorMessage = orionErrorMessage;
    }

    private final BannerContent toBannerErrorContent(OrionErrorMessage orionErrorMessage) {
        return new BannerContent(orionErrorMessage.getTitle(), orionErrorMessage.getMessage());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public BannerContent getBannerContentForMessageType(@NotNull OrionErrors errorType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        try {
            if (errorType instanceof OrionErrors.General) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getGeneralErrorContent());
            }
            if (errorType instanceof OrionErrors.PartyLimitReached) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getPartyLimitReachedError(((OrionErrors.PartyLimitReached) errorType).getPartySize()));
            }
            if (errorType instanceof OrionErrors.EligibilityRetrievalFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getEligibilityRetrievalFailureError());
            }
            if (Intrinsics.areEqual(errorType, OrionErrors.UnableToDisplay.INSTANCE)) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getPartySelectionUnableToDisplayError());
            }
            if (Intrinsics.areEqual(errorType, OrionErrors.OfferCreationFailure.INSTANCE)) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getGeneralErrorContent());
            }
            if (errorType instanceof OrionErrors.BasketCreationFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getBasketCreationError());
            }
            if (errorType instanceof OrionErrors.CancelEntitlementsFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getCancelEntitlementsFailureError());
            }
            throw new NoWhenBranchMatchedException();
        } catch (OrionDocumentFieldsNotFoundException e) {
            this.crashHelper.recordHandledException(e);
            return toBannerErrorContent(this.fallbackErrorMessage);
        }
    }
}
