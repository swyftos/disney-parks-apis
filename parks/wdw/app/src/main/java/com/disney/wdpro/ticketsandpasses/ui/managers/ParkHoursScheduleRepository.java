package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ui/managers/ParkHoursScheduleRepository;", "", "findParkHours", "", "Lcom/disney/wdpro/facility/model/Schedule;", "date", "Ljava/util/Date;", "tickets-and-passes-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public interface ParkHoursScheduleRepository {
    @NotNull
    List<Schedule> findParkHours(@NotNull Date date);
}
