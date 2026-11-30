package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.o;
import com.disney.wdpro.opp.dine.analytics.ArrivalWindowErrorAnalyticsManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity.ArrivalWindowErrorModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ArrivalWindowErrorModelsResult;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.MobileOrderArrivalWindowErrorUseCases;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.NavigateToMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.ThawRecommendedOfferUseCase;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowExpiredOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.components.MobileOrderRecommendArrivalWindowNewOfferModel;
import com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.navigation.MobileOrderRecommendArrivalWindowNavigator;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryHeaderDA;
import com.disney.wdpro.opp.dine.mvvm.restaurant.presentation.MobileOrderFinderDetailsActivity;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppCountDownTimer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 U2\u00020\u0001:\u0003VWUB;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001d\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0010¢\u0006\u0004\b#\u0010\u0012J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0012J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0012J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\u0012J\u0017\u0010'\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b'\u0010\u0016J\u0015\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000203068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR*\u0010E\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u0010F\u0012\u0004\bK\u0010\u0012\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010L\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bL\u0010@\u0012\u0004\bP\u0010\u0012\u001a\u0004\bM\u0010N\"\u0004\bO\u0010+R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020<0Q8F¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006X"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel;", "Landroidx/lifecycle/r1;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/MobileOrderArrivalWindowErrorUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/opp/dine/analytics/ArrivalWindowErrorAnalyticsManager;", "analyticsManager", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;", "navigator", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/MobileOrderArrivalWindowErrorUseCases;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/analytics/ArrivalWindowErrorAnalyticsManager;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showExpiredOfferScreen", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "alertMessage", "trackOnCancelAction", "(Ljava/lang/String;)V", "trackDismissAction", "navigateToFinderDetails", "onCancelNavigation", "showLoader", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "params", "init", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "model", "attemptToNavigateToMenu", "(Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;)V", "setHeaderText", "thawRecommendedOffer", "startHoldOfferTimer", "handleOnBackPressed", "handleOnCancel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dismissFlow", "handleDismissNavigation", "(Z)V", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/use_cases/MobileOrderArrivalWindowErrorUseCases;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/analytics/ArrivalWindowErrorAnalyticsManager;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/navigation/MobileOrderRecommendArrivalWindowNavigator;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lzm0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWState;", "_recommendAWState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "recommendAWState", "Lkotlinx/coroutines/flow/StateFlow;", "getRecommendAWState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "recommendAwEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "showErrorScreenMode", "Z", "parentClassName", "Ljava/lang/String;", "completionDeeplink", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "holdOfferTimer", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "getHoldOfferTimer", "()Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "setHoldOfferTimer", "(Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;)V", "getHoldOfferTimer$annotations", "navigateToMenu", "getNavigateToMenu", "()Z", "setNavigateToMenu", "getNavigateToMenu$annotations", "Landroidx/lifecycle/m0;", "getRecommendAwEvents", "()Landroidx/lifecycle/m0;", "recommendAwEvents", "Companion", "MobileOrderRecommendAWEvent", "MobileOrderRecommendAWState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,264:1\n230#2,5:265\n230#2,5:270\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel\n*L\n156#1:265,5\n243#1:270,5\n*E\n"})
public final class MobileOrderArrivalWindowErrorViewModel extends r1 {
    private static final long DEFAULT_DISMISS_HOST_ACTIVITY_DELAY = 1000;

    @NotNull
    private final d0<MobileOrderRecommendAWState> _recommendAWState;

    @NotNull
    private final ArrivalWindowErrorAnalyticsManager analyticsManager;

    @NotNull
    private String completionDeeplink;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @Nullable
    private OppCountDownTimer holdOfferTimer;

    @NotNull
    private final MobileOrderLiveConfigurations liveConfigurations;
    private boolean navigateToMenu;

    @NotNull
    private final MobileOrderRecommendArrivalWindowNavigator navigator;

    @NotNull
    private String parentClassName;

    @NotNull
    private final StateFlow<MobileOrderRecommendAWState> recommendAWState;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderRecommendAWEvent> recommendAwEventMutableLiveData;
    private boolean showErrorScreenMode;

