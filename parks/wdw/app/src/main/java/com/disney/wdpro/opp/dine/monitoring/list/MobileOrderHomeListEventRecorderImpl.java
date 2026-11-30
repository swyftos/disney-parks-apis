package com.disney.wdpro.opp.dine.monitoring.list;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorderImpl;
import com.disney.wdpro.opp.dine.monitoring.utils.EntryPointTypeKt;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import java.util.HashMap;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "recorder", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;)V", ServicesConstants.URL_PARAM_SWID, "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "loadData", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder$LoadDataParams;", "loadMenu", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder$LoadMenuParams;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeListEventRecorderImpl implements MobileOrderHomeListEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderHomeListEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.filtersRepository = mobileOrderFiltersRepository;
        this.swid = LazyKt.lazy(new Function0() { // from class: k30.a
            public final Object invoke() {
                return MobileOrderHomeListEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderHomeListEventRecorderImpl mobileOrderHomeListEventRecorderImpl) {
        return a.a(mobileOrderHomeListEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder
    public void loadData(@NotNull MobileOrderHomeListEventRecorder.LoadDataParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderHomeListEventRecorder.LoadDataParams.Begin) {
            String swid = getSwid();
            String section = gr.a.RestaurantList.getSection();
            String eventName = params.getEventName();
            MobileOrderHomeListEventRecorder.LoadDataParams.Begin begin = (MobileOrderHomeListEventRecorder.LoadDataParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = er.a.AvailabilityRequest.getKey();
            String upperCase = this.filtersRepository.getHeaderToggleEnabled().getId().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            map.put(key, upperCase);
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderHomeListEventRecorder.LoadDataParams.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.RestaurantList.getSection();
            String eventName2 = params.getEventName();
            MobileOrderHomeListEventRecorder.LoadDataParams.Success success = (MobileOrderHomeListEventRecorder.LoadDataParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = er.a.AvailabilityRequest.getKey();
            String upperCase2 = this.filtersRepository.getHeaderToggleEnabled().getId().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            map2.put(key2, upperCase2);
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderHomeListEventRecorder.LoadDataParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.RestaurantList.getSection();
            String eventName3 = params.getEventName();
            MobileOrderHomeListEventRecorder.LoadDataParams.Failure failure = (MobileOrderHomeListEventRecorder.LoadDataParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            MobileOrderHomeListEventRecorder.LoadDataErrorType errorType = failure.getErrorType();
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, failure.getErrorDescription(), errorType != null ? errorType.getErrorType() : null, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = er.a.AvailabilityRequest.getKey();
            String upperCase3 = this.filtersRepository.getHeaderToggleEnabled().getId().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            map3.put(key3, upperCase3);
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder
    public void loadMenu(@NotNull MobileOrderHomeListEventRecorder.LoadMenuParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderHomeListEventRecorder.LoadMenuParams.Begin) {
            MobileOrderHomeListEventRecorder.LoadMenuParams.Begin begin = (MobileOrderHomeListEventRecorder.LoadMenuParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, gr.a.RestaurantList.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(er.a.OfferId.getKey(), begin.getOfferId());
            map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
            map.put(er.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(begin.getIsDeepLink()));
            map.put(er.a.IsQrCode.getKey(), String.valueOf(begin.getIsQrCode()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderHomeListEventRecorder.LoadMenuParams.Success) {
            MobileOrderHomeListEventRecorder.LoadMenuParams.Success success = (MobileOrderHomeListEventRecorder.LoadMenuParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.RestaurantList.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(er.a.FacilityId.getKey(), success.getFacilityId());
            map2.put(er.a.OfferId.getKey(), success.getOfferId());
            map2.put(er.a.DinePlanState.getKey(), NrMonitoringExtKt.mapToEvent(success.getDinePlan()));
            map2.put(er.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(success.getIsDeepLink()));
            map2.put(er.a.IsQrCode.getKey(), String.valueOf(success.getIsQrCode()));
            map2.put(er.a.InventoryCheckEnabled.getKey(), String.valueOf(success.getInventoryCheckEnabled()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderHomeListEventRecorder.LoadMenuParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            MobileOrderHomeListEventRecorder.LoadMenuParams.Failure failure = (MobileOrderHomeListEventRecorder.LoadMenuParams.Failure) params;
            e logType = failure.getLogType();
            String section = gr.a.RestaurantList.getSection();
            c state = failure.getState();
            String eventName = params.getEventName();
            LoadMenuErrorType errorType = failure.getErrorType();
            String errorType2 = errorType != null ? errorType.getErrorType() : null;
            LoadMenuErrorType errorType3 = failure.getErrorType();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, errorType3 != null ? errorType3.getErrorDescription() : null, errorType2, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(er.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(er.a.OfferId.getKey(), failure.getOfferId());
            map3.put(er.a.StackTrace.getKey(), z.a(failure.getStackTrace()));
            map3.put(er.a.EntryPoint.getKey(), EntryPointTypeKt.getEntryPointType(failure.getIsDeepLink()));
            map3.put(er.a.IsQrCode.getKey(), String.valueOf(failure.getIsQrCode()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
