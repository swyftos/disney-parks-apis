package com.disney.wdpro.reservation_mods.utils;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.Serializable;
import java.util.Calendar;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes26.dex */
public class DateTimeUtils implements Serializable {
    private static final int RESERVATION_EXPIRED_HOUR = 23;
    private static final long serialVersionUID = 2600476482722048738L;
    private final x time;

    @Inject
    public DateTimeUtils(x xVar) {
        this.time = xVar;
    }

    public boolean isExpiredReservation(ResortItem resortItem) {
        Calendar calendarI = this.time.i();
        calendarI.setTime(resortItem.getEndDateTime());
        calendarI.set(11, RESERVATION_EXPIRED_HOUR);
        calendarI.set(12, 59);
        calendarI.set(13, 59);
        return Calendar.getInstance().getTime().after(calendarI.getTime());
    }
}
