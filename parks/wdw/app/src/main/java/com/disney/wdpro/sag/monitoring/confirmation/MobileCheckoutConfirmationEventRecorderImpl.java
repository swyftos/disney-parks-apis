package com.disney.wdpro.sag.monitoring.confirmation;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorderImpl;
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

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "dvicBanner", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutConfirmationEventRecorderImpl implements MobileCheckoutConfirmationEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutConfirmationEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: i70.a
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
            String section = dr.a.Confirmation.getSection();
            String eventName = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin begin = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = br.a.ConfirmationId.getKey();
            String confirmationId = begin.getConfirmationId();
            map.put(key2, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutConfirmationEventRecorder.DvicBanner.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.Confirmation.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Success success = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.ConfirmationId.getKey();
            String confirmationId2 = success.getConfirmationId();
            if (confirmationId2 == null) {
                confirmationId2 = "";
            }
            map2.put(key3, confirmationId2);
            String key4 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key4, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.Confirmation.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure failure = (MobileCheckoutConfirmationEventRecorder.DvicBanner.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, failure.getDescription(), (String) null, 322, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.ConfirmationId.getKey();
            String confirmationId3 = failure.getConfirmationId();
            if (confirmationId3 == null) {
                confirmationId3 = "";
            }
            map3.put(key5, confirmationId3);
            String key6 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key6, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.confirmation.MobileCheckoutConfirmationEventRecorder
    public void initialization(@NotNull MobileCheckoutConfirmationEventRecorder.Initialization params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Begin) {
            String swid = getSwid();
            String section = dr.a.Confirmation.getSection();
            String eventName = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Begin begin = (MobileCheckoutConfirmationEventRecorder.Initialization.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.NewPurchase.getKey(), String.valueOf(begin.getIsNewPurchase()));
            String key = br.a.ConfirmationId.getKey();
            String confirmationId = begin.getConfirmationId();
            map.put(key, confirmationId != null ? confirmationId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.Confirmation.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Success success = (MobileCheckoutConfirmationEventRecorder.Initialization.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.Items.getKey();
            String itemsWithQuantities = success.getItemsWithQuantities();
            if (itemsWithQuantities == null) {
                itemsWithQuantities = "";
            }
            map2.put(key2, itemsWithQuantities);
            String key3 = br.a.ConfirmationId.getKey();
            String confirmationId2 = success.getConfirmationId();
            if (confirmationId2 == null) {
                confirmationId2 = "";
            }
            map2.put(key3, confirmationId2);
            String key4 = br.a.FacilityId.getKey();
            String facilityId = success.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map2.put(key4, facilityId);
            String key5 = br.a.Fees.getKey();
            String fees = success.getFees();
            map2.put(key5, fees != null ? fees : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutConfirmationEventRecorder.Initialization.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.Confirmation.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutConfirmationEventRecorder.Initialization.Failure failure = (MobileCheckoutConfirmationEventRecorder.Initialization.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key6 = br.a.ConfirmationId.getKey();
            String confirmationId3 = failure.getConfirmationId();
            map3.put(key6, confirmationId3 != null ? confirmationId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
