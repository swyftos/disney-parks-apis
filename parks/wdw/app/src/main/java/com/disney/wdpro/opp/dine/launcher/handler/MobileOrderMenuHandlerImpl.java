package com.disney.wdpro.opp.dine.launcher.handler;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.g0;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.service.manager.ArrivalWindowManager;
import com.disney.wdpro.opp.dine.service.manager.MobileOrderManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.util.AuthenticationUtils;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020$H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u00100\u001a\u00020$2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J)\u00100\u001a\u00020$2\u0006\u0010/\u001a\u00020.2\u0010\u00104\u001a\f\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u000102H\u0002¢\u0006\u0004\b0\u00105J\u0017\u00106\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020$H\u0016¢\u0006\u0004\b9\u0010,J\u000f\u0010:\u001a\u00020$H\u0016¢\u0006\u0004\b:\u0010,JG\u0010C\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\u0010<\u001a\u0006\u0012\u0002\b\u00030;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010B\u001a\u00020=H\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020$2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020$H\u0016¢\u0006\u0004\bM\u0010,J\u0017\u0010N\u001a\u00020$2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\bN\u00101J\u0017\u0010O\u001a\u00020$2\u0006\u0010O\u001a\u00020=H\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020$2\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\bQ\u0010*J\u0017\u0010S\u001a\u00020$2\u0006\u0010(\u001a\u00020RH\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020$2\u0006\u0010(\u001a\u00020UH\u0007¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010_R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010`R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010aR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010bR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010cR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010dR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010eR\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010fR\u001a\u0010<\u001a\u0006\u0012\u0002\b\u00030;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010gR\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010hR\u0016\u0010i\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010hR\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010jR\u0016\u0010B\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010hR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010kR\u0016\u0010O\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010hR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006o"}, d2 = {"Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandlerImpl;", "Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/service/manager/ArrivalWindowManager;", "arrivalWindowManager", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "menuEventRecorderWrapper", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "oppCrashHelper", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager;", "mobileOrderManager", "Lcom/disney/wdpro/opp/dine/service/manager/VnManager;", "vnManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/service/manager/ArrivalWindowManager;Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager;Lcom/disney/wdpro/opp/dine/service/manager/VnManager;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;)V", "", "facilityId", "appendPreviewToFacilityId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "facility", "", "onMenuFetchedSuccess", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;)V", "Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager$FacilityMenuEvent;", "event", "onMenuFetchedError", "(Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager$FacilityMenuEvent;)V", "displayOrdersNotAvailableAndThaw", "()V", "thawSelectedArrivalWindow", "", "errorType", "displayErrorAndTrackState", "(I)V", "", "Lcom/disney/wdpro/httpclient/g0$a;", "menuGatingErrors", "(ILjava/util/List;)V", "getErrorMessage", "(I)Ljava/lang/String;", "getErrorCtaName", "registerForBusEvent", "unregisterForBusEvent", "Ljava/lang/Class;", "parentClass", "", "isQrCode", "isDeeplink", "Lgp/x;", "finderItem", "isArrivalWindowOfferIdAvailable", "init", "(Ljava/lang/String;Ljava/lang/Class;ZZLgp/x;Z)V", "getFacilityId", "()Ljava/lang/String;", "getFinderItem", "()Lgp/x;", "Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;", "actions", "fetchMenu", "(Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;)V", "startOrderFromTutorial", "trackActionMenuError", "isShowingNotAvailableTime", "(Z)V", "onMenuFetched", "Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager$DinePlanEvent;", "onDinePlanInfoFetched", "(Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager$DinePlanEvent;)V", "Lcom/disney/wdpro/opp/dine/service/manager/VnManager$FetchFacilityEvent;", "onFacilityDataFetched", "(Lcom/disney/wdpro/opp/dine/service/manager/VnManager$FetchFacilityEvent;)V", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/service/manager/ArrivalWindowManager;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/service/manager/MobileOrderManager;", "Lcom/disney/wdpro/opp/dine/service/manager/VnManager;", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandler$Listener;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "Ljava/lang/Class;", "Z", "isDeepLink", "Lgp/x;", "Ljava/lang/String;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "stickyEventListener", "Lcom/disney/wdpro/sticky/StickyEventListener;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderMenuHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMenuHandlerImpl.kt\ncom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandlerImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,397:1\n37#2,2:398\n*S KotlinDebug\n*F\n+ 1 MobileOrderMenuHandlerImpl.kt\ncom/disney/wdpro/opp/dine/launcher/handler/MobileOrderMenuHandlerImpl\n*L\n174#1:398,2\n*E\n"})
public final class MobileOrderMenuHandlerImpl implements MobileOrderMenuHandler {
    public static final int $stable = 8;

    @Nullable
    private MobileOrderMenuHandler.Listener actions;

    @NotNull
    private final ArrivalWindowManager arrivalWindowManager;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final StickyEventBus bus;

    @Nullable
    private Facility facility;

    @Nullable
    private String facilityId;

    @Nullable
    private x finderItem;
    private boolean isArrivalWindowOfferIdAvailable;
    private boolean isDeepLink;
    private boolean isQrCode;
    private boolean isShowingNotAvailableTime;

    @NotNull
    private final MenuEventRecorderWrapper menuEventRecorderWrapper;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final MobileOrderManager mobileOrderManager;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppCrashHelper oppCrashHelper;

    @NotNull
    private final OppDataStorageManager oppDataStorageManager;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;
    private Class<?> parentClass;

    @NotNull
    private final StickyEventListener stickyEventListener;

    @NotNull
    private final VnManager vnManager;

    @Inject
    public MobileOrderMenuHandlerImpl(@NotNull OppSession oppSession, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull ArrivalWindowManager arrivalWindowManager, @NotNull MenuEventRecorderWrapper menuEventRecorderWrapper, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppCrashHelper oppCrashHelper, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull MobileOrderManager mobileOrderManager, @NotNull VnManager vnManager, @NotNull OppDataStorageManager oppDataStorageManager, @NotNull StickyEventBus stickyEventBus, @NotNull AuthenticationManager authenticationManager, @NotNull OppConfiguration oppConfiguration) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(arrivalWindowManager, "arrivalWindowManager");
        Intrinsics.checkNotNullParameter(menuEventRecorderWrapper, "menuEventRecorderWrapper");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(oppCrashHelper, "oppCrashHelper");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(mobileOrderManager, "mobileOrderManager");
        Intrinsics.checkNotNullParameter(vnManager, "vnManager");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        Intrinsics.checkNotNullParameter(stickyEventBus, "bus");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        this.oppSession = oppSession;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.arrivalWindowManager = arrivalWindowManager;
        this.menuEventRecorderWrapper = menuEventRecorderWrapper;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.oppCrashHelper = oppCrashHelper;
        this.oppTimeFormatter = oppTimeFormatter;
        this.mobileOrderManager = mobileOrderManager;
        this.vnManager = vnManager;
        this.oppDataStorageManager = oppDataStorageManager;
        this.bus = stickyEventBus;
        this.authenticationManager = authenticationManager;
        this.oppConfiguration = oppConfiguration;
        this.facilityId = "";
        this.stickyEventListener = new StickyEventListener() { // from class: com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandlerImpl$stickyEventListener$1
            public String getStickyListenerId() {
                String simpleName = Reflection.getOrCreateKotlinClass(MobileOrderMenuHandlerImpl.class).getSimpleName();
                return simpleName == null ? "" : simpleName;
            }

            @Subscribe
            public final void onDinePlanInfoFetched(MobileOrderManager.DinePlanEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.onDinePlanInfoFetched(event);
            }

            @Subscribe
            public final void onFacilityDataFetched(VnManager.FetchFacilityEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.onFacilityDataFetched(event);
            }

            @Subscribe
            public final void onFacilityMenuFetched(MobileOrderManager.FacilityMenuEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.onMenuFetched(event);
            }
        };
    }

    private final String appendPreviewToFacilityId(String facilityId) {
        if (!this.oppConfiguration.isPreviewMenuEnabled() || facilityId.length() <= 0) {
            return facilityId;
        }
        String[] strArr = (String[]) new Regex("").split(facilityId, 2).toArray(new String[0]);
        if (strArr.length <= 1) {
            return strArr[0] + "PREVIEW";
        }
        return strArr[0] + "PREVIEW" + strArr[1];
    }

    private final void displayErrorAndTrackState(int errorType) {
        displayErrorAndTrackState(errorType, null);
    }

    private final void displayOrdersNotAvailableAndThaw() {
        thawSelectedArrivalWindow();
        displayErrorAndTrackState(1);
    }

    private final String getErrorCtaName(int errorType) {
        return errorType == 4 ? this.mobileOrderCopyProvider.getBuildYourOrderLoadFailedButton() : this.mobileOrderCopyProvider.getBuildYourOrderSelectAnotherLocationButton();
    }

    private final String getErrorMessage(int errorType) {
        if (errorType == 0) {
            return this.mobileOrderCopyProvider.getLocationClosedMessage();
        }
        if (errorType == 1) {
            return this.mobileOrderCopyProvider.getBuildYourOrderOrderDisableError();
        }
        if (errorType == 2) {
            return this.mobileOrderCopyProvider.getBuildYourOrderNoArrivalWindowError();
        }
        if (errorType == 3) {
            return this.mobileOrderCopyProvider.getBuildYourOrderRestaurantClosedError();
        }
        if (errorType != 4) {
            return errorType != 5 ? "" : this.mobileOrderCopyProvider.getBuildYourOrderGatedAffiliationsErrorMessage();
        }
        return this.mobileOrderCopyProvider.getBuildYourOrderMenuFailureError();
    }

    private final void onMenuFetchedError(MobileOrderManager.FacilityMenuEvent event) {
        Throwable throwable = event.getThrowable();
        OppCrashHelper.recordInitializationLoadMenuErrorEvent$default(this.oppCrashHelper, throwable, this.oppSession.getFacility().getId(), (String) null, 4, (Object) null);
        if (event.isInvalidParametersErrorCode() || event.isOrdersDisabled()) {
            this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.LocationDisabled);
            this.vnManager.fetchFacilityById(this.oppSession.getFacility().getId());
            return;
        }
        MobileOrderMenuHandler.Listener listener = this.actions;
        if (listener != null) {
            listener.hideLoader();
        }
        if (event.isMenuGating()) {
            this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.MenuGated);
            displayErrorAndTrackState(5, event.getMenuGatingErrors());
        } else if (event.getErrorCode() == -2) {
            this.menuEventRecorderWrapper.recordLoadMenuFailure(throwable, LoadMenuErrorType.ParsingMenu);
            displayErrorAndTrackState(4);
        } else {
            this.menuEventRecorderWrapper.recordLoadMenuFailure(throwable);
            displayErrorAndTrackState(4);
        }
    }

    private final void onMenuFetchedSuccess(Facility facility) {
        this.facility = facility;
        if (facility != null && !facility.hasActiveMealPeriod()) {
            thawSelectedArrivalWindow();
            this.oppSession.setFacility(facility);
            MobileOrderMenuHandler.Listener listener = this.actions;
            if (listener != null) {
                listener.hideLoader();
            }
            displayErrorAndTrackState(0);
            this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.LocationNotServing);
            return;
        }
        if ((facility != null ? facility.getFacilityMenu() : null) == null) {
            MobileOrderMenuHandler.Listener listener2 = this.actions;
            if (listener2 != null) {
                listener2.hideLoader();
            }
            displayOrdersNotAvailableAndThaw();
            return;
        }
        if (this.oppSession.getCart().isInitialized()) {
            this.oppSession.setFacility(facility);
        } else {
            this.oppSession.initializeCart(facility);
        }
        if (this.oppSession.getFeatureToggle().isDinePlanEnabled()) {
            this.menuEventRecorderWrapper.recordDDPBalanceBegin();
            this.mobileOrderManager.getDinePlanEligibility(this.oppTimeFormatter.getDestinationTimeObj().i().getTime());
        } else {
            this.oppSession.getDinePlanStatus().disableDinePlan();
            this.oppAnalyticsHelper.endTimeTrackingAction();
            MobileOrderMenuHandler.Listener listener3 = this.actions;
            if (listener3 != null) {
                listener3.navigateToMenu();
            }
        }
        this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuSuccess(this.oppSession.getDinePlanStatus(), this.oppSession.isInventoryCheckEnabled());
    }

    private final void thawSelectedArrivalWindow() {
        this.arrivalWindowManager.thawArrivalWindows(this.oppSession.getArrivalWindow().getOfferRequestId());
        this.menuEventRecorderWrapper.recordThawArrivalWindowEvent();
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void fetchMenu(@NotNull MobileOrderMenuHandler.Listener actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
        if (actions != null) {
            actions.displayLoader();
        }
        String str = this.facilityId;
        if (str == null) {
            str = "";
        }
        String strAppendPreviewToFacilityId = appendPreviewToFacilityId(str);
        if (!this.oppSession.getFeatureToggle().isATWEnabled()) {
            this.mobileOrderManager.fetchFacilityMenu(strAppendPreviewToFacilityId);
            this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuBegin();
            return;
        }
        ArrivalWindow arrivalWindow = this.oppSession.getArrivalWindow();
        Intrinsics.checkNotNullExpressionValue(arrivalWindow, "getArrivalWindow(...)");
        if (arrivalWindow.hasArrivalWindowOffer()) {
            ArrivalWindowOffer arrivalWindowOffer = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer();
            this.mobileOrderManager.fetchFacilityMenu(strAppendPreviewToFacilityId, arrivalWindowOffer.getStartDateTime(), arrivalWindowOffer.getEndDateTime());
            this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuBegin();
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    @Nullable
    public String getFacilityId() {
        return this.facilityId;
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    @Nullable
    public x getFinderItem() {
        return this.finderItem;
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void init(@Nullable String facilityId, @NotNull Class<?> parentClass, boolean isQrCode, boolean isDeeplink, @Nullable x finderItem, boolean isArrivalWindowOfferIdAvailable) {
        Intrinsics.checkNotNullParameter(parentClass, "parentClass");
        this.facilityId = facilityId;
        this.parentClass = parentClass;
        this.isQrCode = isQrCode;
        this.isDeepLink = isDeeplink;
        this.finderItem = finderItem;
        this.isArrivalWindowOfferIdAvailable = isArrivalWindowOfferIdAvailable;
        this.isShowingNotAvailableTime = false;
        this.menuEventRecorderWrapper.initCommonValues(facilityId, this.oppSession.getArrivalWindow().getOfferId(), isQrCode, this.isDeepLink, parentClass, isArrivalWindowOfferIdAvailable);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void isShowingNotAvailableTime(boolean isShowingNotAvailableTime) {
        this.isShowingNotAvailableTime = isShowingNotAvailableTime;
    }

    public final void onDinePlanInfoFetched(@NotNull MobileOrderManager.DinePlanEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Facility facility = this.facility;
        if (facility != null) {
            if ((facility != null ? facility.getFacilityMenu() : null) != null) {
                if (event.isSuccess()) {
                    this.oppSession.setDinePlan((DinePlan) event.getPayload());
                    if (!this.oppSession.getDinePlanStatus().isAccepted() || this.oppDataStorageManager.containsKeyInSharedPreferences(AuthenticationUtils.obtainSwidHash(this.authenticationManager))) {
                        this.oppAnalyticsHelper.endTimeTrackingAction();
                        MobileOrderMenuHandler.Listener listener = this.actions;
                        if (listener != null) {
                            listener.navigateToMenu();
                        }
                    } else {
                        this.oppAnalyticsHelper.trackStateTutorial(this.oppSession);
                        MobileOrderMenuHandler.Listener listener2 = this.actions;
                        if (listener2 != null) {
                            listener2.showTutorial(this.mobileOrderCopyProvider.getBuildYourOrderTutorialHeader(), new TutorialInterstitialRecyclerModel(this.mobileOrderCopyProvider.getBuildYourOrderStartOrderButton(), this.mobileOrderCopyProvider.getBuildYourOrderTutorialDisclaimer()));
                        }
                    }
                    this.menuEventRecorderWrapper.recordDDPBalanceSuccess(this.oppSession.getDinePlanStatus());
                } else {
                    this.oppCrashHelper.recordDinePlanEligibilityErrorEvent(event.getThrowable(), this.oppSession);
                    this.oppAnalyticsHelper.endTimeTrackingAction();
                    MobileOrderMenuHandler.Listener listener3 = this.actions;
                    if (listener3 != null) {
                        listener3.navigateToMenu();
                    }
                    this.menuEventRecorderWrapper.recordDDPBalanceFailure(event.getThrowable(), this.oppSession.getDinePlanStatus());
                }
                this.menuEventRecorderWrapper.recordLoadMenuSuccess(this.oppSession.getDinePlanStatus(), this.oppSession.isInventoryCheckEnabled());
                return;
            }
        }
        MobileOrderMenuHandler.Listener listener4 = this.actions;
        if (listener4 != null) {
            listener4.hideLoader();
        }
        displayOrdersNotAvailableAndThaw();
        this.menuEventRecorderWrapper.recordDDPBalanceFailure(new Throwable(this.mobileOrderCopyProvider.getBuildYourOrderOrderDisableError()), this.oppSession.getDinePlanStatus());
    }

    public final void onFacilityDataFetched(@NotNull VnManager.FetchFacilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MobileOrderMenuHandler.Listener listener = this.actions;
        if (listener != null) {
            listener.hideLoader();
        }
        if (event.isSuccess()) {
            Facility facility = (Facility) event.getPayload();
            this.facility = facility;
            this.oppSession.setFacility(facility);
        }
        displayOrdersNotAvailableAndThaw();
    }

    public final void onMenuFetched(@NotNull MobileOrderManager.FacilityMenuEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isShowingNotAvailableTime) {
            MobileOrderMenuHandler.Listener listener = this.actions;
            if (listener != null) {
                listener.hideLoader();
                return;
            }
            return;
        }
        if (event.isSuccess()) {
            onMenuFetchedSuccess((Facility) event.getPayload());
        } else {
            onMenuFetchedError(event);
        }
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void registerForBusEvent() {
        this.bus.register(this.stickyEventListener);
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void startOrderFromTutorial() {
        this.oppAnalyticsHelper.trackActionStartOrder();
        this.oppDataStorageManager.storeInSharedPreferences(AuthenticationUtils.obtainSwidHash(this.authenticationManager));
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void trackActionMenuError(int errorType) {
        this.oppAnalyticsHelper.trackActionMenuError(this.finderItem, getErrorCtaName(errorType));
    }

    @Override // com.disney.wdpro.opp.dine.launcher.handler.MobileOrderMenuHandler
    public void unregisterForBusEvent() {
        try {
            this.bus.unregister(this.stickyEventListener);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    private final void displayErrorAndTrackState(int errorType, List<? extends g0.a> menuGatingErrors) {
        String errorMessage = getErrorMessage(errorType);
        String errorCtaName = getErrorCtaName(errorType);
        List<? extends g0.a> list = menuGatingErrors;
        String str = "";
        if (list != null && !list.isEmpty()) {
            MobileOrderCopyProvider mobileOrderCopyProvider = this.mobileOrderCopyProvider;
            g0.a aVar = (g0.a) CollectionsKt.firstOrNull(menuGatingErrors);
            String systemErrorCode = aVar != null ? aVar.getSystemErrorCode() : null;
            Pair<String, String> pairMenuGatingErrorCopy = mobileOrderCopyProvider.menuGatingErrorCopy(systemErrorCode != null ? systemErrorCode : "");
            str = (String) pairMenuGatingErrorCopy.getFirst();
            errorMessage = (String) pairMenuGatingErrorCopy.getSecond();
        }
        MobileOrderMenuHandler.Listener listener = this.actions;
        if (listener != null) {
            listener.displayErrorMessage(new MenuErrorRecyclerModel(errorType, errorMessage, errorCtaName, str), this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader());
        }
        this.oppAnalyticsHelper.trackStateMenuError(this.finderItem, errorMessage);
    }
}
