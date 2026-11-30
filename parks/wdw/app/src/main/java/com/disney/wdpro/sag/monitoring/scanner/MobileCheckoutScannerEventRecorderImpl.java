package com.disney.wdpro.sag.monitoring.scanner;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$InitializationParams;", "toggleFlashLight", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ToggleFlashLightParams;", "getProductDetails", "section", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GetProductDetailsParams;", "goToShoppingBag", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GoToShoppingBag;", "addItem", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$AddItem;", "contentError", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ContentErrorParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutScannerEventRecorderImpl implements MobileCheckoutScannerEventRecorder {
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
    public MobileCheckoutScannerEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: m70.a
            public final Object invoke() {
                return MobileCheckoutScannerEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutScannerEventRecorderImpl mobileCheckoutScannerEventRecorderImpl) {
        return a.a(mobileCheckoutScannerEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void addItem(@NotNull String section, @NotNull MobileCheckoutScannerEventRecorder.AddItem params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.AddItem.Begin) {
            MobileCheckoutScannerEventRecorder.AddItem.Begin begin = (MobileCheckoutScannerEventRecorder.AddItem.Begin) params;
            b bVar = new b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = br.a.Sku.getKey();
            String sku = begin.getSku();
            map.put(key2, sku != null ? sku : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.AddItem.Success) {
            MobileCheckoutScannerEventRecorder.AddItem.Success success = (MobileCheckoutScannerEventRecorder.AddItem.Success) params;
            b bVar2 = new b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = br.a.Sku.getKey();
            String sku2 = success.getSku();
            map2.put(key4, sku2 != null ? sku2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.AddItem.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutScannerEventRecorder.AddItem.Failure failure = (MobileCheckoutScannerEventRecorder.AddItem.Failure) params;
            b bVar3 = new b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = br.a.Sku.getKey();
            String sku3 = failure.getSku();
            map3.put(key6, sku3 != null ? sku3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void contentError(@NotNull String section, @NotNull MobileCheckoutScannerEventRecorder.ContentErrorParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutScannerEventRecorder.ContentErrorParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String eventName = params.getEventName();
        MobileCheckoutScannerEventRecorder.ContentErrorParams.Failure failure = (MobileCheckoutScannerEventRecorder.ContentErrorParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), failure.getErrorDescription(), (String) null, failure.getErrorType().name(), 130, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = br.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        String key2 = br.a.Sku.getKey();
        String sku = failure.getSku();
        map.put(key2, sku != null ? sku : "");
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void getProductDetails(@NotNull String section, @NotNull MobileCheckoutScannerEventRecorder.GetProductDetailsParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin) {
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin begin = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = br.a.Sku.getKey();
            String sku = begin.getSku();
            map.put(key2, sku != null ? sku : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success) {
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success success = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = br.a.Sku.getKey();
            String sku2 = success.getSku();
            map2.put(key4, sku2 != null ? sku2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure failure = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure) params;
            b bVar3 = new b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = br.a.Sku.getKey();
            String sku3 = failure.getSku();
            map3.put(key6, sku3 != null ? sku3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void goToShoppingBag(@NotNull String section, @NotNull MobileCheckoutScannerEventRecorder.GoToShoppingBag params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutScannerEventRecorder.GoToShoppingBag.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String eventName = params.getEventName();
        MobileCheckoutScannerEventRecorder.GoToShoppingBag.Begin begin = (MobileCheckoutScannerEventRecorder.GoToShoppingBag.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.scannerManualEnterGoToShoppingBagDescription(begin.getFacilityName(), begin.getNumberOfItemsInBag()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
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
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void initialization(@NotNull MobileCheckoutScannerEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = dr.a.Scanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Begin begin = (MobileCheckoutScannerEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Success success = (MobileCheckoutScannerEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.Scanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.Scanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Failure failure = (MobileCheckoutScannerEventRecorder.InitializationParams.Failure) params;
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
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void toggleFlashLight(@NotNull MobileCheckoutScannerEventRecorder.ToggleFlashLightParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin) {
            String swid = getSwid();
            String section = dr.a.Scanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin begin = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = br.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(br.a.EnableFlashLight.getKey(), String.valueOf(begin.getEnableFlashLight()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success success = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.Scanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = br.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(br.a.EnableFlashLight.getKey(), String.valueOf(success.getEnableFlashLight()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.Scanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure failure = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = br.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(br.a.EnableFlashLight.getKey(), String.valueOf(failure.getEnableFlashLight()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
