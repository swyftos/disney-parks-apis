package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s1;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuCategory;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.FetchMenuResponse;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.MobileOrderMenuErrorModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.MobileOrderTutorialModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuRecyclerMapperUseCaseModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuSpecialEventHourRecyclerMapperUseCaseModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderMenuUseCases;
import com.disney.wdpro.opp.dine.mvvm.menu.presentation.tab.MenuTabModel;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.DinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ArrivalWindowExtensionKt;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002fgBK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\"\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020\u0016¢\u0006\u0004\b/\u0010%J\u0015\u00102\u001a\u00020\u00162\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0016¢\u0006\u0004\b4\u0010%J\u0017\u00106\u001a\u00020\u00162\b\u00105\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0016¢\u0006\u0004\b<\u0010%J\r\u0010=\u001a\u00020\u0016¢\u0006\u0004\b=\u0010%J\r\u0010>\u001a\u00020\u0016¢\u0006\u0004\b>\u0010%J\r\u0010?\u001a\u00020\u0016¢\u0006\u0004\b?\u0010%J\u0017\u0010@\u001a\u00020\u00162\b\u00105\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b@\u00107J\u0017\u0010A\u001a\u00020\u00162\b\u00105\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bA\u00107J!\u0010C\u001a\u00020\u00162\b\u0010B\u001a\u0004\u0018\u00010\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0016¢\u0006\u0004\bE\u0010%J\r\u0010F\u001a\u00020\u0016¢\u0006\u0004\bF\u0010%J\r\u0010G\u001a\u00020\u0016¢\u0006\u0004\bG\u0010%J\r\u0010H\u001a\u00020\u0016¢\u0006\u0004\bH\u0010%J+\u0010K\u001a\u00020\u00162\b\u0010I\u001a\u0004\u0018\u00010\u001b2\b\u00105\u001a\u0004\u0018\u00010\u001b2\b\u0010J\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010XR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u0002090[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020V0`8F¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020Y0`8F¢\u0006\u0006\u001a\u0004\bd\u0010b¨\u0006h"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuBaseViewModel;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;", "menuUseCases", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;Lyp/b;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/FetchMenuResponse;", "fetchMenuResponse", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFetchMenuResponse", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/FetchMenuResponse;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "errorModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "displayErrorMessage", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;Ljava/lang/String;)V", "tutorialHeaderTitle", "Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "tutorialInterstitialRecyclerModel", "showTutorial", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;)V", "refreshMenu", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", "trackActionMenuError", "(I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isContinueFromSpecialEvent", "startMenuWithRefreshCheck", "(Z)V", "onStartMenu", "onSpecialHourEventContinueCTAClick", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "specialEventHourRecyclerModel", "onSpecialHourEventSecondaryCTAClick", "(Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "onSeeAllCategoriesButtonClicked", "categoryName", "onCategoryGridClicked", "(Ljava/lang/String;)V", "productId", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "findProduct", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "analyticsTrackStateMenu", "onDinePlanBalanceClick", "onTabCategoryReveal", "onTabCategoryLeave", "onTabClicked", "onCategoryScrolledChanged", "subCategoryName", "onSubCategoryItemClick", "(Ljava/lang/String;Ljava/lang/String;)V", "startOrderFromTutorial", "navigateToMenu", "displayLoader", "hideLoader", "url", "categoryId", "recordCategoryIconLoadError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MobileOrderMenuUseCases;", "Lyp/b;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "menuMutableState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "menuMutableEvents", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "menuProducts", "Ljava/util/Set;", "passedSpecialEventHourCheckView", "Z", "Landroidx/lifecycle/m0;", "getMenuState", "()Landroidx/lifecycle/m0;", "menuState", "getMenuEvents", "menuEvents", "MobileOrderMenuState", "MobileOrderMenuEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMenuViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMenuViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,371:1\n1374#2:372\n1460#2,5:373\n295#2,2:378\n*S KotlinDebug\n*F\n+ 1 MobileOrderMenuViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel\n*L\n122#1:372\n122#1:373,5\n208#1:378,2\n*E\n"})
public final class MobileOrderMenuViewModel extends MobileOrderMenuBaseViewModel {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileOrderMenuEventRecorder eventRecorder;

