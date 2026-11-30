package com.disney.wdpro.eservices_ui.dine_plans.detail;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetailsKt;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Entitlement;
import com.disney.wdpro.eservices_ui.dine_plans.data.repository.DinePlansRepository;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningAnalyticsUtils;
import com.disney.wdpro.eservices_ui.dine_plans.utils.EmptyDinePlansException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0003IJHB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00182\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u000f\u0010#\u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010\u0016J\u0019\u0010&\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b$\u0010%J\u0011\u0010)\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0012¢\u0006\u0004\b.\u0010\u0016J\r\u0010/\u001a\u00020\u0012¢\u0006\u0004\b/\u0010\u0016J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010\u0016J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u0016J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0016J\r\u00103\u001a\u00020\u0012¢\u0006\u0004\b3\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00104R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00105R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010AR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020:0B8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020>0B8F¢\u0006\u0006\u001a\u0004\bF\u0010D¨\u0006K"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "dinePlansRepository", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;", "diningAnalyticsUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "result", "", "showDetails", "(Lcom/disney/wdpro/eservices_ui/commons/utils/Result;)V", "trackDiningPlansViewHistoryCTA", "()V", "dinePlansDetails", "", "shouldDisplayDiningPlanHistoryCTA", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;)Z", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Entitlement;", "entitlements", "hasConsumedEntitlements", "(Ljava/util/List;)Z", "hasNetworkConnection", "()Z", "trackDineDetailBackButton", "trackDineDetailDismissButton", "setDinePlansDetail$resort_dine_plans_release", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;)V", "setDinePlansDetail", "getDinePlansDetail$resort_dine_plans_release", "()Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "getDinePlansDetail", "", "reservationNumber", "loadData", "(Ljava/lang/String;)V", "startNetworkMonitoring", "stopNetworkMonitoring", "onDiningPlansHistoryCTAPressed", "onBackPressed", "onDismiss", "onPause", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "dineStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events;", "dineEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "Landroidx/lifecycle/m0;", "getDineStatesLiveData", "()Landroidx/lifecycle/m0;", "dineStatesLiveData", "getDineEventsLiveData", "dineEventsLiveData", "Companion", "States", "Events", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlansViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansViewModel.kt\ncom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1761#2,3:180\n*S KotlinDebug\n*F\n+ 1 DinePlansViewModel.kt\ncom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel\n*L\n112#1:180,3\n*E\n"})
public final class DinePlansViewModel extends r1 implements d0 {
    public static final int EMPTY_ERROR = 1;
    public static final int EXCEPTION_ERROR = 2;
    public static final int NETWORK_ERROR = 0;

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> dineEventsMutableLiveData;

    @Nullable
    private DinePlansDetails dinePlansDetails;

    @NotNull
    private final DinePlansRepository dinePlansRepository;

    @NotNull
    private final r0<States> dineStatesMutableLiveData;

    @NotNull
    private final DiningAnalyticsUtils diningAnalyticsUtils;

