package com.disney.wdpro.sag.monitoring.store_list_uplift;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.store_list_uplift.MobileCheckoutStoreListUpLiftEventRecorderImpl;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorderImpl;", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder;", "recorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "resourceWrapper", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "storeListUpliftApiClient", "Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;", "<init>", "(Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/store_list_uplift/data/api/StoreListUpliftApiClient;)V", "swid", "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "pageLoad", "", "params", "Lcom/disney/wdpro/sag/monitoring/store_list_uplift/MobileCheckoutStoreListUpLiftEventRecorder$PageLoadParams;", "scan-and-go-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileCheckoutStoreListUpLiftEventRecorderImpl implements MobileCheckoutStoreListUpLiftEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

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
    public MobileCheckoutStoreListUpLiftEventRecorderImpl(@NotNull MobileCheckoutEventRecorder mobileCheckoutEventRecorder, @NotNull AuthenticationManager authenticationManager, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull StoreListUpliftApiClient storeListUpliftApiClient) {
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(storeListUpliftApiClient, "storeListUpliftApiClient");
        this.recorder = mobileCheckoutEventRecorder;
        this.authenticationManager = authenticationManager;
        this.resourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.storeListUpliftApiClient = storeListUpliftApiClient;
        this.swid = LazyKt.lazy(new Function0() { // from class: o70.a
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
            String section = dr.a.LandingPage.getSection();
            String eventName = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin begin = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadBeginDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(br.a.Endpoint.getKey(), facilitiesEndpoint);
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success) {
            String swid2 = getSwid();
            String section2 = dr.a.LandingPage.getSection();
            String eventName2 = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success success = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadSuccessDescription(), (String) null, (String) null, 386, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(br.a.Endpoint.getKey(), facilitiesEndpoint);
            map2.put(br.a.StoreGroupCount.getKey(), String.valueOf(success.getStoreGroupCount()));
            map2.put(br.a.StoreCount.getKey(), String.valueOf(success.getStoreCount()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = dr.a.LandingPage.getSection();
            String eventName3 = params.getEventName();
            MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure failure = (MobileCheckoutStoreListUpLiftEventRecorder.PageLoadParams.Failure) params;
            b bVar3 = new b(swid3, (String) null, section3, eventName3, failure.getState(), failure.getLogType(), this.resourceWrapper.getStoreListUpLiftPageLoadFailureDescription(), failure.getErrorDescription(), failure.getErrorType().name(), 2, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(br.a.Endpoint.getKey(), facilitiesEndpoint);
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
