package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "displayManualEnterCode", "", "params", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$DisplayManualEnterCode;", "goBackToScanner", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder$GoBackToScanner;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl implements MobileCheckoutPriceCheckManualEnterCodeEventRecorder {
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
    public MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: l70.a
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
        String section = dr.a.PriceCheckManualEntry.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin begin = (MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.priceCheckerManualEnterCodeDisplay(begin.getFacilityName()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder
    public void goBackToScanner(@NotNull MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.PriceCheckManualEntry.getSection();
        String eventName = params.getEventName();
        MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin begin = (MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.priceCheckerManualEnterCodeGoBackToScanner(begin.getFacilityName()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = br.a.FacilityId.getKey();
        String facilityId = begin.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
