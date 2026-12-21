package com.disney.cruise.disneycruise.manager;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.DCLDatabase;
import com.disney.cruise.disneycruise.db.DCLDatabaseManager;
import com.disney.cruise.disneycruise.db.entities.FilterCategory;
import com.disney.cruise.disneycruise.db.entities.MenuGroupItem;
import com.disney.cruise.disneycruise.db.entities.VenueCategory;
import com.disney.cruise.disneycruise.model.Activity;
import com.disney.cruise.disneycruise.model.Content;
import com.disney.cruise.disneycruise.model.FavoriteLocal;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.MenuGroup;
import com.disney.cruise.disneycruise.model.MenuItem;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import com.disney.cruise.disneycruise.model.Product;
import com.disney.cruise.disneycruise.model.Schedule;
import com.disney.cruise.disneycruise.model.ScheduleMenu;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.model.Showtime;
import com.disney.cruise.disneycruise.model.Special;
import com.disney.cruise.disneycruise.model.SubFilter;
import com.disney.cruise.disneycruise.model.Venue;
import com.disney.cruise.disneycruise.model.VenueLocation;
import com.disney.cruise.disneycruise.model.VenueSpecialOffer;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.FavoritesUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.google.common.collect.Lists;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ContentDatabaseHandler extends DatabaseHandler<Boolean> {
    private final OnBoardMetricsAnalyticsHelper analyticsHelper;
    private final Content content;
    private DCLDatabaseManager databaseManager;
    private DCLDatabase dbRoom;

    public ContentDatabaseHandler(Content content, DCLDatabaseManager databaseManager, OnBoardMetricsAnalyticsHelper analyticsHelper) {
        this.content = content;
        this.databaseManager = databaseManager;
        this.analyticsHelper = analyticsHelper;
    }

    public ContentDatabaseHandler(Content content, OnBoardMetricsAnalyticsHelper analyticsHelper) {
        this(content, DCLDatabaseManager.getInstance(), analyticsHelper);
    }

    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> $completion) throws Exception {
        saveContentAndVoyage(this.content);
        return Boolean.TRUE;
    }

    private void saveContentAndVoyage(Content content) throws Exception {
        saveContent(content);
        VoyageShipData voyageShipDataProvideVoyageShipData = DclApplication.getInstance().getDclOnBoardCommonsComponent().provideVoyageShipData();
        voyageShipDataProvideVoyageShipData.setVoyageInfo(content.getVoyage());
        voyageShipDataProvideVoyageShipData.setShipInfo(content.getShip());
        voyageShipDataProvideVoyageShipData.setVoyageDays(DclApplication.getInstance().getDclOnBoardContentComponent().newDclOnBoardDaySelectorComponent().provideDaySelectorRepository().getVoyageDays());
    }

    private void saveContent(Content content) throws Exception {
        DCLDatabase backDB = this.databaseManager.getBackDB();
        this.dbRoom = backDB;
        backDB.clearAllTables();
        try {
            LogInstrumentation.d("DEBUG_RM", "Inserting VoyageDays...");
            insertVoyageDays(content.getVoyageDays());
            LogInstrumentation.d("DEBUG_RM", "VoyageDays inserted successfully");
            if (!CollectionsUtils.isNullOrEmpty(content.getFilters())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Filters...");
                    insertFilters(content.getFilters());
                    LogInstrumentation.d("DEBUG_RM", "Filters inserted successfully");
                    try {
                        LogInstrumentation.d("DEBUG_RM", "Inserting SubFilters...");
                        insertSubFilters(content.getFilters());
                        LogInstrumentation.d("DEBUG_RM", "SubFilters inserted successfully");
                    } catch (Exception e) {
                        LogInstrumentation.e("DEBUG_RM", "Error inserting SubFilters: " + e.getMessage(), e);
                        throw e;
                    }
                } catch (Exception e2) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Filters: " + e2.getMessage(), e2);
                    throw e2;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty(content.getPorts())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Ports...");
                    insertPorts(Lists.newArrayList(content.getPorts()));
                    LogInstrumentation.d("DEBUG_RM", "Ports inserted successfully");
                } catch (Exception e3) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Ports: " + e3.getMessage(), e3);
                    throw e3;
                }
            }
            ArrayList arrayList = new ArrayList();
            if (!CollectionsUtils.isNullOrEmpty((Map<?, ?>) content.getActivities())) {
                arrayList = Lists.newArrayList(content.getActivities().values());
                updateFavoriteActivities(arrayList);
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Activities...");
                    insertActivities(arrayList);
                    LogInstrumentation.d("DEBUG_RM", "Activities inserted successfully");
                } catch (Exception e4) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Activities: " + e4.getMessage(), e4);
                    throw e4;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty((Map<?, ?>) content.getVenues())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Venues...");
                    insertVenues(Lists.newArrayList(content.getVenues().values()));
                    LogInstrumentation.d("DEBUG_RM", "Venues inserted successfully");
                } catch (Exception e5) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Venues: " + e5.getMessage(), e5);
                    throw e5;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty((Map<?, ?>) content.getProducts())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Products...");
                    insertProducts(Lists.newArrayList(content.getProducts().values()));
                    LogInstrumentation.d("DEBUG_RM", "Products inserted successfully");
                } catch (Exception e6) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Products: " + e6.getMessage(), e6);
                    throw e6;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty((Map<?, ?>) content.getMenuItems())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting MenuItems...");
                    insertMenuItems(Lists.newArrayList(content.getMenuItems().values()));
                    LogInstrumentation.d("DEBUG_RM", "MenuItems inserted successfully");
                } catch (Exception e7) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting MenuItems: " + e7.getMessage(), e7);
                    throw e7;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty(content.getArticles())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Articles...");
                    this.dbRoom.articleDao().insertAll(content.getArticles());
                    LogInstrumentation.d("DEBUG_RM", "Articles inserted successfully");
                } catch (Exception e8) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Articles: " + e8.getMessage(), e8);
                    throw e8;
                }
            }
            if (!CollectionsUtils.isNullOrEmpty((Map<?, ?>) content.getMenus())) {
                try {
                    LogInstrumentation.d("DEBUG_RM", "Inserting Menus...");
                    insertMenus(Lists.newArrayList(content.getMenus().values()));
                    LogInstrumentation.d("DEBUG_RM", "Menus inserted successfully");
                } catch (Exception e9) {
                    LogInstrumentation.e("DEBUG_RM", "Error inserting Menus: " + e9.getMessage(), e9);
                    throw e9;
                }
            }
            List<ItineraryItem> itineraryItemsForFavoriteActivities = getItineraryItemsForFavoriteActivities(arrayList);
            try {
                LogInstrumentation.d("DEBUG_RM", "Inserting ItineraryItems...");
                insertItineraryItems(itineraryItemsForFavoriteActivities, 3);
                LogInstrumentation.d("DEBUG_RM", "ItineraryItems inserted successfully");
            } catch (Exception e10) {
                LogInstrumentation.e("DEBUG_RM", "Error inserting ItineraryItems: " + e10.getMessage(), e10);
                throw e10;
            }
        } catch (Exception e11) {
            LogInstrumentation.e("DEBUG_RM", "Error inserting VoyageDays: " + e11.getMessage(), e11);
            throw e11;
        }
    }

    private List<ItineraryItem> getItineraryItemsForFavoriteActivities(List<Activity> activities) {
        ArrayList arrayList = new ArrayList();
        for (Activity activity : activities) {
            if (activity.getSchedules() != null) {
                for (Schedule schedule : activity.getSchedules()) {
                    if (schedule.getTimes() != null) {
                        for (ScheduleTime scheduleTime : schedule.getTimes()) {
                            if (scheduleTime.isFavorite().booleanValue()) {
                                arrayList.add(getItineraryItem(scheduleTime, schedule.getDate(), schedule.getVenue(), activity));
                            }
                        }
                    } else {
                        this.analyticsHelper.recordHandledException(new IllegalThreadStateException("Schedule without times for activity: " + activity.getId()));
                    }
                }
            } else {
                this.analyticsHelper.recordHandledException(new IllegalThreadStateException("Activity without schedules: " + activity.getId()));
            }
        }
        return arrayList;
    }

    private ItineraryItem getItineraryItem(ScheduleTime scheduleTime, String date, String venueId, Activity activity) {
        ItineraryItem itineraryItem = new ItineraryItem();
        itineraryItem.setId(activity.getId());
        itineraryItem.setName(activity.getName());
        itineraryItem.setDate(date);
        itineraryItem.setType(3);
        itineraryItem.setStartTime(scheduleTime.getStartTime());
        itineraryItem.setEndTime(scheduleTime.getEndTime());
        itineraryItem.setDuration(scheduleTime.getDuration());
        itineraryItem.setDisplayDuration(scheduleTime.getDisplayDuration());
        itineraryItem.setVenueId(venueId);
        itineraryItem.setScheduleId(scheduleTime.getId());
        return itineraryItem;
    }

    private void insertActivities(List<Activity> activities) {
        this.dbRoom.activityDao().insertAll(activities);
        for (Activity activity : activities) {
            insertSchedules(activity.getSchedules(), null, activity.getId());
        }
    }

    private void insertVenues(List<Venue> venues) {
        this.dbRoom.venueDao().insertAll(venues);
        for (Venue venue : venues) {
            insertSchedules(venue.getSchedules(), venue.getId(), null);
            insertVenueLocations(venue);
            insertVenueSpecials(venue);
            insertVenueCategories(venue);
            insertVenueShowtimes(venue);
        }
    }

    private void insertVenueShowtimes(final Venue venue) {
        if (CollectionsUtils.isNullOrEmpty(venue.getShowtimes())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : venue.getShowtimes().keySet()) {
            for (String str2 : venue.getShowtimes().get(str)) {
                Showtime showtime = new Showtime();
                showtime.setVenueId(venue.getId());
                showtime.setDate(str);
                showtime.setTime(str2);
                arrayList.add(showtime);
            }
        }
        this.dbRoom.venueShowtimeDao().insertAll(arrayList);
    }

    private void insertVenueCategories(Venue venue) {
        if (venue.getCategories() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : venue.getCategories()) {
            VenueCategory venueCategory = new VenueCategory();
            venueCategory.setVenueId(venue.getId());
            venueCategory.setVenueCategoryId(str);
            arrayList.add(venueCategory);
        }
        this.dbRoom.venueCategoryDao().insertAll(arrayList);
    }

    private void insertVenueLocations(Venue venue) {
        if (venue.getLocations() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (VenueLocation venueLocation : venue.getLocations()) {
            venueLocation.setVenueId(venue.getId());
            arrayList.add(venueLocation);
        }
        this.dbRoom.venueLocationDao().insertAll(arrayList);
    }

    private void insertVenueSpecials(Venue venue) {
        if (venue.getSpecials() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Special special : venue.getSpecials()) {
            for (String str : special.getProducts()) {
                VenueSpecialOffer venueSpecialOffer = new VenueSpecialOffer();
                venueSpecialOffer.setId(str);
                venueSpecialOffer.setDate(special.getDate());
                venueSpecialOffer.setVenueId(venue.getId());
                arrayList.add(venueSpecialOffer);
            }
        }
        this.dbRoom.venueSpecialOfferDao().insertAll(arrayList);
    }

    private void insertSchedules(List<Schedule> schedules, String venueId, String activityId) {
        if (schedules == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Schedule schedule : schedules) {
            if (schedule.getTimes() != null) {
                for (ScheduleTime scheduleTime : schedule.getTimes()) {
                    scheduleTime.setDate(schedule.getDate());
                    scheduleTime.setVenueId(schedule.getVenue());
                    scheduleTime.setActivityId(activityId);
                    if (TextUtils.isEmpty(activityId)) {
                        scheduleTime.setVenueIdDateHashCode(String.format("%s@%s", scheduleTime.getVenueId(), scheduleTime.getDate()));
                    }
                    arrayList.add(scheduleTime);
                    insertScheduleMenus(scheduleTime.getMenus(), venueId, activityId, scheduleTime.getId());
                }
            } else {
                this.analyticsHelper.recordHandledException(new IllegalThreadStateException("Schedule without times for activity: " + activityId));
            }
        }
        if (CollectionsUtils.isNullOrEmpty(arrayList)) {
            return;
        }
        this.dbRoom.scheduleTimeDao().insertAll(arrayList);
    }

    private void insertScheduleMenus(List<String> menus, String venueId, String activityId, String scheduleTimeId) {
        if (menus == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = menus.iterator();
        while (it.hasNext()) {
            arrayList.add(new ScheduleMenu(scheduleTimeId, venueId, activityId, it.next()));
        }
        this.dbRoom.scheduleMenuDao().insertAll(arrayList);
    }

    private void insertProducts(List<Product> products) {
        this.dbRoom.productDao().insertAll(products);
    }

    private void insertMenus(List<Menu> menus) {
        this.dbRoom.menuDao().insertAll(menus);
        for (Menu menu : menus) {
            if (menu.getGroups() != null) {
                insertMenuGroups(menu.getGroups(), menu.getId());
            }
        }
    }

    private void insertMenuGroups(MenuGroup[] menuGroups, String menuId) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MenuGroup menuGroup : menuGroups) {
            menuGroup.setMenuId(menuId);
            arrayList.add(menuGroup);
            List<String> menuItems = menuGroup.getMenuItems();
            int i = 0;
            while (i < menuItems.size()) {
                MenuGroupItem menuGroupItem = new MenuGroupItem();
                menuGroupItem.setMenuGroupId(menuGroup.getId());
                menuGroupItem.setMenuItemId(menuItems.get(i));
                i++;
                menuGroupItem.setMenuItemSortOrder(i);
                arrayList2.add(menuGroupItem);
            }
        }
        this.dbRoom.menuGroupDao().insertAll(arrayList);
        this.dbRoom.menuGroupItemDao().insertAll(arrayList2);
    }

    private void insertVoyageDays(List<VoyageCalendarDay> voyageDays) {
        ArrayList arrayList = new ArrayList();
        for (VoyageCalendarDay voyageCalendarDay : voyageDays) {
            setVoyageDayType(voyageCalendarDay);
            arrayList.add(voyageCalendarDay);
            insertVoyageDaySpotlights(voyageCalendarDay);
        }
        this.dbRoom.voyageDayDao().insertAll(arrayList);
    }

    private void setVoyageDayType(VoyageCalendarDay voyageDay) {
        boolean zIsEmpty = TextUtils.isEmpty(voyageDay.getAllAboardTimeStr());
        boolean zIsEmpty2 = TextUtils.isEmpty(voyageDay.getAllAshoreTimeStr());
        if (zIsEmpty) {
            if (!zIsEmpty2) {
                voyageDay.setDebarkationDay(true);
                return;
            } else {
                voyageDay.setSeaDay(true);
                return;
            }
        }
        if (!zIsEmpty2) {
            voyageDay.setPortDay(true);
        } else {
            voyageDay.setEmbarkationDay(true);
        }
    }

    private void insertVoyageDaySpotlights(VoyageCalendarDay voyageDay) {
        if (voyageDay.getSpotlightTopics() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SpotlightTopic spotlightTopic : voyageDay.getSpotlightTopics()) {
            spotlightTopic.setVoyageDayId(voyageDay.getId());
            spotlightTopic.setVoyageDayDateStr(voyageDay.getDateStr());
            arrayList.add(spotlightTopic);
        }
        this.dbRoom.voyageDaySpotlightDao().insertAll(arrayList);
    }

    private void insertPorts(List<Port> ports) {
        this.dbRoom.portDao().insertAll(ports);
    }

    private void insertFilters(List<Filter> filters) {
        for (int i = 0; i < filters.size(); i++) {
            Filter filter = filters.get(i);
            LogInstrumentation.d("DEBUG_RM", "Filter " + i + ": id=" + filter.getId() + ", name=" + filter.getName() + ", displayOrder=" + filter.getDisplayOrder() + ", linkedFilter=" + filter.getLinkedFilter() + ", emptyList=" + filter.getEmptyList() + ", images=" + filter.getImages() + ", rules=" + filter.getRules());
            if (filter.getRules() != null) {
                LogInstrumentation.d("DEBUG_RM", "  Rules: categories=" + filter.getRules().getCategories() + ", types=" + filter.getRules().getTypes() + ", elements=" + filter.getRules().getElements());
            }
        }
        this.dbRoom.filterDao().insertAll(filters);
    }

    private void insertSubFilters(List<Filter> filters) {
        ArrayList arrayList = new ArrayList();
        for (Filter filter : filters) {
            insertFiltersCategories(filter);
            if (!CollectionsUtils.isNullOrEmpty(filter.getSubfilters())) {
                Iterator<String> it = filter.getSubfilters().iterator();
                while (it.hasNext()) {
                    arrayList.add(new SubFilter(filter.getId(), it.next()));
                }
            }
        }
        this.dbRoom.subFilterDao().insertAll(arrayList);
    }

    private void insertFiltersCategories(Filter filter) {
        if (filter.getRules() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<String> categories = filter.getRules().getCategories();
        if (CollectionsUtils.isNullOrEmpty(categories)) {
            return;
        }
        for (String str : categories) {
            FilterCategory filterCategory = new FilterCategory();
            filterCategory.setFilterCategoryId(str);
            filterCategory.setFilterId(filter.getId());
            arrayList.add(filterCategory);
        }
        this.dbRoom.filterCategoryDao().insertAll(arrayList);
    }

    private void insertMenuItems(List<MenuItem> menuItems) {
        this.dbRoom.menuItemDao().insertAll(menuItems);
        for (MenuItem menuItem : menuItems) {
            if (menuItem.getImages() != null) {
                insertMenuItemImages(Lists.newArrayList(menuItem.getImages().values()), menuItem.getId());
            }
        }
    }

    private void insertMenuItemImages(List<MenuItemImage> menuItemImages, String menuItemId) {
        ArrayList arrayList = new ArrayList();
        for (MenuItemImage menuItemImage : menuItemImages) {
            arrayList.add(new MenuItemImage(menuItemImage.getId(), menuItemImage.getAlt(), menuItemImage.getHexCharacter(), menuItemId));
        }
        this.dbRoom.menuItemImageDao().insertAll(arrayList);
    }

    private void insertItineraryItems(List<ItineraryItem> itineraryItemsToInsert, int type) {
        if (CollectionsUtils.isNullOrEmpty(itineraryItemsToInsert)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ItineraryItem itineraryItem : itineraryItemsToInsert) {
            itineraryItem.setType(type);
            itineraryItem.calculateEndDate();
            ScheduleTime byId = !TextUtils.isEmpty(itineraryItem.getScheduleId()) ? this.dbRoom.scheduleTimeDao().getById(itineraryItem.getScheduleId()) : null;
            if (byId != null) {
                String id = byId.getId();
                itineraryItem.setScheduleId(id);
                if (3 == type) {
                    arrayList2.add(id);
                }
                if (TextUtils.isEmpty(itineraryItem.getVenueId()) && !TextUtils.isEmpty(byId.getVenueId())) {
                    itineraryItem.setVenueId(byId.getVenueId());
                }
                arrayList.add(itineraryItem);
            } else if (3 != type) {
                arrayList.add(itineraryItem);
            }
        }
        this.dbRoom.itineraryDao().insertAll(arrayList);
        if (arrayList2.isEmpty()) {
            return;
        }
        this.dbRoom.scheduleTimeDao().updateAsFavorite(arrayList2);
    }

    private void updateFavoriteActivities(final List<Activity> activitiesFromContent) {
        final HashMap<String, Boolean> pendingFavoritesMap = RefreshManager.getInstance().getPendingFavoritesMap();
        new FavoriteWithoutSyncHandler(this.databaseManager.getFrontDB().favoriteDao()).execute(new DatabaseCallback<List<FavoriteLocal>>() { // from class: com.disney.cruise.disneycruise.manager.ContentDatabaseHandler.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(List<FavoriteLocal> data) {
                if (!data.isEmpty()) {
                    data = FavoritesUtils.INSTANCE.mapperListFavorites(data);
                }
                for (Activity activity : activitiesFromContent) {
                    if (activity.getSchedules() != null) {
                        for (Schedule schedule : activity.getSchedules()) {
                            if (schedule.getTimes() != null) {
                                for (ScheduleTime scheduleTime : schedule.getTimes()) {
                                    if (pendingFavoritesMap.containsKey(scheduleTime.getId())) {
                                        scheduleTime.setFavorite((Boolean) pendingFavoritesMap.get(scheduleTime.getId()));
                                        scheduleTime.setSynced(Boolean.FALSE);
                                    }
                                    for (FavoriteLocal favoriteLocal : data) {
                                        if (scheduleTime.getId().equals(favoriteLocal.getFavoriteId())) {
                                            scheduleTime.setFavorite(Boolean.valueOf(favoriteLocal.getMyFavorite()));
                                        }
                                    }
                                }
                            } else {
                                ContentDatabaseHandler.this.analyticsHelper.recordHandledException(new IllegalThreadStateException("Activity without times in the schedule: " + activity.getId()));
                            }
                        }
                    } else {
                        ContentDatabaseHandler.this.analyticsHelper.recordHandledException(new IllegalThreadStateException("Activity without schedules: " + activity.getId()));
                    }
                }
                RefreshManager.getInstance().clearPendingFavorites();
            }
        });
    }
}