    @NotNull
    private final MobileOrderArrivalWindowErrorUseCases useCases;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DEFAULT_DISMISS_HOST_ACTIVITY_DELAY", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "NavigateToMenu", "DismissHostActivity", "SetHeaderText", "NavigateOneStepBack", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$DismissHostActivity;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$NavigateOneStepBack;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$NavigateToMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$SetHeaderText;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderRecommendAWEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$DismissHostActivity;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "delay", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(J)V", "getDelay", "()J", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissHostActivity extends MobileOrderRecommendAWEvent {
            public static final int $stable = 0;
            private final long delay;

            public DismissHostActivity() {
                this(0L, 1, null);
            }

            public final long getDelay() {
                return this.delay;
            }

            public DismissHostActivity(long j) {
                super(null);
                this.delay = j;
            }

            public /* synthetic */ DismissHostActivity(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? 0L : j);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$NavigateOneStepBack;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateOneStepBack extends MobileOrderRecommendAWEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateOneStepBack INSTANCE = new NavigateOneStepBack();

            private NavigateOneStepBack() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$NavigateToMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToMenu extends MobileOrderRecommendAWEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToMenu INSTANCE = new NavigateToMenu();

            private NavigateToMenu() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent$SetHeaderText;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWEvent;", "headerText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SetHeaderText extends MobileOrderRecommendAWEvent {
            public static final int $stable = 0;

            @NotNull
            private final String headerText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetHeaderText(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "headerText");
                this.headerText = str;
            }

            @NotNull
            public final String getHeaderText() {
                return this.headerText;
            }
        }

        public /* synthetic */ MobileOrderRecommendAWEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderRecommendAWEvent() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006'"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "loading", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "locationBanner", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "newOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "expiredOfferModel", "<init>", "(ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;)V", "component1", "()Z", "component2", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "component3", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "component4", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "copy", "(ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;)Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$MobileOrderRecommendAWState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLoading", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", "getLocationBanner", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowNewOfferModel;", "getNewOfferModel", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/components/MobileOrderRecommendArrivalWindowExpiredOfferModel;", "getExpiredOfferModel", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderRecommendAWState {
        public static final int $stable = n.$stable;

        @Nullable
        private final MobileOrderRecommendArrivalWindowExpiredOfferModel expiredOfferModel;
        private final boolean loading;

        @NotNull
        private final n locationBanner;

        @Nullable
        private final MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel;

        public MobileOrderRecommendAWState() {
            this(false, null, null, null, 15, null);
        }

