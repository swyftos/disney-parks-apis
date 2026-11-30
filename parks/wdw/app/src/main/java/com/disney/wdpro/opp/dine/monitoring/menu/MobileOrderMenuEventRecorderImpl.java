package com.disney.wdpro.opp.dine.monitoring.menu;

import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xq.b;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0017H\u0016JD\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0019j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "recorder", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", ServicesConstants.URL_PARAM_SWID, "", "getSwid", "()Ljava/lang/String;", "swid$delegate", "Lkotlin/Lazy;", "loadIcon", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams;", "loadImage", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams;", "thawOffer", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams;", "ddpBalance", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "setExtraParamsDDPBalance", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", ServicesConstants.OFFER_ID, "facilityId", "mapToEvent", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMobileOrderMenuEventRecorderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderMenuEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n1#2:155\n*E\n"})
public final class MobileOrderMenuEventRecorderImpl implements MobileOrderMenuEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Inject
    public MobileOrderMenuEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = authenticationManager;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.menu.a
            public final Object invoke() {
                return MobileOrderMenuEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    private final HashMap<String, String> setExtraParamsDDPBalance(String offerId, String facilityId, String mapToEvent) {
        HashMap<String, String> map = new HashMap<>();
        if (offerId != null) {
            map.put(er.a.OfferId.getKey(), offerId);
        }
        if (facilityId != null) {
            map.put(er.a.FacilityId.getKey(), facilityId);
        }
        if (mapToEvent != null) {
            map.put(er.a.DinePlanState.getKey(), mapToEvent);
        }
        return map;
    }

    static /* synthetic */ HashMap setExtraParamsDDPBalance$default(MobileOrderMenuEventRecorderImpl mobileOrderMenuEventRecorderImpl, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return mobileOrderMenuEventRecorderImpl.setExtraParamsDDPBalance(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderMenuEventRecorderImpl mobileOrderMenuEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderMenuEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder
    public void ddpBalance(@NotNull MobileOrderMenuEventRecorder.DDPBalanceParams params) throws NoWhenBranchMatchedException {
        MobileOrderMenuEventRecorderImpl mobileOrderMenuEventRecorderImpl;
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderMenuEventRecorder.DDPBalanceParams.Begin) {
            MobileOrderMenuEventRecorder.DDPBalanceParams.Begin begin = (MobileOrderMenuEventRecorder.DDPBalanceParams.Begin) params;
            mobileOrderMenuEventRecorderImpl = this;
            pair = new Pair(new b(getSwid(), (String) null, gr.a.Menu.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null), setExtraParamsDDPBalance$default(this, begin.getOfferId(), begin.getFacilityId(), null, 4, null));
        } else {
            mobileOrderMenuEventRecorderImpl = this;
            if (params instanceof MobileOrderMenuEventRecorder.DDPBalanceParams.Success) {
                MobileOrderMenuEventRecorder.DDPBalanceParams.Success success = (MobileOrderMenuEventRecorder.DDPBalanceParams.Success) params;
                pair = new Pair(new b(mobileOrderMenuEventRecorderImpl.getSwid(), (String) null, gr.a.Menu.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null), mobileOrderMenuEventRecorderImpl.setExtraParamsDDPBalance(success.getOfferId(), success.getFacilityId(), NrMonitoringExtKt.mapToEvent(success.getDinePlanStatus())));
            } else {
                if (!(params instanceof MobileOrderMenuEventRecorder.DDPBalanceParams.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                String swid = mobileOrderMenuEventRecorderImpl.getSwid();
                String section = gr.a.Menu.getSection();
                MobileOrderMenuEventRecorder.DDPBalanceParams.Failure failure = (MobileOrderMenuEventRecorder.DDPBalanceParams.Failure) params;
                c state = failure.getState();
                e logType = failure.getLogType();
                pair = new Pair(new b(swid, (String) null, section, params.getEventName(), state, logType, (String) null, z.a(failure.getErrorDescription()), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null), mobileOrderMenuEventRecorderImpl.setExtraParamsDDPBalance(failure.getOfferId(), failure.getFacilityId(), NrMonitoringExtKt.mapToEvent(failure.getDinePlanStatus())));
            }
        }
        mobileOrderMenuEventRecorderImpl.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder
    public void loadIcon(@NotNull MobileOrderMenuEventRecorder.LoadIconParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderMenuEventRecorder.LoadIconParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.Menu.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuEventRecorder.LoadIconParams.Failure failure = (MobileOrderMenuEventRecorder.LoadIconParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = er.a.CategoryName.getKey();
        String categoryName = failure.getCategoryName();
        if (categoryName == null) {
            categoryName = "";
        }
        map.put(key, categoryName);
        String key2 = er.a.CategoryUuid.getKey();
        String categoryId = failure.getCategoryId();
        if (categoryId == null) {
            categoryId = "";
        }
        map.put(key2, categoryId);
        String key3 = er.a.Url.getKey();
        String url = failure.getUrl();
        if (url == null) {
            url = "";
        }
        map.put(key3, url);
        String key4 = er.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        map.put(key4, facilityId != null ? facilityId : "");
        Pair pair = new Pair(bVar, map);
        b bVar2 = (b) pair.component1();
        HashMap map2 = (HashMap) pair.component2();
        LogInstrumentation.e("MenuEventRecorder", bVar2.f() + " - " + map2);
        this.recorder.recordEvent(bVar2, map2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder
    public void loadImage(@NotNull MobileOrderMenuEventRecorder.LoadImageParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderMenuEventRecorder.LoadImageParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.Menu.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuEventRecorder.LoadImageParams.Failure failure = (MobileOrderMenuEventRecorder.LoadImageParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = er.a.ItemName.getKey();
        String productName = failure.getProductName();
        if (productName == null) {
            productName = "";
        }
        map.put(key, productName);
        String key2 = er.a.ItemUUID.getKey();
        String productId = failure.getProductId();
        if (productId == null) {
            productId = "";
        }
        map.put(key2, productId);
        String key3 = er.a.Url.getKey();
        String url = failure.getUrl();
        if (url == null) {
            url = "";
        }
        map.put(key3, url);
        String key4 = er.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        map.put(key4, facilityId != null ? facilityId : "");
        Pair pair = new Pair(bVar, map);
        b bVar2 = (b) pair.component1();
        HashMap map2 = (HashMap) pair.component2();
        LogInstrumentation.e("MenuEventRecorder", bVar2.f() + " - " + map2);
        this.recorder.recordEvent(bVar2, map2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder
    public void thawOffer(@NotNull MobileOrderMenuEventRecorder.ThawOfferParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderMenuEventRecorder.ThawOfferParams.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = gr.a.Menu.getSection();
        String eventName = params.getEventName();
        MobileOrderMenuEventRecorder.ThawOfferParams.Failure failure = (MobileOrderMenuEventRecorder.ThawOfferParams.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription().name(), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = er.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        if (facilityId == null) {
            facilityId = "";
        }
        map.put(key, facilityId);
        Pair pair = new Pair(bVar, map);
        b bVar2 = (b) pair.component1();
        HashMap map2 = (HashMap) pair.component2();
        LogInstrumentation.e("MenuEventRecorder", bVar2.f() + " - " + map2);
        this.recorder.recordEvent(bVar2, map2);
    }
}
