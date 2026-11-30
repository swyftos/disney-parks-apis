package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$DisplayManualEnterCode;", "params", "", "displayManualEnterCode", "(Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$DisplayManualEnterCode;)V", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$GoBackToScanner;", "goBackToScanner", "(Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$GoBackToScanner;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl implements MobileCheckoutPriceCheckManualEnterCodeEventRecorder {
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
    public MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: r60.a
            public final Object invoke() {
                return MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl mobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl) {
        return a.a(mobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder
    public void displayManualEnterCode(@NotNull MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.PriceCheckManualEntry.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin begin = (MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.priceCheckerManualEnterCodeDisplay(begin.getFacilityName()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder
    public void goBackToScanner(@NotNull MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.PriceCheckManualEntry.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin begin = (MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.priceCheckerManualEnterCodeGoBackToScanner(begin.getFacilityName()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = lq.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