    @NotNull
    private final v reachabilityMonitor;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events;", "", "<init>", "()V", "GoToDinePlanHistory", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events$GoToDinePlanHistory;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events$GoToDinePlanHistory;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$Events;", "<init>", "()V", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GoToDinePlanHistory extends Events {

            @NotNull
            public static final GoToDinePlanHistory INSTANCE = new GoToDinePlanHistory();

            private GoToDinePlanHistory() {
                super(null);
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "", "<init>", "()V", "Loading", "Error", "LoadedState", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$Loading;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class States {

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "type", "", "lastUpdated", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastUpdated", "()Ljava/lang/String;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends States {

            @Nullable
            private final String lastUpdated;

            @Nullable
            private final Integer type;

            public Error(@Nullable Integer num, @Nullable String str) {
                super(null);
                this.type = num;
                this.lastUpdated = str;
            }

            @Nullable
            public final String getLastUpdated() {
                return this.lastUpdated;
            }

            @Nullable
            public final Integer getType() {
                return this.type;
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "dinePlansDetails", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "lastUpdated", "", "shouldDisplayHistoryCTA", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDinePlansDetails", "()Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "getLastUpdated", "()Ljava/lang/String;", "getShouldDisplayHistoryCTA", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadedState extends States {

            @Nullable
            private final DinePlansDetails dinePlansDetails;

            @Nullable
            private final String lastUpdated;

            @Nullable
            private final Boolean shouldDisplayHistoryCTA;

            public LoadedState(@Nullable DinePlansDetails dinePlansDetails, @Nullable String str, @Nullable Boolean bool) {
                super(null);
                this.dinePlansDetails = dinePlansDetails;
                this.lastUpdated = str;
                this.shouldDisplayHistoryCTA = bool;
            }

            @Nullable
            public final DinePlansDetails getDinePlansDetails() {
                return this.dinePlansDetails;
            }

            @Nullable
            public final String getLastUpdated() {
                return this.lastUpdated;
            }

            @Nullable
            public final Boolean getShouldDisplayHistoryCTA() {
                return this.shouldDisplayHistoryCTA;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States$Loading;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansViewModel$States;", "<init>", "()V", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends States {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        public /* synthetic */ States(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private States() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansViewModel$loadData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansViewModel$loadData$1", f = "DinePlansViewModel.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $reservationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DinePlansViewModel.this.new AnonymousClass1(this.$reservationNumber, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = DinePlansViewModel.this.dineStatesMutableLiveData.getValue();
                States.Loading loading = States.Loading.INSTANCE;
                if (!Intrinsics.areEqual(value, loading)) {
                    if (DinePlansViewModel.this.dinePlansDetails == null) {
                        DinePlansViewModel.this.dineStatesMutableLiveData.setValue(loading);
                        DinePlansRepository dinePlansRepository = DinePlansViewModel.this.dinePlansRepository;
                        String str = this.$reservationNumber;
                        this.label = 1;
                        obj = dinePlansRepository.fetchDinePlans(str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        r0 r0Var = DinePlansViewModel.this.dineStatesMutableLiveData;
                        DinePlansDetails dinePlansDetails = DinePlansViewModel.this.dinePlansDetails;
                        String lastUpdatedDate = DinePlansViewModel.this.dateTimeUtils.getLastUpdatedDate();
                        DinePlansViewModel dinePlansViewModel = DinePlansViewModel.this;
                        r0Var.setValue(new States.LoadedState(dinePlansDetails, lastUpdatedDate, Boxing.boxBoolean(dinePlansViewModel.shouldDisplayDiningPlanHistoryCTA(dinePlansViewModel.dinePlansDetails))));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DinePlansViewModel.this.showDetails((Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DinePlansViewModel(@NotNull DinePlansRepository dinePlansRepository, @NotNull AccessManager accessManager, @NotNull DateTimeUtils dateTimeUtils, @NotNull v vVar, @NotNull DiningAnalyticsUtils diningAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(dinePlansRepository, "dinePlansRepository");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(diningAnalyticsUtils, "diningAnalyticsUtils");
        this.dinePlansRepository = dinePlansRepository;
        this.accessManager = accessManager;
        this.dateTimeUtils = dateTimeUtils;
        this.reachabilityMonitor = vVar;
        this.diningAnalyticsUtils = diningAnalyticsUtils;
        this.dineStatesMutableLiveData = new r0<>();
        this.dineEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final boolean hasConsumedEntitlements(List<? extends Entitlement> entitlements) {
        if (entitlements == null) {
            return false;
        }
        List<? extends Entitlement> list = entitlements;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Entitlement) it.next()).getRedeemed() > 0) {
                return true;
            }
        }
        return false;
    }

    private final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldDisplayDiningPlanHistoryCTA(DinePlansDetails dinePlansDetails) {
        if (this.accessManager.currentUserHasDiningPlanHistoryAccess()) {
            return hasConsumedEntitlements(dinePlansDetails != null ? dinePlansDetails.getEntitlements() : null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void showDetails(Result<? extends DinePlansDetails> result) throws NoWhenBranchMatchedException {
        States.Error error;
        Object error2;
        if (result instanceof Result.Success) {
            r0<States> r0Var = this.dineStatesMutableLiveData;
            Result.Success success = (Result.Success) result;
            if (DinePlansDetailsKt.shouldShowDetails((DinePlansDetails) success.getData())) {
                this.dinePlansDetails = (DinePlansDetails) success.getData();
                error2 = new States.LoadedState((DinePlansDetails) success.getData(), this.dateTimeUtils.getLastUpdatedDate(), Boolean.valueOf(shouldDisplayDiningPlanHistoryCTA((DinePlansDetails) success.getData())));
            } else {
                error2 = new States.Error(2, this.dateTimeUtils.getLastUpdatedDate());
            }
            r0Var.setValue(error2);
            return;
        }
        if (!(result instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.dinePlansDetails = null;
        r0<States> r0Var2 = this.dineStatesMutableLiveData;
        if (hasNetworkConnection()) {
            error = ((Result.Failure) result).getException() instanceof EmptyDinePlansException ? new States.Error(1, this.dateTimeUtils.getLastUpdatedDate()) : new States.Error(2, this.dateTimeUtils.getLastUpdatedDate());
        } else {
            error = new States.Error(0, this.dateTimeUtils.getLastUpdatedDate());
        }
        r0Var2.setValue(error);
    }

    private final void trackDineDetailBackButton() {
        this.diningAnalyticsUtils.trackDineDetailBackButton();
    }

    private final void trackDineDetailDismissButton() {
        this.diningAnalyticsUtils.trackDineDetailDismissButton();
    }

    private final void trackDiningPlansViewHistoryCTA() {
        this.diningAnalyticsUtils.trackDiningPlansViewHistoryCTA();
    }

    @NotNull
    public final m0<Events> getDineEventsLiveData() {
        return this.dineEventsMutableLiveData;
    }

    @Nullable
    /* JADX INFO: renamed from: getDinePlansDetail$resort_dine_plans_release, reason: from getter */
    public final DinePlansDetails getDinePlansDetails() {
        return this.dinePlansDetails;
    }

    @NotNull
    public final m0<States> getDineStatesLiveData() {
        return this.dineStatesMutableLiveData;
    }

    public final void loadData(@Nullable String reservationNumber) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(reservationNumber, null), 3, (Object) null);
    }

    public final void onBackPressed() {
        trackDineDetailBackButton();
    }

    public final void onDiningPlansHistoryCTAPressed() {
        this.dineEventsMutableLiveData.setValue(Events.GoToDinePlanHistory.INSTANCE);
        trackDiningPlansViewHistoryCTA();
    }

    public final void onDismiss() {
        trackDineDetailDismissButton();
    }

    public final void onPause() {
        this.dinePlansDetails = null;
    }

    public final void setDinePlansDetail$resort_dine_plans_release(@Nullable DinePlansDetails dinePlansDetails) {
        this.dinePlansDetails = dinePlansDetails;
    }

    public final void startNetworkMonitoring() {
        this.reachabilityMonitor.z();
    }

    public final void stopNetworkMonitoring() {
        this.reachabilityMonitor.A();
    }
}
