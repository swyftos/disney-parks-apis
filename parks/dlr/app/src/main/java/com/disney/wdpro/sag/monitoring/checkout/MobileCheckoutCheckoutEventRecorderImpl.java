package com.disney.wdpro.sag.monitoring.checkout;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import hq.c;
import hq.e;
import java.util.HashMap;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$PaymentSheet;", "params", "", "paymentSheet", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$PaymentSheet;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$InitializationParams;", "initialization", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$AuthorizePaymentParams;", "authorizePayment", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$AuthorizePaymentParams;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$GetOrderTotalParams;", "getOrderTotal", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$GetOrderTotalParams;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SubmitOrderParams;", "submitOrder", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SubmitOrderParams;)V", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SaveOrderLocallyParams;", "saveOrderLocally", "(Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SaveOrderLocallyParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutCheckoutEventRecorderImpl implements MobileCheckoutCheckoutEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutCheckoutEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: n60.a
            public final Object invoke() {
                return MobileCheckoutCheckoutEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutCheckoutEventRecorderImpl mobileCheckoutCheckoutEventRecorderImpl) {
        return a.a(mobileCheckoutCheckoutEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void authorizePayment(@NotNull MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success success = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key3, dpaySessionId2);
            String key4 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String errorType = failure.getErrorType();
            String errorDescription = failure.getErrorDescription();
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, state, logType, (String) null, errorDescription == null ? "" : errorDescription, errorType, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key5, dpaySessionId3);
            String key6 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void getOrderTotal(@NotNull MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success success = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.DpaySessionId.getKey();
            String dpaySessionId = success.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map2.put(key2, dpaySessionId);
            String key3 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = lq.a.Fees.getKey();
            String fees = success.getFees();
            map2.put(key4, fees != null ? fees : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.DpaySessionId.getKey();
            String dpaySessionId2 = failure.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map3.put(key5, dpaySessionId2);
            String key6 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void initialization(@NotNull MobileCheckoutCheckoutEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(lq.a.GeolocationRequired.getKey(), String.valueOf(begin.getGeolocationRequired()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Success success = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(lq.a.GeolocationRequired.getKey(), String.valueOf(success.getGeolocationRequired()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(lq.a.GeolocationRequired.getKey(), String.valueOf(failure.getGeolocationRequired()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void paymentSheet(@NotNull MobileCheckoutCheckoutEventRecorder.PaymentSheet params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin begin = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = lq.a.DpaySessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key2, appSessionId != null ? appSessionId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success success = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = lq.a.DpaySessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key4, appSessionId2 != null ? appSessionId2 : "");
            map2.put(lq.a.DisneyVisaDiscountApplied.getKey(), String.valueOf(success.getDisneyVisaDiscountApplied()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure failure = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String strName = failure.getErrorType().name();
            String errorDescription = failure.getErrorDescription();
            if (errorDescription == null) {
                errorDescription = failure.getErrorType().name();
            }
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, state, logType, (String) null, errorDescription, strName, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = lq.a.DpaySessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key6, appSessionId3 != null ? appSessionId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void saveOrderLocally(@NotNull MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key2, facilityId);
            String key3 = lq.a.OrderId.getKey();
            String orderId = begin.getOrderId();
            map.put(key3, orderId != null ? orderId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success success = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key4 = lq.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key4, dpaySessionId2);
            String key5 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key5, facilityId2);
            String key6 = lq.a.ConfirmationId.getKey();
            String confirmationId = success.getConfirmationId();
            if (confirmationId == null) {
                confirmationId = "";
            }
            map2.put(key6, confirmationId);
            String key7 = lq.a.OrderId.getKey();
            String orderId2 = success.getOrderId();
            map2.put(key7, orderId2 != null ? orderId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key8 = lq.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key8, dpaySessionId3);
            String key9 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key9, facilityId3);
            String key10 = lq.a.OrderId.getKey();
            String orderId3 = failure.getOrderId();
            if (orderId3 == null) {
                orderId3 = "";
            }
            map3.put(key10, orderId3);
            String key11 = lq.a.ConfirmationId.getKey();
            String confirmationId2 = failure.getConfirmationId();
            map3.put(key11, confirmationId2 != null ? confirmationId2 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void submitOrder(@NotNull MobileCheckoutCheckoutEventRecorder.SubmitOrderParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin) {
            String swid = getSwid();
            String section = nq.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success success = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key3, dpaySessionId2);
            String key4 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key4, facilityId2);
            String key5 = lq.a.ConfirmationId.getKey();
            String confirmationId = success.getConfirmationId();
            map2.put(key5, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = lq.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key6, dpaySessionId3);
            String key7 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key7, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
