package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.parkhopping.ParkHoppingWindow;
import com.disney.wdpro.recommender.services.model.parkhopping.V4ParkHoppingHoursResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;", "", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)V", "", "stringDate", "Ljava/util/Date;", "transformStringToDate", "(Ljava/lang/String;)Ljava/util/Date;", "input", "map", "(Lcom/disney/wdpro/recommender/services/model/parkhopping/V4ParkHoppingHoursResponse;)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/o;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n126#2:77\n153#2,3:78\n1#3:81\n*S KotlinDebug\n*F\n+ 1 RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper\n*L\n25#1:77\n25#1:78,3\n*E\n"})
public final class RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper implements ModelMapper<V4ParkHoppingHoursResponse, List<? extends ParkHoppingHours>> {

    @NotNull
    private static final String DATE_WITH_TIME_DELIMITER = "T";

    @NotNull
    private final o crashHelper;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderParkHoppingHoursResponseToRecommenderParkHoppingMapper(@NotNull x xVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.time = xVar;
        this.crashHelper = oVar;
    }

    private final Date transformStringToDate(String stringDate) {
        if (stringDate == null) {
            return null;
        }
        if (stringDate.length() <= 0 && StringsKt.isBlank(stringDate)) {
            stringDate = null;
        }
        if (stringDate == null) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = StringsKt.contains$default(stringDate, DATE_WITH_TIME_DELIMITER, false, 2, (Object) null) ? new SimpleDateFormat(RecommenderConstants.DATE_TIME_SERVER_WITHOUT_TIMEZONE_FORMAT, this.time.r()) : new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(this.time.F());
        try {
            return simpleDateFormat.parse(stringDate);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            return null;
        }
    }

    @NotNull
    public List<ParkHoppingHours> map(@NotNull V4ParkHoppingHoursResponse input) throws RecommenderParkHoppingHoursResponseFailureException {
        String strEnsureFacilityIdFormatThemePark;
        Intrinsics.checkNotNullParameter(input, "input");
        Map parkHoppingWindowByParkId = input.getParkHoppingWindowByParkId();
        if (parkHoppingWindowByParkId != null) {
            ArrayList arrayList = new ArrayList(parkHoppingWindowByParkId.size());
            for (Map.Entry entry : parkHoppingWindowByParkId.entrySet()) {
                ParkHoppingWindow parkHoppingWindow = (ParkHoppingWindow) entry.getValue();
                Date dateTransformStringToDate = transformStringToDate(parkHoppingWindow.getStartDateTime());
                if (dateTransformStringToDate == null) {
                    throw new RecommenderParkHoppingHoursResponseFailureException("startDateTime");
                }
                Date dateTransformStringToDate2 = transformStringToDate(parkHoppingWindow.getEndDateTime());
                if (dateTransformStringToDate2 == null) {
                    throw new RecommenderParkHoppingHoursResponseFailureException("endDateTime");
                }
                String parkId = parkHoppingWindow.getParkId();
                if (parkId == null || (strEnsureFacilityIdFormatThemePark = StringUtils.ensureFacilityIdFormatThemePark(parkId)) == null) {
                    throw new RecommenderParkHoppingHoursResponseFailureException("parkId");
                }
                Date dateTransformStringToDate3 = transformStringToDate(((ParkHoppingWindow) entry.getValue()).getDefaultIndicatorStartDateTime());
                if (dateTransformStringToDate3 == null) {
                    throw new RecommenderParkHoppingHoursResponseFailureException("defaultIndicatorStartDateTime");
                }
                Integer minimumPlanningWindow = ((ParkHoppingWindow) entry.getValue()).getMinimumPlanningWindow();
                if (minimumPlanningWindow == null) {
                    throw new RecommenderParkHoppingHoursResponseFailureException("minimumPlanningWindow");
                }
                int iIntValue = minimumPlanningWindow.intValue();
                Schedule.Builder builder = new Schedule.Builder();
                builder.facilityId(strEnsureFacilityIdFormatThemePark);
                builder.startDate(dateTransformStringToDate.getTime());
                builder.endDate(dateTransformStringToDate2.getTime());
                builder.date(dateTransformStringToDate3);
                Schedule scheduleBuild = builder.type(Schedule.ScheduleType.PARK_HOPPING).build();
                Intrinsics.checkNotNull(scheduleBuild);
                arrayList.add(new ParkHoppingHours(strEnsureFacilityIdFormatThemePark, scheduleBuild, iIntValue));
            }
            List<ParkHoppingHours> list = CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }
}
