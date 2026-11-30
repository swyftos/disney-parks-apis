package com.disney.wdpro.facilityui.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.ParkHoursActivity;
import com.disney.wdpro.facilityui.activities.ParkHoursAnalyticsPage;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursConfig;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.facilityui.views.PinnedSectionListView;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.sorter.SimplifiedChineseSorter;
import com.disney.wdpro.support.widget.CircleImageView;
import com.disney.wdpro.support.widget.Loader;
import com.google.common.base.Predicate;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class ParkInfoTodayFragment extends BaseFragment implements ParkHoursAnalyticsPage {
    private static final int MARGIN_LEFT = 48;
    private static final String PAGE_NAME = "content/timesguide";
    private static final String SIGN_REGEX = "[\\p{Punct}]";

    @Inject
    protected ACPUtils acpUtils;
    private HashMap<String, List<GenericTodayItem>> copyFacilityMap = new LinkedHashMap();

    @Inject
    protected FacilityConfig facilityConfig;

    @Inject
    protected Lazy facilityManagerLazy;
    private FacilityFilter filter;

    @Inject
    protected List<ParkHourEntry> parkHours;
    private ParkHoursConfig parkHoursConfig;

    @Inject
    protected ParkHoursManager parkHoursManager;

    @Inject
    protected ScheduleDAO scheduleDAO;

    @Inject
    protected Time time;
    private ParkInfoTodayAdapter todayAdapter;
    private PinnedSectionListView todayListView;
    private Loader todayLoader;
    private View topGradientView;

    @Inject
    protected Vendomatic vendomatic;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.OPERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.PERFORMANCE_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private class DisclaimerViewHolder implements ViewHolder {
        TextView disclaimerView;

        public DisclaimerViewHolder(View view) {
            view.setPadding(48, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            this.disclaimerView = (TextView) view.findViewById(R.id.park_disclaimer_message);
        }
    }

    private class EventRefurbViewHolder implements ViewHolder {
        TextView hours;
        CircleImageView imageView;
        TextView park;
        TextView title;

        public EventRefurbViewHolder(View view) {
            this.imageView = (CircleImageView) view.findViewById(R.id.today_image);
            this.title = (TextView) view.findViewById(R.id.today_event_title);
            this.hours = (TextView) view.findViewById(R.id.today_hours);
            this.park = (TextView) view.findViewById(R.id.today_park);
        }
    }

    private static class GenericTodayItem {
        private String eventType;
        private String facilityId;
        private String imageUrl;
        private boolean isDateView;
        private boolean isHighlightedHeader;
        private String park;
        private String parkId;
        private int rowType;
        private String subtitle;
        private String title;

        public static class Builder {
            private String eventType;
            private String facilityId;
            private String imageUrl;
            private boolean isDateView;
            private boolean isHighlightedHeader;
            private String park;
            private String parkId;
            private int rowType;
            private String subtitle;
            private String title;

            public Builder(String str, int i) {
                this.title = str;
                this.rowType = i;
            }

            public GenericTodayItem build() {
                return new GenericTodayItem(this);
            }

            public Builder dateView(boolean z) {
                this.isDateView = z;
                return this;
            }

            public Builder eventType(String str) {
                this.eventType = str;
                return this;
            }

            public Builder facilityId(String str) {
                this.facilityId = str;
                return this;
            }

            public Builder highlightHeader(boolean z) {
                this.isHighlightedHeader = z;
                return this;
            }

            public Builder imageUrl(String str) {
                this.imageUrl = str;
                return this;
            }

            public Builder park(String str) {
                this.park = str;
                return this;
            }

            public Builder parkId(String str) {
                this.parkId = str;
                return this;
            }

            public Builder subtitle(String str) {
                this.subtitle = str;
                return this;
            }
        }

        public interface TodayItem {
            public static final int TYPE_CAST_EVENT = 8;
            public static final int TYPE_EVENT_EVENT = 9;
            public static final int TYPE_MESSAGE = 3;
            public static final int TYPE_OTHER_EVENT = 10;
            public static final int TYPE_PRIVATE_EVENT = 5;
            public static final int TYPE_REFURBISHMENT = 2;
            public static final int TYPE_SCHEDULE_EVENT = 11;
            public static final int TYPE_SEASON_EVENT = 12;
            public static final int TYPE_TEMPORARILY_EVENT = 7;
            public static final int TYPE_TODAY_DISCLAIMER = 4;
            public static final int TYPE_TODAY_EVENT = 1;
            public static final int TYPE_TODAY_HEADER = 0;
            public static final int TYPE_WEATHER_EVENT = 6;

            int getType();
        }

        private GenericTodayItem(Builder builder) {
            this.title = builder.title;
            this.rowType = builder.rowType;
            this.imageUrl = builder.imageUrl;
            this.park = builder.park;
            this.facilityId = builder.facilityId;
            this.eventType = builder.eventType;
            this.subtitle = builder.subtitle;
            this.parkId = builder.parkId;
            this.isHighlightedHeader = builder.isHighlightedHeader;
            this.isDateView = builder.isDateView;
        }

        private void formatRangeSchedules(Context context, String str, String str2, List<String> list, List<String> list2) {
            String formattedSchedule = FinderAdapterUtils.getFormattedSchedule(context, str, str2);
            String accessibleSchedule = FinderAdapterUtils.getAccessibleSchedule(context, formattedSchedule);
            list.add(formattedSchedule);
            list2.add(accessibleSchedule);
        }

        public String getEventType() {
            return this.eventType;
        }

        public String getImageUrl() {
            return this.imageUrl;
        }

        public String getPark() {
            return this.park;
        }

        public String getParkId() {
            return this.parkId;
        }

        public String getSubtitle() {
            return this.subtitle;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.rowType;
        }

        public String getfacilityId() {
            return this.facilityId;
        }

        public boolean isHighlightedHeader() {
            return this.isHighlightedHeader;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0039  */
        /* JADX WARN: Code duplicated, block: B:29:0x0099  */
        public void setHours(TextView textView, Time time, SchedulesEvent schedulesEvent, Context context) {
            String listShowTimeStr;
            String strJoinListWithCommas;
            GenericTodayItem genericTodayItem;
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            ArrayList arrayListNewArrayList2 = Lists.newArrayList();
            if (schedulesEvent != null) {
                for (Schedule schedule : schedulesEvent.getSchedulesForFacility(this.facilityId)) {
                    if (Schedule.ScheduleType.PERFORMANCE_TIME.equals(schedule.getType()) || Schedule.ScheduleType.OPERATING.equals(schedule.getType())) {
                        long startDate = schedule.getStartDate();
                        long endDate = schedule.getEndDate();
                        String date12or24Hour = DateTimeUtil.formatDate12or24Hour(context, time, startDate);
                        String date12or24Hour2 = DateTimeUtil.formatDate12or24Hour(context, time, endDate);
                        int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()];
                        if (i == 1) {
                            genericTodayItem = this;
                            genericTodayItem.formatRangeSchedules(textView.getContext(), date12or24Hour, date12or24Hour2, arrayListNewArrayList, arrayListNewArrayList2);
                        } else if (i != 2 || !FinderAdapterUtils.isTimeInFuture(time.getDate(startDate), null)) {
                            genericTodayItem = this;
                        } else if (date12or24Hour.equals(date12or24Hour2)) {
                            arrayListNewArrayList.add(date12or24Hour);
                            arrayListNewArrayList2.add(date12or24Hour);
                            genericTodayItem = this;
                        } else {
                            genericTodayItem = this;
                            genericTodayItem.formatRangeSchedules(textView.getContext(), date12or24Hour, date12or24Hour2, arrayListNewArrayList, arrayListNewArrayList2);
                        }
                    } else {
                        genericTodayItem = this;
                    }
                    this = genericTodayItem;
                }
                if (arrayListNewArrayList.isEmpty()) {
                    listShowTimeStr = "";
                    strJoinListWithCommas = "";
                } else {
                    listShowTimeStr = FinderAdapterUtils.getListShowTimeStr(arrayListNewArrayList);
                    strJoinListWithCommas = FinderAdapterUtils.joinListWithCommas(arrayListNewArrayList2);
                }
            } else {
                listShowTimeStr = "";
                strJoinListWithCommas = "";
            }
            ParkInfoTodayFragment.setVisibility(textView, listShowTimeStr);
            textView.setContentDescription(strJoinListWithCommas);
        }
    }

    private class HeaderViewHolder implements ViewHolder {
        TextView headerView;

        public HeaderViewHolder(View view) {
            view.setPadding(48, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            this.headerView = (TextView) view.findViewById(R.id.park_hours_item_header);
        }
    }

    private class MessageViewHolder implements ViewHolder {
        TextView messageSubtitle;
        TextView messageTitle;

        public MessageViewHolder(View view) {
            this.messageTitle = (TextView) view.findViewById(R.id.park_hours_message_title);
            this.messageSubtitle = (TextView) view.findViewById(R.id.park_hours_message_subtitle);
        }
    }

    private class ParkInfoTodayAdapter extends BaseAdapter implements PinnedSectionListView.PinnedSectionListAdapter {
        private static final int TYPE_COUNT = 13;
        private static final String TYPE_EVENT_NIGHTTIME_FIREWORKS = "nighttime-spectacular-firework";
        private static final String TYPE_EVENT_PARADES = "parades";
        private static final String TYPE_EVENT_SHOWS = "shows";
        private List<GenericTodayItem> items = new ArrayList();
        private LayoutInflater mInflater;
        private SchedulesEvent schedules;
        private ParkHoursManager.TodayCalendarEvent todayCalendarEvent;

        public ParkInfoTodayAdapter() {
            this.mInflater = LayoutInflater.from(ParkInfoTodayFragment.this.getActivity().getBaseContext());
        }

        private void addAllFacilityItem() {
            for (Map.Entry entry : ParkInfoTodayFragment.this.copyFacilityMap.entrySet()) {
                this.items.add(new GenericTodayItem.Builder((String) entry.getKey(), 0).highlightHeader(true).build());
                sortChineseStringByPinyin((List) entry.getValue());
                this.items.addAll((Collection) entry.getValue());
            }
        }

        private void addDateHeader() {
            ParkInfoTodayFragment parkInfoTodayFragment = ParkInfoTodayFragment.this;
            this.items.add(new GenericTodayItem.Builder(parkInfoTodayFragment.time.createFormatter(parkInfoTodayFragment.getResources().getString(R.string.today_tab_date_format)).format(ParkInfoTodayFragment.this.time.getCalendar().getTime()), 0).dateView(true).build());
        }

        private void addEventHeader(String str, List<GenericTodayItem> list) {
            if (list.isEmpty()) {
                return;
            }
            this.items.add(new GenericTodayItem.Builder(str, 0).build());
            this.items.addAll(list);
        }

        private void addFacilitiesSection(List<Facility> list, int i, String str) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            for (Facility facility : list) {
                String ancestorThemeParkId = TextUtils.isEmpty(facility.getAncestorEntertainmentVenueId()) ? facility.getAncestorThemeParkId() : facility.getAncestorEntertainmentVenueId();
                if (TextUtils.isEmpty(ancestorThemeParkId)) {
                    ancestorThemeParkId = facility.getAncestorResortId();
                }
                arrayListNewArrayList.add(new GenericTodayItem.Builder(facility.getName(), i).facilityId(facility.getId()).parkId(ancestorThemeParkId).park(ParkInfoTodayFragment.this.parkHoursManager.getFacilityParkLocation(facility).getPark()).imageUrl(facility.getListImageUrl()).build());
            }
            if (i != 11) {
                putEventToMapByCopy(arrayListNewArrayList, str);
            }
        }

        private void addMessage(String str, String str2) {
            this.items.add(new GenericTodayItem.Builder(str, 3).subtitle(str2).build());
        }

        private List<GenericTodayItem> convertEvents(List<Facility> list, String str) {
            ArrayList arrayList = new ArrayList();
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                Facility facility = (Facility) it.next();
                if (isAllSchedulesExpired(facility)) {
                    it.remove();
                } else if (facility.getType() == Facility.FacilityDataType.ENTERTAINMENT || facility.getType() == Facility.FacilityDataType.EVENTS) {
                    if (!TextUtils.isEmpty(facility.getAncestorThemePark()) || !TextUtils.isEmpty(facility.getAncestorEntertainmentVenue()) || !TextUtils.isEmpty(facility.getAncestorResort())) {
                        arrayList.add(convertToGenericTodayItem(facility, str));
                    }
                }
            }
            sortChineseStringByPinyin(arrayList);
            return arrayList;
        }

        private GenericTodayItem convertToGenericTodayItem(Facility facility, String str) {
            String ancestorResortId;
            String ancestorResort;
            if (!TextUtils.isEmpty(facility.getAncestorLand())) {
                ancestorResortId = facility.getAncestorLandId();
                ancestorResort = facility.getAncestorLand();
            } else if (!TextUtils.isEmpty(facility.getAncestorThemeParkId())) {
                ancestorResortId = facility.getAncestorThemeParkId();
                ancestorResort = facility.getAncestorThemePark();
            } else if (TextUtils.isEmpty(facility.getAncestorEntertainmentVenueId())) {
                ancestorResortId = facility.getAncestorResortId();
                ancestorResort = facility.getAncestorResort();
            } else {
                ancestorResortId = facility.getAncestorEntertainmentVenueId();
                ancestorResort = facility.getAncestorEntertainmentVenue();
            }
            return new GenericTodayItem.Builder(facility.getName(), 1).eventType(str).facilityId(facility.getId()).parkId(ancestorResortId).imageUrl(facility.getListImageUrl()).park(ancestorResort).build();
        }

        private boolean isAllSchedulesExpired(Facility facility) {
            SchedulesEvent schedulesEvent = this.schedules;
            if (schedulesEvent == null) {
                return true;
            }
            Iterator<Schedule> it = schedulesEvent.getSchedulesForFacility(facility.getId()).iterator();
            while (it.hasNext()) {
                Schedule next = it.next();
                if (Schedule.ScheduleType.OPERATING != next.getType() && Schedule.ScheduleType.PERFORMANCE_TIME != next.getType()) {
                    it.remove();
                } else if (FinderAdapterUtils.isTimeInFuture(null, ParkInfoTodayFragment.this.time.getDate(next.getStartDate()))) {
                    return false;
                }
            }
            return true;
        }

        private void processEvents() {
            List<GenericTodayItem> listConvertEvents = convertEvents(this.todayCalendarEvent.getFireworks(), TYPE_EVENT_NIGHTTIME_FIREWORKS);
            List<GenericTodayItem> listConvertEvents2 = convertEvents(this.todayCalendarEvent.getParades(), TYPE_EVENT_PARADES);
            List<GenericTodayItem> listConvertEvents3 = convertEvents(this.todayCalendarEvent.getShows(), TYPE_EVENT_SHOWS);
            List<GenericTodayItem> listFilterTodayShowTimeList = ParkInfoTodayFragment.this.filterTodayShowTimeList(listConvertEvents);
            List<GenericTodayItem> listFilterTodayShowTimeList2 = ParkInfoTodayFragment.this.filterTodayShowTimeList(listConvertEvents2);
            List<GenericTodayItem> listFilterTodayShowTimeList3 = ParkInfoTodayFragment.this.filterTodayShowTimeList(listConvertEvents3);
            if (listFilterTodayShowTimeList2.isEmpty() && listFilterTodayShowTimeList3.isEmpty() && listFilterTodayShowTimeList.isEmpty()) {
                addMessage(ParkInfoTodayFragment.this.getResources().getString(R.string.today_no_more_events), "");
            } else {
                addEventHeader(ParkInfoTodayFragment.this.getResources().getString(R.string.today_fireworks_spectaculars_header_section), listFilterTodayShowTimeList);
                addEventHeader(ParkInfoTodayFragment.this.getResources().getString(R.string.today_parades_header_section), listFilterTodayShowTimeList2);
                addEventHeader(ParkInfoTodayFragment.this.getResources().getString(R.string.today_shows_header_section), listFilterTodayShowTimeList3);
            }
            List<Facility> refurbs = this.todayCalendarEvent.getRefurbs();
            StatusCopyUtils statusCopyUtils = StatusCopyUtils.INSTANCE;
            addFacilitiesSection(refurbs, 2, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.closed_for_refurbishment), StatusType.REFURBISHMENT_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getWeatherEvents(), 6, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.closed_for_inclement_weather), StatusType.WEATHER_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getOtherEvents(), 10, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.temporarily_closed), StatusType.OTHER_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getPrivateEvents(), 5, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.closed_for_private_event), StatusType.PRIVATE_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getCastEvents(), 8, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.temporarily_closed), StatusType.CAST_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getEventEvents(), 9, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.temporarily_closed), StatusType.EVENT_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getScheduleEvents(), 11, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.temporarily_closed), StatusType.SCHEDULE_EVENT, ParkInfoTodayFragment.this.acpUtils));
            addFacilitiesSection(this.todayCalendarEvent.getSeasonEvents(), 12, statusCopyUtils.getNoticeCopy(ParkInfoTodayFragment.this.getResources().getString(R.string.temporarily_closed), StatusType.SEASON_EVENT, ParkInfoTodayFragment.this.acpUtils));
            ParkInfoTodayFragment.this.topGradientView.setVisibility(0);
            addAllFacilityItem();
            this.items.add(new GenericTodayItem.Builder("", 4).build());
            notifyDataSetChanged();
        }

        private void putEventToMapByCopy(List<GenericTodayItem> list, String str) {
            if (!ParkInfoTodayFragment.this.copyFacilityMap.containsKey(str)) {
                ParkInfoTodayFragment.this.copyFacilityMap.put(str, list);
                return;
            }
            new ArrayList();
            List list2 = (List) ParkInfoTodayFragment.this.copyFacilityMap.get(str);
            list2.addAll(list);
            ParkInfoTodayFragment.this.copyFacilityMap.put(str, list2);
        }

        private void sortChineseStringByPinyin(List<GenericTodayItem> list) {
            final List<String> facilitySortOrder = ParkInfoTodayFragment.this.parkHoursConfig.getFacilitySortOrder();
            Collections.sort(list, new Comparator<GenericTodayItem>() { // from class: com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment.ParkInfoTodayAdapter.1
                @Override // java.util.Comparator
                public int compare(GenericTodayItem genericTodayItem, GenericTodayItem genericTodayItem2) {
                    int iResult = ComparisonChain.start().compareTrueFirst(facilitySortOrder.contains(genericTodayItem.getfacilityId()), facilitySortOrder.contains(genericTodayItem2.getfacilityId())).compare(facilitySortOrder.indexOf(genericTodayItem.getfacilityId()), facilitySortOrder.indexOf(genericTodayItem2.getfacilityId())).result();
                    if (iResult != 0) {
                        return iResult;
                    }
                    int iIndexOf = ParkInfoTodayFragment.this.parkHoursConfig.getParksSortOrder().indexOf(genericTodayItem.getParkId()) - ParkInfoTodayFragment.this.parkHoursConfig.getParksSortOrder().indexOf(genericTodayItem2.getParkId());
                    if (iIndexOf != 0) {
                        return iIndexOf;
                    }
                    String title = genericTodayItem.getTitle();
                    String title2 = genericTodayItem2.getTitle();
                    ComparisonChain comparisonChainCompareTrueFirst = ComparisonChain.start().compareTrueFirst(SimplifiedChineseSorter.isChineseCharStart(title), SimplifiedChineseSorter.isChineseCharStart(title2));
                    if (title != null) {
                        title = title.replaceAll(ParkInfoTodayFragment.SIGN_REGEX, "");
                    }
                    if (title2 != null) {
                        title2 = title2.replaceAll(ParkInfoTodayFragment.SIGN_REGEX, "");
                    }
                    return comparisonChainCompareTrueFirst.compare(title, title2, SimplifiedChineseSorter.getChineseStringComparator()).result();
                }
            });
        }

        public void clearList() {
            this.items.clear();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.items.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.items.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return ((GenericTodayItem) getItem(i)).getType();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder headerViewHolder;
            int i2;
            int itemViewType = getItemViewType(i);
            if (view == null) {
                switch (itemViewType) {
                    case 0:
                        view = this.mInflater.inflate(R.layout.today_item_header, viewGroup, false);
                        headerViewHolder = ParkInfoTodayFragment.this.new HeaderViewHolder(view);
                        break;
                    case 1:
                    case 2:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                        view = this.mInflater.inflate(R.layout.today_item_event, viewGroup, false);
                        headerViewHolder = ParkInfoTodayFragment.this.new EventRefurbViewHolder(view);
                        break;
                    case 3:
                        view = this.mInflater.inflate(R.layout.item_park_hours_messages, viewGroup, false);
                        headerViewHolder = ParkInfoTodayFragment.this.new MessageViewHolder(view);
                        break;
                    case 4:
                        view = this.mInflater.inflate(R.layout.item_park_hours_disclaimer, viewGroup, false);
                        headerViewHolder = ParkInfoTodayFragment.this.new DisclaimerViewHolder(view);
                        break;
                    case 11:
                    default:
                        throw new IllegalStateException("Unknown type on park hours!");
                }
                view.setTag(headerViewHolder);
            } else {
                headerViewHolder = (ViewHolder) view.getTag();
            }
            GenericTodayItem genericTodayItem = (GenericTodayItem) getItem(i);
            switch (itemViewType) {
                case 0:
                    HeaderViewHolder headerViewHolder2 = (HeaderViewHolder) headerViewHolder;
                    headerViewHolder2.headerView.setText(genericTodayItem.getTitle());
                    TextView textView = headerViewHolder2.headerView;
                    Resources resources = ParkInfoTodayFragment.this.getResources();
                    if (genericTodayItem.isHighlightedHeader) {
                        i2 = com.disney.wdpro.support.R.color.text_orange;
                    } else {
                        i2 = genericTodayItem.isDateView ? com.disney.wdpro.support.R.color.text_dark_blue : com.disney.wdpro.support.R.color.text_gray;
                    }
                    textView.setTextColor(resources.getColor(i2));
                    return view;
                case 1:
                    EventRefurbViewHolder eventRefurbViewHolder = (EventRefurbViewHolder) headerViewHolder;
                    eventRefurbViewHolder.title.setText(Html.fromHtml(genericTodayItem.getTitle().trim()));
                    ParkInfoTodayFragment.setVisibility(eventRefurbViewHolder.park, genericTodayItem.getPark());
                    TextView textView2 = eventRefurbViewHolder.hours;
                    ParkInfoTodayFragment parkInfoTodayFragment = ParkInfoTodayFragment.this;
                    genericTodayItem.setHours(textView2, parkInfoTodayFragment.time, this.schedules, parkInfoTodayFragment.getContext());
                    Picasso.get().load(genericTodayItem.getImageUrl()).placeholder(com.disney.wdpro.support.R.drawable.icon_entertainment_blue_bg).into(eventRefurbViewHolder.imageView);
                    return view;
                case 2:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                    EventRefurbViewHolder eventRefurbViewHolder2 = (EventRefurbViewHolder) headerViewHolder;
                    eventRefurbViewHolder2.title.setText(Html.fromHtml(genericTodayItem.getTitle().trim()));
                    ParkInfoTodayFragment.setVisibility(eventRefurbViewHolder2.park, genericTodayItem.getPark());
                    Picasso.get().load(genericTodayItem.getImageUrl()).placeholder(com.disney.wdpro.support.R.drawable.icon_attractions_blue_bg).into(eventRefurbViewHolder2.imageView);
                    TextView textView3 = eventRefurbViewHolder2.hours;
                    ParkInfoTodayFragment parkInfoTodayFragment2 = ParkInfoTodayFragment.this;
                    genericTodayItem.setHours(textView3, parkInfoTodayFragment2.time, this.schedules, parkInfoTodayFragment2.getContext());
                    return view;
                case 3:
                    MessageViewHolder messageViewHolder = (MessageViewHolder) headerViewHolder;
                    messageViewHolder.messageTitle.setText(genericTodayItem.getTitle());
                    if (genericTodayItem.getSubtitle() == null || TextUtils.isEmpty(genericTodayItem.getSubtitle())) {
                        messageViewHolder.messageSubtitle.setVisibility(8);
                        return view;
                    }
                    messageViewHolder.messageSubtitle.setText(genericTodayItem.getSubtitle());
                    messageViewHolder.messageSubtitle.setVisibility(0);
                    return view;
                case 4:
                    return view;
                case 11:
                default:
                    throw new IllegalStateException("Unknown type on park hours!");
            }
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 13;
        }

        @Override // com.disney.wdpro.facilityui.views.PinnedSectionListView.PinnedSectionListAdapter
        public boolean isItemViewTypePinned(int i) {
            return i == 0;
        }

        public void setErrorMessage() {
            addMessage(ParkInfoTodayFragment.this.getResources().getString(R.string.today_error_title), ParkInfoTodayFragment.this.getResources().getString(R.string.today_error_subtilte));
        }

        public void setEvents(ParkHoursManager.TodayCalendarEvent todayCalendarEvent) {
            this.todayCalendarEvent = todayCalendarEvent;
            this.schedules = todayCalendarEvent.getSchedulesEvent();
            addDateHeader();
            processEvents();
        }
    }

    public interface ViewHolder {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<GenericTodayItem> filterTodayShowTimeList(List<GenericTodayItem> list) {
        final List<String> hiddenInFinderFacilities = this.vendomatic.getHiddenInFinderFacilities();
        return CollectionsUtils.isNullOrEmpty(hiddenInFinderFacilities) ? list : FluentIterable.from(list).filter(new Predicate<GenericTodayItem>() { // from class: com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment.2
            @Override // com.google.common.base.Predicate
            public boolean apply(GenericTodayItem genericTodayItem) {
                return !hiddenInFinderFacilities.contains(PropertyUtil.getChildId(genericTodayItem.facilityId));
            }
        }).toList();
    }

    public static ParkInfoTodayFragment newInstance() {
        return new ParkInfoTodayFragment();
    }

    private void refreshScreen() {
        this.todayLoader.setVisibility(8);
        this.todayListView.setVisibility(0);
        this.todayLoader.clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setVisibility(TextView textView, String str) {
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                if (textView.getVisibility() == 0) {
                    textView.setVisibility(8);
                }
            } else {
                if (textView.getVisibility() != 0) {
                    textView.setVisibility(0);
                }
                textView.setText(str);
            }
        }
    }

    public void applyFilter(FacilityFilter facilityFilter) {
        this.filter = facilityFilter;
        this.parkHoursManager.lookupTodayCalendar(facilityFilter);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.facilityui.activities.ParkHoursAnalyticsPage
    public String getPageName() {
        return PAGE_NAME;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        this.parkHoursConfig = this.facilityConfig.getParkHoursConfig();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_park_info_today, viewGroup, false);
        PinnedSectionListView pinnedSectionListView = (PinnedSectionListView) viewInflate.findViewById(R.id.today_list);
        this.todayListView = pinnedSectionListView;
        ViewCompat.setNestedScrollingEnabled(pinnedSectionListView, true);
        this.todayLoader = (Loader) viewInflate.findViewById(R.id.today_loader);
        this.topGradientView = viewInflate.findViewById(R.id.view_top_gradient);
        ParkInfoTodayAdapter parkInfoTodayAdapter = new ParkInfoTodayAdapter();
        this.todayAdapter = parkInfoTodayAdapter;
        this.todayListView.setAdapter((ListAdapter) parkInfoTodayAdapter);
        this.todayListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.disney.wdpro.facilityui.fragments.ParkInfoTodayFragment.1
            @Override // android.widget.AdapterView.OnItemClickListener
            @SensorsDataInstrumented
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                NBSActionInstrumentation.onItemClickEnter(view, i);
                GenericTodayItem genericTodayItem = (GenericTodayItem) adapterView.getItemAtPosition(i);
                if (genericTodayItem.getfacilityId() != null && !genericTodayItem.getfacilityId().isEmpty()) {
                    ((FacilityUIManager) ParkInfoTodayFragment.this.facilityManagerLazy.get()).getFinderItemByFacilityId(genericTodayItem.getfacilityId());
                    ((BaseFragment) ParkInfoTodayFragment.this).analyticsHelper.trackAction(ParkHoursActivity.TODAY_EVENT_DETAILS, Maps.immutableEntry("link.category", ParkHoursActivity.TIMES_GUIDE), genericTodayItem.getType() == 1 ? Maps.immutableEntry("entity.type", genericTodayItem.getEventType()) : Maps.immutableEntry("entity.type", FacilityType.FacilityTypes.ATTRACTIONS.name()), Maps.immutableEntry(AnalyticsConstants.PAGE_DETAIL_NAME, genericTodayItem.getTitle()), Maps.immutableEntry("location", genericTodayItem.getPark()), Maps.immutableEntry(AnalyticsConstants.ONE_SOURCE_ID, genericTodayItem.getfacilityId().split(Constants.SEMICOLON_STRING)[0]), genericTodayItem.getType() == 2 ? Maps.immutableEntry(AnalyticsConstants.DETAIL_REFURB, "1") : Maps.immutableEntry(AnalyticsConstants.DETAIL_REFURB, "0"));
                }
                SensorsDataAutoTrackHelper.trackListView(adapterView, view, i);
                NBSActionInstrumentation.onItemClickExit();
            }
        });
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.parkHoursManager.lookupTodayCalendar(this.filter);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onTodayRetrieved(ParkHoursManager.TodayCalendarEvent todayCalendarEvent) {
        this.todayAdapter.clearList();
        this.copyFacilityMap.clear();
        if (todayCalendarEvent.isSuccess()) {
            this.todayAdapter.setEvents(todayCalendarEvent);
        } else {
            this.todayAdapter.setErrorMessage();
        }
        refreshScreen();
    }
}
