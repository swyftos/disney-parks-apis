package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderSpecialEventHour;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.ext.ChangeArrivalWindowResultExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCase;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.MobileOrderChangeArrivalWindowsUseCases;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCase;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002WXBC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010(J\u001d\u0010+\u001a\u00020*2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0002¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010\u001e2\b\u0010.\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0015¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0015¢\u0006\u0004\b3\u00102J\u001f\u00105\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e2\b\u00104\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0015¢\u0006\u0004\b7\u00102J\u0017\u00109\u001a\u00020\u00152\b\u00108\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0015¢\u0006\u0004\b;\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010-\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010KR\u0018\u0010.\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010LR\u0016\u0010M\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u00104\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010PR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020D0Q8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020H0Q8F¢\u0006\u0006\u001a\u0004\bU\u0010S¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel;", "Landroidx/lifecycle/r1;", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "oppCrashHelper", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/MobileOrderChangeArrivalWindowsUseCases;", "useCases", "<init>", "(Lyp/b;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/MobileOrderChangeArrivalWindowsUseCases;)V", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", WasabiAnalyticsHelper.KEY_RESULT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onArrivalWindowsFetched", "(Ljava/lang/Object;)V", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "onArrivalWindowUpdated", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "timeIn24HoursFormat", "appendSecondsTo24HourFormatText", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "oppOrder", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "arrivalWindowTimeBrickModel", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "getSpecialEventHourRecyclerModel", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour;", "eventHour", "getSpecialEventCopyHeader", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour;)Ljava/lang/String;", "getSpecialEventCopySummary", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isOfferStatusBooked", "(Ljava/lang/Object;)Z", "order", "selectedArrivalWindow", "init", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "onSaveButtonClicked", "()V", "onViewOrderDetailsClicked", WasabiAnalyticsHelper.KEY_ENTRY_POINT, "fetchArrivalWindows", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;Ljava/lang/String;)V", "refreshArrivalWindows", "newSelectedArrivalWindowTimeBrickModel", "onArrivalWindowSelected", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "onSpecialHourEventContinueCtaClick", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/domain/use_case/MobileOrderChangeArrivalWindowsUseCases;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "changeAWMutableState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "changeAWEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "isNowBrickSelected", "Z", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "Landroidx/lifecycle/m0;", "getChangeAWState", "()Landroidx/lifecycle/m0;", "changeAWState", "getChangeAWEvents", "changeAWEvents", "MobileOrderChangeArrivalWindowEvent", "MobileOrderChangeArrivalWindowState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderChangeArrivalWindowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderChangeArrivalWindowViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
public final class MobileOrderChangeArrivalWindowViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderChangeArrivalWindowEvent> changeAWEventMutableLiveData;

    @NotNull
    private final r0<MobileOrderChangeArrivalWindowState> changeAWMutableState;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint;

    @NotNull
    private final MobileOrderOrderDetailEventRecorder eventRecorder;
    private boolean isNowBrickSelected;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppCrashHelper oppCrashHelper;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @Nullable
    private OppOrder order;

    @Nullable
    private MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow;

    @NotNull
    private final MobileOrderChangeArrivalWindowsUseCases useCases;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ConfirmingLoader", "FetchingLoader", "NavigateBack", "NotifyArrivalWindowSelectionChanged", "UnableToLoadArrivalWindows", "EnableScreenNavigationActions", "EnableSaveButton", "ShowEventDisclaimer", "ErrorBannerUnableToChangeTime", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ConfirmingLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$EnableSaveButton;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$EnableScreenNavigationActions;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ErrorBannerUnableToChangeTime;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$FetchingLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$NotifyArrivalWindowSelectionChanged;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ShowEventDisclaimer;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$UnableToLoadArrivalWindows;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderChangeArrivalWindowEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ConfirmingLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ConfirmingLoader extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;
            private final boolean show;

            public ConfirmingLoader() {
                this(false, 1, null);
            }

            public final boolean getShow() {
                return this.show;
            }

            public ConfirmingLoader(boolean z) {
                super(null);
                this.show = z;
            }

            public /* synthetic */ ConfirmingLoader(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? true : z);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$EnableSaveButton;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "enabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getEnabled", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class EnableSaveButton extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;
            private final boolean enabled;

            public EnableSaveButton(boolean z) {
                super(null);
                this.enabled = z;
            }

            public final boolean getEnabled() {
                return this.enabled;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$EnableScreenNavigationActions;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "enabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getEnabled", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class EnableScreenNavigationActions extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;
            private final boolean enabled;

            public EnableScreenNavigationActions(boolean z) {
                super(null);
                this.enabled = z;
            }

            public final boolean getEnabled() {
                return this.enabled;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ErrorBannerUnableToChangeTime;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorBannerUnableToChangeTime extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorBannerUnableToChangeTime(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$FetchingLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class FetchingLoader extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;
            private final boolean show;

            public FetchingLoader(boolean z) {
                super(null);
                this.show = z;
            }

            public final boolean getShow() {
                return this.show;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "nowBrickSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "arrivalWindowSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getNowBrickSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getArrivalWindowSelected", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateBack extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;

            @Nullable
            private final String arrivalWindowSelected;

            @Nullable
            private final Boolean nowBrickSelected;

            /* JADX WARN: Multi-variable type inference failed */
            public NavigateBack() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            @Nullable
            public final String getArrivalWindowSelected() {
                return this.arrivalWindowSelected;
            }

            @Nullable
            public final Boolean getNowBrickSelected() {
                return this.nowBrickSelected;
            }

            public NavigateBack(@Nullable Boolean bool, @Nullable String str) {
                super(null);
                this.nowBrickSelected = bool;
                this.arrivalWindowSelected = str;
            }

            public /* synthetic */ NavigateBack(Boolean bool, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$NotifyArrivalWindowSelectionChanged;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "selectedArrivalWindow", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;)V", "getSelectedArrivalWindow", "()Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NotifyArrivalWindowSelectionChanged extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 8;

            @Nullable
            private final MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow;

            public NotifyArrivalWindowSelectionChanged(@Nullable MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
                super(null);
                this.selectedArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
            }

            @Nullable
            public final MobileOrderArrivalWindowTimeBrickModel getSelectedArrivalWindow() {
                return this.selectedArrivalWindow;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$ShowEventDisclaimer;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "model", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;)V", "getModel", "()Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowEventDisclaimer extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;

            @Nullable
            private final SpecialEventHourRecyclerModel model;

            public ShowEventDisclaimer(@Nullable SpecialEventHourRecyclerModel specialEventHourRecyclerModel) {
                super(null);
                this.model = specialEventHourRecyclerModel;
            }

            @Nullable
            public final SpecialEventHourRecyclerModel getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent$UnableToLoadArrivalWindows;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowEvent;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UnableToLoadArrivalWindows extends MobileOrderChangeArrivalWindowEvent {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnableToLoadArrivalWindows(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        public /* synthetic */ MobileOrderChangeArrivalWindowEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderChangeArrivalWindowEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Init", "ShowArrivalWindowTimeBricks", "ErrorShowArrivalWindowTimeBricks", "ErrorArrivalWindowUnavailable", "ErrorEnableToUpdateVN", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorArrivalWindowUnavailable;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorEnableToUpdateVN;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorShowArrivalWindowTimeBricks;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ShowArrivalWindowTimeBricks;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderChangeArrivalWindowState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorArrivalWindowUnavailable;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorArrivalWindowUnavailable extends MobileOrderChangeArrivalWindowState {
            public static final int $stable = 0;

            @NotNull
            private final String cta;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorArrivalWindowUnavailable(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(str2, "cta");
                this.message = str;
                this.cta = str2;
            }

            @NotNull
            public final String getCta() {
                return this.cta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorEnableToUpdateVN;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorEnableToUpdateVN extends MobileOrderChangeArrivalWindowState {
            public static final int $stable = 0;

            @NotNull
            private final String cta;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorEnableToUpdateVN(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(str2, "cta");
                this.message = str;
                this.cta = str2;
            }

            @NotNull
            public final String getCta() {
                return this.cta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ErrorShowArrivalWindowTimeBricks;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "message", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cta", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getCta", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorShowArrivalWindowTimeBricks extends MobileOrderChangeArrivalWindowState {
            public static final int $stable = 0;

            @NotNull
            private final String cta;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorShowArrivalWindowTimeBricks(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(str2, "cta");
                this.message = str;
                this.cta = str2;
            }

            @NotNull
            public final String getCta() {
                return this.cta;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "changeActionHandlerAccessibilityEnable", "changeActionHandlerAccessibilityDisable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getChangeActionHandlerAccessibilityEnable", "getChangeActionHandlerAccessibilityDisable", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Init extends MobileOrderChangeArrivalWindowState {
            public static final int $stable = 0;

            @NotNull
            private final String changeActionHandlerAccessibilityDisable;

            @NotNull
            private final String changeActionHandlerAccessibilityEnable;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                Intrinsics.checkNotNullParameter(str2, "changeActionHandlerAccessibilityEnable");
                Intrinsics.checkNotNullParameter(str3, "changeActionHandlerAccessibilityDisable");
                this.header = str;
                this.changeActionHandlerAccessibilityEnable = str2;
                this.changeActionHandlerAccessibilityDisable = str3;
            }

            @NotNull
            public final String getChangeActionHandlerAccessibilityDisable() {
                return this.changeActionHandlerAccessibilityDisable;
            }

            @NotNull
            public final String getChangeActionHandlerAccessibilityEnable() {
                return this.changeActionHandlerAccessibilityEnable;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState$ShowArrivalWindowTimeBricks;", "Lcom/disney/wdpro/opp/dine/mvvm/change_arrival_window/presentation/MobileOrderChangeArrivalWindowViewModel$MobileOrderChangeArrivalWindowState;", "bricks", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "<init>", "(Ljava/util/List;)V", "getBricks", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowArrivalWindowTimeBricks extends MobileOrderChangeArrivalWindowState {
            public static final int $stable = 8;

            @NotNull
            private final List<MobileOrderArrivalWindowTimeBrickModel> bricks;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowArrivalWindowTimeBricks(@NotNull List<MobileOrderArrivalWindowTimeBrickModel> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "bricks");
                this.bricks = list;
            }

            @NotNull
            public final List<MobileOrderArrivalWindowTimeBrickModel> getBricks() {
                return this.bricks;
            }
        }

        public /* synthetic */ MobileOrderChangeArrivalWindowState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderChangeArrivalWindowState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$fetchArrivalWindows$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$fetchArrivalWindows$1", f = "MobileOrderChangeArrivalWindowViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {164}, m = "invokeSuspend", n = {"timeFormatter", "timeFormatterWithSeconds", "menuStartTimeInDestination", "menuEndTimeInDestination", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entryPoint;
        final /* synthetic */ OppOrder $oppOrder;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OppOrder oppOrder, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$oppOrder = oppOrder;
            this.$entryPoint = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderChangeArrivalWindowViewModel.this.new AnonymousClass1(this.$oppOrder, this.$entryPoint, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MobileOrderOrderDetailEventRecorder.EntryPoint entryPointValueOf;
            Date date;
            Date date2;
            Object objMo80invokeBWLJW6A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderChangeArrivalWindowViewModel.this.order = this.$oppOrder;
                MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel = MobileOrderChangeArrivalWindowViewModel.this;
                String str = this.$entryPoint;
                if (str == null || (entryPointValueOf = MobileOrderOrderDetailEventRecorder.EntryPoint.valueOf(str)) == null) {
                    entryPointValueOf = MobileOrderOrderDetailEventRecorder.EntryPoint.Unknown;
                }
                mobileOrderChangeArrivalWindowViewModel.entryPoint = entryPointValueOf;
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.FetchingLoader(true));
                SimpleDateFormat shortTwentyFourHoursTimeFormatterForDestination = MobileOrderChangeArrivalWindowViewModel.this.oppTimeFormatter.getShortTwentyFourHoursTimeFormatterForDestination();
                SimpleDateFormat simpleDateFormatZ = MobileOrderChangeArrivalWindowViewModel.this.oppTimeFormatter.getDestinationTimeObj().z();
                String menuStartTime = this.$oppOrder.getMenuStartTime();
                String menuEndTime = this.$oppOrder.getMenuEndTime();
                Date date3 = null;
                try {
                    date2 = shortTwentyFourHoursTimeFormatterForDestination.parse(menuStartTime);
                    try {
                        date3 = shortTwentyFourHoursTimeFormatterForDestination.parse(menuEndTime);
                        if (date2 == null || date3 == null) {
                            MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel2 = MobileOrderChangeArrivalWindowViewModel.this;
                            Intrinsics.checkNotNull(menuStartTime);
                            menuStartTime = mobileOrderChangeArrivalWindowViewModel2.appendSecondsTo24HourFormatText(menuStartTime);
                            MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel3 = MobileOrderChangeArrivalWindowViewModel.this;
                            Intrinsics.checkNotNull(menuEndTime);
                            menuEndTime = mobileOrderChangeArrivalWindowViewModel3.appendSecondsTo24HourFormatText(menuEndTime);
                        } else {
                            menuStartTime = simpleDateFormatZ.format(date2);
                            menuEndTime = simpleDateFormatZ.format(date3);
                        }
                    } catch (ParseException unused) {
                        date = date3;
                        date3 = date2;
                        this.$oppOrder.getMenuStartTime();
                        this.$oppOrder.getMenuEndTime();
                        MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel4 = MobileOrderChangeArrivalWindowViewModel.this;
                        Intrinsics.checkNotNull(menuStartTime);
                        menuStartTime = mobileOrderChangeArrivalWindowViewModel4.appendSecondsTo24HourFormatText(menuStartTime);
                        MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel5 = MobileOrderChangeArrivalWindowViewModel.this;
                        Intrinsics.checkNotNull(menuEndTime);
                        menuEndTime = mobileOrderChangeArrivalWindowViewModel5.appendSecondsTo24HourFormatText(menuEndTime);
                        Date date4 = date;
                        date2 = date3;
                        date3 = date4;
                    }
                } catch (ParseException unused2) {
                    date = null;
                }
                GetArrivalWindowsByFacilityUseCase getArrivalWindowsByFacilityUseCase = MobileOrderChangeArrivalWindowViewModel.this.useCases.getGetArrivalWindowsByFacilityUseCase();
                String facilityId = this.$oppOrder.getFacilityId();
                Intrinsics.checkNotNull(menuStartTime);
                Intrinsics.checkNotNull(menuEndTime);
                this.L$0 = SpillingKt.nullOutSpilledVariable(shortTwentyFourHoursTimeFormatterForDestination);
                this.L$1 = SpillingKt.nullOutSpilledVariable(simpleDateFormatZ);
                this.L$2 = SpillingKt.nullOutSpilledVariable(date2);
                this.L$3 = SpillingKt.nullOutSpilledVariable(date3);
                this.L$4 = SpillingKt.nullOutSpilledVariable(menuStartTime);
                this.L$5 = SpillingKt.nullOutSpilledVariable(menuEndTime);
                this.label = 1;
                objMo80invokeBWLJW6A = getArrivalWindowsByFacilityUseCase.mo80invokeBWLJW6A(facilityId, menuStartTime, menuEndTime, this);
                if (objMo80invokeBWLJW6A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo80invokeBWLJW6A = ((Result) obj).unbox-impl();
            }
            MobileOrderChangeArrivalWindowViewModel.this.onArrivalWindowsFetched(objMo80invokeBWLJW6A);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$init$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$init$1", f = "MobileOrderChangeArrivalWindowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OppOrder $order;
        final /* synthetic */ MobileOrderArrivalWindowTimeBrickModel $selectedArrivalWindow;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00171(OppOrder oppOrder, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, Continuation<? super C00171> continuation) {
            super(2, continuation);
            this.$order = oppOrder;
            this.$selectedArrivalWindow = mobileOrderArrivalWindowTimeBrickModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderChangeArrivalWindowViewModel.this.new C00171(this.$order, this.$selectedArrivalWindow, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderChangeArrivalWindowViewModel.this.order = this.$order;
            MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow = this.$selectedArrivalWindow;
            MobileOrderChangeArrivalWindowViewModel.this.changeAWMutableState.postValue(new MobileOrderChangeArrivalWindowState.Init(MobileOrderChangeArrivalWindowViewModel.this.copyProvider.getChangeArrivalWindowsHeader(), MobileOrderChangeArrivalWindowViewModel.this.copyProvider.getChangeArrivalWindowsChangeArrivalAction(), MobileOrderChangeArrivalWindowViewModel.this.copyProvider.getChangeArrivalWindowsChangeArrivalActionAccessibility()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onArrivalWindowSelected$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onArrivalWindowSelected$1", f = "MobileOrderChangeArrivalWindowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileOrderArrivalWindowTimeBrickModel $newSelectedArrivalWindowTimeBrickModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00181(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, Continuation<? super C00181> continuation) {
            super(2, continuation);
            this.$newSelectedArrivalWindowTimeBrickModel = mobileOrderArrivalWindowTimeBrickModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderChangeArrivalWindowViewModel.this.new C00181(this.$newSelectedArrivalWindowTimeBrickModel, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow == this.$newSelectedArrivalWindowTimeBrickModel) {
                return Unit.INSTANCE;
            }
            if (MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow != null && (mobileOrderArrivalWindowTimeBrickModel = MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow) != null) {
                mobileOrderArrivalWindowTimeBrickModel.setSelected(false);
            }
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel2 = this.$newSelectedArrivalWindowTimeBrickModel;
            if (mobileOrderArrivalWindowTimeBrickModel2 != null) {
                mobileOrderArrivalWindowTimeBrickModel2.setSelected(true);
            }
            MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.NotifyArrivalWindowSelectionChanged(this.$newSelectedArrivalWindowTimeBrickModel));
            MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow = this.$newSelectedArrivalWindowTimeBrickModel;
            MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel = MobileOrderChangeArrivalWindowViewModel.this;
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel3 = mobileOrderChangeArrivalWindowViewModel.selectedArrivalWindow;
            mobileOrderChangeArrivalWindowViewModel.isNowBrickSelected = OppDineArrivalWindowOrderUtils.isNowBrickSelected(mobileOrderArrivalWindowTimeBrickModel3 != null ? mobileOrderArrivalWindowTimeBrickModel3.getStartTime() : null);
            OppAnalyticsHelper oppAnalyticsHelper = MobileOrderChangeArrivalWindowViewModel.this.oppAnalyticsHelper;
            OppOrder oppOrder = MobileOrderChangeArrivalWindowViewModel.this.order;
            boolean z = MobileOrderChangeArrivalWindowViewModel.this.isNowBrickSelected;
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel4 = MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow;
            oppAnalyticsHelper.trackActionSelectTimeOrderDetails(oppOrder, z, mobileOrderArrivalWindowTimeBrickModel4 != null ? mobileOrderArrivalWindowTimeBrickModel4.getAnalyticsStartTimestamp() : null);
            MobileOrderChangeArrivalWindowViewModel mobileOrderChangeArrivalWindowViewModel2 = MobileOrderChangeArrivalWindowViewModel.this;
            SpecialEventHourRecyclerModel specialEventHourRecyclerModel = mobileOrderChangeArrivalWindowViewModel2.getSpecialEventHourRecyclerModel(mobileOrderChangeArrivalWindowViewModel2.order, this.$newSelectedArrivalWindowTimeBrickModel);
            if (specialEventHourRecyclerModel != null) {
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.ShowEventDisclaimer(specialEventHourRecyclerModel));
            } else {
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.ShowEventDisclaimer(null));
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.EnableSaveButton(true));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onSaveButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onSaveButtonClicked$1", f = "MobileOrderChangeArrivalWindowViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00191 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00191(Continuation<? super C00191> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderChangeArrivalWindowViewModel.this.new C00191(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo82invoke0E7RQCE;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str = null;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.EnableScreenNavigationActions(false));
                MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.ConfirmingLoader(false, i2, str));
                UpdateArrivalWindowsUseCase updateArrivalWindowsUseCase = MobileOrderChangeArrivalWindowViewModel.this.useCases.getUpdateArrivalWindowsUseCase();
                OppOrder oppOrder = MobileOrderChangeArrivalWindowViewModel.this.order;
                MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel = MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow;
                String offerId = mobileOrderArrivalWindowTimeBrickModel != null ? mobileOrderArrivalWindowTimeBrickModel.getOfferId() : null;
                this.label = 1;
                objMo82invoke0E7RQCE = updateArrivalWindowsUseCase.mo82invoke0E7RQCE(oppOrder, offerId, this);
                if (objMo82invoke0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo82invoke0E7RQCE = ((Result) obj).unbox-impl();
            }
            OppAnalyticsHelper oppAnalyticsHelper = MobileOrderChangeArrivalWindowViewModel.this.oppAnalyticsHelper;
            OppOrder oppOrder2 = MobileOrderChangeArrivalWindowViewModel.this.order;
            MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel2 = MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow;
            oppAnalyticsHelper.trackActionUpdateArrivalWindow(oppOrder2, mobileOrderArrivalWindowTimeBrickModel2 != null ? mobileOrderArrivalWindowTimeBrickModel2.getAnalyticsStartTimestamp() : null, MobileOrderChangeArrivalWindowViewModel.this.isNowBrickSelected);
            MobileOrderChangeArrivalWindowViewModel.this.eventRecorder.changeArrivalWindow(new MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Begin((hq.c) null, (hq.e) null, MobileOrderChangeArrivalWindowViewModel.this.entryPoint, MobileOrderChangeArrivalWindowViewModel.this.selectedArrivalWindow, MobileOrderChangeArrivalWindowViewModel.this.order, 3, (DefaultConstructorMarker) null));
            MobileOrderChangeArrivalWindowViewModel.this.onArrivalWindowUpdated(objMo82invoke0E7RQCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onViewOrderDetailsClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation.MobileOrderChangeArrivalWindowViewModel$onViewOrderDetailsClicked$1", f = "MobileOrderChangeArrivalWindowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00201 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00201(Continuation<? super C00201> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderChangeArrivalWindowViewModel.this.new C00201(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderChangeArrivalWindowViewModel.this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.NavigateBack(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderChangeArrivalWindowViewModel(@Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppCrashHelper oppCrashHelper, @NotNull MobileOrderOrderDetailEventRecorder mobileOrderOrderDetailEventRecorder, @NotNull MobileOrderChangeArrivalWindowsUseCases mobileOrderChangeArrivalWindowsUseCases) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(oppCrashHelper, "oppCrashHelper");
        Intrinsics.checkNotNullParameter(mobileOrderOrderDetailEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(mobileOrderChangeArrivalWindowsUseCases, "useCases");
        this.dispatcherProvider = bVar;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.oppTimeFormatter = oppTimeFormatter;
        this.copyProvider = mobileOrderCopyProvider;
        this.oppCrashHelper = oppCrashHelper;
        this.eventRecorder = mobileOrderOrderDetailEventRecorder;
        this.useCases = mobileOrderChangeArrivalWindowsUseCases;
        this.changeAWMutableState = new r0<>();
        this.changeAWEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.entryPoint = MobileOrderOrderDetailEventRecorder.EntryPoint.Unknown;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String appendSecondsTo24HourFormatText(String timeIn24HoursFormat) {
        return timeIn24HoursFormat + ":00";
    }

    private final String getSpecialEventCopyHeader(OrderSpecialEventHour eventHour) {
        String eventHeader = eventHour.getEventHeader();
        return eventHeader == null ? this.copyProvider.getChangeArrivalWindowsDefaultSpecialEventHourHeader() : eventHeader;
    }

    private final String getSpecialEventCopySummary(OrderSpecialEventHour eventHour) {
        String eventSummary = eventHour.getEventSummary();
        return eventSummary == null ? this.copyProvider.getChangeArrivalWindowsDefaultSpecialEventHourSummary() : eventSummary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpecialEventHourRecyclerModel getSpecialEventHourRecyclerModel(OppOrder oppOrder, MobileOrderArrivalWindowTimeBrickModel arrivalWindowTimeBrickModel) {
        String endTime;
        if (oppOrder != null && arrivalWindowTimeBrickModel != null) {
            List<OrderSpecialEventHour> specialEventHourList = oppOrder.getSpecialEventHourList();
            if (CollectionUtils.isNullOrEmpty(specialEventHourList)) {
                return null;
            }
            for (OrderSpecialEventHour orderSpecialEventHour : specialEventHourList) {
                String startTime = orderSpecialEventHour.getStartTime();
                if (startTime != null && !StringsKt.isBlank(startTime) && (endTime = orderSpecialEventHour.getEndTime()) != null && !StringsKt.isBlank(endTime) && OppDineArrivalWindowOrderUtils.isArrivalWindowInSpecialEventRange(this.oppTimeFormatter.getDestinationTimeObj(), oppOrder.getMenuStartTime(), arrivalWindowTimeBrickModel, orderSpecialEventHour)) {
                    SpecialEventHourRecyclerModel.Builder builder = new SpecialEventHourRecyclerModel.Builder();
                    Intrinsics.checkNotNull(orderSpecialEventHour);
                    return builder.copyHeader(getSpecialEventCopyHeader(orderSpecialEventHour)).copySummary(getSpecialEventCopySummary(orderSpecialEventHour)).build();
                }
            }
        }
        return null;
    }

    private final boolean isOfferStatusBooked(Object result) {
        if (Result.isFailure-impl(result)) {
            result = null;
        }
        ModifyArrivalWindowResponseModel modifyArrivalWindowResponseModel = (ModifyArrivalWindowResponseModel) result;
        return (modifyArrivalWindowResponseModel != null ? modifyArrivalWindowResponseModel.getOffer() : null) != null && StringsKt.equals("BOOKED", modifyArrivalWindowResponseModel.getOffer().getStatus(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onArrivalWindowUpdated(Object result) {
        String str;
        String startDateTime;
        this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.EnableScreenNavigationActions(true));
        this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.ConfirmingLoader(false));
        if (!Result.isSuccess-impl(result) || !isOfferStatusBooked(result)) {
            if (ChangeArrivalWindowResultExtensionsKt.isArrivalWindowNoInventoryAvailable(result)) {
                this.changeAWMutableState.postValue(new MobileOrderChangeArrivalWindowState.ErrorArrivalWindowUnavailable(this.copyProvider.getChangeArrivalWindowsUnavailableAWErrorMessage(), this.copyProvider.getChangeArrivalWindowsUnavailableAWErrorCta()));
                str = "Invalid";
            } else if (ChangeArrivalWindowResultExtensionsKt.isUpdateArrivalWindowFailedOnlyAtVN(result)) {
                this.changeAWMutableState.postValue(new MobileOrderChangeArrivalWindowState.ErrorEnableToUpdateVN(this.copyProvider.getChangeArrivalWindowsUnableToUpdateVNErrorMessage(), this.copyProvider.getChangeArrivalWindowsUnableToUpdateVNErrorCta()));
                str = "Service";
            } else {
                this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.ErrorBannerUnableToChangeTime(this.copyProvider.getChangeArrivalWindowsUnableToChangeTimeTitle(), this.copyProvider.getChangeArrivalWindowsUnableToChangeTimeMessage()));
                str = "Unknown";
            }
            this.eventRecorder.changeArrivalWindow(new MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Failure(hq.c.Failure, hq.e.ERROR, this.entryPoint, str, ChangeArrivalWindowResultExtensionsKt.getErrorCode(result), this.selectedArrivalWindow, this.order, z.a(Result.exceptionOrNull-impl(result))));
            return;
        }
        if (Result.isFailure-impl(result)) {
            result = null;
        }
        ModifyArrivalWindowResponseModel modifyArrivalWindowResponseModel = (ModifyArrivalWindowResponseModel) result;
        if (modifyArrivalWindowResponseModel != null) {
            ModifyArrivalWindowOffer offer = modifyArrivalWindowResponseModel.getOffer();
            com.disney.wdpro.commons.livedata.b<MobileOrderChangeArrivalWindowEvent> bVar = this.changeAWEventMutableLiveData;
            Boolean boolValueOf = Boolean.valueOf(this.isNowBrickSelected);
            if (offer == null || (startDateTime = offer.getStartDateTime()) == null) {
                startDateTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            bVar.postValue(new MobileOrderChangeArrivalWindowEvent.NavigateBack(boolValueOf, startDateTime));
        }
        this.eventRecorder.changeArrivalWindow(new MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Success((hq.c) null, (hq.e) null, this.entryPoint, this.selectedArrivalWindow, this.order, 3, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onArrivalWindowsFetched(Object result) {
        this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.FetchingLoader(false));
        if (!Result.isSuccess-impl(result)) {
            OppCrashHelper.recordInitializationFetchArrivalWindowsErrorEvent$default(this.oppCrashHelper, Result.exceptionOrNull-impl(result), this.oppCrashHelper.checkOppOrderFacilityId(this.order), (String) null, 4, (Object) null);
            if (ChangeArrivalWindowResultExtensionsKt.isMissingAvailableOffers(result)) {
                this.changeAWMutableState.postValue(new MobileOrderChangeArrivalWindowState.ErrorShowArrivalWindowTimeBricks(this.copyProvider.getChangeArrivalWindowsMissingAvailableOffersMessage(), this.copyProvider.getChangeArrivalWindowsMissingAvailableOffersCta()));
                return;
            } else {
                this.changeAWEventMutableLiveData.postValue(new MobileOrderChangeArrivalWindowEvent.UnableToLoadArrivalWindows(this.copyProvider.getChangeArrivalWindowsUnableToLoadAWMessage()));
                return;
            }
        }
        OppTimeFormatter oppTimeFormatter = this.oppTimeFormatter;
        if (Result.isFailure-impl(result)) {
            result = null;
        }
        List listMapArrivalWindowResponseToRecyclerModels = OppDineArrivalWindowOrderUtils.mapArrivalWindowResponseToRecyclerModels(oppTimeFormatter, (ArrivalWindowResponseModel) result);
        if (CollectionUtils.isNullOrEmpty(listMapArrivalWindowResponseToRecyclerModels)) {
            this.changeAWMutableState.postValue(new MobileOrderChangeArrivalWindowState.ErrorShowArrivalWindowTimeBricks(this.copyProvider.getChangeArrivalWindowsMissingAvailableOffersMessage(), this.copyProvider.getChangeArrivalWindowsMissingAvailableOffersCta()));
            return;
        }
        r0<MobileOrderChangeArrivalWindowState> r0Var = this.changeAWMutableState;
        Intrinsics.checkNotNull(listMapArrivalWindowResponseToRecyclerModels);
        r0Var.postValue(new MobileOrderChangeArrivalWindowState.ShowArrivalWindowTimeBricks(listMapArrivalWindowResponseToRecyclerModels));
        this.oppAnalyticsHelper.trackStateChangeArrival(this.order);
    }

    public final void fetchArrivalWindows(@NotNull OppOrder oppOrder, @Nullable String entryPoint) {
        Intrinsics.checkNotNullParameter(oppOrder, "oppOrder");
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(oppOrder, entryPoint, null), 2, (Object) null);
    }

    @NotNull
    public final m0<MobileOrderChangeArrivalWindowEvent> getChangeAWEvents() {
        return this.changeAWEventMutableLiveData;
    }

    @NotNull
    public final m0<MobileOrderChangeArrivalWindowState> getChangeAWState() {
        return this.changeAWMutableState;
    }

    public final void init(@Nullable OppOrder order, @Nullable MobileOrderArrivalWindowTimeBrickModel selectedArrivalWindow) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00171(order, selectedArrivalWindow, null), 2, (Object) null);
    }

    public final void onArrivalWindowSelected(@Nullable MobileOrderArrivalWindowTimeBrickModel newSelectedArrivalWindowTimeBrickModel) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00181(newSelectedArrivalWindowTimeBrickModel, null), 2, (Object) null);
    }

    public final void onSaveButtonClicked() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00191(null), 2, (Object) null);
    }

    public final void onSpecialHourEventContinueCtaClick() {
        onSaveButtonClicked();
    }

    public final void onViewOrderDetailsClicked() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00201(null), 2, (Object) null);
    }

    public final void refreshArrivalWindows() {
        OppOrder oppOrder = this.order;
        if (oppOrder != null) {
            fetchArrivalWindows(oppOrder, this.entryPoint.name());
        }
    }
}
