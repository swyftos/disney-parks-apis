package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModelKt;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.Offer;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferModel;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\f\u001a\u00020\rH\u0086\u0002J$\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/BuildArrivalWindowErrorModelsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/ArrivalWindowErrorModelsResult;", "buildNewOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "offer", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "expiredStartTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "expiredEndTime", "formatArrivalWindowTime", "timeStamp", "buildExpiredOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildArrivalWindowErrorModelsUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final MobileOrderArrivalWindowErrorRepository repository;

    @Inject
    public BuildArrivalWindowErrorModelsUseCase(@NotNull MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorRepository, "repository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        this.repository = mobileOrderArrivalWindowErrorRepository;
        this.oppTimeFormatter = oppTimeFormatter;
        this.copyProvider = mobileOrderCopyProvider;
        this.liveConfigurations = mobileOrderLiveConfigurations;
    }

    private final MobileOrderRecommendArrivalWindowNewOfferModel buildNewOfferModel(Offer offer, String expiredStartTime, String expiredEndTime) {
        String recommendedArrivalWindowTitle = this.copyProvider.getRecommendedArrivalWindowTitle();
        String strRecommendedArrivalWindowSubtitle = this.copyProvider.recommendedArrivalWindowSubtitle(formatArrivalWindowTime(expiredStartTime), formatArrivalWindowTime(expiredEndTime));
        MobileOrderCopyProvider mobileOrderCopyProvider = this.copyProvider;
        String startTime = offer != null ? offer.getStartTime() : null;
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (startTime == null) {
            startTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String arrivalWindowTime = formatArrivalWindowTime(startTime);
        String endTime = offer != null ? offer.getEndTime() : null;
        if (endTime != null) {
            str = endTime;
        }
        return new MobileOrderRecommendArrivalWindowNewOfferModel(recommendedArrivalWindowTitle, strRecommendedArrivalWindowSubtitle, mobileOrderCopyProvider.recommendArrivalWindowFormat(arrivalWindowTime, formatArrivalWindowTime(str)), this.copyProvider.getRecommendArrivalWindowFooterTitle(), this.copyProvider.getRecommendedArrivalWindowPrimaryCta(), this.copyProvider.getRecommendedArrivalWindowSecondaryCta(), this.liveConfigurations.getRecommendArrivalWindowFooterAnimationDelay());
    }

    private final String formatArrivalWindowTime(String timeStamp) {
        OppTimeFormatter oppTimeFormatter = this.oppTimeFormatter;
        String date = oppTimeFormatter.formatDate(timeStamp, oppTimeFormatter.getFullDateTimeFormatterForDestination(), this.oppTimeFormatter.getShortTimeFormatterBasedOnSystemSettingsDestination());
        Intrinsics.checkNotNullExpressionValue(date, "formatDate(...)");
        return date;
    }

    @NotNull
    public final MobileOrderRecommendArrivalWindowExpiredOfferModel buildExpiredOfferModel() {
        return new MobileOrderRecommendArrivalWindowExpiredOfferModel(this.copyProvider.getUnavailableArrivalWindowTitle(), this.copyProvider.getUnavailableArrivalWindowSubTitle(), this.copyProvider.getUnavailableArrivalWindowPrimaryCta());
    }

    @NotNull
    public final ArrivalWindowErrorModelsResult invoke() {
        MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel;
        Offer recommendedOffer = this.repository.getRecommendedOffer();
        Offer expiredOffer = this.repository.getExpiredOffer();
        MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModelBuildNewOfferModel = null;
        if (ArrivalWindowErrorModelKt.validData(recommendedOffer) && ArrivalWindowErrorModelKt.validData(expiredOffer)) {
            String startTime = expiredOffer != null ? expiredOffer.getStartTime() : null;
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (startTime == null) {
                startTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            String endTime = expiredOffer != null ? expiredOffer.getEndTime() : null;
            if (endTime != null) {
                str = endTime;
            }
            mobileOrderRecommendArrivalWindowNewOfferModelBuildNewOfferModel = buildNewOfferModel(recommendedOffer, startTime, str);
            mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = null;
        } else {
            mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = buildExpiredOfferModel();
        }
        if (mobileOrderRecommendArrivalWindowNewOfferModelBuildNewOfferModel == null && mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel == null) {
            mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = buildExpiredOfferModel();
        }
        return new ArrivalWindowErrorModelsResult(mobileOrderRecommendArrivalWindowNewOfferModelBuildNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel);
    }
}
