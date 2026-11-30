package com.disney.wdpro.recommender.domain.park_hopping_hours.usecase;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryDefaultParkHoursData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJy\u0010\u001d\u001a\u00020\u001c2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0013j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJK\u0010 \u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0013j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00142\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J^\u0010#\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0013j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0086\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "", "Lcom/disney/wdpro/facility/model/Schedule;", "schedulesList", "", "facilityId", "Ljava/text/SimpleDateFormat;", "outputFormatter", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "hoursMapper", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "scheduleType", "hourTypeLabel", "Ljava/util/Date;", "date", "parkHoppingHours", "", "updateParkHours", "(Ljava/util/List;Ljava/lang/String;Ljava/text/SimpleDateFormat;Ljava/util/HashMap;Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;)V", "schedule", "setHoursToMapper", "(Ljava/text/SimpleDateFormat;Ljava/util/HashMap;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Schedule;)V", "apiParkHoppingHours", "invoke", "(Ljava/lang/String;Ljava/text/SimpleDateFormat;Ljava/util/HashMap;Ljava/util/Date;Ljava/util/List;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderParkHoppingHoursUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderParkHoppingHoursUseCase.kt\ncom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n774#2:111\n865#2,2:112\n295#2,2:114\n295#2,2:116\n295#2,2:118\n*S KotlinDebug\n*F\n+ 1 RecommenderParkHoppingHoursUseCase.kt\ncom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase\n*L\n60#1:111\n60#1:112,2\n67#1:114,2\n86#1:116,2\n92#1:118,2\n*E\n"})
public final class RecommenderParkHoppingHoursUseCase {
    public static final int $stable = 8;

