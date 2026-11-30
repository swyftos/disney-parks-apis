package com.disney.wdpro.opp.dine.monitoring.order_detail;

import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderArrivalWindow;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u001fH\u0016J\u0017\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020(H\u0002J\u0014\u0010)\u001a\u0004\u0018\u00010\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002Jd\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0.j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`/*\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0.j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u00010(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u00065"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", ServicesConstants.URL_PARAM_SWID, "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Initialization;", "imHere", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ImHere;", "cancelOrder", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$CancelOrder;", "changeArrivalWindow", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$ChangeArrivalWindow;", "pullToRefresh", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$PullToRefresh;", "orderNotification", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$OrderNotification;", "parsing", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$Parsing;", "getErrorDescription", "error", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "getArrivalWindow", "arrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrderArrivalWindow;", "getNewArrivalWindow", "Lcom/disney/wdpro/opp/dine/mvvm/restaurant/domain/model/MobileOrderArrivalWindowTimeBrickModel;", "getArrivalWindowBookingTime", "getDescriptionFromThrowable", "throwable", "", "appendCommonOrderData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "entryPoint", "Lcom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorder$EntryPoint;", "newArrivalWindow", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderOrderDetailEventRecorderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderOrderDetailEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/order_detail/MobileOrderOrderDetailEventRecorderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,482:1\n1#2:483\n*E\n"})
public final class MobileOrderOrderDetailEventRecorderImpl implements MobileOrderOrderDetailEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder eventRecorder;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderOrderDetailEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        this.eventRecorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.oppTimeFormatter = oppTimeFormatter;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.order_detail.a
            public final Object invoke() {
                return MobileOrderOrderDetailEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final HashMap<String, String> appendCommonOrderData(HashMap<String, String> map, OppOrder oppOrder, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        String key = er.a.EntryPoint.getKey();
        String strName = entryPoint != null ? entryPoint.name() : null;
        if (strName == null) {
            strName = "";
        }
        map.put(key, strName);
        if (oppOrder != null) {
            String key2 = er.a.FacilityId.getKey();
            String facilityId = oppOrder.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key2, facilityId);
            String key3 = er.a.OrderUUID.getKey();
            String id = oppOrder.getId();
            map.put(key3, id != null ? id : "");
            map.put(er.a.OrderState.getKey(), NrMonitoringExtKt.toOrderStateLabel(Integer.valueOf(oppOrder.getOrderState())));
            if (mobileOrderArrivalWindowTimeBrickModel != null) {
                map.put(er.a.NewArrivalWindow.getKey(), getNewArrivalWindow(mobileOrderArrivalWindowTimeBrickModel));
                OppOrderArrivalWindow oppOrderArrivalWindow = oppOrder.getOppOrderArrivalWindow();
                if (oppOrderArrivalWindow != null) {
                    map.put(er.a.OldArrivalWindow.getKey(), getArrivalWindow(oppOrderArrivalWindow));
                }
            }
        }
        return map;
    }

    static /* synthetic */ HashMap appendCommonOrderData$default(MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl, HashMap map, OppOrder oppOrder, MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint, MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel, int i, Object obj) {
        if ((i & 4) != 0) {
            mobileOrderArrivalWindowTimeBrickModel = null;
        }
        return mobileOrderOrderDetailEventRecorderImpl.appendCommonOrderData(map, oppOrder, entryPoint, mobileOrderArrivalWindowTimeBrickModel);
    }

    private final String getArrivalWindow(OppOrderArrivalWindow arrivalWindow) {
        String startDateTime = arrivalWindow.getStartDateTime();
        if (startDateTime == null) {
            startDateTime = "";
        }
        String arrivalWindowBookingTime = getArrivalWindowBookingTime(startDateTime);
        String endDateTime = arrivalWindow.getEndDateTime();
        return arrivalWindowBookingTime + "-" + getArrivalWindowBookingTime(endDateTime != null ? endDateTime : "");
    }

    private final String getArrivalWindowBookingTime(String arrivalWindow) {
        return OppDineArrivalWindowOrderUtils.formatServiceDate(arrivalWindow, this.oppTimeFormatter);
    }

    private final String getDescriptionFromThrowable(Throwable throwable) {
        String message;
        return (throwable == null || (message = throwable.getMessage()) == null) ? "" : message;
    }

    private final String getNewArrivalWindow(MobileOrderArrivalWindowTimeBrickModel arrivalWindow) {
        String startTime = arrivalWindow.getStartTime();
        if (startTime == null) {
            startTime = "";
        }
        String arrivalWindowBookingTime = getArrivalWindowBookingTime(startTime);
        String endTime = arrivalWindow.getEndTime();
        return arrivalWindowBookingTime + "-" + getArrivalWindowBookingTime(endTime != null ? endTime : "");
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderOrderDetailEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void cancelOrder(@NotNull MobileOrderOrderDetailEventRecorder.CancelOrder params) throws NoWhenBranchMatchedException {
        MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl;
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderDetailEventRecorder.CancelOrder.Begin) {
            MobileOrderOrderDetailEventRecorder.CancelOrder.Begin begin = (MobileOrderOrderDetailEventRecorder.CancelOrder.Begin) params;
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            appendCommonOrderData$default(this, map, begin.getOppOrder(), begin.getEntryPoint(), null, 4, null);
            pair = new Pair(bVar, map);
            mobileOrderOrderDetailEventRecorderImpl = this;
        } else if (params instanceof MobileOrderOrderDetailEventRecorder.CancelOrder.Success) {
            MobileOrderOrderDetailEventRecorder.CancelOrder.Success success = (MobileOrderOrderDetailEventRecorder.CancelOrder.Success) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            appendCommonOrderData$default(this, map2, success.getOppOrder(), success.getEntryPoint(), null, 4, null);
            OppOrder oppOrder = success.getOppOrder();
            if (oppOrder != null) {
                map2.put(er.a.Orders.getKey(), oppOrder.toString());
            }
            pair = new Pair(bVar2, map2);
            mobileOrderOrderDetailEventRecorderImpl = this;
        } else {
            if (!(params instanceof MobileOrderOrderDetailEventRecorder.CancelOrder.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileOrderOrderDetailEventRecorder.CancelOrder.Failure failure = (MobileOrderOrderDetailEventRecorder.CancelOrder.Failure) params;
            b bVar3 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), failure.getState(), failure.getLogType(), (String) null, getDescriptionFromThrowable(failure.getErrorDescription()), failure.getErrorType(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            mobileOrderOrderDetailEventRecorderImpl = this;
            appendCommonOrderData$default(mobileOrderOrderDetailEventRecorderImpl, map3, failure.getOppOrder(), failure.getEntryPoint(), null, 4, null);
            map3.put(er.a.StackTrace.getKey(), z.a(failure.getErrorDescription()));
            pair = new Pair(bVar3, map3);
        }
        mobileOrderOrderDetailEventRecorderImpl.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void changeArrivalWindow(@NotNull MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Begin) {
            String swid = getSwid();
            String section = gr.a.OrderDetails.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Begin begin = (MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap<String, String> map = new HashMap<>();
            appendCommonOrderData(map, begin.getOppOrder(), begin.getEntryPoint(), begin.getNewArrivalWindow());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.OrderDetails.getSection();
            String eventName2 = params.getEventName();
            MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Success success = (MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap<String, String> map2 = new HashMap<>();
            appendCommonOrderData(map2, success.getOppOrder(), success.getEntryPoint(), success.getNewArrivalWindow());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.OrderDetails.getSection();
            String eventName3 = params.getEventName();
            MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Failure failure = (MobileOrderOrderDetailEventRecorder.ChangeArrivalWindow.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String errorType = failure.getErrorType();
            Integer errorCode = failure.getErrorCode();
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, errorCode != null ? getErrorDescription(Integer.valueOf(errorCode.intValue())) : null, errorType, 66, (DefaultConstructorMarker) null);
            HashMap<String, String> map3 = new HashMap<>();
            appendCommonOrderData(map3, failure.getOppOrder(), failure.getEntryPoint(), failure.getNewArrivalWindow());
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    @NotNull
    public final String getErrorDescription(@Nullable Integer error) {
        if (error != null && error.intValue() == 1) {
            return "User login error";
        }
        if (error != null && error.intValue() == 2) {
            return "Connection error";
        }
        if (error != null && error.intValue() == 3) {
            return "Vn core module error";
        }
        if (error != null && error.intValue() == 4) {
            return "Vn location module error";
        }
        if (error != null && error.intValue() == 5) {
            return "Vn fm module error";
        }
        if (error != null && error.intValue() == 106) {
            return "invalid order parameters";
        }
        if (error != null && error.intValue() == 100) {
            return "place order local failure";
        }
        if (error != null && error.intValue() == 101) {
            return "services error";
        }
        if (error != null && error.intValue() == 102) {
            return "missing parameters";
        }
        if (error != null && error.intValue() == 103) {
            return "orders not enabled";
        }
        if (error != null && error.intValue() == 104) {
            return "invalid parameters";
        }
        if (error != null && error.intValue() == 105) {
            return "duplicate order";
        }
        if (error != null && error.intValue() == 107) {
            return "services error retryable";
        }
        if (error != null && error.intValue() == 108) {
            return "services unavailable";
        }
        if (error != null && error.intValue() == 110) {
            return "recent order";
        }
        if (error != null && error.intValue() == 201) {
            return "cart val err orders disabled";
        }
        if (error != null && error.intValue() == 202) {
            return "cart val err fulfillment time";
        }
        if (error != null && error.intValue() == 203) {
            return "cart val err alcohol limit";
        }
        if (error != null && error.intValue() == 204) {
            return "cart val err invalid selection";
        }
        if (error != null && error.intValue() == 205) {
            return "cart val err invalid qty";
        }
        if (error != null && error.intValue() == 206) {
            return "cart val err max order amt";
        }
        if (error != null && error.intValue() == 207) {
            return "cart val err alcohol warning";
        }
        if (error != null && error.intValue() == 208) {
            return "disney err code invalid org";
        }
        if (error != null && error.intValue() == 209) {
            return "disney err code invalid env";
        }
        if (error != null && error.intValue() == 210) {
            return "disney err code init failed";
        }
        if (error != null && error.intValue() == 211) {
            return "disney err code request failed";
        }
        if (error != null && error.intValue() == 212) {
            return "disney err code cart not initialized";
        }
        if (error != null && error.intValue() == 1000) {
            return "moo field validation errors";
        }
        if (error != null && error.intValue() == 1001) {
            return "moo system error";
        }
        if (error != null && error.intValue() == 1002) {
            return "moo system unavailable";
        }
        if (error != null && error.intValue() == 1003) {
            return "moo unexpected error";
        }
        if (error != null && error.intValue() == 1004) {
            return "moo insufficient coupons";
        }
        if (error != null && error.intValue() == 1005) {
            return "moo coupon reversal failed";
        }
        if (error != null && error.intValue() == 1006) {
            return "moo coupon reversal failed duplicate order";
        }
        if (error != null && error.intValue() == 1007) {
            return "moo max bookings arrival window error";
        }
        if (error != null && error.intValue() == 1008) {
            return "moo arrival window no inventory available";
        }
        if (error != null && error.intValue() == 1009) {
            return "moo update order arrival window failure";
        }
        if (error != null && error.intValue() == 1010) {
            return "moo order submission failure";
        }
        if (error != null && error.intValue() == 1011) {
            return "moo get session without payment authorization";
        }
        if (error != null && error.intValue() == 1012) {
            return "empty menu for guest within regular operating hours";
        }
        if (error != null && error.intValue() == 1013) {
            return "special event affiliation required";
        }
        return (error != null && error.intValue() == 109) ? "Generic error" : OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void imHere(@NotNull MobileOrderOrderDetailEventRecorder.ImHere params) throws NoWhenBranchMatchedException {
        MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl;
        Pair pair;
        String pickupType;
        String pickupType2;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params instanceof MobileOrderOrderDetailEventRecorder.ImHere.Begin) || (params instanceof MobileOrderOrderDetailEventRecorder.ImHere.Success)) {
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), params.getState(), params.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            mobileOrderOrderDetailEventRecorderImpl = this;
            appendCommonOrderData$default(mobileOrderOrderDetailEventRecorderImpl, map, params.getOppOrder(), params.getEntryPoint(), null, 4, null);
            OppOrder oppOrder = params.getOppOrder();
            if (oppOrder != null && (pickupType = oppOrder.getPickupType()) != null) {
                map.put(er.a.PickupType.getKey(), pickupType);
            }
            pair = new Pair(bVar, map);
        } else {
            if (!(params instanceof MobileOrderOrderDetailEventRecorder.ImHere.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileOrderOrderDetailEventRecorder.ImHere.Failure failure = (MobileOrderOrderDetailEventRecorder.ImHere.Failure) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), failure.getState(), failure.getLogType(), (String) null, getDescriptionFromThrowable(failure.getErrorDescription()), failure.getErrorType(), 66, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            appendCommonOrderData$default(this, map2, failure.getOppOrder(), failure.getEntryPoint(), null, 4, null);
            OppOrder oppOrder2 = failure.getOppOrder();
            if (oppOrder2 != null && (pickupType2 = oppOrder2.getPickupType()) != null) {
                map2.put(er.a.PickupType.getKey(), pickupType2);
            }
            map2.put(er.a.StackTrace.getKey(), z.a(failure.getErrorDescription()));
            pair = new Pair(bVar2, map2);
            mobileOrderOrderDetailEventRecorderImpl = this;
        }
        mobileOrderOrderDetailEventRecorderImpl.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void initialization(@NotNull MobileOrderOrderDetailEventRecorder.Initialization params) throws NoWhenBranchMatchedException {
        MobileOrderOrderDetailEventRecorderImpl mobileOrderOrderDetailEventRecorderImpl;
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderDetailEventRecorder.Initialization.Begin) {
            MobileOrderOrderDetailEventRecorder.Initialization.Begin begin = (MobileOrderOrderDetailEventRecorder.Initialization.Begin) params;
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            OppOrder oppOrder = begin.getOppOrder();
            if (oppOrder == null || appendCommonOrderData$default(this, map, oppOrder, begin.getEntryPoint(), null, 4, null) == null) {
                String key = er.a.FacilityId.getKey();
                String facilityId = begin.getFacilityId();
                if (facilityId == null) {
                    facilityId = "";
                }
                map.put(key, facilityId);
                String key2 = er.a.OrderUUID.getKey();
                String orderUUID = begin.getOrderUUID();
                if (orderUUID == null) {
                    orderUUID = "";
                }
                map.put(key2, orderUUID);
                String key3 = er.a.EntryPoint.getKey();
                MobileOrderOrderDetailEventRecorder.EntryPoint entryPoint = begin.getEntryPoint();
                String strName = entryPoint != null ? entryPoint.name() : null;
                map.put(key3, strName != null ? strName : "");
                Unit unit = Unit.INSTANCE;
            }
            pair = new Pair(bVar, map);
            mobileOrderOrderDetailEventRecorderImpl = this;
        } else if (params instanceof MobileOrderOrderDetailEventRecorder.Initialization.Success) {
            MobileOrderOrderDetailEventRecorder.Initialization.Success success = (MobileOrderOrderDetailEventRecorder.Initialization.Success) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            appendCommonOrderData$default(this, map2, success.getOppOrder(), success.getEntryPoint(), null, 4, null);
            pair = new Pair(bVar2, map2);
            mobileOrderOrderDetailEventRecorderImpl = this;
        } else {
            if (!(params instanceof MobileOrderOrderDetailEventRecorder.Initialization.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = gr.a.OrderDetails.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderDetailEventRecorder.Initialization.Failure failure = (MobileOrderOrderDetailEventRecorder.Initialization.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String errorDescription = failure.getErrorDescription();
            Integer errorCode = failure.getErrorCode();
            b bVar3 = new b(swid, (String) null, section, eventName, state, logType, (String) null, errorCode != null ? getErrorDescription(Integer.valueOf(errorCode.intValue())) : null, errorDescription, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            mobileOrderOrderDetailEventRecorderImpl = this;
            appendCommonOrderData$default(mobileOrderOrderDetailEventRecorderImpl, map3, failure.getOppOrder(), failure.getEntryPoint(), null, 4, null);
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        mobileOrderOrderDetailEventRecorderImpl.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void orderNotification(@NotNull MobileOrderOrderDetailEventRecorder.OrderNotification params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderOrderDetailEventRecorder.OrderNotification.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.OrderDetails.getSection();
        String eventName = params.getEventName();
        MobileOrderOrderDetailEventRecorder.OrderNotification.Begin begin = (MobileOrderOrderDetailEventRecorder.OrderNotification.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        appendCommonOrderData$default(this, map, begin.getOppOrder(), begin.getEntryPoint(), null, 4, null);
        Pair pair = new Pair(bVar, map);
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void parsing(@NotNull MobileOrderOrderDetailEventRecorder.Parsing params) throws NoWhenBranchMatchedException {
        Date dateCreated;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderOrderDetailEventRecorder.Parsing.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.OrderDetails.getSection();
        String eventName = params.getEventName();
        MobileOrderOrderDetailEventRecorder.Parsing.Failure failure = (MobileOrderOrderDetailEventRecorder.Parsing.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType(), 66, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        appendCommonOrderData$default(this, map, failure.getOppOrder(), failure.getEntryPoint(), null, 4, null);
        OppOrder oppOrder = failure.getOppOrder();
        if (oppOrder != null && (dateCreated = oppOrder.getDateCreated()) != null) {
            map.put(er.a.PlacedAt.getKey(), dateCreated.toString());
        }
        Pair pair = new Pair(bVar, map);
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder
    public void pullToRefresh(@NotNull MobileOrderOrderDetailEventRecorder.PullToRefresh params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderDetailEventRecorder.PullToRefresh.Begin) {
            MobileOrderOrderDetailEventRecorder.PullToRefresh.Begin begin = (MobileOrderOrderDetailEventRecorder.PullToRefresh.Begin) params;
            b bVar = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            appendCommonOrderData$default(this, map, begin.getOppOrder(), begin.getEntryPoint(), null, 4, null);
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderDetailEventRecorder.PullToRefresh.Success) {
            MobileOrderOrderDetailEventRecorder.PullToRefresh.Success success = (MobileOrderOrderDetailEventRecorder.PullToRefresh.Success) params;
            b bVar2 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            appendCommonOrderData$default(this, map2, success.getOppOrder(), success.getEntryPoint(), null, 4, null);
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderDetailEventRecorder.PullToRefresh.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileOrderOrderDetailEventRecorder.PullToRefresh.Failure failure = (MobileOrderOrderDetailEventRecorder.PullToRefresh.Failure) params;
            b bVar3 = new b(getSwid(), (String) null, gr.a.OrderDetails.getSection(), params.getEventName(), failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            appendCommonOrderData$default(this, map3, failure.getOppOrder(), failure.getEntryPoint(), null, 4, null);
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
