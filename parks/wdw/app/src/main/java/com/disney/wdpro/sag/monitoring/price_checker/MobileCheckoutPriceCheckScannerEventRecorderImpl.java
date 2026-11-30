package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorderImpl;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$InitializationParams;", "toggleFlashLight", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$ToggleFlashLightParams;", "getProductDetails", "section", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder$GetProductDetailsParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutPriceCheckScannerEventRecorderImpl implements MobileCheckoutPriceCheckScannerEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutPriceCheckScannerEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: l70.b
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
            b bVar = new b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(br.a.Sku.getKey(), begin.getSku());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success) {
            MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(br.a.Sku.getKey(), success.getSku());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure) params;
            b bVar3 = new b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(br.a.Sku.getKey(), failure.getSku());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder
    public void initialization(@NotNull MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = dr.a.PriceCheckScanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin begin = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.PriceCheckScanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.PriceCheckScanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.InitializationParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder
    public void toggleFlashLight(@NotNull MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin) {
            String swid = getSwid();
            String section = dr.a.PriceCheckScanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin begin = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.EnableFlashLight.getKey(), String.valueOf(begin.getEnableFlashLight()));
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success success = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.PriceCheckScanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(br.a.EnableFlashLight.getKey(), String.valueOf(success.getEnableFlashLight()));
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.PriceCheckScanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure failure = (MobileCheckoutPriceCheckScannerEventRecorder.ToggleFlashLightParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(br.a.EnableFlashLight.getKey(), String.valueOf(failure.getEnableFlashLight()));
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
