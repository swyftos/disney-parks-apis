package com.disney.wdpro.sag.monitoring.checkout;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorderImpl;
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
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "paymentSheet", "", "params", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$PaymentSheet;", "initialization", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$InitializationParams;", "authorizePayment", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$AuthorizePaymentParams;", "getOrderTotal", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$GetOrderTotalParams;", "submitOrder", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SubmitOrderParams;", "saveOrderLocally", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder$SaveOrderLocallyParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutCheckoutEventRecorderImpl implements MobileCheckoutCheckoutEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutCheckoutEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: h70.a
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
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success success = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key3, dpaySessionId2);
            String key4 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String errorType = failure.getErrorType();
            String errorDescription = failure.getErrorDescription();
            b bVar3 = new b(swid3, (String) null, section2, eventName3, state, logType, (String) null, errorDescription == null ? "" : errorDescription, errorType, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key5, dpaySessionId3);
            String key6 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void getOrderTotal(@NotNull MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin) {
            String swid = getSwid();
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success success = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.DpaySessionId.getKey();
            String dpaySessionId = success.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map2.put(key2, dpaySessionId);
            String key3 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = br.a.Fees.getKey();
            String fees = success.getFees();
            map2.put(key4, fees != null ? fees : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.DpaySessionId.getKey();
            String dpaySessionId2 = failure.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map3.put(key5, dpaySessionId2);
            String key6 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void initialization(@NotNull MobileCheckoutCheckoutEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(br.a.GeolocationRequired.getKey(), String.valueOf(begin.getGeolocationRequired()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Success success = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(br.a.GeolocationRequired.getKey(), String.valueOf(success.getGeolocationRequired()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.InitializationParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(br.a.GeolocationRequired.getKey(), String.valueOf(failure.getGeolocationRequired()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void paymentSheet(@NotNull MobileCheckoutCheckoutEventRecorder.PaymentSheet params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin) {
            String swid = getSwid();
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin begin = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = br.a.DpaySessionId.getKey();
            String appSessionId = begin.getAppSessionId();
            map.put(key2, appSessionId != null ? appSessionId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success success = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = br.a.DpaySessionId.getKey();
            String appSessionId2 = success.getAppSessionId();
            map2.put(key4, appSessionId2 != null ? appSessionId2 : "");
            map2.put(br.a.DisneyVisaDiscountApplied.getKey(), String.valueOf(success.getDisneyVisaDiscountApplied()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure failure = (MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String strName = failure.getErrorType().name();
            String errorDescription = failure.getErrorDescription();
            if (errorDescription == null) {
                errorDescription = failure.getErrorType().name();
            }
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, errorDescription, strName, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = br.a.DpaySessionId.getKey();
            String appSessionId3 = failure.getAppSessionId();
            map3.put(key6, appSessionId3 != null ? appSessionId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void saveOrderLocally(@NotNull MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin) {
            String swid = getSwid();
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key2, facilityId);
            String key3 = br.a.OrderId.getKey();
            String orderId = begin.getOrderId();
            map.put(key3, orderId != null ? orderId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success success = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key4 = br.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key4, dpaySessionId2);
            String key5 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key5, facilityId2);
            String key6 = br.a.ConfirmationId.getKey();
            String confirmationId = success.getConfirmationId();
            if (confirmationId == null) {
                confirmationId = "";
            }
            map2.put(key6, confirmationId);
            String key7 = br.a.OrderId.getKey();
            String orderId2 = success.getOrderId();
            map2.put(key7, orderId2 != null ? orderId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key8 = br.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key8, dpaySessionId3);
            String key9 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key9, facilityId3);
            String key10 = br.a.OrderId.getKey();
            String orderId3 = failure.getOrderId();
            if (orderId3 == null) {
                orderId3 = "";
            }
            map3.put(key10, orderId3);
            String key11 = br.a.ConfirmationId.getKey();
            String confirmationId2 = failure.getConfirmationId();
            map3.put(key11, confirmationId2 != null ? confirmationId2 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder
    public void submitOrder(@NotNull MobileCheckoutCheckoutEventRecorder.SubmitOrderParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin) {
            String swid = getSwid();
            String section = dr.a.CheckOut.getSection();
            String eventName = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin begin = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.DpaySessionId.getKey();
            String dpaySessionId = begin.getDpaySessionId();
            if (dpaySessionId == null) {
                dpaySessionId = "";
            }
            map.put(key, dpaySessionId);
            String key2 = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key2, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success success = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.CheckOut.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.DpaySessionId.getKey();
            String dpaySessionId2 = success.getDpaySessionId();
            if (dpaySessionId2 == null) {
                dpaySessionId2 = "";
            }
            map2.put(key3, dpaySessionId2);
            String key4 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key4, facilityId2);
            String key5 = br.a.ConfirmationId.getKey();
            String confirmationId = success.getConfirmationId();
            map2.put(key5, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.CheckOut.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure failure = (MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = br.a.DpaySessionId.getKey();
            String dpaySessionId3 = failure.getDpaySessionId();
            if (dpaySessionId3 == null) {
                dpaySessionId3 = "";
            }
            map3.put(key6, dpaySessionId3);
            String key7 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key7, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
