package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.common.collect.Lists;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class Plan extends ItineraryItem implements RecyclerViewType, Serializable {
    private List<Activity> activities;
    private Boolean drill;
    private Boolean portAdventure;
    private List<ScheduleTime> scheduleTimes;
    private List<Venue> venues;
    private List<VoyageDay> voyageDays;
    private Boolean onBoardBookableToggleEnabled = Boolean.FALSE;
    int titleAccessibilityId = -1;
    int nameAccessibilityId = -1;

    public Boolean isOnBoardBookableToggleEnabled() {
        return this.onBoardBookableToggleEnabled;
    }

    public void setOnBoardBookableToggleEnabled(Boolean onBoardBookableToggleEnabled) {
        this.onBoardBookableToggleEnabled = onBoardBookableToggleEnabled;
    }

    public List<Activity> getActivities() {
        return this.activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public void setVenues(List<Venue> venues) {
        this.venues = venues;
    }

    public ScheduleTime getScheduleTime() {
        if (CollectionsUtils.isNullOrEmpty(this.scheduleTimes)) {
            return null;
        }
        return this.scheduleTimes.get(0);
    }

    public void setScheduleTimes(List<ScheduleTime> scheduleTimes) {
        this.scheduleTimes = scheduleTimes;
    }

    public Activity getActivity() {
        if (CollectionsUtils.isNullOrEmpty(this.activities)) {
            return null;
        }
        return this.activities.get(0);
    }

    public String getActivityId() {
        if (getActivity() != null) {
            return getActivity().getId();
        }
        return "";
    }

    public Venue getVenue() {
        if (CollectionsUtils.isNullOrEmpty(this.venues)) {
            return null;
        }
        return this.venues.get(0);
    }

    public boolean isFavorite() {
        return !isDrill().booleanValue() && 3 == this.type;
    }

    public boolean isNonBookable() {
        return 3 == this.type;
    }

    public boolean showViewDetailsCta() {
        if (!isNonBookable() || getActivities() == null || getActivities().isEmpty()) {
            return false;
        }
        return getActivities().get(0).getType().equals("activity") || getActivities().get(0).getType().equals("character");
    }

    public String getTitle() {
        if (isDiningReservation() || (getActivity() == null && getVenue() == null)) {
            return this.name;
        }
        if (getActivity() != null) {
            return getActivity().getName();
        }
        if (getVenue() != null) {
            return getVenue().getName();
        }
        return "";
    }

    public String getCategory() {
        if (getVenue() != null && !CollectionsUtils.isNullOrEmpty(getVenue().getCategories())) {
            return getVenue().getCategories().get(0);
        }
        if (getActivity() != null && !CollectionsUtils.isNullOrEmpty(getActivity().getCategories())) {
            return getActivity().getCategories().get(0);
        }
        return "";
    }

    public String getCategoryDining() {
        if (!CollectionsUtils.isNullOrEmpty(getCategories()) && getCategories().size() > 0) {
            return getCategories().get(0);
        }
        return "";
    }

    public List<String> getAllCategories() {
        ArrayList arrayList = new ArrayList();
        if (getVenue() != null && !CollectionsUtils.isNullOrEmpty(getVenue().getCategories())) {
            arrayList.addAll(getVenue().getCategories());
        }
        if (getActivity() != null && !CollectionsUtils.isNullOrEmpty(getActivity().getCategories())) {
            for (String str : getActivity().getCategories()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public String getDisplayCategory() {
        if (isDiningReservation() && getVenue() != null && getVenue().getImages() != null) {
            return getVenue().getImages().getIcon().getTitle();
        }
        ScheduleTime activityScheduleTime = getActivityScheduleTime();
        if (activityScheduleTime != null && activityScheduleTime.getDisplayCategoryName() != null && !activityScheduleTime.getDisplayCategoryName().isEmpty()) {
            return activityScheduleTime.getDisplayCategoryName();
        }
        if (getActivity() != null && getActivity().getImages() != null) {
            return getActivity().getImages().getIcon().getTitle();
        }
        if (getVenue() != null && getVenue().getImages() != null) {
            return getVenue().getImages().getIcon().getTitle();
        }
        return "";
    }

    public List<String> getMenuIds() {
        if (getScheduleTime() != null) {
            return Lists.newArrayList(getScheduleTime().getMenus());
        }
        return null;
    }

    public String getOpenSeatingLocation() {
        String locationName = getLocationName();
        if (locationName != null) {
            return locationName.replaceFirst(",(?=[^,]+$)", " and");
        }
        return "";
    }

    public String getLocation() {
        String locationName = !TextUtils.isEmpty(getLocationName()) ? getLocationName() : getVenueName();
        String venueArea = getVenueArea();
        if (!TextUtils.isEmpty(venueArea)) {
            if (TextUtils.isEmpty(locationName)) {
                locationName = venueArea;
            } else {
                locationName = locationName + "\n" + venueArea;
            }
        }
        return isMainDining() ? venueArea : locationName;
    }

    private String getVenueName() {
        return (getVenue() == null || TextUtils.isEmpty(getVenue().getName())) ? "" : getVenue().getName();
    }

    private String getVenueArea() {
        return (getVenue() == null || TextUtils.isEmpty(getVenue().getArea())) ? "" : getVenue().getArea();
    }

    public boolean hasMenu() {
        return !CollectionsUtils.isNullOrEmpty(getMenuIds());
    }

    public boolean hasCta() {
        return !CollectionsUtils.isNullOrEmpty(getCtas());
    }

    public void setVoyageDays(List<VoyageDay> voyageDays) {
        this.voyageDays = voyageDays;
    }

    public VoyageDay getVoyageDay() {
        if (CollectionsUtils.isNullOrEmpty(this.voyageDays)) {
            return null;
        }
        return this.voyageDays.get(0);
    }

    public String getAttire() {
        if (getVoyageDay() != null) {
            return getVoyageDay().getEveningAttire();
        }
        return null;
    }

    public String getLocationArea() {
        if (getVenue() != null) {
            return getVenue().getArea();
        }
        return null;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.MY_PLANS_ITEM.ordinal();
    }

    public Boolean isPortAdventure() {
        Boolean bool = this.portAdventure;
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    public void setPortAdventure(Boolean portAdventure) {
        this.portAdventure = portAdventure;
    }

    public Boolean isDrill() {
        Boolean bool = this.drill;
        return Boolean.valueOf(bool != null && bool.booleanValue());
    }

    public void setDrill(Boolean drill) {
        this.drill = drill;
    }

    public boolean fulfillBusinessDayRules() {
        Date dateAddTimeToDate;
        if (!TextUtils.isEmpty(this.endTime)) {
            dateAddTimeToDate = DateUtils.parseLocalDateTime(getDate(), this.endTime);
        } else {
            dateAddTimeToDate = DateUtils.addTimeToDate(DateUtils.parseLocalDate(getDate()), TimeUnit.DAYS.toMillis(1L));
        }
        if (dateAddTimeToDate.before(getStartDate())) {
            dateAddTimeToDate = DateUtils.addTimeToDate(dateAddTimeToDate, TimeUnit.DAYS.toMillis(1L));
        }
        return DateUtils.parseLocalDateTime(getDate(), this.startTime).getTime() >= DateUtils.parseLocalDateTime(getDate(), "00:00:00").getTime() && dateAddTimeToDate.getTime() <= DateUtils.parseLocalDateTime(getDate(), "02:00:00").getTime();
    }

    public boolean isDisneyPortDay() {
        if (getCategoryDining() != null) {
            return "castaway-cay-lunch".equalsIgnoreCase(getCategoryDining()) || "lighthouse-point-lunch".equalsIgnoreCase(getCategoryDining());
        }
        return false;
    }

    public boolean isOpenSeatingLunch() {
        return getCategoryDining() != null && "open-seating-lunch".equalsIgnoreCase(getCategoryDining());
    }

    public boolean isOpenSeatingBreakfast() {
        return getCategoryDining() != null && "open-seating-breakfast".equalsIgnoreCase(getCategoryDining());
    }

    public String getMealPeriod() {
        return getScheduleTime() != null ? getScheduleTime().getMealPeriod() : "";
    }

    public int getTitleAccessibilityId() {
        return this.titleAccessibilityId;
    }

    public void setTitleAccessibilityId(int titleAccessibilityId) {
        this.titleAccessibilityId = titleAccessibilityId;
    }

    public int getNameAccessibilityId() {
        return this.nameAccessibilityId;
    }

    public void setNameAccessibilityId(int nameAccessibilityId) {
        this.nameAccessibilityId = nameAccessibilityId;
    }

    public String getVenueNameOrTitle() {
        if (getVenue() != null && getVenue().getName() != null) {
            return getVenue().getName();
        }
        return getTitle();
    }

    public ScheduleTime getActivityScheduleTime() {
        List<Schedule> schedules;
        Activity activity = getActivity();
        if (activity == null || (schedules = activity.getSchedules()) == null || schedules.isEmpty()) {
            return null;
        }
        return (ScheduleTime) schedules.stream().flatMap(new Function() { // from class: com.disney.cruise.disneycruise.model.Plan$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Stream.of((Object[]) ((Schedule) obj).getTimes());
            }
        }).filter(new Predicate() { // from class: com.disney.cruise.disneycruise.model.Plan$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f$0.lambda$getActivityScheduleTime$1((ScheduleTime) obj);
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getActivityScheduleTime$1(ScheduleTime scheduleTime) {
        return scheduleTime.getId().equals(this.scheduleId);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) obj;
        if (getScheduleTime() != null && plan.getScheduleTime() != null) {
            return getScheduleTime().equals(plan.getScheduleTime());
        }
        return getLocation().concat(getStartTime()).equals(plan.getLocation().concat(plan.getStartTime()));
    }

    public int hashCode() {
        return Objects.hash(this.voyageDays, this.activities, this.venues, this.scheduleTimes, this.portAdventure, this.drill, this.onBoardBookableToggleEnabled, Integer.valueOf(this.titleAccessibilityId), Integer.valueOf(this.nameAccessibilityId));
    }
}
