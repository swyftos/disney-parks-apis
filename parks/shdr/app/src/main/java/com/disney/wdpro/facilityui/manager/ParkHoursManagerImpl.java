package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.business.ParkCalendarApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.ParkCalendar;
import com.disney.wdpro.facility.model.ParkCalendarMode;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.ParkHourEntry;
import com.disney.wdpro.facilityui.model.ParkHoursFacets;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.StatusCopyUtils;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ParkHoursManagerImpl implements ParkHoursManager {
    private ACPUtils acpUtils;
    private Context context;
    private FacilityDAO facilityDAO;
    private final ParkCalendarApiClient parkCalendarApiClient;
    private ParkHoursConfig parkHoursConfig;
    private ScheduleDAO scheduleDAO;
    private SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private List<ParkHourEntry> themeParks;
    private Time time;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType;

        static {
            int[] iArr = new int[Schedule.ScheduleType.values().length];
            $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType = iArr;
            try {
                iArr[Schedule.ScheduleType.OPERATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOURS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.EXTRA_MAGIC_HOUR_AND_MAGIC_MORNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.REFURBISHMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_CAST.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_SCHEDULE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_SEASON.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.SPECIAL_TICKETING_EVENT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[Schedule.ScheduleType.PERFORMANCE_TIME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public class ParkDetails {
        private String park;
        private String parkId;

        public ParkDetails(String str, String str2) {
            this.park = str;
            this.parkId = str2;
        }

        public String getPark() {
            return this.park;
        }

        public String getParkId() {
            return this.parkId;
        }
    }

    @Inject
    public ParkHoursManagerImpl(Context context, FacilityDAO facilityDAO, ScheduleDAO scheduleDAO, Time time, List<ParkHourEntry> list, ParkCalendarApiClient parkCalendarApiClient, FacilityConfig facilityConfig, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, ACPUtils aCPUtils) {
        this.context = context;
        this.facilityDAO = facilityDAO;
        this.scheduleDAO = scheduleDAO;
        this.time = time;
        this.themeParks = list;
        this.parkCalendarApiClient = parkCalendarApiClient;
        this.parkHoursConfig = facilityConfig.getParkHoursConfig();
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.acpUtils = aCPUtils;
    }

    private ParkHoursFragment.ParkHour buildParkHour(final Date date, ParkHourEntry parkHourEntry) {
        String string = this.context.getString(R.string.schedule_unavailable);
        if (this.acpUtils.getFacilityCloseNotice() != null && !TextUtils.isEmpty(this.acpUtils.getFacilityCloseNotice().getDefaultCloseReason())) {
            string = this.acpUtils.getFacilityCloseNotice().getDefaultCloseReason();
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        ArrayList arrayListNewArrayList2 = Lists.newArrayList();
        ArrayList arrayListNewArrayList3 = Lists.newArrayList();
        while (true) {
            String str = string;
            for (Schedule schedule : Iterables.filter(this.scheduleDAO.findByFacilityId(parkHourEntry.getFacilityId()), new Predicate<Schedule>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.6
                @Override // com.google.common.base.Predicate
                public boolean apply(Schedule schedule2) {
                    return ParkHoursManagerImpl.this.time.isSameDay(date.getTime(), schedule2.getStartDate());
                }
            })) {
                String date12or24Hour = DateTimeUtil.formatDate12or24Hour(this.context, this.time, schedule.getStartDate());
                String date12or24Hour2 = DateTimeUtil.formatDate12or24Hour(this.context, this.time, schedule.getEndDate());
                switch (AnonymousClass8.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()]) {
                    case 1:
                        string = this.context.getString(R.string.time_to_time, date12or24Hour, date12or24Hour2);
                        continue;
                    case 2:
                        arrayListNewArrayList.add(this.context.getString(R.string.time_to_time, date12or24Hour, date12or24Hour2));
                        break;
                    case 3:
                        arrayListNewArrayList2.add(this.context.getString(R.string.time_to_time, date12or24Hour, date12or24Hour2));
                        break;
                    case 4:
                        string = "";
                        continue;
                    case 5:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.closed_for_refurbishment), StatusType.REFURBISHMENT_EVENT, this.acpUtils);
                        continue;
                    case 6:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.closed_for_private_event), StatusType.PRIVATE_EVENT, this.acpUtils);
                        continue;
                    case 7:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.temporarily_closed), StatusType.CAST_EVENT, this.acpUtils);
                        continue;
                    case 8:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.temporarily_closed), StatusType.EVENT_EVENT, this.acpUtils);
                        continue;
                    case 9:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.temporarily_closed), StatusType.OTHER_EVENT, this.acpUtils);
                        continue;
                    case 10:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.temporarily_closed), StatusType.SCHEDULE_EVENT, this.acpUtils);
                        continue;
                    case 11:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.temporarily_closed), StatusType.SEASON_EVENT, this.acpUtils);
                        continue;
                    case 12:
                        string = StatusCopyUtils.INSTANCE.getNoticeCopy(this.context.getString(R.string.closed_for_inclement_weather), StatusType.WEATHER_EVENT, this.acpUtils);
                        continue;
                    case 13:
                        arrayListNewArrayList3.add(this.context.getString(R.string.time_to_time, date12or24Hour, date12or24Hour2));
                        break;
                }
            }
            return new ParkHoursFragment.ParkHour(this.context.getString(parkHourEntry.getNameResourceId()), parkHourEntry.getIconResourceId(), str, arrayListNewArrayList, arrayListNewArrayList2, arrayListNewArrayList3);
        }
    }

    private void compareCloseFacilityItemOrder(List<ParkHoursFragment.ClosedFacilityItem> list) {
        Collections.sort(list, new Comparator<ParkHoursFragment.ClosedFacilityItem>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.1
            @Override // java.util.Comparator
            public int compare(ParkHoursFragment.ClosedFacilityItem closedFacilityItem, ParkHoursFragment.ClosedFacilityItem closedFacilityItem2) {
                int iIndexOf = ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(closedFacilityItem.getParkId()) - ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(closedFacilityItem2.getParkId());
                return iIndexOf == 0 ? closedFacilityItem.getFacilityName().compareTo(closedFacilityItem2.getFacilityName()) : iIndexOf;
            }
        });
    }

    private List<Facility> filterFacilities(List<Facility> list, FacilityFilter facilityFilter) {
        if (facilityFilter != null && !facilityFilter.getLocationIds().isEmpty()) {
            final Set<String> locationIds = facilityFilter.getLocationIds();
            return FluentIterable.from(list).filter(new Predicate<Facility>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.5
                @Override // com.google.common.base.Predicate
                public boolean apply(Facility facility) {
                    return locationIds.contains(facility.getAncestorResortAreaId()) || locationIds.contains(facility.getAncestorResortId()) || locationIds.contains(facility.getAncestorLandId()) || locationIds.contains(facility.getAncestorEntertainmentVenueId()) || locationIds.contains(facility.getAncestorThemeParkId());
                }
            }).toList();
        }
        HashSet hashSet = new HashSet(list);
        list.clear();
        list.addAll(hashSet);
        return list;
    }

    private List<Facility> getFacilitiesByScheduleType(Schedule.ScheduleType scheduleType) {
        List<Facility> listFindClosedByScheduleType = this.facilityDAO.findClosedByScheduleType(Time.getNow(), scheduleType);
        ArrayList arrayList = new ArrayList();
        for (Facility facility : listFindClosedByScheduleType) {
            if (isValidRefurbishOrPrivateEvent(facility)) {
                arrayList.add(facility);
            }
        }
        Collections.sort(arrayList, new Comparator<Facility>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.4
            @Override // java.util.Comparator
            public int compare(Facility facility2, Facility facility3) {
                int iIndexOf = ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(ParkHoursManagerImpl.this.getFacilityParkLocation(facility2).getParkId()) - ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(ParkHoursManagerImpl.this.getFacilityParkLocation(facility3).getParkId());
                return iIndexOf == 0 ? facility2.getName().compareTo(facility3.getName()) : iIndexOf;
            }
        });
        return arrayList;
    }

    private List<String> getParkNames(List<Integer> list) {
        Preconditions.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.context.getString(it.next().intValue()));
        }
        return arrayList;
    }

    private boolean isValidRefurbishOrPrivateEvent(Facility facility) {
        return (Facility.FacilityDataType.THEME_PARK.equals(facility.getType()) || Facility.FacilityDataType.LAND.equals(facility.getType()) || Facility.FacilityDataType.ENTERTAINMENT_VENUE.equals(facility.getType()) || Facility.FacilityDataType.SPAS.equals(facility.getType())) ? false : true;
    }

    private SchedulesEvent lookupSchedules() {
        List<Schedule> listFindByScheduleDate = this.scheduleDAO.findByScheduleDate(this.time.getServiceDateFormatter().format(new Date()));
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        if (listFindByScheduleDate != null) {
            for (Schedule schedule : listFindByScheduleDate) {
                arrayListMultimapCreate.put(schedule.getFacilityId(), schedule);
            }
        }
        SchedulesEvent schedulesEvent = new SchedulesEvent(arrayListMultimapCreate);
        this.schedulesAndWaitTimesWrapper.setSchedulesEvent(schedulesEvent);
        return schedulesEvent;
    }

    private List<ParkHoursFragment.ClosedFacilityItem> setCloseInfo(final Date date, Facility facility, List<ParkHoursFragment.ClosedFacilityItem> list, Schedule.ScheduleType scheduleType) {
        if (isValidRefurbishOrPrivateEvent(facility)) {
            ParkDetails facilityParkLocation = getFacilityParkLocation(facility);
            Iterator it = Iterables.filter(this.scheduleDAO.findByFacilityId(facility.getId()), new Predicate<Schedule>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.7
                @Override // com.google.common.base.Predicate
                public boolean apply(Schedule schedule) {
                    if (ParkHoursManagerImpl.this.time.isSameDay(date.getTime(), schedule.getStartDate())) {
                        return Schedule.ScheduleType.OPERATING.equals(schedule.getType()) || Schedule.ScheduleType.PERFORMANCE_TIME.equals(schedule.getType()) || Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.equals(schedule.getType());
                    }
                    return false;
                }
            }).iterator();
            String park = !TextUtils.isEmpty(facilityParkLocation.getPark()) ? facilityParkLocation.getPark() : "";
            String parkId = TextUtils.isEmpty(facilityParkLocation.getParkId()) ? "" : facilityParkLocation.getParkId();
            if (!it.hasNext()) {
                list.add(new ParkHoursFragment.ClosedFacilityItem(park, parkId, facility.getName(), facility.getListImageUrl(), 0, facility.getId(), facility.getAncestorLand(), "", facility.getType()));
                return list;
            }
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            while (it.hasNext()) {
                Schedule schedule = (Schedule) it.next();
                long startDate = schedule.getStartDate();
                long endDate = schedule.getEndDate();
                String date12or24Hour = DateTimeUtil.formatDate12or24Hour(this.context, this.time, startDate);
                String date12or24Hour2 = DateTimeUtil.formatDate12or24Hour(this.context, this.time, endDate);
                int i = AnonymousClass8.$SwitchMap$com$disney$wdpro$facility$model$Schedule$ScheduleType[schedule.getType().ordinal()];
                if (i != 1) {
                    if (i == 6) {
                        arrayListNewArrayList.add(FinderAdapterUtils.getFormattedSchedule(this.context, date12or24Hour, date12or24Hour2));
                    } else if (i == 14 && FinderAdapterUtils.isTimeInFuture(this.time.getDate(startDate), null)) {
                        if (date12or24Hour.equals(date12or24Hour2)) {
                            arrayListNewArrayList.add(date12or24Hour);
                        } else {
                            arrayListNewArrayList.add(FinderAdapterUtils.getFormattedSchedule(this.context, date12or24Hour, date12or24Hour2));
                        }
                    }
                } else if (!Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT.equals(scheduleType)) {
                    arrayListNewArrayList.add(FinderAdapterUtils.getFormattedSchedule(this.context, date12or24Hour, date12or24Hour2));
                }
            }
            if (arrayListNewArrayList.size() > 0) {
                list.add(new ParkHoursFragment.ClosedFacilityItem(park, parkId, facility.getName(), facility.getListImageUrl(), 0, facility.getId(), facility.getAncestorLand(), FinderAdapterUtils.joinListWithCommas(arrayListNewArrayList), facility.getType()));
            }
        }
        return list;
    }

    @Override // com.disney.wdpro.facilityui.manager.ParkHoursManager
    public ParkHoursManager.ParkHoursEvent fetchParkHoursInformation(Date date) {
        Preconditions.checkNotNull(date);
        ParkHoursManager.ParkHoursEvent parkHoursEvent = new ParkHoursManager.ParkHoursEvent();
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems2 = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_CAST);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems3 = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_EVENT);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems4 = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_OTHER);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems5 = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_SEASON);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems6 = prepareClosedFacilityItems(date, Schedule.ScheduleType.REFURBISHMENT);
        List<ParkHoursFragment.ClosedFacilityItem> listPrepareClosedFacilityItems7 = prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT);
        Iterator<ParkHourEntry> it = this.themeParks.iterator();
        while (it.hasNext()) {
            ParkHoursFragment.ParkHour parkHourBuildParkHour = buildParkHour(date, it.next());
            if (parkHourBuildParkHour != null) {
                arrayListNewArrayList.add(parkHourBuildParkHour);
            }
        }
        parkHoursEvent.setParkHours(arrayListNewArrayList);
        parkHoursEvent.setRefurbs(listPrepareClosedFacilityItems6);
        parkHoursEvent.setWeatherEvents(listPrepareClosedFacilityItems);
        parkHoursEvent.setOtherCloseEvents(listPrepareClosedFacilityItems4);
        parkHoursEvent.setPrivateEvents(listPrepareClosedFacilityItems7);
        parkHoursEvent.setCastCloseEvents(listPrepareClosedFacilityItems2);
        parkHoursEvent.setEventCloseEvents(listPrepareClosedFacilityItems3);
        parkHoursEvent.setSeasonCloseEvents(listPrepareClosedFacilityItems5);
        parkHoursEvent.setResult(true);
        return parkHoursEvent;
    }

    @Override // com.disney.wdpro.facilityui.manager.ParkHoursManager
    public ParkHoursManager.ParkHoursEvent fetchParkHoursInformationForMyPlan(Date date) {
        ParkHoursManager.ParkHoursEvent parkHoursEventFetchParkHoursInformation = fetchParkHoursInformation(date);
        if (parkHoursEventFetchParkHoursInformation.isSuccess()) {
            parkHoursEventFetchParkHoursInformation.setScheduleCloseEvents(prepareClosedFacilityItems(date, Schedule.ScheduleType.CLOSED_FOR_SCHEDULE));
        }
        return parkHoursEventFetchParkHoursInformation;
    }

    @Override // com.disney.wdpro.facilityui.manager.ParkHoursManager
    public ParkDetails getFacilityParkLocation(Facility facility) {
        String ancestorResortId;
        String ancestorResort;
        if (!TextUtils.isEmpty(facility.getAncestorLand())) {
            ancestorResortId = facility.getAncestorLandId();
            ancestorResort = facility.getAncestorLand();
        } else if (!TextUtils.isEmpty(facility.getAncestorThemeParkId())) {
            ancestorResortId = facility.getAncestorThemeParkId();
            ancestorResort = facility.getAncestorThemePark();
        } else if (!TextUtils.isEmpty(facility.getAncestorEntertainmentVenueId())) {
            ancestorResortId = facility.getAncestorEntertainmentVenueId();
            ancestorResort = facility.getAncestorEntertainmentVenue();
        } else if (TextUtils.isEmpty(facility.getAncestorWaterParkId())) {
            ancestorResortId = facility.getAncestorResortId();
            ancestorResort = facility.getAncestorResort();
        } else {
            ancestorResortId = facility.getAncestorWaterParkId();
            ancestorResort = facility.getAncestorWaterPark();
        }
        return new ParkDetails(ancestorResort, ancestorResortId);
    }

    @Override // com.disney.wdpro.facilityui.manager.ParkHoursManager
    public ParkHoursManager.ParkCalendarEvent lookupParkCalendar(String str, Date date, ParkCalendarMode parkCalendarMode) {
        ParkHoursManager.ParkCalendarEvent parkCalendarEvent = new ParkHoursManager.ParkCalendarEvent();
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            ParkCalendar calendarForPark = this.parkCalendarApiClient.getCalendarForPark(str, calendar.getTime(), parkCalendarMode);
            List<Facility> listFindClosedByScheduleType = this.facilityDAO.findClosedByScheduleType(Time.getNow(), Schedule.ScheduleType.REFURBISHMENT);
            ArrayList arrayList = new ArrayList();
            for (Facility facility : listFindClosedByScheduleType) {
                if (isValidRefurbishOrPrivateEvent(facility)) {
                    arrayList.add(facility);
                }
            }
            Collections.sort(arrayList, new Comparator<Facility>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.2
                @Override // java.util.Comparator
                public int compare(Facility facility2, Facility facility3) {
                    int iIndexOf = ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(facility2.getAncestorThemeParkId()) - ParkHoursManagerImpl.this.parkHoursConfig.getParksSortOrder().indexOf(facility3.getAncestorThemeParkId());
                    return iIndexOf == 0 ? facility2.getName().compareTo(facility3.getName()) : iIndexOf;
                }
            });
            List<String> parkNames = getParkNames(this.parkHoursConfig.getParksToFilter());
            ArrayList arrayList2 = new ArrayList();
            for (ParkCalendar.Location location : calendarForPark.getLocations()) {
                if (parkNames.contains(location.getTitle()) && location.getEvents().isPresent()) {
                    arrayList2.add(location);
                }
            }
            parkCalendarEvent.setRefurbs(arrayList);
            parkCalendarEvent.setParkCalendarLocations(arrayList2);
            parkCalendarEvent.setResult(true);
            return parkCalendarEvent;
        } catch (IOException e) {
            parkCalendarEvent.setException(e);
            return parkCalendarEvent;
        }
    }

    @Override // com.disney.wdpro.facilityui.manager.ParkHoursManager
    public ParkHoursManager.TodayCalendarEvent lookupTodayCalendar(FacilityFilter facilityFilter) {
        ParkHoursManager.TodayCalendarEvent todayCalendarEvent = new ParkHoursManager.TodayCalendarEvent();
        final SchedulesEvent schedulesEventLookupSchedules = lookupSchedules();
        List<Facility> listFindFacilitiesWithFacetId = this.facilityDAO.findFacilitiesWithFacetId(this.parkHoursConfig.getParkHoursFacetsIds(ParkHoursFacets.ParkHoursFacetsTypes.PARADES));
        List<Facility> listFindFacilitiesWithFacetId2 = this.facilityDAO.findFacilitiesWithFacetId(this.parkHoursConfig.getParkHoursFacetsIds(ParkHoursFacets.ParkHoursFacetsTypes.FIREWORKS_NIGHTTIME_SPECTACULAR));
        List<Facility> listFindFacilitiesWithFacetId3 = this.facilityDAO.findFacilitiesWithFacetId(this.parkHoursConfig.getParkHoursFacetsIds(ParkHoursFacets.ParkHoursFacetsTypes.SHOWS_STAGE_SHOWS));
        Predicate<Facility> predicate = new Predicate<Facility>() { // from class: com.disney.wdpro.facilityui.manager.ParkHoursManagerImpl.3
            @Override // com.google.common.base.Predicate
            public boolean apply(Facility facility) {
                return !schedulesEventLookupSchedules.getSchedulesForFacility(facility.getId()).isEmpty();
            }
        };
        Iterable iterableFilter = Iterables.filter(listFindFacilitiesWithFacetId, predicate);
        Iterable iterableFilter2 = Iterables.filter(listFindFacilitiesWithFacetId2, predicate);
        Iterable iterableFilter3 = Iterables.filter(listFindFacilitiesWithFacetId3, predicate);
        todayCalendarEvent.setParades(filterFacilities(Lists.newArrayList(iterableFilter), facilityFilter));
        todayCalendarEvent.setFireworks(filterFacilities(Lists.newArrayList(iterableFilter2), facilityFilter));
        todayCalendarEvent.setShows(filterFacilities(Lists.newArrayList(iterableFilter3), facilityFilter));
        todayCalendarEvent.setSchedulesEvent(schedulesEventLookupSchedules);
        todayCalendarEvent.setRefurbs(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.REFURBISHMENT), facilityFilter));
        todayCalendarEvent.setWeatherEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_WEATHER_EVENT), facilityFilter));
        todayCalendarEvent.setOtherEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_OTHER), facilityFilter));
        todayCalendarEvent.setPrivateEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_PRIVATE_EVENT), facilityFilter));
        todayCalendarEvent.setCastEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_CAST), facilityFilter));
        todayCalendarEvent.setEventEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_EVENT), facilityFilter));
        todayCalendarEvent.setScheduleEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_SCHEDULE), facilityFilter));
        todayCalendarEvent.setSeasonEvents(filterFacilities(getFacilitiesByScheduleType(Schedule.ScheduleType.CLOSED_FOR_SEASON), facilityFilter));
        todayCalendarEvent.setResult(true);
        return todayCalendarEvent;
    }

    public List<ParkHoursFragment.ClosedFacilityItem> prepareClosedFacilityItems(Date date, Schedule.ScheduleType scheduleType) {
        List<Facility> listFindClosedByScheduleType = this.facilityDAO.findClosedByScheduleType(date, scheduleType);
        List<ParkHoursFragment.ClosedFacilityItem> arrayList = new ArrayList<>();
        for (Facility facility : listFindClosedByScheduleType) {
            if (FinderUtils.FacilityCloseAction.Hide != FinderUtils.INSTANCE.getFacilityCloseActionType(facility)) {
                arrayList = setCloseInfo(date, facility, arrayList, scheduleType);
            }
        }
        compareCloseFacilityItemOrder(arrayList);
        return arrayList;
    }
}
