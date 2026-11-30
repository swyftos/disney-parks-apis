package com.disney.wdpro.sag.monitoring.store_list;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$InitializationParams;", "params", "", "initialization", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$InitializationParams;)V", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$SelectStoreParams;", "selectStore", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$SelectStoreParams;)V", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$PurchaseHistoryParams;", "purchaseHistory", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$PurchaseHistoryParams;)V", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$CloseParams;", "close", "(Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$CloseParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutStoreListEventRecorderImpl implements MobileCheckoutStoreListEventRecorder {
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
    public MobileCheckoutStoreListEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: t60.a
            public final Object invoke() {
                return MobileCheckoutStoreListEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutStoreListEventRecorderImpl mobileCheckoutStoreListEventRecorderImpl) {
        return a.a(mobileCheckoutStoreListEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void close(@NotNull MobileCheckoutStoreListEventRecorder.CloseParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutStoreListEventRecorder.CloseParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.CloseParams.Begin begin = (MobileCheckoutStoreListEventRecorder.CloseParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.getStoreListCloseListBeginDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void initialization(@NotNull MobileCheckoutStoreListEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = nq.a.StoreList.getSection();
            String eventName = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Begin begin = (MobileCheckoutStoreListEventRecorder.InitializationParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationBeginDescription());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Success success = (MobileCheckoutStoreListEventRecorder.InitializationParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, nq.a.StoreList.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(lq.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationSuccessfulDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = nq.a.StoreList.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Failure failure = (MobileCheckoutStoreListEventRecorder.InitializationParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(lq.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationFailureDescription());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void purchaseHistory(@NotNull MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin begin = (MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.getStoreListPurchaseHistoryBeginDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void selectStore(@NotNull MobileCheckoutStoreListEventRecorder.SelectStoreParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = nq.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin begin = (MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin) params;
        hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(lq.a.Description.getKey(), this.resourceWrapper.storeListSelectStoreBeginDescription(begin.getStoreName(), begin.getStoreId()));
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
