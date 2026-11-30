package com.disney.wdpro.opp.dine.mvvm.balance.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case.MobileOrderDinePlanBalanceUseCases;
import com.disney.wdpro.opp.dine.mvvm.balance.presentation.adapter.model.DinePlanBalanceRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002 !B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/MobileOrderDinePlanBalanceUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "remoteCopyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/MobileOrderDinePlanBalanceUseCases;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setUI", "()V", "onFaqClick", "onBackPressed", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/domain/use_case/MobileOrderDinePlanBalanceUseCases;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState;", "dinePlanBalanceStateMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent;", "dinePlanBalanceEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getDinePlanBalanceState", "()Landroidx/lifecycle/m0;", "dinePlanBalanceState", "getDinePlanBalanceEvents", "dinePlanBalanceEvents", "MobileOrderDinePlanBalanceState", "MobileOrderDinePlanBalanceEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDinePlanBalanceViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final b<MobileOrderDinePlanBalanceEvent> dinePlanBalanceEventMutableLiveData;

    @NotNull
    private final r0<MobileOrderDinePlanBalanceState> dinePlanBalanceStateMutableLiveData;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final MobileOrderCopyProvider remoteCopyProvider;

    @NotNull
    private final MobileOrderDinePlanBalanceUseCases useCases;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "OpenFaq", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent$OpenFaq;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderDinePlanBalanceEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent$OpenFaq;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceEvent;", "faqUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getFaqUrl", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OpenFaq extends MobileOrderDinePlanBalanceEvent {
            public static final int $stable = 0;

            @NotNull
            private final String faqUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenFaq(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "faqUrl");
                this.faqUrl = str;
            }

            @NotNull
            public final String getFaqUrl() {
                return this.faqUrl;
            }
        }

        public /* synthetic */ MobileOrderDinePlanBalanceEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderDinePlanBalanceEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Init", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState$Init;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderDinePlanBalanceState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/MobileOrderDinePlanBalanceViewModel$MobileOrderDinePlanBalanceState;", "title", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBalanceRecyclerModelWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;)V", "getTitle", "()Ljava/lang/String;", "getDinePlanBalanceRecyclerModelWrapper", "()Lcom/disney/wdpro/opp/dine/mvvm/balance/presentation/adapter/model/DinePlanBalanceRecyclerModelWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Init extends MobileOrderDinePlanBalanceState {
            public static final int $stable = 8;

            @NotNull
            private final DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String str, @NotNull DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(dinePlanBalanceRecyclerModelWrapper, "dinePlanBalanceRecyclerModelWrapper");
                this.title = str;
                this.dinePlanBalanceRecyclerModelWrapper = dinePlanBalanceRecyclerModelWrapper;
            }

            @NotNull
            public final DinePlanBalanceRecyclerModelWrapper getDinePlanBalanceRecyclerModelWrapper() {
                return this.dinePlanBalanceRecyclerModelWrapper;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        public /* synthetic */ MobileOrderDinePlanBalanceState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderDinePlanBalanceState() {
        }
    }

    @Inject
    public MobileOrderDinePlanBalanceViewModel(@NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderDinePlanBalanceUseCases mobileOrderDinePlanBalanceUseCases, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderDinePlanBalanceUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "remoteCopyProvider");
        this.oppConfiguration = oppConfiguration;
        this.useCases = mobileOrderDinePlanBalanceUseCases;
        this.remoteCopyProvider = mobileOrderCopyProvider;
        this.dinePlanBalanceStateMutableLiveData = new r0<>();
        this.dinePlanBalanceEventMutableLiveData = new b<>();
        setUI();
    }

    private final void setUI() {
        this.useCases.getAnalyticsDataDinePlanBalanceUseCase().trackStateDinePlanBalance();
        Object objMo28invoked1pmJ48 = this.useCases.getBuildListDinePlanBalanceUseCase().mo28invoked1pmJ48();
        if (Result.isSuccess-impl(objMo28invoked1pmJ48)) {
            if (Result.isFailure-impl(objMo28invoked1pmJ48)) {
                objMo28invoked1pmJ48 = null;
            }
            DinePlanBalanceRecyclerModelWrapper dinePlanBalanceRecyclerModelWrapper = (DinePlanBalanceRecyclerModelWrapper) objMo28invoked1pmJ48;
            if (dinePlanBalanceRecyclerModelWrapper != null) {
                this.dinePlanBalanceStateMutableLiveData.postValue(new MobileOrderDinePlanBalanceState.Init(this.remoteCopyProvider.getDinePlanBalanceTitle(), dinePlanBalanceRecyclerModelWrapper));
            }
        }
    }

    @NotNull
    public final m0<MobileOrderDinePlanBalanceEvent> getDinePlanBalanceEvents() {
        return this.dinePlanBalanceEventMutableLiveData;
    }

    @NotNull
    public final m0<MobileOrderDinePlanBalanceState> getDinePlanBalanceState() {
        return this.dinePlanBalanceStateMutableLiveData;
    }

    public final void onBackPressed() {
        this.useCases.getAnalyticsDataDinePlanBalanceUseCase().trackActionBack();
    }

    public final void onFaqClick() {
        String dinePlanBalanceFaqUrl = this.oppConfiguration.getDinePlanBalanceFaqUrl();
        if (dinePlanBalanceFaqUrl == null || dinePlanBalanceFaqUrl.length() == 0) {
            return;
        }
        this.useCases.getAnalyticsDataDinePlanBalanceUseCase().trackActionDinePlanFaq();
        b<MobileOrderDinePlanBalanceEvent> bVar = this.dinePlanBalanceEventMutableLiveData;
        String dinePlanBalanceFaqUrl2 = this.oppConfiguration.getDinePlanBalanceFaqUrl();
        Intrinsics.checkNotNullExpressionValue(dinePlanBalanceFaqUrl2, "getDinePlanBalanceFaqUrl(...)");
        bVar.setValue(new MobileOrderDinePlanBalanceEvent.OpenFaq(dinePlanBalanceFaqUrl2));
    }
}
