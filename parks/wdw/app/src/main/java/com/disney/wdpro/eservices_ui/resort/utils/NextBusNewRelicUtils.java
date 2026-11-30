package com.disney.wdpro.eservices_ui.resort.utils;

import com.disney.wdpro.analytics.o;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/utils/NextBusNewRelicUtils;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", NextBusNewRelicUtils.IS_RESERVATION_ONGOING, "", "reservationId", "swid", "shouldHideBusTimes", "shouldShowBusTimes", "", "trackShowNextBusCTA", "(ZLjava/lang/String;Ljava/lang/String;ZZ)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class NextBusNewRelicUtils {

    @NotNull
    public static final String IS_RESERVATION_ONGOING = "isReservationOngoing";

    @NotNull
    public static final String RESERVATION_ID = "reservationId";

    @NotNull
    public static final String SHOULD_DISPLAY_BUS_TIMES_CTA = "ShouldDisplayBusTimesCTA";

    @NotNull
    public static final String SHOULD_HIDE_BUS_TIMES_CTA = "shouldHideBusTimesCTAForFacilityId";

    @NotNull
    public static final String SHOULD_SHOW_BUS_TIMES_CTA = "shouldShowBusTimesCTA";

    @NotNull
    public static final String SWID = "swid";

    @NotNull
    private final o crashHelper;

    @Inject
    public NextBusNewRelicUtils(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @NotNull
    public o getCrashHelper() {
        return this.crashHelper;
    }

    public void trackShowNextBusCTA(boolean isReservationOngoing, @Nullable String reservationId, @Nullable String swid, boolean shouldHideBusTimes, boolean shouldShowBusTimes) {
        HashMap map = new HashMap();
        map.put(IS_RESERVATION_ONGOING, Boolean.valueOf(isReservationOngoing));
        map.put(SHOULD_HIDE_BUS_TIMES_CTA, Boolean.valueOf(shouldHideBusTimes));
        map.put(SHOULD_SHOW_BUS_TIMES_CTA, Boolean.valueOf(shouldShowBusTimes));
        if (reservationId == null) {
            reservationId = "null";
        }
        map.put("reservationId", reservationId);
        map.put("swid", swid);
        getCrashHelper().recordCustomEvent("Mobile_Eservices", SHOULD_DISPLAY_BUS_TIMES_CTA, map);
    }
}
