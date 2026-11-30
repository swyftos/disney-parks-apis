package com.disney.wdpro.opp.dine.mvvm.promo.presentation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromoDetails;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsModule;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCase;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.MobileOrderPromotionsUseCases;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.model.PromotionRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionsViewModel;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.google.common.collect.q1;
import java.util.ArrayList;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u000278B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0010J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020*018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020.018F¢\u0006\u0006\u001a\u0004\b5\u00103¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel;", "Landroidx/lifecycle/r1;", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;", "useCases", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "<init>", "(Loq/b;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchCurrentPromotions", "()V", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", WasabiAnalyticsHelper.KEY_RESULT, "onCurrentPromotionsFetched", "(Ljava/lang/Object;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromoDetails;", "promoDetailsList", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "buildPromotionsViewModel", "(Ljava/util/List;)Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "init", "fetchPromotions", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "promoDetails", "onApplyPromoClicked", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;)V", "onViewPromoDetailsClicked", "onBackPressed", "Loq/b;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/MobileOrderPromotionsUseCases;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", "promotionsStateMutable", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", "promotionsEventMutable", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getPromotionsState", "()Landroidx/lifecycle/m0;", "promotionsState", "getPromotionsEvent", "promotionsEvent", "MobileOrderPromotionsState", "MobileOrderPromotionsEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionsViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final oq.b dispatcherProvider;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<MobileOrderPromotionsEvent> promotionsEventMutable;

    @NotNull
    private final r0<MobileOrderPromotionsState> promotionsStateMutable;

    @NotNull
    private final MobileOrderPromotionsUseCases useCases;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "DisplayLoader", "NavigateBack", "NavigateToPromotionDetails", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$NavigateToPromotionDetails;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderPromotionsEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$DisplayLoader;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", "show", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "getShow", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayLoader extends MobileOrderPromotionsEvent {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$NavigateBack;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", "<init>", "()V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateBack extends MobileOrderPromotionsEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateBack INSTANCE = new NavigateBack();

            private NavigateBack() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent$NavigateToPromotionDetails;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;)V", "getPromoDetails", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToPromotionDetails extends MobileOrderPromotionsEvent {
            public static final int $stable = 8;

            @NotNull
            private final PromoDetails promoDetails;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NavigateToPromotionDetails(@NotNull PromoDetails promoDetails) {
                super(null);
                Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
                this.promoDetails = promoDetails;
            }

            @NotNull
            public final PromoDetails getPromoDetails() {
                return this.promoDetails;
            }
        }

        public /* synthetic */ MobileOrderPromotionsEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderPromotionsEvent() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "Init", "ShowError", "ShowCurrentPromotions", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$ShowCurrentPromotions;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$ShowError;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MobileOrderPromotionsState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$Init;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", "header", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Init extends MobileOrderPromotionsState {
            public static final int $stable = 0;

            @NotNull
            private final String header;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Init(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "header");
                this.header = str;
            }

            @NotNull
            public final String getHeader() {
                return this.header;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$ShowCurrentPromotions;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", "promotions", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;)V", "getPromotions", "()Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowCurrentPromotions extends MobileOrderPromotionsState {
            public static final int $stable = 8;

            @NotNull
            private final PromotionsViewModel promotions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowCurrentPromotions(@NotNull PromotionsViewModel promotionsViewModel) {
                super(null);
                Intrinsics.checkNotNullParameter(promotionsViewModel, "promotions");
                this.promotions = promotionsViewModel;
            }

            @NotNull
            public final PromotionsViewModel getPromotions() {
                return this.promotions;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState$ShowError;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", "errorStateModel", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;)V", "getErrorStateModel", "()Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowError extends MobileOrderPromotionsState {
            public static final int $stable = 8;

            @NotNull
            private final ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel errorStateModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowError(@NotNull ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel arrivalWindowErrorStateModel) {
                super(null);
                Intrinsics.checkNotNullParameter(arrivalWindowErrorStateModel, "errorStateModel");
                this.errorStateModel = arrivalWindowErrorStateModel;
            }

            @NotNull
            public final ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel getErrorStateModel() {
                return this.errorStateModel;
            }
        }

        public /* synthetic */ MobileOrderPromotionsState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MobileOrderPromotionsState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$fetchCurrentPromotions$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$fetchCurrentPromotions$1", f = "MobileOrderPromotionsViewModel.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderPromotionsViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objMo288invokeIoAF18A;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderPromotionsViewModel.this.promotionsEventMutable.postValue(new MobileOrderPromotionsEvent.DisplayLoader(true));
                FetchPromotionsUseCase fetchPromotionsUseCases = MobileOrderPromotionsViewModel.this.useCases.getFetchPromotionsUseCases();
                this.label = 1;
                objMo288invokeIoAF18A = fetchPromotionsUseCases.mo288invokeIoAF18A(this);
                if (objMo288invokeIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo288invokeIoAF18A = ((Result) obj).unbox-impl();
            }
            MobileOrderPromotionsViewModel.this.onCurrentPromotionsFetched(objMo288invokeIoAF18A);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$init$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$init$1", f = "MobileOrderPromotionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00581(Continuation<? super C00581> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderPromotionsViewModel.this.new C00581(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderPromotionsViewModel.this.promotionsStateMutable.postValue(new MobileOrderPromotionsState.Init(MobileOrderPromotionsViewModel.this.mobileOrderCopyProvider.getCurrentPromotionsHeader()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onApplyPromoClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onApplyPromoClicked$1", f = "MobileOrderPromotionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00591 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PromoDetails $promoDetails;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00591(PromoDetails promoDetails, Continuation<? super C00591> continuation) {
            super(2, continuation);
            this.$promoDetails = promoDetails;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderPromotionsViewModel.this.new C00591(this.$promoDetails, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderPromotionsViewModel.this.oppAnalyticsHelper.trackActionApplyPromo(this.$promoDetails.getPromoCode(), MobileOrderPromotionsViewModel.this.oppSession.getFacility());
            MobileOrderPromotionsViewModel.this.oppSession.getPromotions().setUserSelectedPromoCode(this.$promoDetails.getPromoCode());
            MobileOrderPromotionsViewModel.this.promotionsEventMutable.postValue(MobileOrderPromotionsEvent.NavigateBack.INSTANCE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onCurrentPromotionsFetched$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onCurrentPromotionsFetched$1", f = "MobileOrderPromotionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00601 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $result;
        int label;
        final /* synthetic */ MobileOrderPromotionsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00601(Object obj, MobileOrderPromotionsViewModel mobileOrderPromotionsViewModel, Continuation<? super C00601> continuation) {
            super(2, continuation);
            this.$result = obj;
            this.this$0 = mobileOrderPromotionsViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00601(this.$result, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            PromotionsViewModel promotionsViewModelBuildPromotionsViewModel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Result.isSuccess-impl(this.$result)) {
                Object obj2 = this.$result;
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                GuestPromotionsResponse guestPromotionsResponse = (GuestPromotionsResponse) obj2;
                if (guestPromotionsResponse != null) {
                    MobileOrderPromotionsViewModel mobileOrderPromotionsViewModel = this.this$0;
                    List promotions = guestPromotionsResponse.getPromotions();
                    Intrinsics.checkNotNullExpressionValue(promotions, "getPromotions(...)");
                    promotionsViewModelBuildPromotionsViewModel = mobileOrderPromotionsViewModel.buildPromotionsViewModel(promotions);
                } else {
                    promotionsViewModelBuildPromotionsViewModel = null;
                }
                List promotionRecyclerModelList = promotionsViewModelBuildPromotionsViewModel != null ? promotionsViewModelBuildPromotionsViewModel.getPromotionRecyclerModelList() : null;
                if (promotionRecyclerModelList == null || promotionRecyclerModelList.isEmpty()) {
                    this.this$0.promotionsStateMutable.postValue(new MobileOrderPromotionsState.ShowError(new ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel(false, false, this.this$0.mobileOrderCopyProvider.getCurrentPromotionsErrorPromotionsUnavailable(), (String) null, (ArrivalWindowErrorStateDA.Actions) null)));
                } else if (promotionsViewModelBuildPromotionsViewModel != null) {
                    this.this$0.promotionsStateMutable.postValue(new MobileOrderPromotionsState.ShowCurrentPromotions(promotionsViewModelBuildPromotionsViewModel));
                }
            } else {
                r0 r0Var = this.this$0.promotionsStateMutable;
                String currentPromotionsErrorServiceFailedMessage = this.this$0.mobileOrderCopyProvider.getCurrentPromotionsErrorServiceFailedMessage();
                String currentPromotionsErrorServiceFailedCta = this.this$0.mobileOrderCopyProvider.getCurrentPromotionsErrorServiceFailedCta();
                final MobileOrderPromotionsViewModel mobileOrderPromotionsViewModel2 = this.this$0;
                r0Var.postValue(new MobileOrderPromotionsState.ShowError(new ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel(true, true, currentPromotionsErrorServiceFailedMessage, currentPromotionsErrorServiceFailedCta, new ArrivalWindowErrorStateDA.Actions() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.b
                    public final void onErrorStateButtonClicked() {
                        mobileOrderPromotionsViewModel2.fetchPromotions();
                    }
                })));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onViewPromoDetailsClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsViewModel$onViewPromoDetailsClicked$1", f = "MobileOrderPromotionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00611 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ PromoDetails $promoDetails;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00611(PromoDetails promoDetails, Continuation<? super C00611> continuation) {
            super(2, continuation);
            this.$promoDetails = promoDetails;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderPromotionsViewModel.this.new C00611(this.$promoDetails, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileOrderPromotionsViewModel.this.oppAnalyticsHelper.trackActionViewPromoDetails(this.$promoDetails.getPromoCode());
            MobileOrderPromotionsViewModel.this.promotionsEventMutable.postValue(new MobileOrderPromotionsEvent.NavigateToPromotionDetails(this.$promoDetails));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderPromotionsViewModel(@Named(MobileOrderPromotionsModule.MO_PROMOTIONS_DISPATCHER_PROVIDER) @NotNull oq.b bVar, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull OppSession oppSession, @NotNull MobileOrderPromotionsUseCases mobileOrderPromotionsUseCases, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(mobileOrderPromotionsUseCases, "useCases");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        this.dispatcherProvider = bVar;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.oppSession = oppSession;
        this.useCases = mobileOrderPromotionsUseCases;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.promotionsStateMutable = new r0<>();
        this.promotionsEventMutable = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PromotionsViewModel buildPromotionsViewModel(List<? extends GuestPromoDetails> promoDetailsList) {
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        for (GuestPromoDetails guestPromoDetails : promoDetailsList) {
            String name = guestPromoDetails.getName();
            String shortDescription = guestPromoDetails.getShortDescription();
            String promoCode = guestPromoDetails.getPromoCode();
            String currentPromotionsOfferDetailsLink = this.mobileOrderCopyProvider.getCurrentPromotionsOfferDetailsLink();
            String currentPromotionsApplyPromotionCta = this.mobileOrderCopyProvider.getCurrentPromotionsApplyPromotionCta();
            MobileOrderCopyProvider mobileOrderCopyProvider = this.mobileOrderCopyProvider;
            String promoCode2 = guestPromoDetails.getPromoCode();
            Intrinsics.checkNotNullExpressionValue(promoCode2, "getPromoCode(...)");
            arrayListI.add(new PromotionRecyclerModel(name, shortDescription, promoCode, guestPromoDetails, currentPromotionsOfferDetailsLink, currentPromotionsApplyPromotionCta, mobileOrderCopyProvider.currentPromotionsPromoCodeLabel(promoCode2)));
        }
        return new PromotionsViewModel(arrayListI);
    }

    private final void fetchCurrentPromotions() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCurrentPromotionsFetched(Object result) {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00601(result, this, null), 2, (Object) null);
    }

    public final void fetchPromotions() {
        this.oppAnalyticsHelper.trackStatePromotionsList();
        fetchCurrentPromotions();
    }

    @NotNull
    public final m0<MobileOrderPromotionsEvent> getPromotionsEvent() {
        return this.promotionsEventMutable;
    }

    @NotNull
    public final m0<MobileOrderPromotionsState> getPromotionsState() {
        return this.promotionsStateMutable;
    }

    public final void init() {
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00581(null), 2, (Object) null);
    }

    public final void onApplyPromoClicked(@NotNull PromoDetails promoDetails) {
        Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00591(promoDetails, null), 2, (Object) null);
    }

    public final void onBackPressed() {
        this.oppAnalyticsHelper.trackActionBack("OPPPromotion");
    }

    public final void onViewPromoDetailsClicked(@NotNull PromoDetails promoDetails) {
        Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
        i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00611(promoDetails, null), 2, (Object) null);
    }
}
