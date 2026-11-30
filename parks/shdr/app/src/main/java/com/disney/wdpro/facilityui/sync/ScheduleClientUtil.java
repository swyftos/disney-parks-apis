package com.disney.wdpro.facilityui.sync;

import com.disney.wdpro.facility.business.AssembleFacilityApiClientImpl;
import com.disney.wdpro.facility.business.FacilitySearchApiClient;
import com.disney.wdpro.facility.business.ScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.CompareVersion;
import com.disney.wdpro.facility.model.FvasRequestBody;
import com.disney.wdpro.support.AppConfiguration;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/sync/ScheduleClientUtil;", "", "<init>", "()V", "scheduleApiClient", "Lcom/disney/wdpro/facility/business/ScheduleApiClient;", "facilityDao", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "appConfiguration", "Lcom/disney/wdpro/support/AppConfiguration;", "assembleFacilityApiClient", "Lcom/disney/wdpro/facility/business/AssembleFacilityApiClientImpl;", "setScheduleApiClient", "", "retrieveSchedulesAPI", "days", "", "(Ljava/lang/Integer;)V", "retrieveCompareAPI", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScheduleClientUtil {
    public static final ScheduleClientUtil INSTANCE = new ScheduleClientUtil();
    private static AppConfiguration appConfiguration;
    private static AssembleFacilityApiClientImpl assembleFacilityApiClient;
    private static FacilityDAO facilityDao;
    private static ScheduleApiClient scheduleApiClient;

    private ScheduleClientUtil() {
    }

    public static /* synthetic */ void retrieveSchedulesAPI$default(ScheduleClientUtil scheduleClientUtil, Integer num, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            num = 0;
        }
        scheduleClientUtil.retrieveSchedulesAPI(num);
    }

    public final void retrieveCompareAPI() throws IOException {
        Long longOrNull;
        FacilityDAO facilityDAO = facilityDao;
        String strFindCurrentVersionId = facilityDAO != null ? facilityDAO.findCurrentVersionId("facility") : null;
        FvasRequestBody fvasRequestBody = new FvasRequestBody();
        fvasRequestBody.setFacility(new CompareVersion((strFindCurrentVersionId == null || (longOrNull = StringsKt.toLongOrNull(strFindCurrentVersionId)) == null) ? 0L : longOrNull.longValue()));
        AppConfiguration appConfiguration2 = appConfiguration;
        fvasRequestBody.setVersion(appConfiguration2 != null ? appConfiguration2.getAppVersionName() : null);
        AssembleFacilityApiClientImpl assembleFacilityApiClientImpl = assembleFacilityApiClient;
        if (assembleFacilityApiClientImpl != null) {
            assembleFacilityApiClientImpl.loadAssembleFacility(fvasRequestBody, true);
        }
    }

    public final void retrieveSchedulesAPI(Integer days) throws IOException {
        if (days == null || scheduleApiClient == null) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date date = new Date();
        String str = simpleDateFormat.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, days.intValue());
        String str2 = simpleDateFormat.format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ScheduleApiClient scheduleApiClient2 = scheduleApiClient;
        Intrinsics.checkNotNull(scheduleApiClient2);
        scheduleApiClient2.retrieveSchedules(FacilitySearchApiClient.DESTINATION_SHDR, "resort,theme-park,water-park,land,Entertainment-Venue,Attraction,Entertainment,Event,Spa,tour,recreation-activity,Recreation,restaurant,MerchandiseFacility,guest-service", str, str2, false);
    }

    public final void setScheduleApiClient(ScheduleApiClient scheduleApiClient2, FacilityDAO facilityDao2, AppConfiguration appConfiguration2, AssembleFacilityApiClientImpl assembleFacilityApiClient2) {
        Intrinsics.checkNotNullParameter(scheduleApiClient2, "scheduleApiClient");
        Intrinsics.checkNotNullParameter(facilityDao2, "facilityDao");
        Intrinsics.checkNotNullParameter(appConfiguration2, "appConfiguration");
        Intrinsics.checkNotNullParameter(assembleFacilityApiClient2, "assembleFacilityApiClient");
        scheduleApiClient = scheduleApiClient2;
        facilityDao = facilityDao2;
        appConfiguration = appConfiguration2;
        assembleFacilityApiClient = assembleFacilityApiClient2;
    }
}
