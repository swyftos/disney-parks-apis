package com.disney.wdpro.my_plans_ui.util;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.base.s;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/OlciDateTimeUtils;", "Ljava/io/Serializable;", "<init>", "()V", "Companion", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciDateTimeUtils implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long serialVersionUID = 2600476482722048738L;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/util/OlciDateTimeUtils$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "reservation", "Lcom/disney/wdpro/commons/x;", "time", "", "isOnGoingReservation", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/commons/x;)Z", "", "serialVersionUID", "J", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isOnGoingReservation(@NotNull ResortItem reservation, @NotNull x time) {
            Intrinsics.checkNotNullParameter(reservation, "reservation");
            Intrinsics.checkNotNullParameter(time, "time");
            s.u(reservation, "Reservation should not be null", new Object[0]);
            s.u(time, "Time should not be null", new Object[0]);
            Date time2 = Calendar.getInstance().getTime();
            return time.f(reservation.getStartDateTime(), time2) >= 0 && time.f(time2, reservation.getEndDateTime()) >= 0;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final boolean isOnGoingReservation(@NotNull ResortItem resortItem, @NotNull x xVar) {
        return INSTANCE.isOnGoingReservation(resortItem, xVar);
    }
}
