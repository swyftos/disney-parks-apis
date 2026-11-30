package com.disney.wdpro.recommender.core.manager;

import com.disney.wdpro.facility.model.CategoryFiltersOption;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityWaitTimeForecast;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH&JB\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011H&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0006H&J\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\bH&J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0006H&J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u0006H&J\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0006H&J\u0010\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005H&J\u0010\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0005H&J\u001e\u0010 \u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\"\u001a\u00020\u0006H&¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "", "getParks", "", "parks", "", "", "getParkHours", "", "Lcom/disney/wdpro/facility/model/Schedule;", "date", "Ljava/util/Date;", "getParkStartAndEndTimesByFacilityAndScheduleType", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "facilityId", "scheduleType", "Lcom/disney/wdpro/facility/model/Schedule$ScheduleType;", "getFacility", "Lcom/disney/wdpro/facility/model/Facility;", RecommenderConstants.ID, "getFacilities", "ids", "getFacilitiesWithFacetId", "facetId", "getFacilityStatus", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "getForecastedWaitTimes", "Lcom/disney/wdpro/facility/model/FacilityWaitTimeForecast;", "getHeightFacets", "Lcom/disney/wdpro/facility/model/CategoryFiltersOption;", "getInterestsCategoryFilterOptions", "getExperiences", "facilityIds", "parkId", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FacilityManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ HashMap getParkStartAndEndTimesByFacilityAndScheduleType$default(FacilityManager facilityManager, Date date, String str, Schedule.ScheduleType scheduleType, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getParkStartAndEndTimesByFacilityAndScheduleType");
        }
        if ((i & 4) != 0) {
            scheduleType = Schedule.ScheduleType.OPERATING;
        }
        return facilityManager.getParkStartAndEndTimesByFacilityAndScheduleType(date, str, scheduleType);
    }

    void getExperiences(@NotNull List<String> facilityIds, @NotNull String parkId);

    @Nullable
    List<Facility> getFacilities(@NotNull List<String> ids);

    @Nullable
    List<Facility> getFacilitiesWithFacetId(@NotNull String facetId);

    @Nullable
    Facility getFacility(@NotNull String id);

    @Nullable
    WaitTimeInfo getFacilityStatus(@NotNull String id);

    @Nullable
    List<FacilityWaitTimeForecast> getForecastedWaitTimes(@NotNull String id);

    @Nullable
    List<CategoryFiltersOption> getHeightFacets();

    @Nullable
    List<CategoryFiltersOption> getInterestsCategoryFilterOptions();

    @NotNull
    List<Schedule> getParkHours(@NotNull Date date);

    @Nullable
    HashMap<String, Object> getParkStartAndEndTimesByFacilityAndScheduleType(@NotNull Date date, @NotNull String facilityId, @NotNull Schedule.ScheduleType scheduleType);

    void getParks(@NotNull List<String> parks);
}
