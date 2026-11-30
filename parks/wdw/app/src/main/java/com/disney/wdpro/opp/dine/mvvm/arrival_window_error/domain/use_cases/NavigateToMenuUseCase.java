package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.repository.MobileOrderArrivalWindowErrorRepository;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation.MobileOrderRecommendArrivalWindowNavigator;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigator", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/repository/MobileOrderArrivalWindowErrorRepository;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", "invoke", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "listener", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase$Listener;", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigateToMenuUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderRecommendArrivalWindowNavigator navigator;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final MobileOrderArrivalWindowErrorRepository repository;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/NavigateToMenuUseCase$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onArrivalWindowExpired", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onNavigateToMenu", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onArrivalWindowExpired();

        void onNavigateToMenu();
    }

    @Inject
    public NavigateToMenuUseCase(@NotNull MobileOrderRecommendArrivalWindowNavigator mobileOrderRecommendArrivalWindowNavigator, @NotNull MobileOrderArrivalWindowErrorRepository mobileOrderArrivalWindowErrorRepository, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNavigator, "navigator");
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorRepository, "repository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        this.navigator = mobileOrderRecommendArrivalWindowNavigator;
        this.repository = mobileOrderArrivalWindowErrorRepository;
        this.oppTimeFormatter = oppTimeFormatter;
    }

    public final void invoke(@Nullable Listener listener) {
        ArrivalWindow arrivalWindow = this.repository.getArrivalWindow();
        if (arrivalWindow != null) {
            if (arrivalWindow.isArrivalWindowExpired(this.oppTimeFormatter)) {
                if (listener != null) {
                    listener.onArrivalWindowExpired();
                    return;
                }
                return;
            }
            ArrivalWindowErrorModel arrivalWindowErrorModel = this.repository.getArrivalWindowErrorModel();
            if (arrivalWindowErrorModel != null && arrivalWindowErrorModel.getHandleNavigation()) {
                MobileOrderRecommendArrivalWindowNavigator.toMenuScreen$default(this.navigator, this.repository.getArrivalWindowErrorModel(), false, false, 6, null);
            }
            if (listener != null) {
                listener.onNavigateToMenu();
            }
        }
    }
}
