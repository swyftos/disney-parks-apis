package com.disney.wdpro.sag.monitoring.store_list;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorderImpl;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$InitializationParams;", "selectStore", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$SelectStoreParams;", "purchaseHistory", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$PurchaseHistoryParams;", "close", "Lcom/disney/wdpro/sag/monitoring/store_list/MobileCheckoutStoreListEventRecorder$CloseParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutStoreListEventRecorderImpl implements MobileCheckoutStoreListEventRecorder {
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
    public MobileCheckoutStoreListEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.swid = LazyKt.lazy(new Function0() { // from class: n70.a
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
        String section = dr.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.CloseParams.Begin begin = (MobileCheckoutStoreListEventRecorder.CloseParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.getStoreListCloseListBeginDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void initialization(@NotNull MobileCheckoutStoreListEventRecorder.InitializationParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Begin) {
            String swid = getSwid();
            String section = dr.a.StoreList.getSection();
            String eventName = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Begin begin = (MobileCheckoutStoreListEventRecorder.InitializationParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationBeginDescription());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Success) {
            String swid2 = getSwid();
            String eventName2 = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Success success = (MobileCheckoutStoreListEventRecorder.InitializationParams.Success) params;
            b bVar2 = new b(swid2, (String) null, dr.a.StoreList.getSection(), eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(br.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationSuccessfulDescription());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutStoreListEventRecorder.InitializationParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section2 = dr.a.StoreList.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutStoreListEventRecorder.InitializationParams.Failure failure = (MobileCheckoutStoreListEventRecorder.InitializationParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section2, eventName3, failure.getState(), failure.getLogType(), (String) null, (String) null, failure.getErrorType().name(), 194, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(br.a.Description.getKey(), this.resourceWrapper.getStoreListInitializationFailureDescription());
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void purchaseHistory(@NotNull MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin begin = (MobileCheckoutStoreListEventRecorder.PurchaseHistoryParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.getStoreListPurchaseHistoryBeginDescription());
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list.MobileCheckoutStoreListEventRecorder
    public void selectStore(@NotNull MobileCheckoutStoreListEventRecorder.SelectStoreParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = dr.a.StoreList.getSection();
        String eventName = params.getEventName();
        MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin begin = (MobileCheckoutStoreListEventRecorder.SelectStoreParams.Begin) params;
        b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(br.a.Description.getKey(), this.resourceWrapper.storeListSelectStoreBeginDescription(begin.getStoreName(), begin.getStoreId()));
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
