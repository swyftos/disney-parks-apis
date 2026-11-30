package com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring;

import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pq.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckParams;", "params", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "inventoryCheck", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckParams;)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckHalfStackParams;", "inventoryCheckHalfStack", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$InventoryCheckHalfStackParams;)V", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$Screen;", "screen", "setScreen", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/monitoring/MobileOrderInventoryCheckEventRecorder$Screen;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", "swid", "inventoryCheckEventName", "Ljava/lang/String;", "inventoryCheckHalfStackEventName", "section", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderInventoryCheckEventRecorderImpl implements MobileOrderInventoryCheckEventRecorder {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private String inventoryCheckEventName;

    @NotNull
    private String inventoryCheckHalfStackEventName;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    @NotNull
    private String section;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MobileOrderInventoryCheckEventRecorder.Screen.values().length];
            try {
                iArr[MobileOrderInventoryCheckEventRecorder.Screen.Cart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MobileOrderInventoryCheckEventRecorder.Screen.OrderSummary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MobileOrderInventoryCheckEventRecorder.Screen.PostSubmitRecovery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MobileOrderInventoryCheckEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.a
            public final Object invoke() {
                return MobileOrderInventoryCheckEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
        this.inventoryCheckEventName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.inventoryCheckHalfStackEventName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        this.section = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderInventoryCheckEventRecorderImpl mobileOrderInventoryCheckEventRecorderImpl) {
        return com.disney.wdpro.fnb.commons.util.a.a(mobileOrderInventoryCheckEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder
    public void inventoryCheck(@NotNull MobileOrderInventoryCheckEventRecorder.InventoryCheckParams params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Begin) {
            MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Begin begin = (MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Begin) params;
            b bVar = new b(getSwid(), (String) null, this.section, this.inventoryCheckEventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map = new HashMap();
            map.put(oq.a.FacilityId.getKey(), y.e(begin.getFacilityId()));
            pair = new Pair(bVar, map);
        } else if (params instanceof MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Success) {
            MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Success success = (MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Success) params;
            b bVar2 = new b(getSwid(), (String) null, this.section, this.inventoryCheckEventName, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
            HashMap map2 = new HashMap();
            map2.put(oq.a.FacilityId.getKey(), y.e(success.getFacilityId()));
            map2.put(oq.a.Availability.getKey(), String.valueOf(success.getAvailability()));
            map2.put(oq.a.UnavailableProducts.getKey(), CollectionsKt.joinToString$default(success.getUnavailableProducts(), " | ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            pair = new Pair(bVar2, map2);
        } else {
            if (!(params instanceof MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid = getSwid();
            String str = this.section;
            String str2 = this.inventoryCheckEventName;
            MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Failure failure = (MobileOrderInventoryCheckEventRecorder.InventoryCheckParams.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            String errorType = failure.getErrorType();
            Throwable throwable = failure.getThrowable();
            b bVar3 = new b(swid, (String) null, str, str2, state, logType, (String) null, throwable != null ? throwable.getMessage() : null, errorType, 66, (DefaultConstructorMarker) null);
            HashMap map3 = new HashMap();
            map3.put(oq.a.FacilityId.getKey(), y.e(failure.getFacilityId()));
            map3.put(oq.a.StackTrace.getKey(), z.a(failure.getThrowable()));
            pair = new Pair(bVar3, map3);
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder
    public void inventoryCheckHalfStack(@NotNull MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams.Success success = (MobileOrderInventoryCheckEventRecorder.InventoryCheckHalfStackParams.Success) params;
        b bVar = new b(getSwid(), (String) null, this.section, this.inventoryCheckHalfStackEventName, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(oq.a.FacilityId.getKey(), y.e(success.getFacilityId()));
        String key = oq.a.Action.getKey();
        String action = success.getAction();
        if (action == null) {
            action = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        map.put(key, action);
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.monitoring.MobileOrderInventoryCheckEventRecorder
    public void setScreen(@NotNull MobileOrderInventoryCheckEventRecorder.Screen screen) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(screen, "screen");
        int i = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        if (i == 1) {
            this.inventoryCheckEventName = pq.a.InventoryCheck.getEvent();
            this.inventoryCheckHalfStackEventName = pq.a.InventoryCheckHalfStack.getEvent();
            this.section = qq.a.Cart.getSection();
        } else {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.inventoryCheckEventName = g.InventoryCheck.getEvent();
            this.inventoryCheckHalfStackEventName = g.InventoryCheckHalfStack.getEvent();
            this.section = qq.a.OrderSummary.getSection();
        }
    }
}
