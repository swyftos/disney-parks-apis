package com.disney.wdpro.ma.das.ui.errors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository;
import com.disney.wdpro.ma.support.banner.BannerContent;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;", "errorMessagesContentRepository", "Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;", "partySelectionMessagesContentRepository", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "fallbackErrorMessage", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;)V", "Lcom/disney/wdpro/ma/support/banner/BannerContent;", "toBannerErrorContent", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;)Lcom/disney/wdpro/ma/support/banner/BannerContent;", "errorType", "getBannerContentForMessageType", "(Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;)Lcom/disney/wdpro/ma/support/banner/BannerContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessageContentRepository;", "Lcom/disney/wdpro/ma/das/ui/errors/party_selection/DasPartySelectionContentRepository;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorMessage;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasErrorBannerMsgsDataSource implements BannerMessagesDataSource<DasErrors> {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasErrorMessageContentRepository errorMessagesContentRepository;

    @NotNull
    private final DasErrorMessage fallbackErrorMessage;

    @NotNull
    private final DasPartySelectionContentRepository partySelectionMessagesContentRepository;

    @Inject
    public DasErrorBannerMsgsDataSource(@NotNull o oVar, @NotNull DasErrorMessageContentRepository dasErrorMessageContentRepository, @NotNull DasPartySelectionContentRepository dasPartySelectionContentRepository, @NotNull DasErrorMessage dasErrorMessage) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasErrorMessageContentRepository, "errorMessagesContentRepository");
        Intrinsics.checkNotNullParameter(dasPartySelectionContentRepository, "partySelectionMessagesContentRepository");
        Intrinsics.checkNotNullParameter(dasErrorMessage, "fallbackErrorMessage");
        this.crashHelper = oVar;
        this.errorMessagesContentRepository = dasErrorMessageContentRepository;
        this.partySelectionMessagesContentRepository = dasPartySelectionContentRepository;
        this.fallbackErrorMessage = dasErrorMessage;
    }

    private final BannerContent toBannerErrorContent(DasErrorMessage dasErrorMessage) {
        return new BannerContent(dasErrorMessage.getTitle(), dasErrorMessage.getMessage());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public BannerContent getBannerContentForMessageType(@NotNull DasErrors errorType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        try {
            if (errorType instanceof DasErrors.ReviewUnableToLoadSomeInformation) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getCreateDasBookingError());
            }
            if (errorType instanceof DasErrors.SingleExperienceAvailabilityFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getExperienceAvailabilityError());
            }
            if (errorType instanceof DasErrors.General) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getGeneralErrorMessage());
            }
            if (errorType instanceof DasErrors.CancelEntitlementsFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getCancelEntitlementsFailureError());
            }
            if (errorType instanceof DasErrors.PartySelectionErrors.EligibilityFailure) {
                return toBannerErrorContent(this.partySelectionMessagesContentRepository.getEligibilityFailureMessage());
            }
            if (errorType instanceof DasErrors.PartySelectionErrors.MaxPartyError) {
                return toBannerErrorContent(this.partySelectionMessagesContentRepository.getMaxPartyMessage(((DasErrors.PartySelectionErrors.MaxPartyError) errorType).getPartySize()));
            }
            if (errorType instanceof DasErrors.PartyRetrievalFailure) {
                return toBannerErrorContent(this.errorMessagesContentRepository.getFdsPartyRetrievalError());
            }
            throw new NoWhenBranchMatchedException();
        } catch (DasDocumentFieldsNotFoundException e) {
            this.crashHelper.recordHandledException(e);
            return toBannerErrorContent(this.fallbackErrorMessage);
        }
    }
}