        public static /* synthetic */ MobileOrderRecommendAWState copy$default(MobileOrderRecommendAWState mobileOrderRecommendAWState, boolean z, n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, int i, Object obj) {
            if ((i & 1) != 0) {
                z = mobileOrderRecommendAWState.loading;
            }
            if ((i & 2) != 0) {
                nVar = mobileOrderRecommendAWState.locationBanner;
            }
            if ((i & 4) != 0) {
                mobileOrderRecommendArrivalWindowNewOfferModel = mobileOrderRecommendAWState.newOfferModel;
            }
            if ((i & 8) != 0) {
                mobileOrderRecommendArrivalWindowExpiredOfferModel = mobileOrderRecommendAWState.expiredOfferModel;
            }
            return mobileOrderRecommendAWState.copy(z, nVar, mobileOrderRecommendArrivalWindowNewOfferModel, mobileOrderRecommendArrivalWindowExpiredOfferModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final n getLocationBanner() {
            return this.locationBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MobileOrderRecommendArrivalWindowNewOfferModel getNewOfferModel() {
            return this.newOfferModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MobileOrderRecommendArrivalWindowExpiredOfferModel getExpiredOfferModel() {
            return this.expiredOfferModel;
        }

        @NotNull
        public final MobileOrderRecommendAWState copy(boolean loading, @NotNull n locationBanner, @Nullable MobileOrderRecommendArrivalWindowNewOfferModel newOfferModel, @Nullable MobileOrderRecommendArrivalWindowExpiredOfferModel expiredOfferModel) {
            Intrinsics.checkNotNullParameter(locationBanner, "locationBanner");
            return new MobileOrderRecommendAWState(loading, locationBanner, newOfferModel, expiredOfferModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderRecommendAWState)) {
                return false;
            }
            MobileOrderRecommendAWState mobileOrderRecommendAWState = (MobileOrderRecommendAWState) other;
            return this.loading == mobileOrderRecommendAWState.loading && Intrinsics.areEqual(this.locationBanner, mobileOrderRecommendAWState.locationBanner) && Intrinsics.areEqual(this.newOfferModel, mobileOrderRecommendAWState.newOfferModel) && Intrinsics.areEqual(this.expiredOfferModel, mobileOrderRecommendAWState.expiredOfferModel);
        }

        @Nullable
        public final MobileOrderRecommendArrivalWindowExpiredOfferModel getExpiredOfferModel() {
            return this.expiredOfferModel;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final n getLocationBanner() {
            return this.locationBanner;
        }

        @Nullable
        public final MobileOrderRecommendArrivalWindowNewOfferModel getNewOfferModel() {
            return this.newOfferModel;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.loading) * 31) + this.locationBanner.hashCode()) * 31;
            MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel = this.newOfferModel;
            int iHashCode2 = (iHashCode + (mobileOrderRecommendArrivalWindowNewOfferModel == null ? 0 : mobileOrderRecommendArrivalWindowNewOfferModel.hashCode())) * 31;
            MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel = this.expiredOfferModel;
            return iHashCode2 + (mobileOrderRecommendArrivalWindowExpiredOfferModel != null ? mobileOrderRecommendArrivalWindowExpiredOfferModel.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MobileOrderRecommendAWState(loading=" + this.loading + ", locationBanner=" + this.locationBanner + ", newOfferModel=" + this.newOfferModel + ", expiredOfferModel=" + this.expiredOfferModel + ")";
        }

        public MobileOrderRecommendAWState(boolean z, @NotNull n nVar, @Nullable MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, @Nullable MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel) {
            Intrinsics.checkNotNullParameter(nVar, "locationBanner");
            this.loading = z;
            this.locationBanner = nVar;
            this.newOfferModel = mobileOrderRecommendArrivalWindowNewOfferModel;
            this.expiredOfferModel = mobileOrderRecommendArrivalWindowExpiredOfferModel;
        }

        public /* synthetic */ MobileOrderRecommendAWState(boolean z, n nVar, MobileOrderRecommendArrivalWindowNewOfferModel mobileOrderRecommendArrivalWindowNewOfferModel, MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? new n((String) null, (String) null, (String) null, false, (o) null, 31, (DefaultConstructorMarker) null) : nVar, (i & 4) != 0 ? null : mobileOrderRecommendArrivalWindowNewOfferModel, (i & 8) != 0 ? null : mobileOrderRecommendArrivalWindowExpiredOfferModel);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel$init$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel$init$1", f = "MobileOrderArrivalWindowErrorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMobileOrderArrivalWindowErrorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$init$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,264:1\n230#2,5:265\n230#2,5:270\n*S KotlinDebug\n*F\n+ 1 MobileOrderArrivalWindowErrorViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/arrival_window_error/presentation/MobileOrderArrivalWindowErrorViewModel$init$1\n*L\n81#1:265,5\n96#1:270,5\n*E\n"})
    static final class C00061 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrivalWindowErrorModel $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00061(ArrivalWindowErrorModel arrivalWindowErrorModel, Continuation<? super C00061> continuation) {
            super(2, continuation);
            this.$params = arrivalWindowErrorModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderArrivalWindowErrorViewModel.this.new C00061(this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderArrivalWindowErrorViewModel mobileOrderArrivalWindowErrorViewModel = MobileOrderArrivalWindowErrorViewModel.this;
            ArrivalWindowErrorModel arrivalWindowErrorModel = this.$params;
            mobileOrderArrivalWindowErrorViewModel.showErrorScreenMode = arrivalWindowErrorModel != null && arrivalWindowErrorModel.getFreezeArrivalWindowErrorMode();
            MobileOrderArrivalWindowErrorViewModel mobileOrderArrivalWindowErrorViewModel2 = MobileOrderArrivalWindowErrorViewModel.this;
            ArrivalWindowErrorModel arrivalWindowErrorModel2 = this.$params;
            String parentClassName = arrivalWindowErrorModel2 != null ? arrivalWindowErrorModel2.getParentClassName() : null;
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (parentClassName == null) {
                parentClassName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            mobileOrderArrivalWindowErrorViewModel2.parentClassName = parentClassName;
            MobileOrderArrivalWindowErrorViewModel mobileOrderArrivalWindowErrorViewModel3 = MobileOrderArrivalWindowErrorViewModel.this;
            ArrivalWindowErrorModel arrivalWindowErrorModel3 = this.$params;
            String completionDeepLink = arrivalWindowErrorModel3 != null ? arrivalWindowErrorModel3.getCompletionDeepLink() : null;
            if (completionDeepLink != null) {
                str = completionDeepLink;
            }
            mobileOrderArrivalWindowErrorViewModel3.completionDeeplink = str;
            MobileOrderArrivalWindowErrorViewModel.this.showLoader();
            MobileOrderArrivalWindowErrorViewModel.this.useCases.getInitComponentsUseCase().invoke(this.$params);
            n locationBanner = MobileOrderArrivalWindowErrorViewModel.this.useCases.getBuildFacilityHeaderUseCase().getLocationBanner(true);
            if (MobileOrderArrivalWindowErrorViewModel.this.showErrorScreenMode) {
                MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = MobileOrderArrivalWindowErrorViewModel.this.useCases.getBuildArrivalWindowErrorModelsUseCase().buildExpiredOfferModel();
                ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager = MobileOrderArrivalWindowErrorViewModel.this.analyticsManager;
                ArrivalWindowErrorModel arrivalWindowErrorModel4 = this.$params;
                ArrivalWindowErrorAnalyticsManager.trackState$default(arrivalWindowErrorAnalyticsManager, arrivalWindowErrorModel4 != null ? arrivalWindowErrorModel4.getFinderItem() : null, (MobileOrderRecommendArrivalWindowNewOfferModel) null, mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel, 2, (Object) null);
                d0 d0Var = MobileOrderArrivalWindowErrorViewModel.this._recommendAWState;
                do {
                    value2 = d0Var.getValue();
                } while (!d0Var.b(value2, ((MobileOrderRecommendAWState) value2).copy(false, locationBanner, null, mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel)));
            } else {
                ArrivalWindowErrorModelsResult arrivalWindowErrorModelsResultInvoke = MobileOrderArrivalWindowErrorViewModel.this.useCases.getBuildArrivalWindowErrorModelsUseCase().invoke();
                ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager2 = MobileOrderArrivalWindowErrorViewModel.this.analyticsManager;
                ArrivalWindowErrorModel arrivalWindowErrorModel5 = this.$params;
                arrivalWindowErrorAnalyticsManager2.trackState(arrivalWindowErrorModel5 != null ? arrivalWindowErrorModel5.getFinderItem() : null, arrivalWindowErrorModelsResultInvoke.getNewOfferModel(), arrivalWindowErrorModelsResultInvoke.getExpiredOfferModel());
                d0 d0Var2 = MobileOrderArrivalWindowErrorViewModel.this._recommendAWState;
                do {
                    value = d0Var2.getValue();
                } while (!d0Var2.b(value, ((MobileOrderRecommendAWState) value).copy(false, locationBanner, arrivalWindowErrorModelsResultInvoke.getNewOfferModel(), arrivalWindowErrorModelsResultInvoke.getExpiredOfferModel())));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel$thawRecommendedOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel$thawRecommendedOffer$1", f = "MobileOrderArrivalWindowErrorViewModel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00081(Continuation<? super C00081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderArrivalWindowErrorViewModel.this.new C00081(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ThawRecommendedOfferUseCase thawRecommendedOfferUseCase = MobileOrderArrivalWindowErrorViewModel.this.useCases.getThawRecommendedOfferUseCase();
                this.label = 1;
                if (thawRecommendedOfferUseCase.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderArrivalWindowErrorViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull MobileOrderArrivalWindowErrorUseCases mobileOrderArrivalWindowErrorUseCases, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager, @NotNull MobileOrderRecommendArrivalWindowNavigator mobileOrderRecommendArrivalWindowNavigator, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowErrorUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(arrivalWindowErrorAnalyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(mobileOrderRecommendArrivalWindowNavigator, "navigator");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.dispatcherProvider = bVar;
        this.useCases = mobileOrderArrivalWindowErrorUseCases;
        this.liveConfigurations = mobileOrderLiveConfigurations;
        this.analyticsManager = arrivalWindowErrorAnalyticsManager;
        this.navigator = mobileOrderRecommendArrivalWindowNavigator;
        this.copyProvider = mobileOrderCopyProvider;
        d0<MobileOrderRecommendAWState> d0VarA = s0.a(new MobileOrderRecommendAWState(false, null, null, null, 15, null));
        this._recommendAWState = d0VarA;
        this.recommendAWState = k.c(d0VarA);
        this.recommendAwEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.parentClassName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.completionDeeplink = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    public static /* synthetic */ void getHoldOfferTimer$annotations() {
    }

    public static /* synthetic */ void getNavigateToMenu$annotations() {
    }

    private final void navigateToFinderDetails() {
        x finderItem = this.useCases.getAnalyticsDataProviderUseCase().getFinderItem();
        String id = finderItem != null ? finderItem.getId() : null;
        if (id == null || StringsKt.isBlank(id)) {
            return;
        }
        thawRecommendedOffer();
        this.navigator.toFinderDetailPage(id, this.completionDeeplink);
    }

    private final void onCancelNavigation() {
        if (Intrinsics.areEqual(this.parentClassName, MobileOrderFinderDetailsActivity.class.getSimpleName())) {
            this.recommendAwEventMutableLiveData.setValue(MobileOrderRecommendAWEvent.NavigateOneStepBack.INSTANCE);
        } else {
            navigateToFinderDetails();
            this.recommendAwEventMutableLiveData.setValue(new MobileOrderRecommendAWEvent.DismissHostActivity(DEFAULT_DISMISS_HOST_ACTIVITY_DELAY));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showExpiredOfferScreen() {
        Object value;
        MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModel;
        MobileOrderRecommendArrivalWindowExpiredOfferModel mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = this.useCases.getBuildArrivalWindowErrorModelsUseCase().buildExpiredOfferModel();
        ArrivalWindowErrorAnalyticsManager.trackState$default(this.analyticsManager, this.useCases.getAnalyticsDataProviderUseCase().getFinderItem(), (MobileOrderRecommendArrivalWindowNewOfferModel) null, mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel, 2, (Object) null);
        d0<MobileOrderRecommendAWState> d0Var = this._recommendAWState;
        do {
            value = d0Var.getValue();
            mobileOrderRecommendArrivalWindowExpiredOfferModel = mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel;
            mobileOrderRecommendArrivalWindowExpiredOfferModelBuildExpiredOfferModel = mobileOrderRecommendArrivalWindowExpiredOfferModel;
        } while (!d0Var.b(value, MobileOrderRecommendAWState.copy$default((MobileOrderRecommendAWState) value, false, null, null, mobileOrderRecommendArrivalWindowExpiredOfferModel, 3, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoader() {
        Object value;
        d0<MobileOrderRecommendAWState> d0Var = this._recommendAWState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, MobileOrderRecommendAWState.copy$default((MobileOrderRecommendAWState) value, true, null, null, null, 14, null)));
    }

    private final void trackDismissAction() {
        this.analyticsManager.trackDismissAction(this.useCases.getAnalyticsDataProviderUseCase().getFinderItem());
    }

    private final void trackOnCancelAction(String alertMessage) {
        this.analyticsManager.trackMakeANewSelectionAction(this.useCases.getAnalyticsDataProviderUseCase().getFinderItem(), alertMessage);
    }

    public final void attemptToNavigateToMenu(@Nullable MobileOrderRecommendArrivalWindowNewOfferModel model) {
        ArrivalWindowErrorAnalyticsManager arrivalWindowErrorAnalyticsManager = this.analyticsManager;
        x finderItem = this.useCases.getAnalyticsDataProviderUseCase().getFinderItem();
        String newOffer = model != null ? model.getNewOffer() : null;
        if (newOffer == null) {
            newOffer = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        arrivalWindowErrorAnalyticsManager.trackSelectThisTimeAction(newOffer, finderItem);
        OppCountDownTimer oppCountDownTimer = this.holdOfferTimer;
        if (oppCountDownTimer == null || oppCountDownTimer.isCancelled()) {
            showExpiredOfferScreen();
            return;
        }
        OppCountDownTimer oppCountDownTimer2 = this.holdOfferTimer;
        if (oppCountDownTimer2 != null) {
            oppCountDownTimer2.cancelTimer();
        }
        this.useCases.getNavigateToMenuUseCase().invoke(new NavigateToMenuUseCase.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel.attemptToNavigateToMenu.1
            @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.NavigateToMenuUseCase.Listener
            public void onArrivalWindowExpired() {
                MobileOrderArrivalWindowErrorViewModel.this.showExpiredOfferScreen();
            }

            @Override // com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.use_cases.NavigateToMenuUseCase.Listener
            public void onNavigateToMenu() {
                MobileOrderArrivalWindowErrorViewModel.this.setNavigateToMenu(true);
                MobileOrderArrivalWindowErrorViewModel.this.recommendAwEventMutableLiveData.setValue(MobileOrderRecommendAWEvent.NavigateToMenu.INSTANCE);
            }
        });
    }

    @Nullable
    public final OppCountDownTimer getHoldOfferTimer() {
        return this.holdOfferTimer;
    }

    public final boolean getNavigateToMenu() {
        return this.navigateToMenu;
    }

    @NotNull
    public final StateFlow<MobileOrderRecommendAWState> getRecommendAWState() {
        return this.recommendAWState;
    }

    @NotNull
    public final m0<MobileOrderRecommendAWEvent> getRecommendAwEvents() {
        return this.recommendAwEventMutableLiveData;
    }

    public final void handleDismissNavigation(boolean dismissFlow) {
        trackDismissAction();
        thawRecommendedOffer();
        if (((MobileOrderRecommendAWState) this._recommendAWState.getValue()).getExpiredOfferModel() != null) {
            onCancelNavigation();
        } else if (!dismissFlow) {
            this.recommendAwEventMutableLiveData.setValue(MobileOrderRecommendAWEvent.NavigateOneStepBack.INSTANCE);
        } else {
            this.recommendAwEventMutableLiveData.setValue(new MobileOrderRecommendAWEvent.DismissHostActivity(0L, 1, null));
        }
    }

    public final void handleOnBackPressed() {
        if (((MobileOrderRecommendAWState) this._recommendAWState.getValue()).getExpiredOfferModel() != null) {
            onCancelNavigation();
        } else {
            this.recommendAwEventMutableLiveData.setValue(MobileOrderRecommendAWEvent.NavigateOneStepBack.INSTANCE);
        }
    }

    public final void handleOnCancel(@Nullable String alertMessage) {
        trackOnCancelAction(alertMessage);
        thawRecommendedOffer();
        onCancelNavigation();
    }

    public final void init(@Nullable ArrivalWindowErrorModel params) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00061(params, null), 2, (Object) null);
    }

    public final void setHeaderText() {
        this.recommendAwEventMutableLiveData.setValue(new MobileOrderRecommendAWEvent.SetHeaderText(this.copyProvider.getMenuHeader()));
    }

    public final void setHoldOfferTimer(@Nullable OppCountDownTimer oppCountDownTimer) {
        this.holdOfferTimer = oppCountDownTimer;
    }

    public final void setNavigateToMenu(boolean z) {
        this.navigateToMenu = z;
    }

    public final void startHoldOfferTimer() {
        OppCountDownTimer oppCountDownTimer = new OppCountDownTimer(this.liveConfigurations.getRecommendedArrivalWindowTtl() * MenuCategoryHeaderDA.VIEW_TYPE, new OppCountDownTimer.Listener() { // from class: com.disney.wdpro.opp.dine.mvvm.arrival_window_error.presentation.MobileOrderArrivalWindowErrorViewModel.startHoldOfferTimer.1
            public void onTimerOver() {
            }
        });
        this.holdOfferTimer = oppCountDownTimer;
        oppCountDownTimer.start();
    }

    public final void thawRecommendedOffer() {
        if (this.navigateToMenu) {
            return;
        }
        i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new C00081(null), 2, (Object) null);
    }
}
