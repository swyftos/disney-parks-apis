package com.disney.wdpro.opp.dine.mvvm.timeup.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreenModel;
import com.disney.wdpro.opp.dine.restaurant.list.activity.ArrivalWindowErrorStateSession;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002()B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020!0$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", "arrivalWindowErrorStateSession", "<init>", "(Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "messageError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "init", "(Ljava/lang/String;)V", "setUI", "()V", "facilityName", "trackTimesUpScreen", "handleStartNewOrderClick", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", "Lpo0/d0;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpState;", "_timeUpState", "Lpo0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "timeUpState", "Lkotlinx/coroutines/flow/StateFlow;", "getTimeUpState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;", "timeUpEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getTimeUpEvents", "()Landroidx/lifecycle/m0;", "timeUpEvents", "MobileOrderTimeUpEvent", "MobileOrderTimeUpState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderTimeUpViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderTimeUpViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,76:1\n230#2,5:77\n*S KotlinDebug\n*F\n+ 1 MobileOrderTimeUpViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel\n*L\n41#1:77,5\n*E\n"})
public final class MobileOrderTimeUpViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<MobileOrderTimeUpState> _timeUpState;

    @NotNull
    private final ArrivalWindowErrorStateSession arrivalWindowErrorStateSession;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderTimeUpEvent> timeUpEventMutableLiveData;

    @NotNull
    private final StateFlow<MobileOrderTimeUpState> timeUpState;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "NavigateToRestaurantList", "SetUI", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$NavigateToRestaurantList;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$SetUI;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderTimeUpEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$NavigateToRestaurantList;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToRestaurantList extends MobileOrderTimeUpEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToRestaurantList INSTANCE = new NavigateToRestaurantList();

            private NavigateToRestaurantList() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$SetUI;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;", "headerText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SetUI extends MobileOrderTimeUpEvent {
            public static final int $stable = 0;

            @NotNull
            private final String headerText;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetUI(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "headerText");
                this.headerText = str;
            }

            @NotNull
            public final String getHeaderText() {
                return this.headerText;
            }
        }

        public /* synthetic */ MobileOrderTimeUpEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderTimeUpEvent() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "timeUpModel", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;)V", "getTimeUpModel", "()Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/components/MobileOrderTimeUpScreenModel;", "component1", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderTimeUpState {
        public static final int $stable = 0;

        @Nullable
        private final MobileOrderTimeUpScreenModel timeUpModel;

        /* JADX WARN: Illegal instructions before constructor call */
        public MobileOrderTimeUpState() {
            MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel = null;
            this(mobileOrderTimeUpScreenModel, 1, mobileOrderTimeUpScreenModel);
        }

        public static /* synthetic */ MobileOrderTimeUpState copy$default(MobileOrderTimeUpState mobileOrderTimeUpState, MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mobileOrderTimeUpScreenModel = mobileOrderTimeUpState.timeUpModel;
            }
            return mobileOrderTimeUpState.copy(mobileOrderTimeUpScreenModel);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MobileOrderTimeUpScreenModel getTimeUpModel() {
            return this.timeUpModel;
        }

        @NotNull
        public final MobileOrderTimeUpState copy(@Nullable MobileOrderTimeUpScreenModel timeUpModel) {
            return new MobileOrderTimeUpState(timeUpModel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MobileOrderTimeUpState) && Intrinsics.areEqual(this.timeUpModel, ((MobileOrderTimeUpState) other).timeUpModel);
        }

        @Nullable
        public final MobileOrderTimeUpScreenModel getTimeUpModel() {
            return this.timeUpModel;
        }

        public int hashCode() {
            MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel = this.timeUpModel;
            if (mobileOrderTimeUpScreenModel == null) {
                return 0;
            }
            return mobileOrderTimeUpScreenModel.hashCode();
        }

        @NotNull
        public String toString() {
            return "MobileOrderTimeUpState(timeUpModel=" + this.timeUpModel + ")";
        }

        public MobileOrderTimeUpState(@Nullable MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel) {
            this.timeUpModel = mobileOrderTimeUpScreenModel;
        }

        public /* synthetic */ MobileOrderTimeUpState(MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : mobileOrderTimeUpScreenModel);
        }
    }

    @Inject
    public MobileOrderTimeUpViewModel(@NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull ArrivalWindowErrorStateSession arrivalWindowErrorStateSession) {
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(arrivalWindowErrorStateSession, "arrivalWindowErrorStateSession");
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.copyProvider = mobileOrderCopyProvider;
        this.arrivalWindowErrorStateSession = arrivalWindowErrorStateSession;
        MobileOrderTimeUpScreenModel mobileOrderTimeUpScreenModel = null;
        d0<MobileOrderTimeUpState> d0VarA = s0.a(new MobileOrderTimeUpState(mobileOrderTimeUpScreenModel, 1, mobileOrderTimeUpScreenModel));
        this._timeUpState = d0VarA;
        this.timeUpState = k.c(d0VarA);
        this.timeUpEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    @NotNull
    public final m0<MobileOrderTimeUpEvent> getTimeUpEvents() {
        return this.timeUpEventMutableLiveData;
    }

    @NotNull
    public final StateFlow<MobileOrderTimeUpState> getTimeUpState() {
        return this.timeUpState;
    }

    public final void handleStartNewOrderClick() {
        this.oppAnalyticsHelper.trackActionNewOrderTimesUpScreen();
        this.timeUpEventMutableLiveData.setValue(MobileOrderTimeUpEvent.NavigateToRestaurantList.INSTANCE);
    }

    public final void init(@Nullable String messageError) {
        Object value;
        this.arrivalWindowErrorStateSession.setRefreshTimesRequested(true);
        setUI();
        d0<MobileOrderTimeUpState> d0Var = this._timeUpState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, ((MobileOrderTimeUpState) value).copy(new MobileOrderTimeUpScreenModel(messageError == null ? this.copyProvider.getTimeUpErrorMessage() : messageError, this.copyProvider.getTimeUpErrorButton()))));
    }

    public final void setUI() {
        this.timeUpEventMutableLiveData.setValue(new MobileOrderTimeUpEvent.SetUI(this.copyProvider.getTimeUpErrorTitle()));
    }

    public final void trackTimesUpScreen(@Nullable String facilityName) {
        this.oppAnalyticsHelper.trackStateTimesUpScreen(facilityName);
    }
}
