package com.disney.wdpro.sag.monitoring.confirmation;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorderImpl;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "params", "", "initialization", "(Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;)V", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "dvicBanner", "(Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutConfirmationEventRecorderImpl implements MobileCheckoutConfirmationEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutConfirmationEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: o60.a
            public final Object invoke() {
                return MobileCheckoutConfirmationEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutConfirmationEventRecorderImpl mobileCheckoutConfirmationEventRecorderImpl) {
        return a.a(mobileCheckoutConfirmationEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder
    public void dvicBanner(@NotNull MobileCheckoutConfirmationEventRecorder.DvicBanner params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin) {
            String swid = getSwid();
            String section = nq.a.Confirmation.getSection();
            String eventName = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin begin = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = lq.a.ConfirmationId.getKey();
            String confirmationId = begin.getConfirmationId();
            map.put(key2, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutConfirmationEventRecorder.DvicBanner.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.Confirmation.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Success success = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.ConfirmationId.getKey();
            String confirmationId2 = success.getConfirmationId();
            if (confirmationId2 == null) {
                confirmationId2 = "";
            }
            map2.put(key3, confirmationId2);
            String key4 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.Confirmation.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure failure = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getDescription(), (String) null, 322, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.ConfirmationId.getKey();
            String confirmationId3 = failure.getConfirmationId();
            if (confirmationId3 == null) {
                confirmationId3 = "";
            }
            map3.put(key5, confirmationId3);
            String key6 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder
    public void initialization(@NotNull MobileCheckoutConfirmationEventRecorder.Initialization params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Begin) {
            String swid = getSwid();
            String section = nq.a.Confirmation.getSection();
            String eventName = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Begin begin = (MobileCheckoutConfirmationEventRecorder.Initialization.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.NewPurchase.getKey(), String.valueOf(begin.getIsNewPurchase()));
            String key = lq.a.ConfirmationId.getKey();
            String confirmationId = begin.getConfirmationId();
            map.put(key, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.Confirmation.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Success success = (MobileCheckoutConfirmationEventRecorder.Initialization.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.Items.getKey();
            String itemsWithQuantities = success.getItemsWithQuantities();
            if (itemsWithQuantities == null) {
                itemsWithQuantities = "";
            }
            map2.put(key2, itemsWithQuantities);
            String key3 = lq.a.ConfirmationId.getKey();
            String confirmationId2 = success.getConfirmationId();
            if (confirmationId2 == null) {
                confirmationId2 = "";
            }
            map2.put(key3, confirmationId2);
            String key4 = lq.a.FacilityId.getKey();
            String facilityId = success.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map2.put(key4, facilityId);
            String key5 = lq.a.Fees.getKey();
            String fees = success.getFees();
            map2.put(key5, fees != null ? fees : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.Confirmation.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Failure failure = (MobileCheckoutConfirmationEventRecorder.Initialization.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = lq.a.ConfirmationId.getKey();
            String confirmationId3 = failure.getConfirmationId();
            map3.put(key6, confirmationId3 != null ? confirmationId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