    @NotNull
    private final r0<MobileOrderMenuEvent> menuMutableEvents;

    @NotNull
    private final r0<MobileOrderMenuState> menuMutableState;

    @NotNull
    private final Set<MenuProduct> menuProducts;

    @NotNull
    private final MobileOrderMenuUseCases menuUseCases;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;
    private boolean passedSpecialEventHourCheckView;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ShowTabs", "DisplayLoader", "OpenUrl", "ShowArrivalWindowTimesUpScreen", "NavigateToDinePlanBalance", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$NavigateToDinePlanBalance;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$OpenUrl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$ShowArrivalWindowTimesUpScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$ShowTabs;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderMenuEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayLoader extends MobileOrderMenuEvent {
            public static final int $stable = 0;
            private final boolean show;

            public DisplayLoader(boolean z) {
                super(null);
                this.show = z;
            }

            public final boolean getShow() {
                return this.show;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$NavigateToDinePlanBalance;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToDinePlanBalance extends MobileOrderMenuEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToDinePlanBalance INSTANCE = new NavigateToDinePlanBalance();

            private NavigateToDinePlanBalance() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$OpenUrl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "url", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OpenUrl extends MobileOrderMenuEvent {
            public static final int $stable = 0;

            @NotNull
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenUrl(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$ShowArrivalWindowTimesUpScreen;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "facilityName", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFacilityName", "()Ljava/lang/String;", "getErrorMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowArrivalWindowTimesUpScreen extends MobileOrderMenuEvent {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @Nullable
            private final String facilityName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowArrivalWindowTimesUpScreen(@Nullable String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "errorMessage");
                this.facilityName = str;
                this.errorMessage = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @Nullable
            public final String getFacilityName() {
                return this.facilityName;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent$ShowTabs;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuEvent;", "visible", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getVisible", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowTabs extends MobileOrderMenuEvent {
            public static final int $stable = 0;
            private final boolean visible;

            public ShowTabs(boolean z) {
                super(null);
                this.visible = z;
            }

            public final boolean getVisible() {
                return this.visible;
            }
        }

        public /* synthetic */ MobileOrderMenuEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderMenuEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ShowSpecialEventHour", "ShowMenu", "ShowTutorial", "DisplayErrorMessage", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$DisplayErrorMessage;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowSpecialEventHour;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowTutorial;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderMenuState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$DisplayErrorMessage;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "errorModel", "Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;Ljava/lang/String;)V", "getErrorModel", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuErrorRecyclerModel;", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayErrorMessage extends MobileOrderMenuState {
            public static final int $stable = 8;

            @NotNull
            private final MenuErrorRecyclerModel errorModel;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DisplayErrorMessage(@NotNull MenuErrorRecyclerModel menuErrorRecyclerModel, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(menuErrorRecyclerModel, "errorModel");
                Intrinsics.checkNotNullParameter(str, "header");
                this.errorModel = menuErrorRecyclerModel;
                this.header = str;
            }

            @NotNull
            public final MenuErrorRecyclerModel getErrorModel() {
                return this.errorModel;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowSpecialEventHour;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "facilityDetailRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "facilityPickUpTimeRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "menuSpecialEventHour", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "enableConfirmPanelForArrivalWindows", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;ZLjava/lang/String;)V", "getFacilityDetailRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityDetailRecyclerModel;", "getFacilityPickUpTimeRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeRecyclerModel;", "getMenuSpecialEventHour", "()Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "getEnableConfirmPanelForArrivalWindows", "()Z", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowSpecialEventHour extends MobileOrderMenuState {
            public static final int $stable = 8;
            private final boolean enableConfirmPanelForArrivalWindows;

            @Nullable
            private final FacilityDetailRecyclerModel facilityDetailRecyclerModel;

            @Nullable
            private final FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel;

            @NotNull
            private final String header;

            @Nullable
            private final SpecialEventHourRecyclerModel menuSpecialEventHour;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowSpecialEventHour(@Nullable FacilityDetailRecyclerModel facilityDetailRecyclerModel, @Nullable FacilityPickUpTimeRecyclerModel facilityPickUpTimeRecyclerModel, @Nullable SpecialEventHourRecyclerModel specialEventHourRecyclerModel, boolean z, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.facilityDetailRecyclerModel = facilityDetailRecyclerModel;
                this.facilityPickUpTimeRecyclerModel = facilityPickUpTimeRecyclerModel;
                this.menuSpecialEventHour = specialEventHourRecyclerModel;
                this.enableConfirmPanelForArrivalWindows = z;
                this.header = str;
            }

            public final boolean getEnableConfirmPanelForArrivalWindows() {
                return this.enableConfirmPanelForArrivalWindows;
            }

            @Nullable
            public final FacilityDetailRecyclerModel getFacilityDetailRecyclerModel() {
                return this.facilityDetailRecyclerModel;
            }

            @Nullable
            public final FacilityPickUpTimeRecyclerModel getFacilityPickUpTimeRecyclerModel() {
                return this.facilityPickUpTimeRecyclerModel;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            @Nullable
            public final SpecialEventHourRecyclerModel getMenuSpecialEventHour() {
                return this.menuSpecialEventHour;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowTutorial;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "tutorialHeaderTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "tutorialInterstitialRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;)V", "getTutorialHeaderTitle", "()Ljava/lang/String;", "getTutorialInterstitialRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/TutorialInterstitialRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowTutorial extends MobileOrderMenuState {
            public static final int $stable = 0;

            @NotNull
            private final String tutorialHeaderTitle;

            @Nullable
            private final TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowTutorial(@NotNull String str, @Nullable TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "tutorialHeaderTitle");
                this.tutorialHeaderTitle = str;
                this.tutorialInterstitialRecyclerModel = tutorialInterstitialRecyclerModel;
            }

            @NotNull
            public final String getTutorialHeaderTitle() {
                return this.tutorialHeaderTitle;
            }

            @Nullable
            public final TutorialInterstitialRecyclerModel getTutorialInterstitialRecyclerModel() {
                return this.tutorialInterstitialRecyclerModel;
            }
        }

        public /* synthetic */ MobileOrderMenuState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderMenuState() {
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState$ShowMenu;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/MobileOrderMenuViewModel$MobileOrderMenuState;", "menuRecyclerModelWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "menuTabModels", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/presentation/tab/MenuTabModel;", "displayAfterSpecialEventHour", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBannerRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "enableConfirmPanelForArrivalWindows", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;Ljava/util/List;ZLcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;ZLjava/lang/String;)V", "getMenuRecyclerModelWrapper", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuRecyclerModelWrapper;", "getMenuTabModels", "()Ljava/util/List;", "getDisplayAfterSpecialEventHour", "()Z", "getDinePlanBannerRecyclerModel", "()Lcom/disney/wdpro/opp/dine/ui/model/DinePlanBannerRecyclerModel;", "getEnableConfirmPanelForArrivalWindows", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowMenu extends MobileOrderMenuState {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel;
            private final boolean displayAfterSpecialEventHour;
            private final boolean enableConfirmPanelForArrivalWindows;

            @NotNull
            private final String header;

            @NotNull
            private final MenuRecyclerModelWrapper menuRecyclerModelWrapper;

            @Nullable
            private final List<MenuTabModel> menuTabModels;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowMenu(@NotNull MenuRecyclerModelWrapper menuRecyclerModelWrapper, @Nullable List<MenuTabModel> list, boolean z, @Nullable DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, boolean z2, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(menuRecyclerModelWrapper, "menuRecyclerModelWrapper");
                Intrinsics.checkNotNullParameter(str, "header");
                this.menuRecyclerModelWrapper = menuRecyclerModelWrapper;
                this.menuTabModels = list;
                this.displayAfterSpecialEventHour = z;
                this.dinePlanBannerRecyclerModel = dinePlanBannerRecyclerModel;
                this.enableConfirmPanelForArrivalWindows = z2;
                this.header = str;
            }

            @Nullable
            public final DinePlanBannerRecyclerModel getDinePlanBannerRecyclerModel() {
                return this.dinePlanBannerRecyclerModel;
            }

            public final boolean getDisplayAfterSpecialEventHour() {
                return this.displayAfterSpecialEventHour;
            }

            public final boolean getEnableConfirmPanelForArrivalWindows() {
                return this.enableConfirmPanelForArrivalWindows;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }

            @NotNull
            public final MenuRecyclerModelWrapper getMenuRecyclerModelWrapper() {
                return this.menuRecyclerModelWrapper;
            }

            @Nullable
            public final List<MenuTabModel> getMenuTabModels() {
                return this.menuTabModels;
            }

            public /* synthetic */ ShowMenu(MenuRecyclerModelWrapper menuRecyclerModelWrapper, List list, boolean z, DinePlanBannerRecyclerModel dinePlanBannerRecyclerModel, boolean z2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(menuRecyclerModelWrapper, list, (i & 4) != 0 ? false : z, dinePlanBannerRecyclerModel, z2, str);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuViewModel$refreshMenu$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuViewModel$refreshMenu$1", f = "MobileOrderMenuViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderMenuViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderMenuViewModel.this.displayLoader();
                MobileOrderMenuViewModel.this.menuProducts.clear();
                FetchMenuUseCase fetchMenuUseCase = MobileOrderMenuViewModel.this.menuUseCases.getFetchMenuUseCase();
                this.label = 1;
                obj = fetchMenuUseCase.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MobileOrderMenuViewModel.this.onFetchMenuResponse((FetchMenuResponse) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderMenuViewModel(@NotNull OppSession oppSession, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderMenuUseCases mobileOrderMenuUseCases, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar) {
        super(oppSession, oppAnalyticsHelper, mobileOrderMenuEventRecorder);
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderMenuEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderMenuUseCases, "menuUseCases");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.oppSession = oppSession;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppConfiguration = oppConfiguration;
        this.eventRecorder = mobileOrderMenuEventRecorder;
        this.copyProvider = mobileOrderCopyProvider;
        this.menuUseCases = mobileOrderMenuUseCases;
        this.dispatcherProvider = bVar;
        this.menuMutableState = new r0<>();
        this.menuMutableEvents = new com.disney.wdpro.commons.livedata.b();
        HashSet hashSetG = t2.g();
        Intrinsics.checkNotNullExpressionValue(hashSetG, "newHashSet(...)");
        this.menuProducts = hashSetG;
    }

    private final void displayErrorMessage(MenuErrorRecyclerModel errorModel, String header) {
        this.menuMutableState.postValue(new MobileOrderMenuState.DisplayErrorMessage(errorModel, header));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFetchMenuResponse(FetchMenuResponse fetchMenuResponse) {
        MobileOrderMenuErrorModel errorModel;
        if (fetchMenuResponse == null || !fetchMenuResponse.isSuccess()) {
            if (fetchMenuResponse == null || (errorModel = fetchMenuResponse.getErrorModel()) == null) {
                return;
            }
            displayErrorMessage(errorModel.getErrorModel(), errorModel.getHeader());
            return;
        }
        MobileOrderTutorialModel tutorialModel = fetchMenuResponse.getTutorialModel();
        if (tutorialModel != null) {
            showTutorial(tutorialModel.getHeader(), tutorialModel.getTutorialModel());
        } else {
            navigateToMenu();
        }
    }

    private final void showTutorial(String tutorialHeaderTitle, TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        r0<MobileOrderMenuState> r0Var = this.menuMutableState;
        if (tutorialHeaderTitle == null) {
            tutorialHeaderTitle = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        r0Var.postValue(new MobileOrderMenuState.ShowTutorial(tutorialHeaderTitle, tutorialInterstitialRecyclerModel));
    }

    public final void analyticsTrackStateMenu() {
        FacilityMenu facilityMenu;
        Facility facility = this.oppSession.getFacility();
        this.oppAnalyticsHelper.trackStateMenu(this.oppSession, (facility == null || (facilityMenu = facility.getFacilityMenu()) == null) ? 0 : facilityMenu.getNumberOfUnavailableProducts());
    }

    public final void displayLoader() {
        this.menuMutableEvents.postValue(new MobileOrderMenuEvent.DisplayLoader(true));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    @Nullable
    public MenuProduct findProduct(@NotNull String productId) {
        Object next;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Iterator<T> it = this.menuProducts.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (productId == ((MenuProduct) next).getId()) {
                return (MenuProduct) next;
            }
        }
        next = null;
        return (MenuProduct) next;
    }

    @NotNull
    public final m0<MobileOrderMenuEvent> getMenuEvents() {
        return this.menuMutableEvents;
    }

    @NotNull
    public final m0<MobileOrderMenuState> getMenuState() {
        return this.menuMutableState;
    }

    public final void hideLoader() {
        this.menuMutableEvents.postValue(new MobileOrderMenuEvent.DisplayLoader(false));
    }

    public final void navigateToMenu() {
        hideLoader();
        onStartMenu(false);
    }

    public final void onCategoryGridClicked(@Nullable String categoryName) {
        this.oppAnalyticsHelper.trackActionCategoryClicked(this.oppSession.getFacility(), categoryName);
    }

    public final void onCategoryScrolledChanged(@Nullable String categoryName) {
        this.oppAnalyticsHelper.trackActionCategoryScrolled(this.oppSession.getFacility(), categoryName);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public final void onDinePlanBalanceClick() {
        this.oppAnalyticsHelper.trackActionViewYourBalance("OPPMenu");
        this.menuMutableEvents.postValue(MobileOrderMenuEvent.NavigateToDinePlanBalance.INSTANCE);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public final void onSeeAllCategoriesButtonClicked() {
        this.oppAnalyticsHelper.trackActionSeeAllCategoriesButton(this.oppSession.getFacility());
    }

    public final void onSpecialHourEventContinueCTAClick() {
        this.passedSpecialEventHourCheckView = true;
        if ((!this.oppSession.getFeatureToggle().isATWEnabled() || !ArrivalWindowExtensionKt.isArrivalWindowExpiredOrValidOffer(this.oppSession.getArrivalWindow(), this.oppTimeFormatter)) && !this.oppConfiguration.getTimeUpScreenFeatureEnabled()) {
            this.oppAnalyticsHelper.trackActionSpecialEventContinue(this.oppSession);
            onStartMenu(true);
            return;
        }
        Facility facility = this.oppSession.getFacility();
        String name = facility != null ? facility.getName() : null;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        this.menuMutableEvents.postValue(new MobileOrderMenuEvent.ShowArrivalWindowTimesUpScreen(name, this.copyProvider.getTimeUpErrorMessage()));
    }

    public final void onSpecialHourEventSecondaryCTAClick(@NotNull SpecialEventHourRecyclerModel specialEventHourRecyclerModel) {
        Intrinsics.checkNotNullParameter(specialEventHourRecyclerModel, "specialEventHourRecyclerModel");
        this.oppAnalyticsHelper.trackActionSpecialEventCtaAction(this.oppSession, specialEventHourRecyclerModel.getEventName());
        String ctaUrl = specialEventHourRecyclerModel.getCtaUrl();
        if (ctaUrl != null) {
            this.menuMutableEvents.postValue(new MobileOrderMenuEvent.OpenUrl(ctaUrl));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public final void onStartMenu(boolean isContinueFromSpecialEvent) {
        MenuSpecialEventHourRecyclerMapperUseCaseModel menuSpecialEventHourRecyclerMapperUseCaseModelInvoke;
        Facility facility = this.oppSession.getFacility();
        FacilityMenu facilityMenu = facility != null ? facility.getFacilityMenu() : null;
        if (facilityMenu == null) {
            return;
        }
        if (!this.passedSpecialEventHourCheckView && (menuSpecialEventHourRecyclerMapperUseCaseModelInvoke = this.menuUseCases.getMenuForSpecialHourRecyclerModelMapperUseCase().invoke()) != null) {
            this.menuMutableState.postValue(new MobileOrderMenuState.ShowSpecialEventHour(RecyclerModelMapper.mapDomainFacilityToDetailRecyclerModel(facility), menuSpecialEventHourRecyclerMapperUseCaseModelInvoke.getFacilityPickUpTimeRecyclerModel(), menuSpecialEventHourRecyclerMapperUseCaseModelInvoke.getMenuSpecialEventHour(), menuSpecialEventHourRecyclerMapperUseCaseModelInvoke.getEnableConfirmPanelForArrivalWindows(), menuSpecialEventHourRecyclerMapperUseCaseModelInvoke.getHeader()));
            OppAnalyticsHelper oppAnalyticsHelper = this.oppAnalyticsHelper;
            OppSession oppSession = this.oppSession;
            SpecialEventHourRecyclerModel menuSpecialEventHour = menuSpecialEventHourRecyclerMapperUseCaseModelInvoke.getMenuSpecialEventHour();
            oppAnalyticsHelper.trackStateMenuSpecialEvent(oppSession, menuSpecialEventHour != null ? menuSpecialEventHour.getEventName() : null);
            return;
        }
        Set<MenuProduct> set = this.menuProducts;
        List<MenuCategory> menuCategories = facilityMenu.getMenuCategories();
        Intrinsics.checkNotNullExpressionValue(menuCategories, "getMenuCategories(...)");
        ArrayList arrayList = new ArrayList();
        for (MenuCategory menuCategory : menuCategories) {
            List productList = menuCategory != null ? menuCategory.getProductList() : null;
            if (productList == null) {
                productList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, productList);
        }
        set.addAll(arrayList);
        MenuRecyclerMapperUseCaseModel menuRecyclerMapperUseCaseModelInvoke = this.menuUseCases.getGetMenuUseCase().invoke(isContinueFromSpecialEvent);
        this.menuMutableState.postValue(new MobileOrderMenuState.ShowMenu(menuRecyclerMapperUseCaseModelInvoke.getMenuRecyclerModelWrapper(), menuRecyclerMapperUseCaseModelInvoke.getMenuTabModels(), isContinueFromSpecialEvent, menuRecyclerMapperUseCaseModelInvoke.getDinePlanBannerRecyclerModel(), menuRecyclerMapperUseCaseModelInvoke.getEnableConfirmPanelForArrivalWindows(), menuRecyclerMapperUseCaseModelInvoke.getHeader()));
        this.oppAnalyticsHelper.endTimeTrackingAction();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.presentation.MobileOrderMenuBaseViewModel
    public /* bridge */ /* synthetic */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }

    public final void onSubCategoryItemClick(@Nullable String subCategoryName, @Nullable String categoryName) {
        this.oppAnalyticsHelper.trackActionSubCategoryClicked(this.oppSession.getFacility(), subCategoryName, categoryName);
    }

    public final void onTabCategoryLeave() {
        this.menuMutableEvents.postValue(new MobileOrderMenuEvent.ShowTabs(false));
    }

    public final void onTabCategoryReveal() {
        this.menuMutableEvents.postValue(new MobileOrderMenuEvent.ShowTabs(true));
    }

    public final void onTabClicked(@Nullable String categoryName) {
        this.oppAnalyticsHelper.trackActionCategoryClicked(this.oppSession.getFacility(), categoryName);
    }

    public final void recordCategoryIconLoadError(@Nullable String url, @Nullable String categoryName, @Nullable String categoryId) {
        Facility facility = this.oppSession.getFacility();
        String id = facility != null ? facility.getId() : null;
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        this.eventRecorder.loadIcon(new MobileOrderMenuEventRecorder.LoadIconParams.Failure((hq.c) null, (hq.e) null, (MobileOrderMenuEventRecorder.ErrorType) null, categoryName, categoryId, url, id, 7, (DefaultConstructorMarker) null));
    }

    public final void refreshMenu() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public final void startMenuWithRefreshCheck(boolean isContinueFromSpecialEvent) {
        if (this.oppSession.getRefreshMenuInventory()) {
            refreshMenu();
        } else {
            onStartMenu(isContinueFromSpecialEvent);
        }
    }

    public final void startOrderFromTutorial() {
        hideLoader();
        this.menuUseCases.getFetchMenuUseCase().trackStartOrderFromTutorial();
        onStartMenu(false);
    }

    public final void trackActionMenuError(int errorType) {
        this.menuUseCases.getFetchMenuUseCase().trackActionMenuError(errorType);
    }
}
