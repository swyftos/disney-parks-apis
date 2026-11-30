package com.disney.wdpro.opp.dine.monitoring.cart;

import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.utils.NrMonitoringExtKt;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder;
import hq.b;
import hq.c;
import hq.e;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 22\u00020\u0001:\u000232B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010\f2\b\u0010'\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u001b\u00101\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "inventoryCheckEventRecorder", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;)V", "", "isCustomEvent", "", "getApplicability", "(Z)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;", "params", "", "orderTotal", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$OrderTotalParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;", "fetchProfile", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$FetchProfileParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;", "upsell", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Upsell;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;", "login", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Login;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;", "DDPBalance", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$DDPBalanceParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;", "cloneAndAddProduct", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$CloneAndAddProductToCartParams;)V", "Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;", "applicability", "(Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorder$Applicability;)V", "action", "facilityId", "inventorCheckHalfStack", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "Companion", "EventType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartEventRecorderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
public final class MobileOrderCartEventRecorderImpl implements MobileOrderCartEventRecorder {

    @NotNull
    private static final String UPSELL_ERROR = "Upsell";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderInventoryCheckEventRecorder inventoryCheckEventRecorder;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl$Companion;", "", "<init>", "()V", "UPSELL_ERROR", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/cart/MobileOrderCartEventRecorderImpl$EventType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DefaultApplicability", "CustomApplicability", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EventType {
        DefaultApplicability("Default"),
        CustomApplicability("Custom");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String key;

        EventType(String str) {
            this.key = str;
        }

        @NotNull
        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    @Inject
    public MobileOrderCartEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar, @NotNull MobileOrderInventoryCheckEventRecorder mobileOrderInventoryCheckEventRecorder) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(mobileOrderInventoryCheckEventRecorder, "inventoryCheckEventRecorder");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.inventoryCheckEventRecorder = mobileOrderInventoryCheckEventRecorder;
        mobileOrderInventoryCheckEventRecorder.setScreen(MobileOrderInventoryCheckEventRecorder.Screen.Cart);
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.monitoring.cart.a
            public final Object invoke() {
                return MobileOrderCartEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getApplicability(boolean isCustomEvent) {
        return isCustomEvent ? EventType.CustomApplicability.getKey() : EventType.DefaultApplicability.getKey();
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderCartEventRecorderImpl mobileOrderCartEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderCartEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void DDPBalance(@NotNull MobileOrderCartEventRecorder.DDPBalanceParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.DDPBalanceParams.Begin) {
            MobileOrderCartEventRecorder.DDPBalanceParams.Begin begin = (MobileOrderCartEventRecorder.DDPBalanceParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String offerId = begin.getOfferId();
            if (offerId != null) {
            }
            String facilityId = begin.getFacilityId();
            if (facilityId != null) {
                map.put(oq.a.FacilityId.getKey(), facilityId);
            }
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderCartEventRecorder.DDPBalanceParams.Success) {
            MobileOrderCartEventRecorder.DDPBalanceParams.Success success = (MobileOrderCartEventRecorder.DDPBalanceParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String offerId2 = success.getOfferId();
            if (offerId2 != null) {
            }
            String facilityId2 = success.getFacilityId();
            if (facilityId2 != null) {
            }
            map2.put(oq.a.DinePlanState.getKey(), NrMonitoringExtKt.mapToEvent(success.getDinePlanStatus()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.DDPBalanceParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            MobileOrderCartEventRecorder.DDPBalanceParams.Failure failure = (MobileOrderCartEventRecorder.DDPBalanceParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            b bVar3 = new b(swid, (String) null, section, params.getEventName(), state, logType, (String) null, z.a(failure.getErrorDescription()), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String offerId3 = failure.getOfferId();
            if (offerId3 != null) {
            }
            String facilityId3 = failure.getFacilityId();
            if (facilityId3 != null) {
            }
            map3.put(oq.a.DinePlanState.getKey(), NrMonitoringExtKt.mapToEvent(failure.getDinePlanStatus()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void applicability(@NotNull MobileOrderCartEventRecorder.Applicability params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.Applicability.Begin) {
            b bVar = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), c.Begin, e.INFO, (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            String key = oq.a.FacilityId.getKey();
            MobileOrderCartEventRecorder.Applicability.Begin begin = (MobileOrderCartEventRecorder.Applicability.Begin) params;
            String facilityId = begin.getFacilityId();
            map.put(key, facilityId != null ? facilityId : "");
            map.put(oq.a.ApplicabilityEvent.getKey(), getApplicability(begin.getIsCustomEvent()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderCartEventRecorder.Applicability.Success) {
            b bVar2 = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), c.Success, e.INFO, (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            String key2 = oq.a.FacilityId.getKey();
            MobileOrderCartEventRecorder.Applicability.Success success = (MobileOrderCartEventRecorder.Applicability.Success) params;
            String facilityId2 = success.getFacilityId();
            map2.put(key2, facilityId2 != null ? facilityId2 : "");
            map2.put(oq.a.ApplicabilityEvent.getKey(), getApplicability(success.getIsCustomEvent()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.Applicability.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            c cVar = c.Failure;
            e eVar = e.ERROR;
            MobileOrderCartEventRecorder.Applicability.Failure failure = (MobileOrderCartEventRecorder.Applicability.Failure) params;
            Throwable error = failure.getError();
            b bVar3 = new b(swid, (String) null, section, eventName, cVar, eVar, (String) null, error != null ? error.getMessage() : null, (String) null, 322, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            String key3 = oq.a.FacilityId.getKey();
            String facilityId3 = failure.getFacilityId();
            map3.put(key3, facilityId3 != null ? facilityId3 : "");
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getError()));
            map3.put(oq.a.ApplicabilityEvent.getKey(), getApplicability(failure.getIsCustomEvent()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void cloneAndAddProduct(@NotNull MobileOrderCartEventRecorder.CloneAndAddProductToCartParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Success) {
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Success success = (MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Success) params;
            b bVar = new b(swid, (String) null, section, eventName, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            pair = new Pair(bVar, map);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid2 = getSwid();
            String section2 = qq.a.Cart.getSection();
            String eventName2 = params.getEventName();
            MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Failure failure = (MobileOrderCartEventRecorder.CloneAndAddProductToCartParams.Failure) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), failure.getErrorType().name(), 66, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map2.put(oq.a.ItemUUID.getKey(), failure.getProductId());
            map2.put(oq.a.ItemName.getKey(), failure.getProductName());
            map2.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            pair = new Pair(bVar2, map2);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void fetchProfile(@NotNull MobileOrderCartEventRecorder.FetchProfileParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.FetchProfileParams.Begin) {
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            MobileOrderCartEventRecorder.FetchProfileParams.Begin begin = (MobileOrderCartEventRecorder.FetchProfileParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), begin.getFacilityId());
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderCartEventRecorder.FetchProfileParams.Success) {
            String swid2 = getSwid();
            String section2 = qq.a.Cart.getSection();
            String eventName2 = params.getEventName();
            MobileOrderCartEventRecorder.FetchProfileParams.Success success = (MobileOrderCartEventRecorder.FetchProfileParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.FetchProfileParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = qq.a.Cart.getSection();
            String eventName3 = params.getEventName();
            MobileOrderCartEventRecorder.FetchProfileParams.Failure failure = (MobileOrderCartEventRecorder.FetchProfileParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String strName = failure.getErrorType().name();
            Throwable error = failure.getError();
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, error != null ? error.getMessage() : null, strName, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getError()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void inventorCheckHalfStack(@Nullable String action, @Nullable String facilityId) {
        this.inventoryCheckEventRecorder.inventoryCheckHalfStack(new MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams.Success((c) null, (e) null, facilityId, action, 3, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void login(@NotNull MobileOrderCartEventRecorder.Login params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.Login.Success) {
            b bVar = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), c.Success, e.INFO, (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), ((MobileOrderCartEventRecorder.Login.Success) params).getFacilityId());
            pair = new Pair(bVar, map);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.Login.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            c cVar = c.Failure;
            e eVar = e.ERROR;
            MobileOrderCartEventRecorder.Login.Failure failure = (MobileOrderCartEventRecorder.Login.Failure) params;
            String strName = failure.getErrorType().name();
            Throwable error = failure.getError();
            b bVar2 = new b(swid, (String) null, section, eventName, cVar, eVar, (String) null, error != null ? error.getMessage() : null, strName, 66, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map2.put(oq.a.StackTrace.getKey(), z.a(failure.getError()));
            pair = new Pair(bVar2, map2);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void orderTotal(@NotNull MobileOrderCartEventRecorder.OrderTotalParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.OrderTotalParams.Begin) {
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            MobileOrderCartEventRecorder.OrderTotalParams.Begin begin = (MobileOrderCartEventRecorder.OrderTotalParams.Begin) params;
            b bVar = new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), begin.getFacilityId());
            String products = begin.getProducts();
            if (products != null) {
                map.put(oq.a.Products.getKey(), products);
            }
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderCartEventRecorder.OrderTotalParams.Success) {
            String swid2 = getSwid();
            String section2 = qq.a.Cart.getSection();
            String eventName2 = params.getEventName();
            MobileOrderCartEventRecorder.OrderTotalParams.Success success = (MobileOrderCartEventRecorder.OrderTotalParams.Success) params;
            b bVar2 = new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            String key = oq.a.AppSessionId.getKey();
            String sessionId = success.getSessionId();
            if (sessionId == null) {
                sessionId = "";
            }
            map2.put(key, sessionId);
            map2.put(oq.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.OrderTotalParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = qq.a.Cart.getSection();
            String eventName3 = params.getEventName();
            MobileOrderCartEventRecorder.OrderTotalParams.Failure failure = (MobileOrderCartEventRecorder.OrderTotalParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String strName = failure.getErrorType().name();
            String errorDescription = failure.getErrorDescription();
            if (errorDescription == null) {
                Throwable throwable = failure.getThrowable();
                errorDescription = throwable != null ? throwable.getMessage() : null;
            }
            b bVar3 = new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, errorDescription, strName, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            if (failure.getErrorCode() != null) {
            }
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.cart.MobileOrderCartEventRecorder
    public void upsell(@NotNull MobileOrderCartEventRecorder.Upsell params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderCartEventRecorder.Upsell.Success) {
            b bVar = new b(getSwid(), (String) null, qq.a.Cart.getSection(), params.getEventName(), c.Success, e.INFO, (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            MobileOrderCartEventRecorder.Upsell.Success success = (MobileOrderCartEventRecorder.Upsell.Success) params;
            map.put(oq.a.FacilityId.getKey(), success.getFacilityId());
            map.put(oq.a.UpsellProductId.getKey(), success.getId());
            map.put(oq.a.DinePlanOnly.getKey(), String.valueOf(success.getDinePlanOnly()));
            pair = new Pair(bVar, map);
        } else {
            if (!(params instanceof MobileOrderCartEventRecorder.Upsell.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String section = qq.a.Cart.getSection();
            String eventName = params.getEventName();
            c cVar = c.Failure;
            e eVar = e.ERROR;
            MobileOrderCartEventRecorder.Upsell.Failure failure = (MobileOrderCartEventRecorder.Upsell.Failure) params;
            Throwable error = failure.getError();
            b bVar2 = new b(swid, (String) null, section, eventName, cVar, eVar, (String) null, error != null ? error.getMessage() : null, UPSELL_ERROR, 66, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), failure.getFacilityId());
            map2.put(oq.a.StackTrace.getKey(), z.a(failure.getError()));
            map2.put(oq.a.DinePlanOnly.getKey(), String.valueOf(failure.getDinePlanOnly()));
            pair = new Pair(bVar2, map2);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
