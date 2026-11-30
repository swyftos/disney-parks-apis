package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", SelfEncodeViewModel.ERROR_CODE_KEY, "swid", "reservationNumber", "", OlciNewRelicUtils.STATUS_CODE, "facilityId", "", "trackOLCIError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "sessionId", "message", "trackDPayError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", ResortConfigurationModel.SUCCESS_KEY, "reservationId", OlciNewRelicUtils.CHECK_IN_SOURCE, "trackCheckInSourceProcess", "(ZLjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciNewRelicUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciNewRelicUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/OlciNewRelicUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public class OlciNewRelicUtils {

    @NotNull
    public static final String CHECK_IN_SOURCE = "checkInSource";

    @NotNull
    private static final String CHECK_IN_SOURCE_PROCESS = "checkInSourceProcess";

    @NotNull
    public static final String DPAY_CARD_ERROR = "CreditCardError";

    @NotNull
    private static final String DPAY_ERROR = "DPayError";

    @NotNull
    public static final String DPAY_GLOBAL_ERRROR = "GenericError";

    @NotNull
    private static final String DPAY_MESSAGE = "message";

    @NotNull
    public static final String DPAY_SESSION_ERROR = "GenericSessionError";

    @NotNull
    private static final String NULL_STRING = "null";

    @NotNull
    private static final String OLCI_ERROR = "OLCIError";

    @NotNull
    public static final String OLCI_ERROR_TYPE_E1 = "E1";

    @NotNull
    public static final String OLCI_ERROR_TYPE_E2 = "E2";

    @NotNull
    public static final String OLCI_ERROR_TYPE_E3 = "E3";

    @NotNull
    public static final String OLCI_ERROR_TYPE_E4 = "E4";

    @NotNull
    public static final String OLCI_ERROR_TYPE_E5 = "E5";

    @NotNull
    public static final String OLCI_SUCCESS = "olciSuccess";

    @NotNull
    public static final String RESERVATION_ID = "reservationId";

    @NotNull
    private static final String SESSION_ID_KEY = "dPaySessionId";

    @NotNull
    private static final String STATUS_CODE = "statusCode";

    @NotNull
    private final o crashHelper;
    public static final int $stable = 8;

    @Inject
    public OlciNewRelicUtils(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    public static /* synthetic */ void trackOLCIError$default(OlciNewRelicUtils olciNewRelicUtils, String str, String str2, String str3, Integer num, String str4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackOLCIError");
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        olciNewRelicUtils.trackOLCIError(str, str2, str3, num, str4);
    }

    @NotNull
    public o getCrashHelper() {
        return this.crashHelper;
    }

    public void trackCheckInSourceProcess(boolean success, @Nullable String reservationId, @NotNull String checkInSource) {
        Intrinsics.checkNotNullParameter(checkInSource, CHECK_IN_SOURCE);
        HashMap map = new HashMap();
        map.put(OLCI_SUCCESS, Boolean.valueOf(success));
        if (reservationId == null) {
            reservationId = NULL_STRING;
        }
        map.put("reservationId", reservationId);
        map.put(CHECK_IN_SOURCE, checkInSource);
        getCrashHelper().recordCustomEvent("Mobile_Eservices", CHECK_IN_SOURCE_PROCESS, map);
    }

    public void trackDPayError(@NotNull String errorCode, @Nullable String swid, @Nullable String reservationNumber, @Nullable String sessionId, @Nullable String message) {
        Intrinsics.checkNotNullParameter(errorCode, SelfEncodeViewModel.ERROR_CODE_KEY);
        HashMap map = new HashMap();
        if (swid != null) {
            map.put("swid", swid);
        }
        map.put(SelfEncodeViewModel.ERROR_CODE_KEY, errorCode);
        if (reservationNumber != null) {
            map.put("reservationId", reservationNumber);
        }
        if (sessionId != null) {
            map.put(SESSION_ID_KEY, sessionId);
        }
        if (message != null) {
            map.put("message", message);
        }
        getCrashHelper().recordCustomEvent("Mobile_Eservices", DPAY_ERROR, map);
    }

    public void trackOLCIError(@Nullable String errorCode, @Nullable String swid, @Nullable String reservationNumber, @Nullable Integer statusCode, @Nullable String facilityId) {
        HashMap map = new HashMap();
        map.put("swid", swid);
        map.put(SelfEncodeViewModel.ERROR_CODE_KEY, errorCode);
        map.put("reservationId", reservationNumber);
        if (statusCode != null) {
            map.put(STATUS_CODE, Integer.valueOf(statusCode.intValue()));
            map.put("facilityId", facilityId);
        }
        getCrashHelper().recordCustomEvent("Mobile_Eservices", OLCI_ERROR, map);
    }
}
