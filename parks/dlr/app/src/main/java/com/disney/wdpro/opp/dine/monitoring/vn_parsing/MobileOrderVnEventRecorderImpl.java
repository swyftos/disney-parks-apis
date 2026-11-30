package com.disney.wdpro.opp.dine.monitoring.vn_parsing;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorderImpl;
import hq.b;
import hq.c;
import hq.e;
import java.util.HashMap;
import java.util.Map;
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

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u001b\u0010&\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorderImpl;", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder;", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "recorder", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;Lcom/disney/wdpro/httpclient/authentication/f;)V", "", "errorType", "", "throwable", "", "getVnInitializationFailureDescription", "(ILjava/lang/Throwable;)Ljava/lang/String;", "mapVnErrorToDescription", "(I)Ljava/lang/String;", "mapVnErrorToErroTypeString", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList;", "params", "", "parseOrderList", "(Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrderList;)V", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder;", "parseOrder", "(Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$ParseOrder;)V", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket;", "webSocket", "(Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$WebSocket;)V", "Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;", "vnInitialization", "(Lcom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorder$VnInitialization;)V", "Lcom/disney/wdpro/opp/dine/monitoring/MobileOrderEventRecorder;", "Lcom/disney/wdpro/httpclient/authentication/f;", "swid$delegate", "Lkotlin/Lazy;", "getSwid", "()Ljava/lang/String;", ServicesConstants.URL_PARAM_SWID, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderVnEventRecorderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderVnEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorderImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,208:1\n216#2,2:209\n*S KotlinDebug\n*F\n+ 1 MobileOrderVnEventRecorderImpl.kt\ncom/disney/wdpro/opp/dine/monitoring/vn_parsing/MobileOrderVnEventRecorderImpl\n*L\n31#1:209,2\n*E\n"})
public final class MobileOrderVnEventRecorderImpl implements MobileOrderVnEventRecorder {

    @NotNull
    private static final String MISSING_FIELDS_LABEL = "Missing Fields: ";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final MobileOrderEventRecorder recorder;

