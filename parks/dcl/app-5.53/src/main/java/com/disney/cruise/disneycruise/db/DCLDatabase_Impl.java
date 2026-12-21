package com.disney.cruise.disneycruise.db;

import android.database.sqlite.SQLiteDatabase;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.cruise.disneycruise.db.dao.ActivityDao;
import com.disney.cruise.disneycruise.db.dao.ActivityDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ArticleDao;
import com.disney.cruise.disneycruise.db.dao.ArticleDao_Impl;
import com.disney.cruise.disneycruise.db.dao.FavoriteDao;
import com.disney.cruise.disneycruise.db.dao.FavoriteDao_Impl;
import com.disney.cruise.disneycruise.db.dao.FilterCategoryDao;
import com.disney.cruise.disneycruise.db.dao.FilterCategoryDao_Impl;
import com.disney.cruise.disneycruise.db.dao.FilterDao;
import com.disney.cruise.disneycruise.db.dao.FilterDao_Impl;
import com.disney.cruise.disneycruise.db.dao.FinderDao;
import com.disney.cruise.disneycruise.db.dao.FinderDao_Impl;
import com.disney.cruise.disneycruise.db.dao.FinderDetailsInfoDao;
import com.disney.cruise.disneycruise.db.dao.FinderDetailsInfoDao_Impl;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao_DCLDatabase_Impl;
import com.disney.cruise.disneycruise.db.dao.ItineraryItemDao;
import com.disney.cruise.disneycruise.db.dao.ItineraryItemDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MenuDao;
import com.disney.cruise.disneycruise.db.dao.MenuDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MenuGroupDao;
import com.disney.cruise.disneycruise.db.dao.MenuGroupDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MenuGroupItemDao;
import com.disney.cruise.disneycruise.db.dao.MenuGroupItemDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MenuItemDao;
import com.disney.cruise.disneycruise.db.dao.MenuItemDao_Impl;
import com.disney.cruise.disneycruise.db.dao.MenuItemImageDao;
import com.disney.cruise.disneycruise.db.dao.MenuItemImageDao_Impl;
import com.disney.cruise.disneycruise.db.dao.PortDao;
import com.disney.cruise.disneycruise.db.dao.PortDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ProductDao;
import com.disney.cruise.disneycruise.db.dao.ProductDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ScheduleElementDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleElementDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao_Impl;
import com.disney.cruise.disneycruise.db.dao.ShowtimeDao;
import com.disney.cruise.disneycruise.db.dao.ShowtimeDao_Impl;
import com.disney.cruise.disneycruise.db.dao.SubFilterDao;
import com.disney.cruise.disneycruise.db.dao.SubFilterDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VenueCategoryDao;
import com.disney.cruise.disneycruise.db.dao.VenueCategoryDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VenueDao;
import com.disney.cruise.disneycruise.db.dao.VenueDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VenueLocationDao;
import com.disney.cruise.disneycruise.db.dao.VenueLocationDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VenueSpecialOfferDao;
import com.disney.cruise.disneycruise.db.dao.VenueSpecialOfferDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VoyageDayDao;
import com.disney.cruise.disneycruise.db.dao.VoyageDayDao_Impl;
import com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao;
import com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao_Impl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public final class DCLDatabase_Impl extends DCLDatabase {
    private volatile ActivityDao _activityDao;
    private volatile ArticleDao _articleDao;
    private volatile FavoriteDao _favoriteDao;
    private volatile FilterCategoryDao _filterCategoryDao;
    private volatile FilterDao _filterDao;
    private volatile FinderDao _finderDao;
    private volatile FinderDetailsInfoDao _finderDetailsInfoDao;
    private volatile HomeScreenContentDao _homeScreenContentDao;
    private volatile ItineraryItemDao _itineraryItemDao;
    private volatile MenuDao _menuDao;
    private volatile MenuGroupDao _menuGroupDao;
    private volatile MenuGroupItemDao _menuGroupItemDao;
    private volatile MenuItemDao _menuItemDao;
    private volatile MenuItemImageDao _menuItemImageDao;
    private volatile PortDao _portDao;
    private volatile ProductDao _productDao;
    private volatile ScheduleElementDao _scheduleElementDao;
    private volatile ScheduleMenuDao _scheduleMenuDao;
    private volatile ScheduleTimeDao _scheduleTimeDao;
    private volatile ShowtimeDao _showtimeDao;
    private volatile SubFilterDao _subFilterDao;
    private volatile VenueCategoryDao _venueCategoryDao;
    private volatile VenueDao _venueDao;
    private volatile VenueLocationDao _venueLocationDao;
    private volatile VenueSpecialOfferDao _venueSpecialOfferDao;
    private volatile VoyageDayDao _voyageDayDao;
    private volatile VoyageDaySpotlightDao _voyageDaySpotlightDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(11) { // from class: com.disney.cruise.disneycruise.db.DCLDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Activity` (`activityId` TEXT NOT NULL, `activityName` TEXT, `activityType` TEXT, `activityDescription` TEXT, `activityCategories` TEXT, `activitySchedules` TEXT, `activityicon_id` TEXT, `activityicon_title` TEXT, `activityicon_hex_code` TEXT, `activitythumbnail_url` TEXT, `activityhero_image_url` TEXT, PRIMARY KEY(`activityId`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Activity` (`activityId` TEXT NOT NULL, `activityName` TEXT, `activityType` TEXT, `activityDescription` TEXT, `activityCategories` TEXT, `activitySchedules` TEXT, `activityicon_id` TEXT, `activityicon_title` TEXT, `activityicon_hex_code` TEXT, `activitythumbnail_url` TEXT, `activityhero_image_url` TEXT, PRIMARY KEY(`activityId`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Article` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `article_id` TEXT, `article_type` TEXT, `article_title` TEXT, `article_contents` TEXT, `article_hero_image_id` TEXT, `article_hero_image_url` TEXT, `article_thumbnail_image_id` TEXT, `article_thumbnail_image_url` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Article` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `article_id` TEXT, `article_type` TEXT, `article_title` TEXT, `article_contents` TEXT, `article_hero_image_id` TEXT, `article_hero_image_url` TEXT, `article_thumbnail_image_id` TEXT, `article_thumbnail_image_url` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Filter` (`filterId` TEXT NOT NULL, `name` TEXT, `displayOrder` TEXT, `linkedFilter` TEXT, `emptyList` TEXT, `subfilters` TEXT, `filtericon_id` TEXT, `filtericon_title` TEXT, `filtericon_hex_code` TEXT, `categories` TEXT, `types` TEXT, `elements` TEXT, PRIMARY KEY(`filterId`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Filter` (`filterId` TEXT NOT NULL, `name` TEXT, `displayOrder` TEXT, `linkedFilter` TEXT, `emptyList` TEXT, `subfilters` TEXT, `filtericon_id` TEXT, `filtericon_title` TEXT, `filtericon_hex_code` TEXT, `categories` TEXT, `types` TEXT, `elements` TEXT, PRIMARY KEY(`filterId`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `FilterCategory` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filter_id` TEXT, `filter_category_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `FilterCategory` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filter_id` TEXT, `filter_category_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `SubFilter` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filter_id` TEXT, `subFilter_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `SubFilter` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filter_id` TEXT, `subFilter_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ItineraryItem` (`itineraryIncrementalId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `itineraryActivityId` TEXT, `itineraryDate` TEXT, `itineraryEndDate` TEXT, `itineraryStartTime` TEXT, `itineraryEndTime` TEXT, `itineraryDuration` TEXT, `locationName` TEXT, `itineraryVenuedId` TEXT, `tableNumber` INTEGER, `displayDuration` TEXT, `meetingLocation` TEXT, `arriveByTime` TEXT, `mealPeriodType` TEXT, `name` TEXT, `guests` TEXT, `categories` TEXT, `itineraryScheduleId` TEXT, `type` INTEGER NOT NULL, `reminderTimes` TEXT, `ctas` TEXT, `hasAttire` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ItineraryItem` (`itineraryIncrementalId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `itineraryActivityId` TEXT, `itineraryDate` TEXT, `itineraryEndDate` TEXT, `itineraryStartTime` TEXT, `itineraryEndTime` TEXT, `itineraryDuration` TEXT, `locationName` TEXT, `itineraryVenuedId` TEXT, `tableNumber` INTEGER, `displayDuration` TEXT, `meetingLocation` TEXT, `arriveByTime` TEXT, `mealPeriodType` TEXT, `name` TEXT, `guests` TEXT, `categories` TEXT, `itineraryScheduleId` TEXT, `type` INTEGER NOT NULL, `reminderTimes` TEXT, `ctas` TEXT, `hasAttire` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ItineraryItem_itineraryActivityId` ON `ItineraryItem` (`itineraryActivityId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ItineraryItem_itineraryActivityId` ON `ItineraryItem` (`itineraryActivityId`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ItineraryItem_itineraryVenuedId` ON `ItineraryItem` (`itineraryVenuedId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ItineraryItem_itineraryVenuedId` ON `ItineraryItem` (`itineraryVenuedId`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Menu` (`menu_id` TEXT NOT NULL, `menu_name` TEXT, `menu_type` TEXT, `menu_display_name` TEXT, `menu_item_imageshero` TEXT, PRIMARY KEY(`menu_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Menu` (`menu_id` TEXT NOT NULL, `menu_name` TEXT, `menu_type` TEXT, `menu_display_name` TEXT, `menu_item_imageshero` TEXT, PRIMARY KEY(`menu_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MenuGroup` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_group_id` TEXT, `menu_group_name` TEXT, `menu_group_sort_order` TEXT, `menu_group_menu_items` TEXT, `menu_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MenuGroup` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_group_id` TEXT, `menu_group_name` TEXT, `menu_group_sort_order` TEXT, `menu_group_menu_items` TEXT, `menu_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_MenuGroup_menu_group_id` ON `MenuGroup` (`menu_group_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_MenuGroup_menu_group_id` ON `MenuGroup` (`menu_group_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_MenuGroup_menu_id` ON `MenuGroup` (`menu_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_MenuGroup_menu_id` ON `MenuGroup` (`menu_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MenuItem` (`menu_item_id` TEXT NOT NULL, `menu_item_name` TEXT, `menu_item_description` TEXT, `menu_item_pricingsinglePricing` INTEGER, `menu_item_pricingmultiplePricing` TEXT, PRIMARY KEY(`menu_item_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MenuItem` (`menu_item_id` TEXT NOT NULL, `menu_item_name` TEXT, `menu_item_description` TEXT, `menu_item_pricingsinglePricing` INTEGER, `menu_item_pricingmultiplePricing` TEXT, PRIMARY KEY(`menu_item_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MenuGroupItem` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_group_id` TEXT, `menu_item_id` TEXT, `menu_item_sort_order` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MenuGroupItem` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_group_id` TEXT, `menu_item_id` TEXT, `menu_item_sort_order` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `MenuItemImage` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_item_image_id` TEXT, `menu_item_image_alt` TEXT, `menu_item_image_hex_character` TEXT, `menu_item_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `MenuItemImage` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `menu_item_image_id` TEXT, `menu_item_image_alt` TEXT, `menu_item_image_hex_character` TEXT, `menu_item_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_MenuItemImage_menu_item_id` ON `MenuItemImage` (`menu_item_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_MenuItemImage_menu_item_id` ON `MenuItemImage` (`menu_item_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Port` (`port_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `port_id` TEXT, `port_name` TEXT, `port_mapAvailable` INTEGER NOT NULL, `port_mapType` TEXT, `port_hero_image_id` TEXT, `port_hero_image_url` TEXT, `port_thumbnail_image_id` TEXT, `port_thumbnail_image_url` TEXT, `port_map_image_id` TEXT, `port_map_image_url` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Port` (`port_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `port_id` TEXT, `port_name` TEXT, `port_mapAvailable` INTEGER NOT NULL, `port_mapType` TEXT, `port_hero_image_id` TEXT, `port_hero_image_url` TEXT, `port_thumbnail_image_id` TEXT, `port_thumbnail_image_url` TEXT, `port_map_image_id` TEXT, `port_map_image_url` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Product` (`product_id` TEXT NOT NULL, `product_description` TEXT, `product_name` TEXT, `product_thumbnail_url` TEXT, `product_hero_image_url` TEXT, PRIMARY KEY(`product_id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Product` (`product_id` TEXT NOT NULL, `product_description` TEXT, `product_name` TEXT, `product_thumbnail_url` TEXT, `product_hero_image_url` TEXT, PRIMARY KEY(`product_id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ScheduleMenu` (`schedule_menu_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `schedule_time_id` TEXT, `venue_id` TEXT, `activity_id` TEXT, `menu_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ScheduleMenu` (`schedule_menu_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `schedule_time_id` TEXT, `venue_id` TEXT, `activity_id` TEXT, `menu_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_schedule_time_id` ON `ScheduleMenu` (`schedule_time_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_schedule_time_id` ON `ScheduleMenu` (`schedule_time_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_venue_id` ON `ScheduleMenu` (`venue_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_venue_id` ON `ScheduleMenu` (`venue_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_activity_id` ON `ScheduleMenu` (`activity_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_activity_id` ON `ScheduleMenu` (`activity_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_menu_id` ON `ScheduleMenu` (`menu_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleMenu_menu_id` ON `ScheduleMenu` (`menu_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ScheduleTime` (`scheduleTimeIncrementalId` INTEGER PRIMARY KEY AUTOINCREMENT, `scheduleTimeId` TEXT, `scheduleTimeActivityId` TEXT, `scheduleTimeVenueId` TEXT, `date` TEXT, `startTime` TEXT, `endTime` TEXT, `duration` TEXT, `meetingLocation` TEXT, `arriveByTime` TEXT, `displayDuration` TEXT, `displayAgeGroup` TEXT, `displayHours` TEXT, `displayCategoryName` TEXT, `mealPeriod` TEXT, `mealPeriodType` TEXT, `scheduleCategories` TEXT, `menus` TEXT, `favorite` INTEGER, `hasMenu` INTEGER, `roomService` INTEGER, `venueIdDateHashCode` TEXT, `favoriteFromTravelWith` INTEGER, `synced` INTEGER, `isPreAssignedSeating` INTEGER)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ScheduleTime` (`scheduleTimeIncrementalId` INTEGER PRIMARY KEY AUTOINCREMENT, `scheduleTimeId` TEXT, `scheduleTimeActivityId` TEXT, `scheduleTimeVenueId` TEXT, `date` TEXT, `startTime` TEXT, `endTime` TEXT, `duration` TEXT, `meetingLocation` TEXT, `arriveByTime` TEXT, `displayDuration` TEXT, `displayAgeGroup` TEXT, `displayHours` TEXT, `displayCategoryName` TEXT, `mealPeriod` TEXT, `mealPeriodType` TEXT, `scheduleCategories` TEXT, `menus` TEXT, `favorite` INTEGER, `hasMenu` INTEGER, `roomService` INTEGER, `venueIdDateHashCode` TEXT, `favoriteFromTravelWith` INTEGER, `synced` INTEGER, `isPreAssignedSeating` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeId` ON `ScheduleTime` (`scheduleTimeId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeId` ON `ScheduleTime` (`scheduleTimeId`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeActivityId` ON `ScheduleTime` (`scheduleTimeActivityId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeActivityId` ON `ScheduleTime` (`scheduleTimeActivityId`)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeVenueId` ON `ScheduleTime` (`scheduleTimeVenueId`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_ScheduleTime_scheduleTimeVenueId` ON `ScheduleTime` (`scheduleTimeVenueId`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Template` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code` TEXT, `title` TEXT, `sections` TEXT, `pages` TEXT, `name` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE UNIQUE INDEX IF NOT EXISTS `index_Template_name` ON `Template` (`name`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Venue` (`venueId` TEXT NOT NULL, `venueName` TEXT, `venueDescription` TEXT, `venueType` TEXT, `area` TEXT, `onShip` INTEGER NOT NULL, `mainDining` INTEGER NOT NULL, `roomService` INTEGER NOT NULL, `venueCategories` TEXT, `ctas` TEXT, `venueicon_id` TEXT, `venueicon_title` TEXT, `venueicon_hex_code` TEXT, `venuethumbnail_url` TEXT, `venuehero_image_url` TEXT, PRIMARY KEY(`venueId`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Venue` (`venueId` TEXT NOT NULL, `venueName` TEXT, `venueDescription` TEXT, `venueType` TEXT, `area` TEXT, `onShip` INTEGER NOT NULL, `mainDining` INTEGER NOT NULL, `roomService` INTEGER NOT NULL, `venueCategories` TEXT, `ctas` TEXT, `venueicon_id` TEXT, `venueicon_title` TEXT, `venueicon_hex_code` TEXT, `venuethumbnail_url` TEXT, `venuehero_image_url` TEXT, PRIMARY KEY(`venueId`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VenueCategory` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `venue_id` TEXT, `venue_category_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VenueCategory` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `venue_id` TEXT, `venue_category_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VenueLocation` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `location_deck` INTEGER NOT NULL, `location_display` TEXT, `location_position_x` INTEGER NOT NULL, `location_position_y` INTEGER NOT NULL, `venue_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VenueLocation` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `location_deck` INTEGER NOT NULL, `location_display` TEXT, `location_position_x` INTEGER NOT NULL, `location_position_y` INTEGER NOT NULL, `venue_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_VenueLocation_venue_id` ON `VenueLocation` (`venue_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_VenueLocation_venue_id` ON `VenueLocation` (`venue_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VenueSpecialOffer` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `special_id` TEXT, `special_date` TEXT, `venue_id` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VenueSpecialOffer` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `special_id` TEXT, `special_date` TEXT, `venue_id` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE INDEX IF NOT EXISTS `index_VenueSpecialOffer_venue_id` ON `VenueSpecialOffer` (`venue_id`)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE INDEX IF NOT EXISTS `index_VenueSpecialOffer_venue_id` ON `VenueSpecialOffer` (`venue_id`)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VoyageCalendarDay` (`voyageDay_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `voyageDay_day` TEXT, `voyageDay_date` TEXT, `voyageDay_port_id` TEXT, `voyageDay_eveningAttire` TEXT, `voyageDay_allAshore_time` TEXT, `voyageDay_allAboard_time` TEXT, `voyageDay_embarkationDay` INTEGER NOT NULL, `voyageDay_debarkationDay` INTEGER NOT NULL, `voyageDay_portDay` INTEGER NOT NULL, `voyageDay_seaDay` INTEGER NOT NULL, `voyageDay_weather_description` TEXT, `voyageDay_weather_sunrise_time` TEXT, `voyageDay_weather_sunset_time` TEXT, `voyageDay_weather_high_temperature_fahrenheit` INTEGER, `voyageDay_weather_high_temperature_celsius` INTEGER, `voyageDay_weather_low_temperature_fahrenheit` INTEGER, `voyageDay_weather_low_temperature_celsius` INTEGER)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VoyageCalendarDay` (`voyageDay_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `voyageDay_day` TEXT, `voyageDay_date` TEXT, `voyageDay_port_id` TEXT, `voyageDay_eveningAttire` TEXT, `voyageDay_allAshore_time` TEXT, `voyageDay_allAboard_time` TEXT, `voyageDay_embarkationDay` INTEGER NOT NULL, `voyageDay_debarkationDay` INTEGER NOT NULL, `voyageDay_portDay` INTEGER NOT NULL, `voyageDay_seaDay` INTEGER NOT NULL, `voyageDay_weather_description` TEXT, `voyageDay_weather_sunrise_time` TEXT, `voyageDay_weather_sunset_time` TEXT, `voyageDay_weather_high_temperature_fahrenheit` INTEGER, `voyageDay_weather_high_temperature_celsius` INTEGER, `voyageDay_weather_low_temperature_fahrenheit` INTEGER, `voyageDay_weather_low_temperature_celsius` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `SpotlightTopic` (`spotlightTopic_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `spotlightTopic_id` TEXT, `spotlightTopic_element` TEXT, `spotlightTopic_sort_order` INTEGER NOT NULL, `voyageDay_id` TEXT, `voyageDay_date` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `SpotlightTopic` (`spotlightTopic_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `spotlightTopic_id` TEXT, `spotlightTopic_element` TEXT, `spotlightTopic_sort_order` INTEGER NOT NULL, `voyageDay_id` TEXT, `voyageDay_date` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Showtime` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `venueId` TEXT, `date` TEXT, `time` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Showtime` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `venueId` TEXT, `date` TEXT, `time` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a32da75cd5e14fca9336dc3d58701433')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a32da75cd5e14fca9336dc3d58701433')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Activity`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `Activity`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Article`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Article`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Filter`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Filter`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `FilterCategory`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `FilterCategory`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `SubFilter`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `SubFilter`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `ItineraryItem`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ItineraryItem`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Menu`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Menu`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `MenuGroup`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MenuGroup`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `MenuItem`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MenuItem`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `MenuGroupItem`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MenuGroupItem`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `MenuItemImage`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `MenuItemImage`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Port`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Port`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Product`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Product`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `ScheduleMenu`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ScheduleMenu`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `ScheduleTime`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ScheduleTime`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Template`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Template`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Venue`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Venue`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `VenueCategory`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VenueCategory`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `VenueLocation`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VenueLocation`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `VenueSpecialOffer`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VenueSpecialOffer`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `VoyageCalendarDay`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VoyageCalendarDay`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `SpotlightTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `SpotlightTopic`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Showtime`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Showtime`");
                }
                List list = ((RoomDatabase) DCLDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) DCLDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) DCLDatabase_Impl.this).mDatabase = db;
                DCLDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) DCLDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(db);
                    }
                }
            }

            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap map = new HashMap(11);
                map.put("activityId", new TableInfo.Column("activityId", "TEXT", true, 1, (String) null, 1));
                map.put("activityName", new TableInfo.Column("activityName", "TEXT", false, 0, (String) null, 1));
                map.put("activityType", new TableInfo.Column("activityType", "TEXT", false, 0, (String) null, 1));
                map.put("activityDescription", new TableInfo.Column("activityDescription", "TEXT", false, 0, (String) null, 1));
                map.put("activityCategories", new TableInfo.Column("activityCategories", "TEXT", false, 0, (String) null, 1));
                map.put("activitySchedules", new TableInfo.Column("activitySchedules", "TEXT", false, 0, (String) null, 1));
                map.put("activityicon_id", new TableInfo.Column("activityicon_id", "TEXT", false, 0, (String) null, 1));
                map.put("activityicon_title", new TableInfo.Column("activityicon_title", "TEXT", false, 0, (String) null, 1));
                map.put("activityicon_hex_code", new TableInfo.Column("activityicon_hex_code", "TEXT", false, 0, (String) null, 1));
                map.put("activitythumbnail_url", new TableInfo.Column("activitythumbnail_url", "TEXT", false, 0, (String) null, 1));
                map.put("activityhero_image_url", new TableInfo.Column("activityhero_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("Activity", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "Activity");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "Activity(com.disney.cruise.disneycruise.model.Activity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(9);
                map2.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map2.put("article_id", new TableInfo.Column("article_id", "TEXT", false, 0, (String) null, 1));
                map2.put("article_type", new TableInfo.Column("article_type", "TEXT", false, 0, (String) null, 1));
                map2.put("article_title", new TableInfo.Column("article_title", "TEXT", false, 0, (String) null, 1));
                map2.put("article_contents", new TableInfo.Column("article_contents", "TEXT", false, 0, (String) null, 1));
                map2.put("article_hero_image_id", new TableInfo.Column("article_hero_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("article_hero_image_url", new TableInfo.Column("article_hero_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("article_thumbnail_image_id", new TableInfo.Column("article_thumbnail_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("article_thumbnail_image_url", new TableInfo.Column("article_thumbnail_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("Article", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "Article");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "Article(com.go.disney.disneycruise.onboard.data.content.model.Article).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(12);
                map3.put("filterId", new TableInfo.Column("filterId", "TEXT", true, 1, (String) null, 1));
                map3.put("name", new TableInfo.Column("name", "TEXT", false, 0, (String) null, 1));
                map3.put("displayOrder", new TableInfo.Column("displayOrder", "TEXT", false, 0, (String) null, 1));
                map3.put("linkedFilter", new TableInfo.Column("linkedFilter", "TEXT", false, 0, (String) null, 1));
                map3.put("emptyList", new TableInfo.Column("emptyList", "TEXT", false, 0, (String) null, 1));
                map3.put("subfilters", new TableInfo.Column("subfilters", "TEXT", false, 0, (String) null, 1));
                map3.put("filtericon_id", new TableInfo.Column("filtericon_id", "TEXT", false, 0, (String) null, 1));
                map3.put("filtericon_title", new TableInfo.Column("filtericon_title", "TEXT", false, 0, (String) null, 1));
                map3.put("filtericon_hex_code", new TableInfo.Column("filtericon_hex_code", "TEXT", false, 0, (String) null, 1));
                map3.put("categories", new TableInfo.Column("categories", "TEXT", false, 0, (String) null, 1));
                map3.put("types", new TableInfo.Column("types", "TEXT", false, 0, (String) null, 1));
                map3.put("elements", new TableInfo.Column("elements", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("Filter", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "Filter");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "Filter(com.disney.cruise.disneycruise.model.Filter).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(3);
                map4.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map4.put("filter_id", new TableInfo.Column("filter_id", "TEXT", false, 0, (String) null, 1));
                map4.put("filter_category_id", new TableInfo.Column("filter_category_id", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo("FilterCategory", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, "FilterCategory");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "FilterCategory(com.disney.cruise.disneycruise.db.entities.FilterCategory).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(3);
                map5.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map5.put("filter_id", new TableInfo.Column("filter_id", "TEXT", false, 0, (String) null, 1));
                map5.put("subFilter_id", new TableInfo.Column("subFilter_id", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo9 = new TableInfo("SubFilter", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(db, "SubFilter");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "SubFilter(com.disney.cruise.disneycruise.model.SubFilter).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(22);
                map6.put("itineraryIncrementalId", new TableInfo.Column("itineraryIncrementalId", "INTEGER", true, 1, (String) null, 1));
                map6.put("itineraryActivityId", new TableInfo.Column("itineraryActivityId", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryDate", new TableInfo.Column("itineraryDate", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryEndDate", new TableInfo.Column("itineraryEndDate", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryStartTime", new TableInfo.Column("itineraryStartTime", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryEndTime", new TableInfo.Column("itineraryEndTime", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryDuration", new TableInfo.Column("itineraryDuration", "TEXT", false, 0, (String) null, 1));
                map6.put("locationName", new TableInfo.Column("locationName", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryVenuedId", new TableInfo.Column("itineraryVenuedId", "TEXT", false, 0, (String) null, 1));
                map6.put("tableNumber", new TableInfo.Column("tableNumber", "INTEGER", false, 0, (String) null, 1));
                map6.put("displayDuration", new TableInfo.Column("displayDuration", "TEXT", false, 0, (String) null, 1));
                map6.put("meetingLocation", new TableInfo.Column("meetingLocation", "TEXT", false, 0, (String) null, 1));
                map6.put("arriveByTime", new TableInfo.Column("arriveByTime", "TEXT", false, 0, (String) null, 1));
                map6.put("mealPeriodType", new TableInfo.Column("mealPeriodType", "TEXT", false, 0, (String) null, 1));
                map6.put("name", new TableInfo.Column("name", "TEXT", false, 0, (String) null, 1));
                map6.put("guests", new TableInfo.Column("guests", "TEXT", false, 0, (String) null, 1));
                map6.put("categories", new TableInfo.Column("categories", "TEXT", false, 0, (String) null, 1));
                map6.put("itineraryScheduleId", new TableInfo.Column("itineraryScheduleId", "TEXT", false, 0, (String) null, 1));
                map6.put("type", new TableInfo.Column("type", "INTEGER", true, 0, (String) null, 1));
                map6.put("reminderTimes", new TableInfo.Column("reminderTimes", "TEXT", false, 0, (String) null, 1));
                map6.put("ctas", new TableInfo.Column("ctas", "TEXT", false, 0, (String) null, 1));
                map6.put("hasAttire", new TableInfo.Column("hasAttire", "INTEGER", true, 0, (String) null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new TableInfo.Index("index_ItineraryItem_itineraryActivityId", false, Arrays.asList("itineraryActivityId"), Arrays.asList("ASC")));
                hashSet2.add(new TableInfo.Index("index_ItineraryItem_itineraryVenuedId", false, Arrays.asList("itineraryVenuedId"), Arrays.asList("ASC")));
                TableInfo tableInfo11 = new TableInfo("ItineraryItem", map6, hashSet, hashSet2);
                TableInfo tableInfo12 = TableInfo.read(db, "ItineraryItem");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "ItineraryItem(com.disney.cruise.disneycruise.model.ItineraryItem).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                HashMap map7 = new HashMap(5);
                map7.put("menu_id", new TableInfo.Column("menu_id", "TEXT", true, 1, (String) null, 1));
                map7.put("menu_name", new TableInfo.Column("menu_name", "TEXT", false, 0, (String) null, 1));
                map7.put("menu_type", new TableInfo.Column("menu_type", "TEXT", false, 0, (String) null, 1));
                map7.put("menu_display_name", new TableInfo.Column("menu_display_name", "TEXT", false, 0, (String) null, 1));
                map7.put("menu_item_imageshero", new TableInfo.Column("menu_item_imageshero", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo13 = new TableInfo("Menu", map7, new HashSet(0), new HashSet(0));
                TableInfo tableInfo14 = TableInfo.read(db, "Menu");
                if (!tableInfo13.equals(tableInfo14)) {
                    return new RoomOpenHelper.ValidationResult(false, "Menu(com.disney.cruise.disneycruise.model.Menu).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
                }
                HashMap map8 = new HashMap(6);
                map8.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map8.put("menu_group_id", new TableInfo.Column("menu_group_id", "TEXT", false, 0, (String) null, 1));
                map8.put("menu_group_name", new TableInfo.Column("menu_group_name", "TEXT", false, 0, (String) null, 1));
                map8.put("menu_group_sort_order", new TableInfo.Column("menu_group_sort_order", "TEXT", false, 0, (String) null, 1));
                map8.put("menu_group_menu_items", new TableInfo.Column("menu_group_menu_items", "TEXT", false, 0, (String) null, 1));
                map8.put("menu_id", new TableInfo.Column("menu_id", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new TableInfo.Index("index_MenuGroup_menu_group_id", false, Arrays.asList("menu_group_id"), Arrays.asList("ASC")));
                hashSet4.add(new TableInfo.Index("index_MenuGroup_menu_id", false, Arrays.asList("menu_id"), Arrays.asList("ASC")));
                TableInfo tableInfo15 = new TableInfo("MenuGroup", map8, hashSet3, hashSet4);
                TableInfo tableInfo16 = TableInfo.read(db, "MenuGroup");
                if (!tableInfo15.equals(tableInfo16)) {
                    return new RoomOpenHelper.ValidationResult(false, "MenuGroup(com.disney.cruise.disneycruise.model.MenuGroup).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
                }
                HashMap map9 = new HashMap(5);
                map9.put("menu_item_id", new TableInfo.Column("menu_item_id", "TEXT", true, 1, (String) null, 1));
                map9.put("menu_item_name", new TableInfo.Column("menu_item_name", "TEXT", false, 0, (String) null, 1));
                map9.put("menu_item_description", new TableInfo.Column("menu_item_description", "TEXT", false, 0, (String) null, 1));
                map9.put("menu_item_pricingsinglePricing", new TableInfo.Column("menu_item_pricingsinglePricing", "INTEGER", false, 0, (String) null, 1));
                map9.put("menu_item_pricingmultiplePricing", new TableInfo.Column("menu_item_pricingmultiplePricing", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo17 = new TableInfo("MenuItem", map9, new HashSet(0), new HashSet(0));
                TableInfo tableInfo18 = TableInfo.read(db, "MenuItem");
                if (!tableInfo17.equals(tableInfo18)) {
                    return new RoomOpenHelper.ValidationResult(false, "MenuItem(com.disney.cruise.disneycruise.model.MenuItem).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
                }
                HashMap map10 = new HashMap(4);
                map10.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map10.put("menu_group_id", new TableInfo.Column("menu_group_id", "TEXT", false, 0, (String) null, 1));
                map10.put("menu_item_id", new TableInfo.Column("menu_item_id", "TEXT", false, 0, (String) null, 1));
                map10.put("menu_item_sort_order", new TableInfo.Column("menu_item_sort_order", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo19 = new TableInfo("MenuGroupItem", map10, new HashSet(0), new HashSet(0));
                TableInfo tableInfo20 = TableInfo.read(db, "MenuGroupItem");
                if (!tableInfo19.equals(tableInfo20)) {
                    return new RoomOpenHelper.ValidationResult(false, "MenuGroupItem(com.disney.cruise.disneycruise.db.entities.MenuGroupItem).\n Expected:\n" + tableInfo19 + "\n Found:\n" + tableInfo20);
                }
                HashMap map11 = new HashMap(5);
                map11.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map11.put("menu_item_image_id", new TableInfo.Column("menu_item_image_id", "TEXT", false, 0, (String) null, 1));
                map11.put("menu_item_image_alt", new TableInfo.Column("menu_item_image_alt", "TEXT", false, 0, (String) null, 1));
                map11.put("menu_item_image_hex_character", new TableInfo.Column("menu_item_image_hex_character", "TEXT", false, 0, (String) null, 1));
                map11.put("menu_item_id", new TableInfo.Column("menu_item_id", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet5 = new HashSet(0);
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new TableInfo.Index("index_MenuItemImage_menu_item_id", false, Arrays.asList("menu_item_id"), Arrays.asList("ASC")));
                TableInfo tableInfo21 = new TableInfo("MenuItemImage", map11, hashSet5, hashSet6);
                TableInfo tableInfo22 = TableInfo.read(db, "MenuItemImage");
                if (!tableInfo21.equals(tableInfo22)) {
                    return new RoomOpenHelper.ValidationResult(false, "MenuItemImage(com.disney.cruise.disneycruise.model.MenuItemImage).\n Expected:\n" + tableInfo21 + "\n Found:\n" + tableInfo22);
                }
                HashMap map12 = new HashMap(11);
                map12.put("port_primaryKey", new TableInfo.Column("port_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map12.put("port_id", new TableInfo.Column("port_id", "TEXT", false, 0, (String) null, 1));
                map12.put("port_name", new TableInfo.Column("port_name", "TEXT", false, 0, (String) null, 1));
                map12.put("port_mapAvailable", new TableInfo.Column("port_mapAvailable", "INTEGER", true, 0, (String) null, 1));
                map12.put("port_mapType", new TableInfo.Column("port_mapType", "TEXT", false, 0, (String) null, 1));
                map12.put("port_hero_image_id", new TableInfo.Column("port_hero_image_id", "TEXT", false, 0, (String) null, 1));
                map12.put("port_hero_image_url", new TableInfo.Column("port_hero_image_url", "TEXT", false, 0, (String) null, 1));
                map12.put("port_thumbnail_image_id", new TableInfo.Column("port_thumbnail_image_id", "TEXT", false, 0, (String) null, 1));
                map12.put("port_thumbnail_image_url", new TableInfo.Column("port_thumbnail_image_url", "TEXT", false, 0, (String) null, 1));
                map12.put("port_map_image_id", new TableInfo.Column("port_map_image_id", "TEXT", false, 0, (String) null, 1));
                map12.put("port_map_image_url", new TableInfo.Column("port_map_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo23 = new TableInfo("Port", map12, new HashSet(0), new HashSet(0));
                TableInfo tableInfo24 = TableInfo.read(db, "Port");
                if (!tableInfo23.equals(tableInfo24)) {
                    return new RoomOpenHelper.ValidationResult(false, "Port(com.go.disney.disneycruise.onboard.data.content.model.Port).\n Expected:\n" + tableInfo23 + "\n Found:\n" + tableInfo24);
                }
                HashMap map13 = new HashMap(5);
                map13.put("product_id", new TableInfo.Column("product_id", "TEXT", true, 1, (String) null, 1));
                map13.put("product_description", new TableInfo.Column("product_description", "TEXT", false, 0, (String) null, 1));
                map13.put("product_name", new TableInfo.Column("product_name", "TEXT", false, 0, (String) null, 1));
                map13.put("product_thumbnail_url", new TableInfo.Column("product_thumbnail_url", "TEXT", false, 0, (String) null, 1));
                map13.put("product_hero_image_url", new TableInfo.Column("product_hero_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo25 = new TableInfo("Product", map13, new HashSet(0), new HashSet(0));
                TableInfo tableInfo26 = TableInfo.read(db, "Product");
                if (!tableInfo25.equals(tableInfo26)) {
                    return new RoomOpenHelper.ValidationResult(false, "Product(com.disney.cruise.disneycruise.model.Product).\n Expected:\n" + tableInfo25 + "\n Found:\n" + tableInfo26);
                }
                HashMap map14 = new HashMap(5);
                map14.put("schedule_menu_id", new TableInfo.Column("schedule_menu_id", "INTEGER", true, 1, (String) null, 1));
                map14.put("schedule_time_id", new TableInfo.Column("schedule_time_id", "TEXT", false, 0, (String) null, 1));
                map14.put("venue_id", new TableInfo.Column("venue_id", "TEXT", false, 0, (String) null, 1));
                map14.put("activity_id", new TableInfo.Column("activity_id", "TEXT", false, 0, (String) null, 1));
                map14.put("menu_id", new TableInfo.Column("menu_id", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet7 = new HashSet(0);
                HashSet hashSet8 = new HashSet(4);
                hashSet8.add(new TableInfo.Index("index_ScheduleMenu_schedule_time_id", false, Arrays.asList("schedule_time_id"), Arrays.asList("ASC")));
                hashSet8.add(new TableInfo.Index("index_ScheduleMenu_venue_id", false, Arrays.asList("venue_id"), Arrays.asList("ASC")));
                hashSet8.add(new TableInfo.Index("index_ScheduleMenu_activity_id", false, Arrays.asList("activity_id"), Arrays.asList("ASC")));
                hashSet8.add(new TableInfo.Index("index_ScheduleMenu_menu_id", false, Arrays.asList("menu_id"), Arrays.asList("ASC")));
                TableInfo tableInfo27 = new TableInfo("ScheduleMenu", map14, hashSet7, hashSet8);
                TableInfo tableInfo28 = TableInfo.read(db, "ScheduleMenu");
                if (!tableInfo27.equals(tableInfo28)) {
                    return new RoomOpenHelper.ValidationResult(false, "ScheduleMenu(com.disney.cruise.disneycruise.model.ScheduleMenu).\n Expected:\n" + tableInfo27 + "\n Found:\n" + tableInfo28);
                }
                HashMap map15 = new HashMap(25);
                map15.put("scheduleTimeIncrementalId", new TableInfo.Column("scheduleTimeIncrementalId", "INTEGER", false, 1, (String) null, 1));
                map15.put("scheduleTimeId", new TableInfo.Column("scheduleTimeId", "TEXT", false, 0, (String) null, 1));
                map15.put("scheduleTimeActivityId", new TableInfo.Column("scheduleTimeActivityId", "TEXT", false, 0, (String) null, 1));
                map15.put("scheduleTimeVenueId", new TableInfo.Column("scheduleTimeVenueId", "TEXT", false, 0, (String) null, 1));
                map15.put("date", new TableInfo.Column("date", "TEXT", false, 0, (String) null, 1));
                map15.put("startTime", new TableInfo.Column("startTime", "TEXT", false, 0, (String) null, 1));
                map15.put("endTime", new TableInfo.Column("endTime", "TEXT", false, 0, (String) null, 1));
                map15.put(InAppMessageBase.DURATION, new TableInfo.Column(InAppMessageBase.DURATION, "TEXT", false, 0, (String) null, 1));
                map15.put("meetingLocation", new TableInfo.Column("meetingLocation", "TEXT", false, 0, (String) null, 1));
                map15.put("arriveByTime", new TableInfo.Column("arriveByTime", "TEXT", false, 0, (String) null, 1));
                map15.put("displayDuration", new TableInfo.Column("displayDuration", "TEXT", false, 0, (String) null, 1));
                map15.put("displayAgeGroup", new TableInfo.Column("displayAgeGroup", "TEXT", false, 0, (String) null, 1));
                map15.put("displayHours", new TableInfo.Column("displayHours", "TEXT", false, 0, (String) null, 1));
                map15.put("displayCategoryName", new TableInfo.Column("displayCategoryName", "TEXT", false, 0, (String) null, 1));
                map15.put("mealPeriod", new TableInfo.Column("mealPeriod", "TEXT", false, 0, (String) null, 1));
                map15.put("mealPeriodType", new TableInfo.Column("mealPeriodType", "TEXT", false, 0, (String) null, 1));
                map15.put("scheduleCategories", new TableInfo.Column("scheduleCategories", "TEXT", false, 0, (String) null, 1));
                map15.put("menus", new TableInfo.Column("menus", "TEXT", false, 0, (String) null, 1));
                map15.put("favorite", new TableInfo.Column("favorite", "INTEGER", false, 0, (String) null, 1));
                map15.put("hasMenu", new TableInfo.Column("hasMenu", "INTEGER", false, 0, (String) null, 1));
                map15.put("roomService", new TableInfo.Column("roomService", "INTEGER", false, 0, (String) null, 1));
                map15.put("venueIdDateHashCode", new TableInfo.Column("venueIdDateHashCode", "TEXT", false, 0, (String) null, 1));
                map15.put("favoriteFromTravelWith", new TableInfo.Column("favoriteFromTravelWith", "INTEGER", false, 0, (String) null, 1));
                map15.put("synced", new TableInfo.Column("synced", "INTEGER", false, 0, (String) null, 1));
                map15.put("isPreAssignedSeating", new TableInfo.Column("isPreAssignedSeating", "INTEGER", false, 0, (String) null, 1));
                HashSet hashSet9 = new HashSet(0);
                HashSet hashSet10 = new HashSet(3);
                hashSet10.add(new TableInfo.Index("index_ScheduleTime_scheduleTimeId", false, Arrays.asList("scheduleTimeId"), Arrays.asList("ASC")));
                hashSet10.add(new TableInfo.Index("index_ScheduleTime_scheduleTimeActivityId", false, Arrays.asList("scheduleTimeActivityId"), Arrays.asList("ASC")));
                hashSet10.add(new TableInfo.Index("index_ScheduleTime_scheduleTimeVenueId", false, Arrays.asList("scheduleTimeVenueId"), Arrays.asList("ASC")));
                TableInfo tableInfo29 = new TableInfo("ScheduleTime", map15, hashSet9, hashSet10);
                TableInfo tableInfo30 = TableInfo.read(db, "ScheduleTime");
                if (!tableInfo29.equals(tableInfo30)) {
                    return new RoomOpenHelper.ValidationResult(false, "ScheduleTime(com.disney.cruise.disneycruise.model.ScheduleTime).\n Expected:\n" + tableInfo29 + "\n Found:\n" + tableInfo30);
                }
                HashMap map16 = new HashMap(6);
                map16.put(FeatureFlag.ID, new TableInfo.Column(FeatureFlag.ID, "INTEGER", true, 1, (String) null, 1));
                map16.put("code", new TableInfo.Column("code", "TEXT", false, 0, (String) null, 1));
                map16.put("title", new TableInfo.Column("title", "TEXT", false, 0, (String) null, 1));
                map16.put("sections", new TableInfo.Column("sections", "TEXT", false, 0, (String) null, 1));
                map16.put("pages", new TableInfo.Column("pages", "TEXT", false, 0, (String) null, 1));
                map16.put("name", new TableInfo.Column("name", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet11 = new HashSet(0);
                HashSet hashSet12 = new HashSet(1);
                hashSet12.add(new TableInfo.Index("index_Template_name", true, Arrays.asList("name"), Arrays.asList("ASC")));
                TableInfo tableInfo31 = new TableInfo("Template", map16, hashSet11, hashSet12);
                TableInfo tableInfo32 = TableInfo.read(db, "Template");
                if (!tableInfo31.equals(tableInfo32)) {
                    return new RoomOpenHelper.ValidationResult(false, "Template(com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template).\n Expected:\n" + tableInfo31 + "\n Found:\n" + tableInfo32);
                }
                HashMap map17 = new HashMap(15);
                map17.put("venueId", new TableInfo.Column("venueId", "TEXT", true, 1, (String) null, 1));
                map17.put("venueName", new TableInfo.Column("venueName", "TEXT", false, 0, (String) null, 1));
                map17.put("venueDescription", new TableInfo.Column("venueDescription", "TEXT", false, 0, (String) null, 1));
                map17.put("venueType", new TableInfo.Column("venueType", "TEXT", false, 0, (String) null, 1));
                map17.put("area", new TableInfo.Column("area", "TEXT", false, 0, (String) null, 1));
                map17.put("onShip", new TableInfo.Column("onShip", "INTEGER", true, 0, (String) null, 1));
                map17.put("mainDining", new TableInfo.Column("mainDining", "INTEGER", true, 0, (String) null, 1));
                map17.put("roomService", new TableInfo.Column("roomService", "INTEGER", true, 0, (String) null, 1));
                map17.put("venueCategories", new TableInfo.Column("venueCategories", "TEXT", false, 0, (String) null, 1));
                map17.put("ctas", new TableInfo.Column("ctas", "TEXT", false, 0, (String) null, 1));
                map17.put("venueicon_id", new TableInfo.Column("venueicon_id", "TEXT", false, 0, (String) null, 1));
                map17.put("venueicon_title", new TableInfo.Column("venueicon_title", "TEXT", false, 0, (String) null, 1));
                map17.put("venueicon_hex_code", new TableInfo.Column("venueicon_hex_code", "TEXT", false, 0, (String) null, 1));
                map17.put("venuethumbnail_url", new TableInfo.Column("venuethumbnail_url", "TEXT", false, 0, (String) null, 1));
                map17.put("venuehero_image_url", new TableInfo.Column("venuehero_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo33 = new TableInfo("Venue", map17, new HashSet(0), new HashSet(0));
                TableInfo tableInfo34 = TableInfo.read(db, "Venue");
                if (!tableInfo33.equals(tableInfo34)) {
                    return new RoomOpenHelper.ValidationResult(false, "Venue(com.disney.cruise.disneycruise.model.Venue).\n Expected:\n" + tableInfo33 + "\n Found:\n" + tableInfo34);
                }
                HashMap map18 = new HashMap(3);
                map18.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map18.put("venue_id", new TableInfo.Column("venue_id", "TEXT", false, 0, (String) null, 1));
                map18.put("venue_category_id", new TableInfo.Column("venue_category_id", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo35 = new TableInfo("VenueCategory", map18, new HashSet(0), new HashSet(0));
                TableInfo tableInfo36 = TableInfo.read(db, "VenueCategory");
                if (!tableInfo35.equals(tableInfo36)) {
                    return new RoomOpenHelper.ValidationResult(false, "VenueCategory(com.disney.cruise.disneycruise.db.entities.VenueCategory).\n Expected:\n" + tableInfo35 + "\n Found:\n" + tableInfo36);
                }
                HashMap map19 = new HashMap(6);
                map19.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map19.put("location_deck", new TableInfo.Column("location_deck", "INTEGER", true, 0, (String) null, 1));
                map19.put("location_display", new TableInfo.Column("location_display", "TEXT", false, 0, (String) null, 1));
                map19.put("location_position_x", new TableInfo.Column("location_position_x", "INTEGER", true, 0, (String) null, 1));
                map19.put("location_position_y", new TableInfo.Column("location_position_y", "INTEGER", true, 0, (String) null, 1));
                map19.put("venue_id", new TableInfo.Column("venue_id", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet13 = new HashSet(0);
                HashSet hashSet14 = new HashSet(1);
                hashSet14.add(new TableInfo.Index("index_VenueLocation_venue_id", false, Arrays.asList("venue_id"), Arrays.asList("ASC")));
                TableInfo tableInfo37 = new TableInfo("VenueLocation", map19, hashSet13, hashSet14);
                TableInfo tableInfo38 = TableInfo.read(db, "VenueLocation");
                if (!tableInfo37.equals(tableInfo38)) {
                    return new RoomOpenHelper.ValidationResult(false, "VenueLocation(com.disney.cruise.disneycruise.model.VenueLocation).\n Expected:\n" + tableInfo37 + "\n Found:\n" + tableInfo38);
                }
                HashMap map20 = new HashMap(4);
                map20.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map20.put("special_id", new TableInfo.Column("special_id", "TEXT", false, 0, (String) null, 1));
                map20.put("special_date", new TableInfo.Column("special_date", "TEXT", false, 0, (String) null, 1));
                map20.put("venue_id", new TableInfo.Column("venue_id", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet15 = new HashSet(0);
                HashSet hashSet16 = new HashSet(1);
                hashSet16.add(new TableInfo.Index("index_VenueSpecialOffer_venue_id", false, Arrays.asList("venue_id"), Arrays.asList("ASC")));
                TableInfo tableInfo39 = new TableInfo("VenueSpecialOffer", map20, hashSet15, hashSet16);
                TableInfo tableInfo40 = TableInfo.read(db, "VenueSpecialOffer");
                if (!tableInfo39.equals(tableInfo40)) {
                    return new RoomOpenHelper.ValidationResult(false, "VenueSpecialOffer(com.disney.cruise.disneycruise.model.VenueSpecialOffer).\n Expected:\n" + tableInfo39 + "\n Found:\n" + tableInfo40);
                }
                HashMap map21 = new HashMap(19);
                map21.put("voyageDay_primaryKey", new TableInfo.Column("voyageDay_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map21.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_day", new TableInfo.Column("voyageDay_day", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_date", new TableInfo.Column("voyageDay_date", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_port_id", new TableInfo.Column("voyageDay_port_id", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_eveningAttire", new TableInfo.Column("voyageDay_eveningAttire", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_allAshore_time", new TableInfo.Column("voyageDay_allAshore_time", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_allAboard_time", new TableInfo.Column("voyageDay_allAboard_time", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_embarkationDay", new TableInfo.Column("voyageDay_embarkationDay", "INTEGER", true, 0, (String) null, 1));
                map21.put("voyageDay_debarkationDay", new TableInfo.Column("voyageDay_debarkationDay", "INTEGER", true, 0, (String) null, 1));
                map21.put("voyageDay_portDay", new TableInfo.Column("voyageDay_portDay", "INTEGER", true, 0, (String) null, 1));
                map21.put("voyageDay_seaDay", new TableInfo.Column("voyageDay_seaDay", "INTEGER", true, 0, (String) null, 1));
                map21.put("voyageDay_weather_description", new TableInfo.Column("voyageDay_weather_description", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_sunrise_time", new TableInfo.Column("voyageDay_weather_sunrise_time", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_sunset_time", new TableInfo.Column("voyageDay_weather_sunset_time", "TEXT", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_high_temperature_fahrenheit", new TableInfo.Column("voyageDay_weather_high_temperature_fahrenheit", "INTEGER", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_high_temperature_celsius", new TableInfo.Column("voyageDay_weather_high_temperature_celsius", "INTEGER", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_low_temperature_fahrenheit", new TableInfo.Column("voyageDay_weather_low_temperature_fahrenheit", "INTEGER", false, 0, (String) null, 1));
                map21.put("voyageDay_weather_low_temperature_celsius", new TableInfo.Column("voyageDay_weather_low_temperature_celsius", "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo41 = new TableInfo("VoyageCalendarDay", map21, new HashSet(0), new HashSet(0));
                TableInfo tableInfo42 = TableInfo.read(db, "VoyageCalendarDay");
                if (!tableInfo41.equals(tableInfo42)) {
                    return new RoomOpenHelper.ValidationResult(false, "VoyageCalendarDay(com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay).\n Expected:\n" + tableInfo41 + "\n Found:\n" + tableInfo42);
                }
                HashMap map22 = new HashMap(6);
                map22.put("spotlightTopic_primaryKey", new TableInfo.Column("spotlightTopic_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map22.put("spotlightTopic_id", new TableInfo.Column("spotlightTopic_id", "TEXT", false, 0, (String) null, 1));
                map22.put("spotlightTopic_element", new TableInfo.Column("spotlightTopic_element", "TEXT", false, 0, (String) null, 1));
                map22.put("spotlightTopic_sort_order", new TableInfo.Column("spotlightTopic_sort_order", "INTEGER", true, 0, (String) null, 1));
                map22.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map22.put("voyageDay_date", new TableInfo.Column("voyageDay_date", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo43 = new TableInfo("SpotlightTopic", map22, new HashSet(0), new HashSet(0));
                TableInfo tableInfo44 = TableInfo.read(db, "SpotlightTopic");
                if (!tableInfo43.equals(tableInfo44)) {
                    return new RoomOpenHelper.ValidationResult(false, "SpotlightTopic(com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic).\n Expected:\n" + tableInfo43 + "\n Found:\n" + tableInfo44);
                }
                HashMap map23 = new HashMap(4);
                map23.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map23.put("venueId", new TableInfo.Column("venueId", "TEXT", false, 0, (String) null, 1));
                map23.put("date", new TableInfo.Column("date", "TEXT", false, 0, (String) null, 1));
                map23.put("time", new TableInfo.Column("time", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo45 = new TableInfo("Showtime", map23, new HashSet(0), new HashSet(0));
                TableInfo tableInfo46 = TableInfo.read(db, "Showtime");
                if (!tableInfo45.equals(tableInfo46)) {
                    return new RoomOpenHelper.ValidationResult(false, "Showtime(com.disney.cruise.disneycruise.model.Showtime).\n Expected:\n" + tableInfo45 + "\n Found:\n" + tableInfo46);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "a32da75cd5e14fca9336dc3d58701433", "7062b8211a6ca96385666f0d6b1aa479")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"Activity", "Article", "Filter", "FilterCategory", "SubFilter", "ItineraryItem", "Menu", "MenuGroup", "MenuItem", "MenuGroupItem", "MenuItemImage", "Port", "Product", "ScheduleMenu", "ScheduleTime", "Template", "Venue", "VenueCategory", "VenueLocation", "VenueSpecialOffer", "VoyageCalendarDay", "SpotlightTopic", "Showtime"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Activity`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Activity`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Article`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Article`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Filter`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Filter`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `FilterCategory`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `FilterCategory`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `SubFilter`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `SubFilter`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ItineraryItem`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ItineraryItem`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Menu`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Menu`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MenuGroup`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MenuGroup`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MenuItem`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MenuItem`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MenuGroupItem`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MenuGroupItem`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `MenuItemImage`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `MenuItemImage`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Port`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Port`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Product`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Product`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ScheduleMenu`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ScheduleMenu`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ScheduleTime`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ScheduleTime`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Template`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Template`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Venue`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Venue`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VenueCategory`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VenueCategory`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VenueLocation`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VenueLocation`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VenueSpecialOffer`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VenueSpecialOffer`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VoyageCalendarDay`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VoyageCalendarDay`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `SpotlightTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `SpotlightTopic`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Showtime`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Showtime`");
            }
            super.setTransactionSuccessful();
            if (zInTransaction) {
                return;
            }
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                if (!(writableDatabase instanceof SQLiteDatabase)) {
                    writableDatabase.execSQL("VACUUM");
                } else {
                    SQLiteInstrumentation.execSQL(writableDatabase, "VACUUM");
                }
            }
        }
    }

    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(ArticleDao.class, ArticleDao_Impl.getRequiredConverters());
        map.put(ActivityDao.class, ActivityDao_Impl.getRequiredConverters());
        map.put(HomeScreenContentDao.class, HomeScreenContentDao_DCLDatabase_Impl.getRequiredConverters());
        map.put(FilterDao.class, FilterDao_Impl.getRequiredConverters());
        map.put(FilterCategoryDao.class, FilterCategoryDao_Impl.getRequiredConverters());
        map.put(SubFilterDao.class, SubFilterDao_Impl.getRequiredConverters());
        map.put(FinderDetailsInfoDao.class, FinderDetailsInfoDao_Impl.getRequiredConverters());
        map.put(FinderDao.class, FinderDao_Impl.getRequiredConverters());
        map.put(MenuDao.class, MenuDao_Impl.getRequiredConverters());
        map.put(MenuGroupDao.class, MenuGroupDao_Impl.getRequiredConverters());
        map.put(MenuItemDao.class, MenuItemDao_Impl.getRequiredConverters());
        map.put(MenuGroupItemDao.class, MenuGroupItemDao_Impl.getRequiredConverters());
        map.put(MenuItemImageDao.class, MenuItemImageDao_Impl.getRequiredConverters());
        map.put(PortDao.class, PortDao_Impl.getRequiredConverters());
        map.put(ProductDao.class, ProductDao_Impl.getRequiredConverters());
        map.put(ScheduleElementDao.class, ScheduleElementDao_Impl.getRequiredConverters());
        map.put(ScheduleMenuDao.class, ScheduleMenuDao_Impl.getRequiredConverters());
        map.put(ScheduleTimeDao.class, ScheduleTimeDao_Impl.getRequiredConverters());
        map.put(VenueCategoryDao.class, VenueCategoryDao_Impl.getRequiredConverters());
        map.put(VenueDao.class, VenueDao_Impl.getRequiredConverters());
        map.put(VenueLocationDao.class, VenueLocationDao_Impl.getRequiredConverters());
        map.put(VenueSpecialOfferDao.class, VenueSpecialOfferDao_Impl.getRequiredConverters());
        map.put(ShowtimeDao.class, ShowtimeDao_Impl.getRequiredConverters());
        map.put(VoyageDayDao.class, VoyageDayDao_Impl.getRequiredConverters());
        map.put(VoyageDaySpotlightDao.class, VoyageDaySpotlightDao_Impl.getRequiredConverters());
        map.put(ItineraryItemDao.class, ItineraryItemDao_Impl.getRequiredConverters());
        map.put(FavoriteDao.class, FavoriteDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ArticleDao articleDao() {
        ArticleDao articleDao;
        if (this._articleDao != null) {
            return this._articleDao;
        }
        synchronized (this) {
            try {
                if (this._articleDao == null) {
                    this._articleDao = new ArticleDao_Impl(this);
                }
                articleDao = this._articleDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return articleDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ActivityDao activityDao() {
        ActivityDao activityDao;
        if (this._activityDao != null) {
            return this._activityDao;
        }
        synchronized (this) {
            try {
                if (this._activityDao == null) {
                    this._activityDao = new ActivityDao_Impl(this);
                }
                activityDao = this._activityDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return activityDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public HomeScreenContentDao homeScreenContentDao() {
        HomeScreenContentDao homeScreenContentDao;
        if (this._homeScreenContentDao != null) {
            return this._homeScreenContentDao;
        }
        synchronized (this) {
            try {
                if (this._homeScreenContentDao == null) {
                    this._homeScreenContentDao = new HomeScreenContentDao_DCLDatabase_Impl(this);
                }
                homeScreenContentDao = this._homeScreenContentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return homeScreenContentDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public FilterDao filterDao() {
        FilterDao filterDao;
        if (this._filterDao != null) {
            return this._filterDao;
        }
        synchronized (this) {
            try {
                if (this._filterDao == null) {
                    this._filterDao = new FilterDao_Impl(this);
                }
                filterDao = this._filterDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return filterDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public FilterCategoryDao filterCategoryDao() {
        FilterCategoryDao filterCategoryDao;
        if (this._filterCategoryDao != null) {
            return this._filterCategoryDao;
        }
        synchronized (this) {
            try {
                if (this._filterCategoryDao == null) {
                    this._filterCategoryDao = new FilterCategoryDao_Impl(this);
                }
                filterCategoryDao = this._filterCategoryDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return filterCategoryDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public SubFilterDao subFilterDao() {
        SubFilterDao subFilterDao;
        if (this._subFilterDao != null) {
            return this._subFilterDao;
        }
        synchronized (this) {
            try {
                if (this._subFilterDao == null) {
                    this._subFilterDao = new SubFilterDao_Impl(this);
                }
                subFilterDao = this._subFilterDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return subFilterDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public FinderDetailsInfoDao finderDetailsInfoDao() {
        FinderDetailsInfoDao finderDetailsInfoDao;
        if (this._finderDetailsInfoDao != null) {
            return this._finderDetailsInfoDao;
        }
        synchronized (this) {
            try {
                if (this._finderDetailsInfoDao == null) {
                    this._finderDetailsInfoDao = new FinderDetailsInfoDao_Impl(this);
                }
                finderDetailsInfoDao = this._finderDetailsInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return finderDetailsInfoDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public FinderDao finderDao() {
        FinderDao finderDao;
        if (this._finderDao != null) {
            return this._finderDao;
        }
        synchronized (this) {
            try {
                if (this._finderDao == null) {
                    this._finderDao = new FinderDao_Impl(this);
                }
                finderDao = this._finderDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return finderDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public MenuDao menuDao() {
        MenuDao menuDao;
        if (this._menuDao != null) {
            return this._menuDao;
        }
        synchronized (this) {
            try {
                if (this._menuDao == null) {
                    this._menuDao = new MenuDao_Impl(this);
                }
                menuDao = this._menuDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public MenuGroupDao menuGroupDao() {
        MenuGroupDao menuGroupDao;
        if (this._menuGroupDao != null) {
            return this._menuGroupDao;
        }
        synchronized (this) {
            try {
                if (this._menuGroupDao == null) {
                    this._menuGroupDao = new MenuGroupDao_Impl(this);
                }
                menuGroupDao = this._menuGroupDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuGroupDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public MenuItemDao menuItemDao() {
        MenuItemDao menuItemDao;
        if (this._menuItemDao != null) {
            return this._menuItemDao;
        }
        synchronized (this) {
            try {
                if (this._menuItemDao == null) {
                    this._menuItemDao = new MenuItemDao_Impl(this);
                }
                menuItemDao = this._menuItemDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuItemDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public MenuGroupItemDao menuGroupItemDao() {
        MenuGroupItemDao menuGroupItemDao;
        if (this._menuGroupItemDao != null) {
            return this._menuGroupItemDao;
        }
        synchronized (this) {
            try {
                if (this._menuGroupItemDao == null) {
                    this._menuGroupItemDao = new MenuGroupItemDao_Impl(this);
                }
                menuGroupItemDao = this._menuGroupItemDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuGroupItemDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public MenuItemImageDao menuItemImageDao() {
        MenuItemImageDao menuItemImageDao;
        if (this._menuItemImageDao != null) {
            return this._menuItemImageDao;
        }
        synchronized (this) {
            try {
                if (this._menuItemImageDao == null) {
                    this._menuItemImageDao = new MenuItemImageDao_Impl(this);
                }
                menuItemImageDao = this._menuItemImageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return menuItemImageDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public PortDao portDao() {
        PortDao portDao;
        if (this._portDao != null) {
            return this._portDao;
        }
        synchronized (this) {
            try {
                if (this._portDao == null) {
                    this._portDao = new PortDao_Impl(this);
                }
                portDao = this._portDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return portDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ProductDao productDao() {
        ProductDao productDao;
        if (this._productDao != null) {
            return this._productDao;
        }
        synchronized (this) {
            try {
                if (this._productDao == null) {
                    this._productDao = new ProductDao_Impl(this);
                }
                productDao = this._productDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return productDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ScheduleElementDao ScheduleElementDao() {
        ScheduleElementDao scheduleElementDao;
        if (this._scheduleElementDao != null) {
            return this._scheduleElementDao;
        }
        synchronized (this) {
            try {
                if (this._scheduleElementDao == null) {
                    this._scheduleElementDao = new ScheduleElementDao_Impl(this);
                }
                scheduleElementDao = this._scheduleElementDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return scheduleElementDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ScheduleMenuDao scheduleMenuDao() {
        ScheduleMenuDao scheduleMenuDao;
        if (this._scheduleMenuDao != null) {
            return this._scheduleMenuDao;
        }
        synchronized (this) {
            try {
                if (this._scheduleMenuDao == null) {
                    this._scheduleMenuDao = new ScheduleMenuDao_Impl(this);
                }
                scheduleMenuDao = this._scheduleMenuDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return scheduleMenuDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ScheduleTimeDao scheduleTimeDao() {
        ScheduleTimeDao scheduleTimeDao;
        if (this._scheduleTimeDao != null) {
            return this._scheduleTimeDao;
        }
        synchronized (this) {
            try {
                if (this._scheduleTimeDao == null) {
                    this._scheduleTimeDao = new ScheduleTimeDao_Impl(this);
                }
                scheduleTimeDao = this._scheduleTimeDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return scheduleTimeDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VenueCategoryDao venueCategoryDao() {
        VenueCategoryDao venueCategoryDao;
        if (this._venueCategoryDao != null) {
            return this._venueCategoryDao;
        }
        synchronized (this) {
            try {
                if (this._venueCategoryDao == null) {
                    this._venueCategoryDao = new VenueCategoryDao_Impl(this);
                }
                venueCategoryDao = this._venueCategoryDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return venueCategoryDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VenueDao venueDao() {
        VenueDao venueDao;
        if (this._venueDao != null) {
            return this._venueDao;
        }
        synchronized (this) {
            try {
                if (this._venueDao == null) {
                    this._venueDao = new VenueDao_Impl(this);
                }
                venueDao = this._venueDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return venueDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VenueLocationDao venueLocationDao() {
        VenueLocationDao venueLocationDao;
        if (this._venueLocationDao != null) {
            return this._venueLocationDao;
        }
        synchronized (this) {
            try {
                if (this._venueLocationDao == null) {
                    this._venueLocationDao = new VenueLocationDao_Impl(this);
                }
                venueLocationDao = this._venueLocationDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return venueLocationDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VenueSpecialOfferDao venueSpecialOfferDao() {
        VenueSpecialOfferDao venueSpecialOfferDao;
        if (this._venueSpecialOfferDao != null) {
            return this._venueSpecialOfferDao;
        }
        synchronized (this) {
            try {
                if (this._venueSpecialOfferDao == null) {
                    this._venueSpecialOfferDao = new VenueSpecialOfferDao_Impl(this);
                }
                venueSpecialOfferDao = this._venueSpecialOfferDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return venueSpecialOfferDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ShowtimeDao venueShowtimeDao() {
        ShowtimeDao showtimeDao;
        if (this._showtimeDao != null) {
            return this._showtimeDao;
        }
        synchronized (this) {
            try {
                if (this._showtimeDao == null) {
                    this._showtimeDao = new ShowtimeDao_Impl(this);
                }
                showtimeDao = this._showtimeDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return showtimeDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VoyageDayDao voyageDayDao() {
        VoyageDayDao voyageDayDao;
        if (this._voyageDayDao != null) {
            return this._voyageDayDao;
        }
        synchronized (this) {
            try {
                if (this._voyageDayDao == null) {
                    this._voyageDayDao = new VoyageDayDao_Impl(this);
                }
                voyageDayDao = this._voyageDayDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return voyageDayDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public VoyageDaySpotlightDao voyageDaySpotlightDao() {
        VoyageDaySpotlightDao voyageDaySpotlightDao;
        if (this._voyageDaySpotlightDao != null) {
            return this._voyageDaySpotlightDao;
        }
        synchronized (this) {
            try {
                if (this._voyageDaySpotlightDao == null) {
                    this._voyageDaySpotlightDao = new VoyageDaySpotlightDao_Impl(this);
                }
                voyageDaySpotlightDao = this._voyageDaySpotlightDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return voyageDaySpotlightDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public ItineraryItemDao itineraryDao() {
        ItineraryItemDao itineraryItemDao;
        if (this._itineraryItemDao != null) {
            return this._itineraryItemDao;
        }
        synchronized (this) {
            try {
                if (this._itineraryItemDao == null) {
                    this._itineraryItemDao = new ItineraryItemDao_Impl(this);
                }
                itineraryItemDao = this._itineraryItemDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return itineraryItemDao;
    }

    @Override // com.disney.cruise.disneycruise.db.DCLDatabase
    public FavoriteDao favoriteDao() {
        FavoriteDao favoriteDao;
        if (this._favoriteDao != null) {
            return this._favoriteDao;
        }
        synchronized (this) {
            try {
                if (this._favoriteDao == null) {
                    this._favoriteDao = new FavoriteDao_Impl(this);
                }
                favoriteDao = this._favoriteDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return favoriteDao;
    }
}
