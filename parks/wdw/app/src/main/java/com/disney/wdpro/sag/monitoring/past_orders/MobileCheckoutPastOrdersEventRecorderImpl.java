package com.disney.wdpro.sag.monitoring.past_orders;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorderImpl;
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
import xq.b;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "displaySecondarySignIn", "", "params", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$DisplaySecondarySignInParams;", "viewDetails", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$ViewDetailsParams;", "back", "Lcom/disney/wdpro/sag/monitoring/past_orders/MobileCheckoutPastOrdersEventRecorder$BackParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutPastOrdersEventRecorderImpl implements MobileCheckoutPastOrdersEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper resourceWrapper;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutPastOrdersEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: k70.a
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
        String section = dr.a.PastOrders.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPastOrdersEventRecorder.BackParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.BackParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = br.a.Description.getKey();
        String description = begin.getDescription();
        map.put(key, (description == null || StringsKt.isBlank(description)) ? this.resourceWrapper.getPastOrdersBackBeginDescription() : begin.getDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.past_orders.MobileCheckoutPastOrdersEventRecorder
    public void displaySecondarySignIn(@NotNull MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin) {
            String swid = getSwid();
            String section = dr.a.PastOrders.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.Description.getKey();
            String description = begin.getDescription();
            map.put(key, (description == null || StringsKt.isBlank(description)) ? this.resourceWrapper.getPastOrdersSecondaryLoginBeginDescription() : begin.getDescription());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.PastOrders.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success success = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.Description.getKey();
            String description2 = success.getDescription();
            map2.put(key2, (description2 == null || StringsKt.isBlank(description2)) ? this.resourceWrapper.getPastOrdersSecondaryLoginSuccessDescription() : success.getDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.PastOrders.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure failure = (MobileCheckoutPastOrdersEventRecorder.DisplaySecondarySignInParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = br.a.Description.getKey();
            String description3 = failure.getDescription();
            map3.put(key3, (description3 == null || StringsKt.isBlank(description3)) ? this.resourceWrapper.getPastOrdersSecondaryLoginFailureDescription() : failure.getDescription());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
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
        String section = dr.a.PastOrders.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin begin = (MobileCheckoutPastOrdersEventRecorder.ViewDetailsParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        String key2 = br.a.OrderId.getKey();
        String orderId = begin.getOrderId();
        if (orderId == null) {
            orderId = "";
        }
        map.put(key2, orderId);
        String key3 = br.a.Description.getKey();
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
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
