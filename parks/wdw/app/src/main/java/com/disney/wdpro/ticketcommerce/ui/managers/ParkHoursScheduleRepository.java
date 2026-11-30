package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.facility.model.Schedule;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ParkHoursScheduleRepository {
    List<Schedule> findParkHours(Date date);
}
