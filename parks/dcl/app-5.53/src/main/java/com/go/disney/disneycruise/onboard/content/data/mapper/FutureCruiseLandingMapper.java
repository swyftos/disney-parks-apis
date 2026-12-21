package com.go.disney.disneycruise.onboard.content.data.mapper;

import android.text.TextUtils;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseBullet;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseCta;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseMedia;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseOrderRow;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSchedule;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSubCard;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.CarouselItem;
import com.go.disney.disneycruise.widget.CarouselPage;
import com.go.disney.disneycruise.widget.adapter.delegate.model.HowDoesItWorkItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingConfirmed;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingConfirmedItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningBookingStateItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDescriptionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDesk;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningOperationHoursItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningOperationHoursPlaceholderItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningReadyToBookItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningReadyToBookListItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningTitleSectionItem;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class FutureCruiseLandingMapper extends BaseMapper {
    public static final String SECTION_CODE_BOOKING_ORDER_CONFIRMED = "0000005";
    public static final String SECTION_CODE_BOOKING_STATE = "0000004";
    public static final String SECTION_CODE_CAROUSEL = "0000001";
    public static final String SECTION_CODE_DESCRIPTION = "0000017";
    public static final String SECTION_CODE_HOURS = "0000016";
    public static final String SECTION_CODE_HOUR_PLACEHOLDER = "00000041";
    public static final String SECTION_CODE_HOW_DOES_IT_WORK = "0000007";
    public static final String SECTION_CODE_READY_TO_BOOK = "0000003";
    public static final String SECTION_CODE_TITLE = "0000002";
    public static final String SECTION_CODE_VIRTUAL_QUEUE = "0000006";
    private final ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RemoteConfig remoteConfig;

    @Inject
    public FutureCruiseLandingMapper(RemoteConfig remoteConfig, ParkAppConfiguration parkAppConfiguration, ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        super(contentMetricsAnalyticsHelper);
        this.remoteConfig = remoteConfig;
        this.parkAppConfiguration = parkAppConfiguration;
        this.contentMetricsAnalyticsHelper = contentMetricsAnalyticsHelper;
    }

    public List<FutureCruiseSection> arrayToLandingSectionList(JSONArray jsonArray, Date voyageDayDate) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jsonArray.length(); i++) {
            if (!jsonArray.getJSONObject(i).isNull("code")) {
                String string = jsonArray.getJSONObject(i).getString("code");
                string.getClass();
                switch (string) {
                    case "00000041":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_HOUR_PLACEHOLDER, buildHoursPlaceHolderItem(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000001":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_CAROUSEL, buildCarouselSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000002":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_TITLE, buildTitleSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000003":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_READY_TO_BOOK, buildReadyToBookSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000004":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_BOOKING_STATE, buildBookingStateSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000005":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_BOOKING_ORDER_CONFIRMED, buildBookingOrderConfirmedSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000006":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_VIRTUAL_QUEUE, buildVirtualQueueSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000007":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_HOW_DOES_IT_WORK, buildHowDoesItWorkSection(jsonArray.getJSONObject(i))));
                        continue;
                        break;
                    case "0000016":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_HOURS, buildHoursSection(jsonArray.getJSONObject(i), voyageDayDate)));
                        continue;
                        break;
                    case "0000017":
                        arrayList.add(new FutureCruiseSection(SECTION_CODE_DESCRIPTION, buildDescriptionSection(jsonArray.getJSONObject(i))));
                        break;
                }
            }
        }
        return arrayList;
    }

    private CarouselItem buildCarouselSection(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        List<FutureCruiseMedia> mediaList = BaseMapper.getMediaList(object);
        for (int i = 0; i < mediaList.size(); i++) {
            arrayList.add(new CarouselPage(mediaList.get(i).getMediaType(), mediaList.get(i).getMediaPath(), mediaList.get(i).getTitle(), mediaList.get(i).getDuration()));
        }
        return new CarouselItem(arrayList);
    }

    private VacationPlanningTitleSectionItem buildTitleSection(JSONObject object) throws JSONException {
        return new VacationPlanningTitleSectionItem(!object.isNull("title") ? object.getString("title") : "", !object.isNull("subtitle") ? object.getString("subtitle") : "", object.isNull("icon") ? "" : object.getString("icon"));
    }

    private VacationPlanningReadyToBookItem buildReadyToBookSection(JSONObject object) throws JSONException {
        ArrayList arrayList = new ArrayList();
        List<FutureCruiseBullet> bulletList = BaseMapper.getBulletList(object);
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= bulletList.size()) {
                break;
            }
            arrayList.add(new VacationPlanningReadyToBookListItem(bulletList.get(i).getIcon(), bulletList.get(i).getTitle(), ""));
            i++;
        }
        FutureCruiseCta cta = BaseMapper.getCta(object);
        String string = !object.isNull("title") ? object.getString("title") : "";
        String string2 = object.isNull("description") ? "" : object.getString("description");
        String label = cta != null ? cta.getLabel() : null;
        if (cta != null && isPlaceholderEnabled()) {
            z = true;
        }
        return new VacationPlanningReadyToBookItem(string, string2, arrayList, label, z);
    }

    private VacationPlanningBookingStateItem buildBookingStateSection(JSONObject object) throws JSONException {
        return new VacationPlanningBookingStateItem(!object.isNull("title") ? object.getString("title") : "", !object.isNull("description") ? object.getString("description") : "", object.isNull("icon") ? "" : object.getString("icon"));
    }

    private VacationPlanningBookingConfirmed buildBookingOrderConfirmedSection(JSONObject object) throws JSONException {
        String str;
        String str2;
        String str3;
        FutureCruiseSubCard subCard = BaseMapper.getSubCard(object);
        List<FutureCruiseOrderRow> rows = subCard != null ? subCard.getRows() : new ArrayList<>();
        ArrayList arrayList = new ArrayList();
        if (rows.size() > 1) {
            for (int i = 0; i < rows.size() - 1; i++) {
                FutureCruiseOrderRow futureCruiseOrderRow = rows.get(i);
                arrayList.add(new VacationPlanningBookingConfirmedItem(futureCruiseOrderRow.getTitle(), futureCruiseOrderRow.getCurrencySymbol() + BaseMapper.precision.format(futureCruiseOrderRow.getAmount()), futureCruiseOrderRow.getSubtitle()));
            }
        }
        if (rows.size() > 0) {
            FutureCruiseOrderRow futureCruiseOrderRow2 = rows.get(rows.size() - 1);
            String title = futureCruiseOrderRow2.getTitle();
            String subtitle = futureCruiseOrderRow2.getSubtitle();
            str2 = futureCruiseOrderRow2.getCurrencySymbol() + BaseMapper.precision.format(futureCruiseOrderRow2.getAmount());
            str = title;
            str3 = subtitle;
        } else {
            str = "";
            str2 = str;
            str3 = str2;
        }
        return new VacationPlanningBookingConfirmed(!object.isNull("title") ? object.getString("title") : "", !object.isNull("description") ? object.getString("description") : "", !object.isNull("icon") ? object.getString("icon") : "", subCard != null ? subCard.getTitle() : "", arrayList, str, str2, str3);
    }

    private VacationPlanningDesk buildVirtualQueueSection(JSONObject object) throws JSONException {
        FutureCruiseCta cta = BaseMapper.getCta(object);
        VacationPlanningDesk vacationPlanningDesk = new VacationPlanningDesk();
        vacationPlanningDesk.setTitle(!object.isNull("title") ? object.getString("title") : "");
        vacationPlanningDesk.setCtaText(cta != null ? cta.getLabel() : null);
        return vacationPlanningDesk;
    }

    private HowDoesItWorkItem buildHowDoesItWorkSection(JSONObject object) throws JSONException {
        FutureCruiseMedia media = BaseMapper.getMedia(object, "image");
        FutureCruiseCta cta = BaseMapper.getCta(object);
        return new HowDoesItWorkItem(media != null ? media.getMediaPath() : null, !object.isNull("title") ? object.getString("title") : "", object.isNull("description") ? "" : object.getString("description"), cta != null ? cta.getLabel() : null);
    }

    private VacationPlanningOperationHoursItem buildHoursSection(JSONObject object, Date voyageDayDate) throws JSONException {
        List<FutureCruiseSchedule> scheduleList = BaseMapper.getScheduleList(object);
        String str = null;
        int i = 0;
        while (true) {
            if (i >= scheduleList.size()) {
                break;
            }
            if (DateUtils.formatLocalDate(voyageDayDate).equals(scheduleList.get(i).getDate())) {
                try {
                    String str2 = DateUtils.format12HourTime(DateUtils.parseLocalTime(scheduleList.get(i).getStartTime()));
                    String str3 = DateUtils.format12HourTime(DateUtils.parseLocalTime(scheduleList.get(i).getEndTime()));
                    if (str == null) {
                        str = str2 + " - " + str3;
                    } else {
                        str = str + "\n" + str2 + " - " + str3;
                    }
                } catch (Exception e) {
                    this.contentMetricsAnalyticsHelper.recordHandledException(e);
                    str = "";
                }
            }
            i++;
        }
        return new VacationPlanningOperationHoursItem(object.isNull("title") ? "" : object.getString("title"), str);
    }

    private VacationPlanningOperationHoursPlaceholderItem buildHoursPlaceHolderItem(JSONObject object) throws JSONException {
        return new VacationPlanningOperationHoursPlaceholderItem(!object.isNull("title") ? object.getString("title") : "", object.isNull("description") ? "" : object.getString("description"));
    }

    private VacationPlanningDescriptionItem buildDescriptionSection(JSONObject object) throws JSONException {
        return new VacationPlanningDescriptionItem(!object.isNull("description") ? object.getString("description") : "");
    }

    private boolean isPlaceholderEnabled() {
        return !TextUtils.isEmpty(this.remoteConfig.getFutureCruisePlaceholderMinVersion()) && VersionUtil.compareVersion(this.parkAppConfiguration.getAppVersionName(), this.remoteConfig.getFutureCruisePlaceholderMinVersion()) <= 0 && RemoteConfig.getInstance().isFutureCruisePlaceholderEnabled();
    }
}
