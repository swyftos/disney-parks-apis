package com.disney.wdpro.sag.monitoring.past_orders;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$DisplaySecondarySignInParams;", "params", "", "displaySecondarySignIn", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$DisplaySecondarySignInParams;)V", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$ViewDetailsParams;", "viewDetails", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$ViewDetailsParams;)V", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$BackParams;", "back", "(Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$BackParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutPastOrdersEventRecorderImpl implements MobileCheckoutPastOrdersEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper resourceWrapper;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutPastOrdersEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: q60.a
            public final Object invoke() {
                return MobileCheckoutPastOrdersEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutPastOrdersEventRecorderImpl mobileCheckoutPastOrdersEventRecorderImpl) {
        return a.a(mobileCheckoutPastOrdersEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder
    public void back(@NotNull MobileCheckoutPastOrdersEventRecorder.BackParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutPastOrdersEventRecorder.BackParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.PastOrders.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPastOrdersEventRecorder.BackParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.BackParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = lq.a.Description.getKey();
        String description = begin.getDescription();
        map.put(key, (description == null || StringsKt.isBlank(description)) ? this.resourceWrapper.getPastOrdersBackBeginDescription() : begin.getDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder
    public void displaySecondarySignIn(@NotNull MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin) {
            String swid = getSwid();
            String section = nq.a.PastOrders.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.Description.getKey();
            String description = begin.getDescription();
            map.put(key, (description == null || StringsKt.isBlank(description)) ? this.resourceWrapper.getPastOrdersSecondaryLoginBeginDescription() : begin.getDescription());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.PastOrders.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success success = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.Description.getKey();
            String description2 = success.getDescription();
            map2.put(key2, (description2 == null || StringsKt.isBlank(description2)) ? this.resourceWrapper.getPastOrdersSecondaryLoginSuccessDescription() : success.getDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.PastOrders.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure failure = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = lq.a.Description.getKey();
            String description3 = failure.getDescription();
            map3.put(key3, (description3 == null || StringsKt.isBlank(description3)) ? this.resourceWrapper.getPastOrdersSecondaryLoginFailureDescription() : failure.getDescription());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder
    public void viewDetails(@NotNull MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams params) throws NoWhenBranchMatchedException {
        String strPastOrdersViewDetailsBeginDescription;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.PastOrders.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        String key2 = lq.a.OrderId.getKey();
        String orderId = begin.getOrderId();
        if (orderId == null) {
            orderId = "";
        }
        map.put(key2, orderId);
        String key3 = lq.a.Description.getKey();
        String description = begin.getDescription();
        if (description == null || StringsKt.isBlank(description)) {
            MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper = this.resourceWrapper;
            String orderId2 = begin.getOrderId();
            strPastOrdersViewDetailsBeginDescription = mobileCheckoutEventRecorderResourceWrapper.pastOrdersViewDetailsBeginDescription(orderId2 != null ? orderId2 : "");
        } else {
            strPastOrdersViewDetailsBeginDescription = begin.getDescription();
        }
        map.put(key3, strPastOrdersViewDetailsBeginDescription);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