    /* JADX INFO: renamed from: swid$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy swid;
    public static final int $stable = 8;

    @Inject
    public MobileOrderVnEventRecorderImpl(@NotNull MobileOrderEventRecorder mobileOrderEventRecorder, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(mobileOrderEventRecorder, "recorder");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.recorder = mobileOrderEventRecorder;
        this.authenticationManager = fVar;
        this.swid = LazyKt.lazy(new Function0() { // from class: y20.a
            public final Object invoke() {
                return MobileOrderVnEventRecorderImpl.swid_delegate$lambda$0(this.a);
            }
        });
    }

    private final String getSwid() {
        return (String) this.swid.getValue();
    }

    private final String getVnInitializationFailureDescription(int errorType, Throwable throwable) {
        String strA;
        return (throwable == null || (strA = z.a(throwable)) == null) ? mapVnErrorToDescription(errorType) : strA;
    }

    private final String mapVnErrorToDescription(int errorType) {
        switch (errorType) {
            case -1:
                return "UNKNOWN";
            case 0:
            default:
                return "UNKNOWN";
            case 1:
                return "USER_LOGIN_ERROR";
            case 2:
                return "CONNECTION_ERROR";
            case 3:
                return "VN_CORE_MODULE_ERROR";
            case 4:
                return "VN_LOCATION_MODULE_ERROR";
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return "VN_FM_MODULE_ERROR";
            case OppOrderState.CANCELLED /* 6 */:
                return "VNSdkInitializationError - claims jwt failed error";
        }
    }

    private final String mapVnErrorToErroTypeString(int errorType) {
        switch (errorType) {
            case -1:
                return "unknown";
            case 0:
            default:
                return "unknown";
            case 1:
                return "userloginError";
            case 2:
                return "connectionError";
            case 3:
                return "vnCoreModuleError";
            case 4:
                return "vnLocationModuleError";
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return "vnFmModuleError";
            case OppOrderState.CANCELLED /* 6 */:
                return "JwtClaim";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String swid_delegate$lambda$0(MobileOrderVnEventRecorderImpl mobileOrderVnEventRecorderImpl) {
        return a.a(mobileOrderVnEventRecorderImpl.authenticationManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder
    public void parseOrder(@NotNull MobileOrderVnEventRecorder.ParseOrder params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderVnEventRecorder.ParseOrder.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = qq.a.VnParsing.getSection();
        String eventName = params.getEventName();
        MobileOrderVnEventRecorder.ParseOrder.Failure failure = (MobileOrderVnEventRecorder.ParseOrder.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, failure.getErrorDescription(), (String) null, 322, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        String key = oq.a.OrderUUID.getKey();
        String orderUUID = failure.getOrderUUID();
        if (orderUUID == null) {
            orderUUID = "";
        }
        map.put(key, orderUUID);
        String key2 = oq.a.FacilityId.getKey();
        String facilityId = failure.getFacilityId();
        map.put(key2, facilityId != null ? facilityId : "");
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    @Override // com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder
    public void parseOrderList(@NotNull MobileOrderVnEventRecorder.ParseOrderList params) throws NoWhenBranchMatchedException {
        String strA;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderVnEventRecorder.ParseOrderList.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        MobileOrderVnEventRecorder.ParseOrderList.Failure failure = (MobileOrderVnEventRecorder.ParseOrderList.Failure) params;
        Map<String, String> ordersMissingData = failure.getOrdersMissingData();
        if (ordersMissingData != null) {
            for (Map.Entry<String, String> entry : ordersMissingData.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String swid = getSwid();
                String section = qq.a.VnParsing.getSection();
                String eventName = params.getEventName();
                c state = failure.getState();
                e logType = failure.getLogType();
                if (value != null) {
                    strA = MISSING_FIELDS_LABEL + value;
                    if (strA == null) {
                        strA = z.a(failure.getError());
                    }
                } else {
                    strA = z.a(failure.getError());
                }
                b bVar = new b(swid, (String) null, section, eventName, state, logType, (String) null, strA, (String) null, 322, (DefaultConstructorMarker) null);
                HashMap map = new HashMap();
                String key2 = oq.a.OrderUUID.getKey();
                if (key == null) {
                    key = "";
                }
                map.put(key2, key);
                Pair pair = new Pair(bVar, map);
                this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder
    public void vnInitialization(@NotNull MobileOrderVnEventRecorder.VnInitialization params) throws NoWhenBranchMatchedException {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof MobileOrderVnEventRecorder.VnInitialization.Begin) {
            String swid = getSwid();
            String section = qq.a.Manager.getSection();
            String eventName = params.getEventName();
            MobileOrderVnEventRecorder.VnInitialization.Begin begin = (MobileOrderVnEventRecorder.VnInitialization.Begin) params;
            pair = new Pair(new b(swid, (String) null, section, eventName, begin.getState(), begin.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null), new HashMap());
        } else if (params instanceof MobileOrderVnEventRecorder.VnInitialization.Success) {
            String swid2 = getSwid();
            String section2 = qq.a.Manager.getSection();
            String eventName2 = params.getEventName();
            MobileOrderVnEventRecorder.VnInitialization.Success success = (MobileOrderVnEventRecorder.VnInitialization.Success) params;
            pair = new Pair(new b(swid2, (String) null, section2, eventName2, success.getState(), success.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null), new HashMap());
        } else {
            if (!(params instanceof MobileOrderVnEventRecorder.VnInitialization.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            String swid3 = getSwid();
            String section3 = qq.a.Manager.getSection();
            String eventName3 = params.getEventName();
            MobileOrderVnEventRecorder.VnInitialization.Failure failure = (MobileOrderVnEventRecorder.VnInitialization.Failure) params;
            c state = failure.getState();
            e logType = failure.getLogType();
            Integer errorType = failure.getErrorType();
            String vnInitializationFailureDescription = getVnInitializationFailureDescription(errorType != null ? errorType.intValue() : -1, failure.getError());
            Integer errorType2 = failure.getErrorType();
            pair = new Pair(new b(swid3, (String) null, section3, eventName3, state, logType, (String) null, vnInitializationFailureDescription, mapVnErrorToErroTypeString(errorType2 != null ? errorType2.intValue() : -1), 66, (DefaultConstructorMarker) null), new HashMap());
        }
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.opp.dine.monitoring.vn_parsing.MobileOrderVnEventRecorder
    public void webSocket(@NotNull MobileOrderVnEventRecorder.WebSocket params) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params instanceof MobileOrderVnEventRecorder.WebSocket.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        String swid = getSwid();
        String section = qq.a.Manager.getSection();
        String eventName = params.getEventName();
        MobileOrderVnEventRecorder.WebSocket.Failure failure = (MobileOrderVnEventRecorder.WebSocket.Failure) params;
        b bVar = new b(swid, (String) null, section, eventName, failure.getState(), failure.getLogType(), (String) null, (String) null, (String) null, 450, (DefaultConstructorMarker) null);
        HashMap map = new HashMap();
        map.put(oq.a.Initialized.getKey(), String.valueOf(failure.getInitialized()));
        Pair pair = new Pair(bVar, map);
        this.recorder.recordEvent((b) pair.component1(), (HashMap) pair.component2());
    }
}
