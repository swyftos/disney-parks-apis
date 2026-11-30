package com.disney.wdpro.sag.monitoring.scanner;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorderImpl;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u001b\u0010'\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ToggleFlashLightParams;", "toggleFlashLight", "(Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ToggleFlashLightParams;)V", "", "section", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GetProductDetailsParams;", "getProductDetails", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GetProductDetailsParams;)V", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GoToShoppingBag;", "goToShoppingBag", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$GoToShoppingBag;)V", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$AddItem;", "addItem", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$AddItem;)V", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ContentErrorParams;", "contentError", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ContentErrorParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutScannerEventRecorderImpl implements MobileCheckoutScannerEventRecorder {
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
    public MobileCheckoutScannerEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: s60.a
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
            hq.b bVar = new hq.b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = lq.a.Sku.getKey();
            String sku = begin.getSku();
            map.put(key2, sku != null ? sku : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.AddItem.Success) {
            MobileCheckoutScannerEventRecorder.AddItem.Success success = (MobileCheckoutScannerEventRecorder.AddItem.Success) params;
            hq.b bVar2 = new hq.b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = lq.a.Sku.getKey();
            String sku2 = success.getSku();
            map2.put(key4, sku2 != null ? sku2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.AddItem.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutScannerEventRecorder.AddItem.Failure failure = (MobileCheckoutScannerEventRecorder.AddItem.Failure) params;
            hq.b bVar3 = new hq.b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = lq.a.Sku.getKey();
            String sku3 = failure.getSku();
            map3.put(key6, sku3 != null ? sku3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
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
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), failure.getErrorDescription(), (String) null, failure.getErrorType().name(), 130, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = lq.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        String key2 = lq.a.Sku.getKey();
        String sku = failure.getSku();
        map.put(key2, sku != null ? sku : "");
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void getProductDetails(@NotNull String section, @NotNull MobileCheckoutScannerEventRecorder.GetProductDetailsParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin) {
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin begin = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin) params;
            hq.b bVar = new hq.b(getSwid(), (String) null, section, params.getEventName(), begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            if (facilityId == null) {
                facilityId = "";
            }
            map.put(key, facilityId);
            String key2 = lq.a.Sku.getKey();
            String sku = begin.getSku();
            map.put(key2, sku != null ? sku : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success) {
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success success = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success) params;
            hq.b bVar2 = new hq.b(getSwid(), (String) null, section, params.getEventName(), success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            if (facilityId2 == null) {
                facilityId2 = "";
            }
            map2.put(key3, facilityId2);
            String key4 = lq.a.Sku.getKey();
            String sku2 = success.getSku();
            map2.put(key4, sku2 != null ? sku2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure failure = (MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure) params;
            hq.b bVar3 = new hq.b(getSwid(), (String) null, section, params.getEventName(), failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key5 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 == null) {
                facilityId3 = "";
            }
            map3.put(key5, facilityId3);
            String key6 = lq.a.Sku.getKey();
            String sku3 = failure.getSku();
            map3.put(key6, sku3 != null ? sku3 : "");
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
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
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.scannerManualEnterGoToShoppingBagDescription(begin.getFacilityName(), begin.getNumberOfItemsInBag()), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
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
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void initialization(@NotNull MobileCheckoutScannerEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = nq.a.Scanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Begin begin = (MobileCheckoutScannerEventRecorder.InitializationParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Success success = (MobileCheckoutScannerEventRecorder.InitializationParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.Scanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.Scanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutScannerEventRecorder.InitializationParams.Failure failure = (MobileCheckoutScannerEventRecorder.InitializationParams.Failure) params;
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
    @Override // com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder
    public void toggleFlashLight(@NotNull MobileCheckoutScannerEventRecorder.ToggleFlashLightParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin) {
            String swid = getSwid();
            String section = nq.a.Scanner.getSection();
            String eventName = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin begin = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), begin.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = lq.a.FacilityId.getKey();
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(lq.a.EnableFlashLight.getKey(), String.valueOf(begin.getEnableFlashLight()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success success = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.Scanner.getSection(), eventName2, success.getState(), success.getLogType(), success.getDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = lq.a.FacilityId.getKey();
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(lq.a.EnableFlashLight.getKey(), String.valueOf(success.getEnableFlashLight()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.Scanner.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure failure = (MobileCheckoutScannerEventRecorder.ToggleFlashLightParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), failure.getDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = lq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(lq.a.EnableFlashLight.getKey(), String.valueOf(failure.getEnableFlashLight()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