    @NotNull
    private final FacilityManager facilityManager;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public RecommenderParkHoppingHoursUseCase(@NotNull LiveConfigurations liveConfigurations, @NotNull RecommenderThemer recommenderThemer, @NotNull x xVar, @NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        this.liveConfigurations = liveConfigurations;
        this.recommenderThemer = recommenderThemer;
        this.time = xVar;
        this.facilityManager = facilityManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void invoke$default(RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase, String str, SimpleDateFormat simpleDateFormat, HashMap map, Date date, List list, int i, Object obj) {
        if ((i & 16) != 0) {
            list = null;
        }
        recommenderParkHoppingHoursUseCase.invoke(str, simpleDateFormat, map, date, list);
    }

    private final void setHoursToMapper(SimpleDateFormat outputFormatter, HashMap<String, String> hoursMapper, String hourTypeLabel, Schedule schedule) {
        hoursMapper.put(hourTypeLabel, this.recommenderThemer.getString(MerlinStringType.ParkTimeFormattedHoursDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to("startTime", outputFormatter.format(new Date(schedule.getStartDate()))), TuplesKt.to("endTime", outputFormatter.format(new Date(schedule.getEndDate())))})));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    private final void updateParkHours(List<Schedule> schedulesList, String facilityId, SimpleDateFormat outputFormatter, HashMap<String, String> hoursMapper, Schedule.ScheduleType scheduleType, String hourTypeLabel, Date date, List<Schedule> parkHoppingHours) {
        Object next;
        String parkHoppingStartTime;
        List<Schedule> list;
        int parkDaysToShow = this.liveConfigurations.getParkDaysToShow();
        ArrayList arrayList = new ArrayList();
        for (Object obj : schedulesList) {
            if (Intrinsics.areEqual(((Schedule) obj).getFacilityId(), facilityId)) {
                arrayList.add(obj);
            }
        }
        Date dateW = this.time.w();
        Intrinsics.checkNotNullExpressionValue(dateW, "getNowTrimed(...)");
        boolean z = DateTimeUtilsKt.daysToDate(dateW, date) > parkDaysToShow || arrayList.isEmpty();
        String parkHoppingEndTime = null;
        Object obj2 = null;
        Object obj3 = null;
        parkHoppingEndTime = null;
        if (((scheduleType != Schedule.ScheduleType.OPERATING && scheduleType != Schedule.ScheduleType.PARK_HOPPING) || !z) && !arrayList.isEmpty()) {
            if (scheduleType != Schedule.ScheduleType.PARK_HOPPING || (list = parkHoppingHours) == null || list.isEmpty()) {
                for (Object obj4 : arrayList) {
                    Schedule schedule = (Schedule) obj4;
                    if (schedule.getType() == scheduleType && Intrinsics.areEqual(schedule.getFacilityId(), facilityId)) {
                        obj3 = obj4;
                        break;
                    }
                }
                Schedule schedule2 = (Schedule) obj3;
                if (schedule2 != null) {
                    setHoursToMapper(outputFormatter, hoursMapper, hourTypeLabel, schedule2);
                    return;
                }
                return;
            }
            for (Object obj5 : parkHoppingHours) {
                Schedule schedule3 = (Schedule) obj5;
                if (schedule3.getType() == scheduleType && Intrinsics.areEqual(schedule3.getFacilityId(), facilityId)) {
                    obj2 = obj5;
                    break;
                }
            }
            Schedule schedule4 = (Schedule) obj2;
            if (schedule4 != null) {
                setHoursToMapper(outputFormatter, hoursMapper, hourTypeLabel, schedule4);
                return;
            }
            return;
        }
        List<ParkHeaderData> parkHeaders = this.recommenderThemer.getParkHeaders();
        if (parkHeaders != null) {
            Iterator<T> it = parkHeaders.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.contains$default(facilityId, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
            ParkHeaderData parkHeaderData = (ParkHeaderData) next;
            if (parkHeaderData != null) {
                Schedule.ScheduleType scheduleType2 = Schedule.ScheduleType.OPERATING;
                if (scheduleType == scheduleType2) {
                    ItineraryDefaultParkHoursData defaultParkHours = this.recommenderThemer.getDefaultParkHours(parkHeaderData.getFacilityId());
                    if (defaultParkHours != null) {
                        parkHoppingStartTime = defaultParkHours.getParkHoursStartTime();
                    } else {
                        parkHoppingStartTime = null;
                    }
                } else {
                    ItineraryDefaultParkHoursData defaultParkHours2 = this.recommenderThemer.getDefaultParkHours(parkHeaderData.getFacilityId());
                    if (defaultParkHours2 != null) {
                        parkHoppingStartTime = defaultParkHours2.getParkHoppingStartTime();
                    } else {
                        parkHoppingStartTime = null;
                    }
                }
                if (scheduleType == scheduleType2) {
                    ItineraryDefaultParkHoursData defaultParkHours3 = this.recommenderThemer.getDefaultParkHours(parkHeaderData.getFacilityId());
                    if (defaultParkHours3 != null) {
                        parkHoppingEndTime = defaultParkHours3.getParkHoursEndTime();
                    }
                } else {
                    ItineraryDefaultParkHoursData defaultParkHours4 = this.recommenderThemer.getDefaultParkHours(parkHeaderData.getFacilityId());
                    if (defaultParkHours4 != null) {
                        parkHoppingEndTime = defaultParkHours4.getParkHoppingEndTime();
                    }
                }
                if (parkHoppingStartTime == null || StringsKt.isBlank(parkHoppingStartTime) || parkHoppingEndTime == null || StringsKt.isBlank(parkHoppingEndTime)) {
                    return;
                }
                if (!arrayList.isEmpty() || (arrayList.isEmpty() && scheduleType == scheduleType2)) {
                    hoursMapper.put(hourTypeLabel, parkHoppingStartTime + " - " + parkHoppingEndTime);
                }
            }
        }
    }

    public final void invoke(@NotNull String facilityId, @NotNull SimpleDateFormat outputFormatter, @NotNull HashMap<String, String> hoursMapper, @NotNull Date date, @Nullable List<Schedule> apiParkHoppingHours) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(outputFormatter, "outputFormatter");
        Intrinsics.checkNotNullParameter(hoursMapper, "hoursMapper");
        Intrinsics.checkNotNullParameter(date, "date");
        List<Schedule> parkHours = this.facilityManager.getParkHours(date);
        updateParkHours(parkHours, facilityId, outputFormatter, hoursMapper, Schedule.ScheduleType.OPERATING, RecommenderConstants.DISPLAY_HOURS_PARK_HOURS, date, apiParkHoppingHours);
        updateParkHours(parkHours, facilityId, outputFormatter, hoursMapper, Schedule.ScheduleType.EXTRA_MAGIC_HOURS, RecommenderConstants.DISPLAY_HOURS_EXTRA_MAGIC_HOURS, date, apiParkHoppingHours);
    }
}
