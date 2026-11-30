package com.disney.wdpro.opp.dine.monitoring.order_summary;

import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import java.util.HashMap;
import java.util.List;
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
import org.jetbrains.annotations.Nullable;
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJk\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0015\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u00170\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u00020\u001c2\b\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u001b\u00108\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "inventoryCheckEventRecorder", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;)V", "", "eventName", "Lxq/c;", "state", "Lxq/e;", "logType", "facilityId", ServicesConstants.APP_SESSION_ID, "", "dinePlanOnly", "Lkotlin/Pair;", "Lxq/b;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "buildLoginEvent", "(Ljava/lang/String;Lxq/c;Lxq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlin/Pair;", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;", "params", "", "paymentSheet", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$PaymentSheet;)V", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;", "login", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$Login;)V", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId;", "newAppSessionId", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$NewAppSessionId;)V", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;", "reloadOrderTotal", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$ReloadOrderTotal;)V", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;", "authorizePayment", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$AuthorizePayment;)V", "Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;", "submitOrder", "(Lcom/disney/wdpro/opp/dine/monitoring/order_summary/MobileOrderOrderSummaryEventRecorder$SubmitOrder;)V", "action", "inventorCheckHalfStack", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderOrderSummaryEventRecorderImpl implements MobileOrderOrderSummaryEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder eventRecorder;

    @NotNull
    private final MobileOrderInventoryCheckEventRecorder inventoryCheckEventRecorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderOrderSummaryEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckEventRecorder, "inventoryCheckEventRecorder");
        this.eventRecorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.inventoryCheckEventRecorder = mobileOrderInventoryCheckEventRecorder;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.order_summary.a
            public final Object invoke() {
                return MobileOrderOrderSummaryEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
        mobileOrderInventoryCheckEventRecorder.setScreen(MobileOrderInventoryCheckEventRecorder.Screen.OrderSummary);
    }

    private final Pair<b, HashMap<String, String>> buildLoginEvent(String eventName, c state, e logType, String facilityId, String appSessionId, Boolean dinePlanOnly) {
        b bVar = new b(getSwid(), (String) null, gr.a.OrderSummary.getSection(), eventName, state, logType, (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(er.a.FacilityId.getKey(), facilityId);
        map.put(er.a.AppSessionId.getKey(), appSessionId == null ? "" : appSessionId);
        map.put(er.a.DinePlanOnly.getKey(), String.valueOf(dinePlanOnly));
        return new Pair<>(bVar, map);
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderOrderSummaryEventRecorderImpl mobileOrderOrderSummaryEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderOrderSummaryEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void authorizePayment(@NotNull MobileOrderOrderSummaryEventRecorder.AuthorizePayment params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Begin) {
            String swid = getSwid();
            String section = gr.a.OrderSummary.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Begin begin = (MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
            String key = er.a.AppSessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key, appSessionId != null ? appSessionId : "");
            List<String> paymentTypes = begin.getPaymentTypes();
            if (paymentTypes != null) {
            }
            map.put(er.a.DinePlanOnly.getKey(), String.valueOf(begin.getDinePlanOnly()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.OrderSummary.getSection();
            String eventName2 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Success success = (MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(er.a.FacilityId.getKey(), success.getFacilityId());
            String key2 = er.a.AppSessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key2, appSessionId2 != null ? appSessionId2 : "");
            map2.put(er.a.PaymentTypes.getKey(), success.getPaymentTypes());
            map2.put(er.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.OrderSummary.getSection();
            String eventName3 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Failure failure = (MobileOrderOrderSummaryEventRecorder.AuthorizePayment.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            Throwable error = failure.getError();
            String message = error != null ? error.getMessage() : null;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, message == null ? "" : message, (String) null, 322, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(er.a.FacilityId.getKey(), failure.getFacilityId());
            String key3 = er.a.AppSessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key3, appSessionId3 != null ? appSessionId3 : "");
            map3.put(er.a.PaymentTypes.getKey(), failure.getPaymentTypes());
            String appErrorMessage = failure.getAppErrorMessage();
            if (appErrorMessage != null) {
            }
            map3.put(er.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
            map3.put(er.a.StackTrace.getKey(), z.a(failure.getError()));
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void inventorCheckHalfStack(@Nullable String action, @Nullable String facilityId) {
        this.inventoryCheckEventRecorder.inventoryCheckHalfStack(new MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams.Success((c) null, (e) null, facilityId, action, 3, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void login(@NotNull MobileOrderOrderSummaryEventRecorder.Login params) throws NoWhenBranchMatchedException {
        MobileOrderOrderSummaryEventRecorderImpl mobileOrderOrderSummaryEventRecorderImpl;
        Pair<b, HashMap<String, String>> pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderSummaryEventRecorder.Login.Begin) {
            String eventName = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.Login.Begin begin = (MobileOrderOrderSummaryEventRecorder.Login.Begin) params;
            pair = buildLoginEvent(eventName, begin.getState(), begin.getLogType(), begin.getFacilityId(), begin.getAppSessionId(), begin.getDinePlanOnly());
            mobileOrderOrderSummaryEventRecorderImpl = this;
        } else {
            mobileOrderOrderSummaryEventRecorderImpl = this;
            if (params instanceof MobileOrderOrderSummaryEventRecorder.Login.Success) {
                String eventName2 = params.getEventName();
                MobileOrderOrderSummaryEventRecorder.Login.Success success = (MobileOrderOrderSummaryEventRecorder.Login.Success) params;
                pair = mobileOrderOrderSummaryEventRecorderImpl.buildLoginEvent(eventName2, success.getState(), success.getLogType(), success.getFacilityId(), success.getAppSessionId(), success.getDinePlanOnly());
            } else {
                if (!(params instanceof MobileOrderOrderSummaryEventRecorder.Login.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                String swid = mobileOrderOrderSummaryEventRecorderImpl.getSwid();
                String section = gr.a.OrderSummary.getSection();
                String eventName3 = params.getEventName();
                MobileOrderOrderSummaryEventRecorder.Login.Failure failure = (MobileOrderOrderSummaryEventRecorder.Login.Failure) params;
                c state = failure.getState();
                e logType = failure.getLogType();
                String errorType = failure.getErrorType();
                Throwable error = failure.getError();
                String message = error != null ? error.getMessage() : null;
                b bVar = new b(swid, (String) null, section, eventName3, state, logType, (String) null, message == null ? "" : message, errorType, 66, (DefaultConstructorMarker) null);
                HashMap map = new HashMap();
                map.put(er.a.FacilityId.getKey(), failure.getFacilityId());
                String key = er.a.AppSessionId.getKey();
                String appSessionId = failure.getAppSessionId();
                map.put(key, appSessionId != null ? appSessionId : "");
                map.put(er.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
                map.put(er.a.StackTrace.getKey(), z.a(failure.getError()));
                pair = new Pair<>(bVar, map);
            }
        }
        mobileOrderOrderSummaryEventRecorderImpl.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void newAppSessionId(@NotNull MobileOrderOrderSummaryEventRecorder.NewAppSessionId params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderOrderSummaryEventRecorder.NewAppSessionId.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.OrderSummary.getSection();
        String eventName = params.getEventName();
        MobileOrderOrderSummaryEventRecorder.NewAppSessionId.Begin begin = (MobileOrderOrderSummaryEventRecorder.NewAppSessionId.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
        String key = er.a.AppSessionId.getKey();
        String appSessionId = begin.getAppSessionId();
        if (appSessionId == null) {
            appSessionId = "";
        }
        map.put(key, appSessionId);
        map.put(er.a.DinePlanOnly.getKey(), String.valueOf(begin.getDinePlanOnly()));
        Pair pair = new Pair(bVar, map);
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void paymentSheet(@NotNull MobileOrderOrderSummaryEventRecorder.PaymentSheet params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderSummaryEventRecorder.PaymentSheet.Begin) {
            String swid = getSwid();
            String section = gr.a.OrderSummary.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.PaymentSheet.Begin begin = (MobileOrderOrderSummaryEventRecorder.PaymentSheet.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
            String key = er.a.AppSessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key, appSessionId != null ? appSessionId : "");
            map.put(er.a.DinePlanOnly.getKey(), String.valueOf(begin.getDinePlanOnly()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderSummaryEventRecorder.PaymentSheet.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.OrderSummary.getSection();
            String eventName2 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.PaymentSheet.Success success = (MobileOrderOrderSummaryEventRecorder.PaymentSheet.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(er.a.FacilityId.getKey(), success.getFacilityId());
            String key2 = er.a.AppSessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key2, appSessionId2 != null ? appSessionId2 : "");
            map2.put(er.a.DisneyVisaDiscountApplied.getKey(), String.valueOf(success.getDisneyVisaDiscountApplied()));
            map2.put(er.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderSummaryEventRecorder.PaymentSheet.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.OrderSummary.getSection();
            String eventName3 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.PaymentSheet.Failure failure = (MobileOrderOrderSummaryEventRecorder.PaymentSheet.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String strName = failure.getErrorType().name();
            String errorDescription = failure.getErrorDescription();
            if (errorDescription == null) {
                errorDescription = failure.getErrorType().name();
            }
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, errorDescription, strName, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(er.a.FacilityId.getKey(), failure.getFacilityId());
            String key3 = er.a.AppSessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key3, appSessionId3 != null ? appSessionId3 : "");
            map3.put(er.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void reloadOrderTotal(@NotNull MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Begin) {
            String swid = getSwid();
            String section = gr.a.OrderSummary.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Begin begin = (MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
            String key = er.a.AppSessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key, appSessionId != null ? appSessionId : "");
            map.put(er.a.ReloadOrderTotalReason.getKey(), begin.getReason().name());
            map.put(er.a.DinePlanOnly.getKey(), String.valueOf(begin.getDinePlanOnly()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.OrderSummary.getSection();
            String eventName2 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Success success = (MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(er.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            map2.put(er.a.FacilityId.getKey(), success.getFacilityId());
            String key2 = er.a.AppSessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key2, appSessionId2 != null ? appSessionId2 : "");
            map2.put(er.a.ReloadOrderTotalReason.getKey(), success.getReason().name());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.OrderSummary.getSection();
            String eventName3 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Failure failure = (MobileOrderOrderSummaryEventRecorder.ReloadOrderTotal.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getErrorMessage(), (String) null, 322, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(er.a.FacilityId.getKey(), failure.getFacilityId());
            String key3 = er.a.AppSessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key3, appSessionId3 != null ? appSessionId3 : "");
            map3.put(er.a.ErrorCode.getKey(), String.valueOf(failure.getErrorCode()));
            map3.put(er.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.order_summary.MobileOrderOrderSummaryEventRecorder
    public void submitOrder(@NotNull MobileOrderOrderSummaryEventRecorder.SubmitOrder params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderOrderSummaryEventRecorder.SubmitOrder.Begin) {
            String swid = getSwid();
            String section = gr.a.OrderSummary.getSection();
            String eventName = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.SubmitOrder.Begin begin = (MobileOrderOrderSummaryEventRecorder.SubmitOrder.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(er.a.FacilityId.getKey(), begin.getFacilityId());
            String key = er.a.AppSessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key, appSessionId != null ? appSessionId : "");
            map.put(er.a.DinePlanOnly.getKey(), String.valueOf(begin.getDinePlanOnly()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderOrderSummaryEventRecorder.SubmitOrder.Success) {
            String swid2 = getSwid();
            String section2 = gr.a.OrderSummary.getSection();
            String eventName2 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.SubmitOrder.Success success = (MobileOrderOrderSummaryEventRecorder.SubmitOrder.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(er.a.FacilityId.getKey(), success.getFacilityId());
            String key2 = er.a.AppSessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key2, appSessionId2 != null ? appSessionId2 : "");
            map2.put(er.a.OrderUUID.getKey(), success.getOrderUUID());
            map2.put(er.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderOrderSummaryEventRecorder.SubmitOrder.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = gr.a.OrderSummary.getSection();
            String eventName3 = params.getEventName();
            MobileOrderOrderSummaryEventRecorder.SubmitOrder.Failure failure = (MobileOrderOrderSummaryEventRecorder.SubmitOrder.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(er.a.FacilityId.getKey(), failure.getFacilityId());
            String key3 = er.a.AppSessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key3, appSessionId3 != null ? appSessionId3 : "");
            Integer errorCode = failure.getErrorCode();
            if (errorCode != null) {
            }
            map3.put(er.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
            map3.put(er.a.StackTrace.getKey(), failure.getStackTrace());
            pair = new Pair(bVar3, map3);
        }
        this.eventRecorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
