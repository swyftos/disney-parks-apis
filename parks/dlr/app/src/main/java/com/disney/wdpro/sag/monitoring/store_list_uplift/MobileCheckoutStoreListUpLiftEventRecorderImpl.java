package com.disney.wdpro.sag.monitoring.store_list_uplift;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ref_unify_messaging.model.b;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorderImpl;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "resourceWrapper", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "storeListUpliftApiClient", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;)V", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder$PageLoadParams;", "params", "", "pageLoad", "(Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder$PageLoadParams;)V", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", b.EXTRA_SWID, "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MobileCheckoutStoreListUpLiftEventRecorderImpl implements MobileCheckoutStoreListUpLiftEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileCheckoutEventRecorder recorder;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper resourceWrapper;

    @NotNull
    private final StoreListUpliftApiClient storeListUpliftApiClient;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileCheckoutStoreListUpLiftEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull f fVar, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull StoreListUpliftApiClient storeListUpliftApiClient) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(storeListUpliftApiClient, "storeListUpliftApiClient");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = fVar;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.storeListUpliftApiClient = storeListUpliftApiClient;
        this.swid = LazyKt.lazy(new Function0() { // from class: u60.a
            public final Object invoke() {
                return MobileCheckoutStoreListUpLiftEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileCheckoutStoreListUpLiftEventRecorderImpl mobileCheckoutStoreListUpLiftEventRecorderImpl) {
        return a.a(mobileCheckoutStoreListUpLiftEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorder
    public void pageLoad(@NotNull MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        String facilitiesEndpoint = this.storeListUpliftApiClient.getFacilitiesEndpoint();
        if (params instanceof MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin) {
            String swid = getSwid();
            String section = nq.a.LandingPage.getSection();
            String eventName = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin begin = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin) params;
            hq.b bVar = new hq.b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadBeginDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(lq.a.Endpoint.getKey(), facilitiesEndpoint);
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success) {
            String swid2 = getSwid();
            String section2 = nq.a.LandingPage.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success success = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success) params;
            hq.b bVar2 = new hq.b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadSuccessDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(lq.a.Endpoint.getKey(), facilitiesEndpoint);
            map2.put(lq.a.StoreGroupCount.getKey(), String.valueOf(success.getStoreGroupCount()));
            map2.put(lq.a.StoreCount.getKey(), String.valueOf(success.getStoreCount()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = nq.a.LandingPage.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure failure = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure) params;
            hq.b bVar3 = new hq.b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadFailureDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(lq.a.Endpoint.getKey(), facilitiesEndpoint);
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((hq.b) pair.component1(), (HashMap) pair.component2());
    }
}
