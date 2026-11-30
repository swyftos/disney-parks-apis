package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$ToggleFlashLightParams;", "toggleFlashLight", "(Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$ToggleFlashLightParams;)V", "", "section", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$GetProductDetailsParams;", "getProductDetails", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$GetProductDetailsParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutPriceCheckScannerEventRecorderImpl implements MobileCheckoutPriceCheckScannerEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutPriceCheckScannerEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: r60.b
            public final Object invoke() {
                return MobileCheckoutPriceCheckScannerEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutPriceCheckScannerEventRecorderImpl mobileCheckoutPriceCheckScannerEventRecorderImpl) {
        return a.a(mobileCheckoutPriceCheckScannerEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder
    public void getProductDetails(@NotNull String section, @NotNull MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Begin) {
            MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Begin begin = (MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Begin) params;
            hq.b bVar = new hq.b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(lq.a.Sku.getKey(), begin.getSku());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success) {
            MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success) params;
            hq.b bVar2 = new hq.b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(lq.a.Sku.getKey(), success.getSku());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure) params;
            hq.b bVar3 = new hq.b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(lq.a.Sku.getKey(), failure.getSku());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder
    public void initialization(@NotNull MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = nq.a.PriceCheckScanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin begin = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.PriceCheckScanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.PriceCheckScanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder
    public void toggleFlashLight(@NotNull MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin) {
            String swid = getSwid();
            String section = nq.a.PriceCheckScanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin begin = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.EnableFlashLight.getKey(), String.valueOf(begin.getEnableFlashLight()));
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.PriceCheckScanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(lq.a.EnableFlashLight.getKey(), String.valueOf(success.getEnableFlashLight()));
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.PriceCheckScanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(lq.a.EnableFlashLight.getKey(), String.valueOf(failure.getEnableFlashLight()));
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
