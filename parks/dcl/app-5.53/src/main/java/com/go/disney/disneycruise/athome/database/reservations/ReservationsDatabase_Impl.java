package com.go.disney.disneycruise.athome.database.reservations;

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
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao_Impl;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao_Impl;
import com.go.disney.disneycruise.athome.fragment.ProhibitedItemsDetailsFragment;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public final class ReservationsDatabase_Impl extends ReservationsDatabase {
    private volatile ItemStateroomDao _itemStateroomDao;
    private volatile LabelsDao _labelsDao;
    private volatile LinksDao _linksDao;
    private volatile PastVoyageItemDao _pastVoyageItemDao;
    private volatile ResAssetDao _resAssetDao;
    private volatile ResProfileDao _resProfileDao;
    private volatile ReservationItemDao _reservationItemDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(13) { // from class: com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `res_asset` (`id` TEXT NOT NULL, `product` TEXT, `ship` TEXT, PRIMARY KEY(`id`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `res_asset` (`id` TEXT NOT NULL, `product` TEXT, `ship` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `reservation` (`id` TEXT NOT NULL, `book_activities` TEXT, `can_view_flight` INTEGER, `can_view_activities` INTEGER, `can_view_health_card` INTEGER, `can_view_know_go` INTEGER, `can_view_insurance` INTEGER, `celebration_requests` TEXT, `child_amenities` TEXT, `closed` INTEGER, `confirmation_number` TEXT, `dietary_requests` TEXT, `dine_seating_preference` TEXT, `end_date` TEXT, `guests` TEXT NOT NULL, `online_check_in` TEXT, `reservation_type` TEXT NOT NULL, `sailing_id` TEXT NOT NULL, `start_date` TEXT, `status` TEXT, `selected` INTEGER NOT NULL, `prepaid_gratuities` TEXT, `reservation_cost` TEXT, `reservation_insurance` TEXT, `reservation_prepaid_gratuity` TEXT, `reservation_balance` TEXT, `reservation_invoice_stateroom` TEXT, `reservation_air_fare` TEXT, `reservation_pre_cruise_hotels` TEXT, `reservation_post_cruise_hotels` TEXT, `reservation_wedding` TEXT, `reservation_penalty` TEXT, `reservation_additional_items` TEXT, `reservation_abd` TEXT, `reservation_theme_park_tickets` TEXT, `reservation_ticket_and_hotel` TEXT, `reservation_ground_transfer_declined` INTEGER, `reservation_ground_transfer_modifiable` INTEGER, `reservation_ground_transfer_partially_declined` INTEGER, `reservation_ground_transfer_total_booked_guests` INTEGER, `reservation_ground_transfer_paid` TEXT, `link_map` TEXT, `link_atol_certificate` TEXT, `sailing_asset_id` TEXT, `sailing_asset_product` TEXT, `sailing_asset_ship` TEXT, `item_stateroom_cabin_category` TEXT, `item_stateroom_deck` TEXT, `item_stateroom_location` TEXT, `item_stateroom_modifiable` INTEGER, `item_stateroom_name` TEXT, `item_stateroom_number` TEXT, `item_stateroom_media` TEXT, `standard_finder_thumb` TEXT, `stateroom_detail_hero_media` TEXT, `magic_band_purchase_card_link_text` TEXT, `magic_band_purchase_card_link_text_a11y` TEXT, `magic_band_purchase_card_title` TEXT, `magic_band_purchase_card_title_a11y` TEXT, `magic_band_purchase_card_buttons` TEXT, `magic_band_purchase_card_header_image_id` TEXT, `magic_band_purchase_card_header_image_url` TEXT, `magic_band_purchase_card_header_image_alt` TEXT, `magic_band_purchase_card_header_image_title` TEXT, `magic_band_purchase_card_header_image_type` TEXT, `magic_band_purchase_card_side_image_id` TEXT, `magic_band_purchase_card_side_image_url` TEXT, `magic_band_purchase_card_side_image_alt` TEXT, `magic_band_purchase_card_side_image_title` TEXT, `magic_band_purchase_card_side_image_type` TEXT, `magic_band_not_purchase_card_banner_label` TEXT, `magic_band_not_purchase_card_banner_label_a11y` TEXT, `magic_band_not_purchase_card_state` TEXT, `magic_band_not_purchase_card_title` TEXT, `magic_band_not_purchase_card_title_a11y` TEXT, `magic_band_not_purchase_card_subtitle` TEXT, `magic_band_not_purchase_card_subtitle_a11y` TEXT, `magic_band_not_purchase_card_buttons` TEXT, `magic_band_not_purchase_card_days_until_guest_can_purchase` INTEGER, `magic_band_not_purchase_card_days_left_for_guest_to_purchase` INTEGER, `magic_band_not_purchase_card_header_image_id` TEXT, `magic_band_not_purchase_card_header_image_url` TEXT, `magic_band_not_purchase_card_header_image_alt` TEXT, `magic_band_not_purchase_card_header_image_title` TEXT, `magic_band_not_purchase_card_header_image_type` TEXT, `special_requests_or_servicesmodifiable` INTEGER, `special_requests_or_servicesdashboard_card_buttons` TEXT, `special_requests_or_servicesdashboard_card_content_title` TEXT, `special_requests_or_servicesdashboard_card_content_subtitle` TEXT, `special_requests_or_servicesdashboard_card_content_descriptions` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_title` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_subtitle` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_descriptions` TEXT, `special_requests_or_servicesdashboard_card_image_id` TEXT, `special_requests_or_servicesdashboard_card_image_url` TEXT, `special_requests_or_servicesdashboard_card_image_alt` TEXT, `special_requests_or_servicesdashboard_card_image_title` TEXT, `special_requests_or_servicesdashboard_card_image_type` TEXT, `special_requests_or_servicesacknowledged_card_buttons` TEXT, `special_requests_or_servicesacknowledged_card_content_title` TEXT, `special_requests_or_servicesacknowledged_card_content_subtitle` TEXT, `special_requests_or_servicesacknowledged_card_content_descriptions` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_title` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_subtitle` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_descriptions` TEXT, `special_requests_or_servicesacknowledged_card_image_id` TEXT, `special_requests_or_servicesacknowledged_card_image_url` TEXT, `special_requests_or_servicesacknowledged_card_image_alt` TEXT, `special_requests_or_servicesacknowledged_card_image_title` TEXT, `special_requests_or_servicesacknowledged_card_image_type` TEXT, `prohibited_itemsreview_content` TEXT, `prohibited_itemsdashboard_card_buttons` TEXT, `prohibited_itemsdashboard_card_content_title` TEXT, `prohibited_itemsdashboard_card_content_subtitle` TEXT, `prohibited_itemsdashboard_card_content_descriptions` TEXT, `prohibited_itemsdashboard_card_content_accessibility_title` TEXT, `prohibited_itemsdashboard_card_content_accessibility_subtitle` TEXT, `prohibited_itemsdashboard_card_content_accessibility_descriptions` TEXT, `prohibited_itemsdashboard_card_image_id` TEXT, `prohibited_itemsdashboard_card_image_url` TEXT, `prohibited_itemsdashboard_card_image_alt` TEXT, `prohibited_itemsdashboard_card_image_title` TEXT, `prohibited_itemsdashboard_card_image_type` TEXT, `prohibited_itemsacknowledged_card_buttons` TEXT, `prohibited_itemsacknowledged_card_content_title` TEXT, `prohibited_itemsacknowledged_card_content_subtitle` TEXT, `prohibited_itemsacknowledged_card_content_descriptions` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_title` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_subtitle` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_descriptions` TEXT, `prohibited_itemsacknowledged_card_image_id` TEXT, `prohibited_itemsacknowledged_card_image_url` TEXT, `prohibited_itemsacknowledged_card_image_alt` TEXT, `prohibited_itemsacknowledged_card_image_title` TEXT, `prohibited_itemsacknowledged_card_image_type` TEXT, `port_arrivaldashboard_card_buttons` TEXT, `port_arrivaldashboard_card_content_title` TEXT, `port_arrivaldashboard_card_content_subtitle` TEXT, `port_arrivaldashboard_card_content_descriptions` TEXT, `port_arrivaldashboard_card_content_accessibility_title` TEXT, `port_arrivaldashboard_card_content_accessibility_subtitle` TEXT, `port_arrivaldashboard_card_content_accessibility_descriptions` TEXT, `port_arrivaldashboard_card_image_id` TEXT, `port_arrivaldashboard_card_image_url` TEXT, `port_arrivaldashboard_card_image_alt` TEXT, `port_arrivaldashboard_card_image_title` TEXT, `port_arrivaldashboard_card_image_type` TEXT, `port_arrivalacknowledged_card_buttons` TEXT, `port_arrivalacknowledged_card_content_title` TEXT, `port_arrivalacknowledged_card_content_subtitle` TEXT, `port_arrivalacknowledged_card_content_descriptions` TEXT, `port_arrivalacknowledged_card_content_accessibility_title` TEXT, `port_arrivalacknowledged_card_content_accessibility_subtitle` TEXT, `port_arrivalacknowledged_card_content_accessibility_descriptions` TEXT, `port_arrivalacknowledged_card_image_id` TEXT, `port_arrivalacknowledged_card_image_url` TEXT, `port_arrivalacknowledged_card_image_alt` TEXT, `port_arrivalacknowledged_card_image_title` TEXT, `port_arrivalacknowledged_card_image_type` TEXT, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `reservation` (`id` TEXT NOT NULL, `book_activities` TEXT, `can_view_flight` INTEGER, `can_view_activities` INTEGER, `can_view_health_card` INTEGER, `can_view_know_go` INTEGER, `can_view_insurance` INTEGER, `celebration_requests` TEXT, `child_amenities` TEXT, `closed` INTEGER, `confirmation_number` TEXT, `dietary_requests` TEXT, `dine_seating_preference` TEXT, `end_date` TEXT, `guests` TEXT NOT NULL, `online_check_in` TEXT, `reservation_type` TEXT NOT NULL, `sailing_id` TEXT NOT NULL, `start_date` TEXT, `status` TEXT, `selected` INTEGER NOT NULL, `prepaid_gratuities` TEXT, `reservation_cost` TEXT, `reservation_insurance` TEXT, `reservation_prepaid_gratuity` TEXT, `reservation_balance` TEXT, `reservation_invoice_stateroom` TEXT, `reservation_air_fare` TEXT, `reservation_pre_cruise_hotels` TEXT, `reservation_post_cruise_hotels` TEXT, `reservation_wedding` TEXT, `reservation_penalty` TEXT, `reservation_additional_items` TEXT, `reservation_abd` TEXT, `reservation_theme_park_tickets` TEXT, `reservation_ticket_and_hotel` TEXT, `reservation_ground_transfer_declined` INTEGER, `reservation_ground_transfer_modifiable` INTEGER, `reservation_ground_transfer_partially_declined` INTEGER, `reservation_ground_transfer_total_booked_guests` INTEGER, `reservation_ground_transfer_paid` TEXT, `link_map` TEXT, `link_atol_certificate` TEXT, `sailing_asset_id` TEXT, `sailing_asset_product` TEXT, `sailing_asset_ship` TEXT, `item_stateroom_cabin_category` TEXT, `item_stateroom_deck` TEXT, `item_stateroom_location` TEXT, `item_stateroom_modifiable` INTEGER, `item_stateroom_name` TEXT, `item_stateroom_number` TEXT, `item_stateroom_media` TEXT, `standard_finder_thumb` TEXT, `stateroom_detail_hero_media` TEXT, `magic_band_purchase_card_link_text` TEXT, `magic_band_purchase_card_link_text_a11y` TEXT, `magic_band_purchase_card_title` TEXT, `magic_band_purchase_card_title_a11y` TEXT, `magic_band_purchase_card_buttons` TEXT, `magic_band_purchase_card_header_image_id` TEXT, `magic_band_purchase_card_header_image_url` TEXT, `magic_band_purchase_card_header_image_alt` TEXT, `magic_band_purchase_card_header_image_title` TEXT, `magic_band_purchase_card_header_image_type` TEXT, `magic_band_purchase_card_side_image_id` TEXT, `magic_band_purchase_card_side_image_url` TEXT, `magic_band_purchase_card_side_image_alt` TEXT, `magic_band_purchase_card_side_image_title` TEXT, `magic_band_purchase_card_side_image_type` TEXT, `magic_band_not_purchase_card_banner_label` TEXT, `magic_band_not_purchase_card_banner_label_a11y` TEXT, `magic_band_not_purchase_card_state` TEXT, `magic_band_not_purchase_card_title` TEXT, `magic_band_not_purchase_card_title_a11y` TEXT, `magic_band_not_purchase_card_subtitle` TEXT, `magic_band_not_purchase_card_subtitle_a11y` TEXT, `magic_band_not_purchase_card_buttons` TEXT, `magic_band_not_purchase_card_days_until_guest_can_purchase` INTEGER, `magic_band_not_purchase_card_days_left_for_guest_to_purchase` INTEGER, `magic_band_not_purchase_card_header_image_id` TEXT, `magic_band_not_purchase_card_header_image_url` TEXT, `magic_band_not_purchase_card_header_image_alt` TEXT, `magic_band_not_purchase_card_header_image_title` TEXT, `magic_band_not_purchase_card_header_image_type` TEXT, `special_requests_or_servicesmodifiable` INTEGER, `special_requests_or_servicesdashboard_card_buttons` TEXT, `special_requests_or_servicesdashboard_card_content_title` TEXT, `special_requests_or_servicesdashboard_card_content_subtitle` TEXT, `special_requests_or_servicesdashboard_card_content_descriptions` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_title` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_subtitle` TEXT, `special_requests_or_servicesdashboard_card_content_accessibility_descriptions` TEXT, `special_requests_or_servicesdashboard_card_image_id` TEXT, `special_requests_or_servicesdashboard_card_image_url` TEXT, `special_requests_or_servicesdashboard_card_image_alt` TEXT, `special_requests_or_servicesdashboard_card_image_title` TEXT, `special_requests_or_servicesdashboard_card_image_type` TEXT, `special_requests_or_servicesacknowledged_card_buttons` TEXT, `special_requests_or_servicesacknowledged_card_content_title` TEXT, `special_requests_or_servicesacknowledged_card_content_subtitle` TEXT, `special_requests_or_servicesacknowledged_card_content_descriptions` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_title` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_subtitle` TEXT, `special_requests_or_servicesacknowledged_card_content_accessibility_descriptions` TEXT, `special_requests_or_servicesacknowledged_card_image_id` TEXT, `special_requests_or_servicesacknowledged_card_image_url` TEXT, `special_requests_or_servicesacknowledged_card_image_alt` TEXT, `special_requests_or_servicesacknowledged_card_image_title` TEXT, `special_requests_or_servicesacknowledged_card_image_type` TEXT, `prohibited_itemsreview_content` TEXT, `prohibited_itemsdashboard_card_buttons` TEXT, `prohibited_itemsdashboard_card_content_title` TEXT, `prohibited_itemsdashboard_card_content_subtitle` TEXT, `prohibited_itemsdashboard_card_content_descriptions` TEXT, `prohibited_itemsdashboard_card_content_accessibility_title` TEXT, `prohibited_itemsdashboard_card_content_accessibility_subtitle` TEXT, `prohibited_itemsdashboard_card_content_accessibility_descriptions` TEXT, `prohibited_itemsdashboard_card_image_id` TEXT, `prohibited_itemsdashboard_card_image_url` TEXT, `prohibited_itemsdashboard_card_image_alt` TEXT, `prohibited_itemsdashboard_card_image_title` TEXT, `prohibited_itemsdashboard_card_image_type` TEXT, `prohibited_itemsacknowledged_card_buttons` TEXT, `prohibited_itemsacknowledged_card_content_title` TEXT, `prohibited_itemsacknowledged_card_content_subtitle` TEXT, `prohibited_itemsacknowledged_card_content_descriptions` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_title` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_subtitle` TEXT, `prohibited_itemsacknowledged_card_content_accessibility_descriptions` TEXT, `prohibited_itemsacknowledged_card_image_id` TEXT, `prohibited_itemsacknowledged_card_image_url` TEXT, `prohibited_itemsacknowledged_card_image_alt` TEXT, `prohibited_itemsacknowledged_card_image_title` TEXT, `prohibited_itemsacknowledged_card_image_type` TEXT, `port_arrivaldashboard_card_buttons` TEXT, `port_arrivaldashboard_card_content_title` TEXT, `port_arrivaldashboard_card_content_subtitle` TEXT, `port_arrivaldashboard_card_content_descriptions` TEXT, `port_arrivaldashboard_card_content_accessibility_title` TEXT, `port_arrivaldashboard_card_content_accessibility_subtitle` TEXT, `port_arrivaldashboard_card_content_accessibility_descriptions` TEXT, `port_arrivaldashboard_card_image_id` TEXT, `port_arrivaldashboard_card_image_url` TEXT, `port_arrivaldashboard_card_image_alt` TEXT, `port_arrivaldashboard_card_image_title` TEXT, `port_arrivaldashboard_card_image_type` TEXT, `port_arrivalacknowledged_card_buttons` TEXT, `port_arrivalacknowledged_card_content_title` TEXT, `port_arrivalacknowledged_card_content_subtitle` TEXT, `port_arrivalacknowledged_card_content_descriptions` TEXT, `port_arrivalacknowledged_card_content_accessibility_title` TEXT, `port_arrivalacknowledged_card_content_accessibility_subtitle` TEXT, `port_arrivalacknowledged_card_content_accessibility_descriptions` TEXT, `port_arrivalacknowledged_card_image_id` TEXT, `port_arrivalacknowledged_card_image_url` TEXT, `port_arrivalacknowledged_card_image_alt` TEXT, `port_arrivalacknowledged_card_image_title` TEXT, `port_arrivalacknowledged_card_image_type` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `res_profile` (`id` TEXT NOT NULL, `name` TEXT, `character_large` TEXT, `type` TEXT, `media` TEXT, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `res_profile` (`id` TEXT NOT NULL, `name` TEXT, `character_large` TEXT, `type` TEXT, `media` TEXT, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `links_journey` (`id` TEXT NOT NULL, `resMap` TEXT NOT NULL, PRIMARY KEY(`id`))");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `links_journey` (`id` TEXT NOT NULL, `resMap` TEXT NOT NULL, PRIMARY KEY(`id`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `reservation_list_labels` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `upcomingVoyages` TEXT, `pastVoyages` TEXT, `addReservationButton` TEXT, `noReservationCard` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `reservation_list_labels` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `upcomingVoyages` TEXT, `pastVoyages` TEXT, `addReservationButton` TEXT, `noReservationCard` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `pastVoyages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `confirmation_number` TEXT, `start_date` TEXT, `end_date` TEXT, `stateroom` TEXT, `ship` TEXT NOT NULL, `selected` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `pastVoyages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `confirmation_number` TEXT, `start_date` TEXT, `end_date` TEXT, `stateroom` TEXT, `ship` TEXT NOT NULL, `selected` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9833bec4fb1b62773e7c6a9e3d04b84d')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9833bec4fb1b62773e7c6a9e3d04b84d')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `res_asset`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `res_asset`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `reservation`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `reservation`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `res_profile`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `res_profile`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `links_journey`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `links_journey`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `reservation_list_labels`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `reservation_list_labels`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `pastVoyages`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `pastVoyages`");
                }
                List list = ((RoomDatabase) ReservationsDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) ReservationsDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) ReservationsDatabase_Impl.this).mDatabase = db;
                ReservationsDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) ReservationsDatabase_Impl.this).mCallbacks;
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
                HashMap map = new HashMap(3);
                map.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "TEXT", true, 1, (String) null, 1));
                map.put("product", new TableInfo.Column("product", "TEXT", false, 0, (String) null, 1));
                map.put(OnBoardMetricsAnalyticsConstants.SHIP, new TableInfo.Column(OnBoardMetricsAnalyticsConstants.SHIP, "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("res_asset", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "res_asset");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "res_asset(com.go.disney.disneycruise.athome.database.reservations.entities.ResAssetEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(159);
                map2.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "TEXT", true, 1, (String) null, 1));
                map2.put("book_activities", new TableInfo.Column("book_activities", "TEXT", false, 0, (String) null, 1));
                map2.put("can_view_flight", new TableInfo.Column("can_view_flight", "INTEGER", false, 0, (String) null, 1));
                map2.put("can_view_activities", new TableInfo.Column("can_view_activities", "INTEGER", false, 0, (String) null, 1));
                map2.put("can_view_health_card", new TableInfo.Column("can_view_health_card", "INTEGER", false, 0, (String) null, 1));
                map2.put("can_view_know_go", new TableInfo.Column("can_view_know_go", "INTEGER", false, 0, (String) null, 1));
                map2.put("can_view_insurance", new TableInfo.Column("can_view_insurance", "INTEGER", false, 0, (String) null, 1));
                map2.put("celebration_requests", new TableInfo.Column("celebration_requests", "TEXT", false, 0, (String) null, 1));
                map2.put("child_amenities", new TableInfo.Column("child_amenities", "TEXT", false, 0, (String) null, 1));
                map2.put("closed", new TableInfo.Column("closed", "INTEGER", false, 0, (String) null, 1));
                map2.put(ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER, new TableInfo.Column(ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER, "TEXT", false, 0, (String) null, 1));
                map2.put("dietary_requests", new TableInfo.Column("dietary_requests", "TEXT", false, 0, (String) null, 1));
                map2.put("dine_seating_preference", new TableInfo.Column("dine_seating_preference", "TEXT", false, 0, (String) null, 1));
                map2.put("end_date", new TableInfo.Column("end_date", "TEXT", false, 0, (String) null, 1));
                map2.put("guests", new TableInfo.Column("guests", "TEXT", true, 0, (String) null, 1));
                map2.put("online_check_in", new TableInfo.Column("online_check_in", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_type", new TableInfo.Column("reservation_type", "TEXT", true, 0, (String) null, 1));
                map2.put("sailing_id", new TableInfo.Column("sailing_id", "TEXT", true, 0, (String) null, 1));
                map2.put("start_date", new TableInfo.Column("start_date", "TEXT", false, 0, (String) null, 1));
                map2.put("status", new TableInfo.Column("status", "TEXT", false, 0, (String) null, 1));
                map2.put("selected", new TableInfo.Column("selected", "INTEGER", true, 0, (String) null, 1));
                map2.put("prepaid_gratuities", new TableInfo.Column("prepaid_gratuities", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_cost", new TableInfo.Column("reservation_cost", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_insurance", new TableInfo.Column("reservation_insurance", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_prepaid_gratuity", new TableInfo.Column("reservation_prepaid_gratuity", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_balance", new TableInfo.Column("reservation_balance", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_invoice_stateroom", new TableInfo.Column("reservation_invoice_stateroom", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_air_fare", new TableInfo.Column("reservation_air_fare", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_pre_cruise_hotels", new TableInfo.Column("reservation_pre_cruise_hotels", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_post_cruise_hotels", new TableInfo.Column("reservation_post_cruise_hotels", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_wedding", new TableInfo.Column("reservation_wedding", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_penalty", new TableInfo.Column("reservation_penalty", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_additional_items", new TableInfo.Column("reservation_additional_items", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_abd", new TableInfo.Column("reservation_abd", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_theme_park_tickets", new TableInfo.Column("reservation_theme_park_tickets", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_ticket_and_hotel", new TableInfo.Column("reservation_ticket_and_hotel", "TEXT", false, 0, (String) null, 1));
                map2.put("reservation_ground_transfer_declined", new TableInfo.Column("reservation_ground_transfer_declined", "INTEGER", false, 0, (String) null, 1));
                map2.put("reservation_ground_transfer_modifiable", new TableInfo.Column("reservation_ground_transfer_modifiable", "INTEGER", false, 0, (String) null, 1));
                map2.put("reservation_ground_transfer_partially_declined", new TableInfo.Column("reservation_ground_transfer_partially_declined", "INTEGER", false, 0, (String) null, 1));
                map2.put("reservation_ground_transfer_total_booked_guests", new TableInfo.Column("reservation_ground_transfer_total_booked_guests", "INTEGER", false, 0, (String) null, 1));
                map2.put("reservation_ground_transfer_paid", new TableInfo.Column("reservation_ground_transfer_paid", "TEXT", false, 0, (String) null, 1));
                map2.put("link_map", new TableInfo.Column("link_map", "TEXT", false, 0, (String) null, 1));
                map2.put("link_atol_certificate", new TableInfo.Column("link_atol_certificate", "TEXT", false, 0, (String) null, 1));
                map2.put("sailing_asset_id", new TableInfo.Column("sailing_asset_id", "TEXT", false, 0, (String) null, 1));
                map2.put("sailing_asset_product", new TableInfo.Column("sailing_asset_product", "TEXT", false, 0, (String) null, 1));
                map2.put("sailing_asset_ship", new TableInfo.Column("sailing_asset_ship", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_cabin_category", new TableInfo.Column("item_stateroom_cabin_category", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_deck", new TableInfo.Column("item_stateroom_deck", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_location", new TableInfo.Column("item_stateroom_location", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_modifiable", new TableInfo.Column("item_stateroom_modifiable", "INTEGER", false, 0, (String) null, 1));
                map2.put("item_stateroom_name", new TableInfo.Column("item_stateroom_name", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_number", new TableInfo.Column("item_stateroom_number", "TEXT", false, 0, (String) null, 1));
                map2.put("item_stateroom_media", new TableInfo.Column("item_stateroom_media", "TEXT", false, 0, (String) null, 1));
                map2.put("standard_finder_thumb", new TableInfo.Column("standard_finder_thumb", "TEXT", false, 0, (String) null, 1));
                map2.put("stateroom_detail_hero_media", new TableInfo.Column("stateroom_detail_hero_media", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_link_text", new TableInfo.Column("magic_band_purchase_card_link_text", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_link_text_a11y", new TableInfo.Column("magic_band_purchase_card_link_text_a11y", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_title", new TableInfo.Column("magic_band_purchase_card_title", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_title_a11y", new TableInfo.Column("magic_band_purchase_card_title_a11y", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_buttons", new TableInfo.Column("magic_band_purchase_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_header_image_id", new TableInfo.Column("magic_band_purchase_card_header_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_header_image_url", new TableInfo.Column("magic_band_purchase_card_header_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_header_image_alt", new TableInfo.Column("magic_band_purchase_card_header_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_header_image_title", new TableInfo.Column("magic_band_purchase_card_header_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_header_image_type", new TableInfo.Column("magic_band_purchase_card_header_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_side_image_id", new TableInfo.Column("magic_band_purchase_card_side_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_side_image_url", new TableInfo.Column("magic_band_purchase_card_side_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_side_image_alt", new TableInfo.Column("magic_band_purchase_card_side_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_side_image_title", new TableInfo.Column("magic_band_purchase_card_side_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_purchase_card_side_image_type", new TableInfo.Column("magic_band_purchase_card_side_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_banner_label", new TableInfo.Column("magic_band_not_purchase_card_banner_label", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_banner_label_a11y", new TableInfo.Column("magic_band_not_purchase_card_banner_label_a11y", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_state", new TableInfo.Column("magic_band_not_purchase_card_state", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_title", new TableInfo.Column("magic_band_not_purchase_card_title", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_title_a11y", new TableInfo.Column("magic_band_not_purchase_card_title_a11y", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_subtitle", new TableInfo.Column("magic_band_not_purchase_card_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_subtitle_a11y", new TableInfo.Column("magic_band_not_purchase_card_subtitle_a11y", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_buttons", new TableInfo.Column("magic_band_not_purchase_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_days_until_guest_can_purchase", new TableInfo.Column("magic_band_not_purchase_card_days_until_guest_can_purchase", "INTEGER", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_days_left_for_guest_to_purchase", new TableInfo.Column("magic_band_not_purchase_card_days_left_for_guest_to_purchase", "INTEGER", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_header_image_id", new TableInfo.Column("magic_band_not_purchase_card_header_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_header_image_url", new TableInfo.Column("magic_band_not_purchase_card_header_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_header_image_alt", new TableInfo.Column("magic_band_not_purchase_card_header_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_header_image_title", new TableInfo.Column("magic_band_not_purchase_card_header_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("magic_band_not_purchase_card_header_image_type", new TableInfo.Column("magic_band_not_purchase_card_header_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesmodifiable", new TableInfo.Column("special_requests_or_servicesmodifiable", "INTEGER", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_buttons", new TableInfo.Column("special_requests_or_servicesdashboard_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_title", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_subtitle", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_descriptions", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_accessibility_title", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_accessibility_subtitle", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_content_accessibility_descriptions", new TableInfo.Column("special_requests_or_servicesdashboard_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_image_id", new TableInfo.Column("special_requests_or_servicesdashboard_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_image_url", new TableInfo.Column("special_requests_or_servicesdashboard_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_image_alt", new TableInfo.Column("special_requests_or_servicesdashboard_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_image_title", new TableInfo.Column("special_requests_or_servicesdashboard_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesdashboard_card_image_type", new TableInfo.Column("special_requests_or_servicesdashboard_card_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_buttons", new TableInfo.Column("special_requests_or_servicesacknowledged_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_title", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_subtitle", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_descriptions", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_accessibility_title", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_accessibility_subtitle", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_content_accessibility_descriptions", new TableInfo.Column("special_requests_or_servicesacknowledged_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_image_id", new TableInfo.Column("special_requests_or_servicesacknowledged_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_image_url", new TableInfo.Column("special_requests_or_servicesacknowledged_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_image_alt", new TableInfo.Column("special_requests_or_servicesacknowledged_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_image_title", new TableInfo.Column("special_requests_or_servicesacknowledged_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("special_requests_or_servicesacknowledged_card_image_type", new TableInfo.Column("special_requests_or_servicesacknowledged_card_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsreview_content", new TableInfo.Column("prohibited_itemsreview_content", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_buttons", new TableInfo.Column("prohibited_itemsdashboard_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_title", new TableInfo.Column("prohibited_itemsdashboard_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_subtitle", new TableInfo.Column("prohibited_itemsdashboard_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_descriptions", new TableInfo.Column("prohibited_itemsdashboard_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_accessibility_title", new TableInfo.Column("prohibited_itemsdashboard_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_accessibility_subtitle", new TableInfo.Column("prohibited_itemsdashboard_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_content_accessibility_descriptions", new TableInfo.Column("prohibited_itemsdashboard_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_image_id", new TableInfo.Column("prohibited_itemsdashboard_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_image_url", new TableInfo.Column("prohibited_itemsdashboard_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_image_alt", new TableInfo.Column("prohibited_itemsdashboard_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_image_title", new TableInfo.Column("prohibited_itemsdashboard_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsdashboard_card_image_type", new TableInfo.Column("prohibited_itemsdashboard_card_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_buttons", new TableInfo.Column("prohibited_itemsacknowledged_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_title", new TableInfo.Column("prohibited_itemsacknowledged_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_subtitle", new TableInfo.Column("prohibited_itemsacknowledged_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_descriptions", new TableInfo.Column("prohibited_itemsacknowledged_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_accessibility_title", new TableInfo.Column("prohibited_itemsacknowledged_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_accessibility_subtitle", new TableInfo.Column("prohibited_itemsacknowledged_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_content_accessibility_descriptions", new TableInfo.Column("prohibited_itemsacknowledged_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_image_id", new TableInfo.Column("prohibited_itemsacknowledged_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_image_url", new TableInfo.Column("prohibited_itemsacknowledged_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_image_alt", new TableInfo.Column("prohibited_itemsacknowledged_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_image_title", new TableInfo.Column("prohibited_itemsacknowledged_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("prohibited_itemsacknowledged_card_image_type", new TableInfo.Column("prohibited_itemsacknowledged_card_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_buttons", new TableInfo.Column("port_arrivaldashboard_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_title", new TableInfo.Column("port_arrivaldashboard_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_subtitle", new TableInfo.Column("port_arrivaldashboard_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_descriptions", new TableInfo.Column("port_arrivaldashboard_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_accessibility_title", new TableInfo.Column("port_arrivaldashboard_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_accessibility_subtitle", new TableInfo.Column("port_arrivaldashboard_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_content_accessibility_descriptions", new TableInfo.Column("port_arrivaldashboard_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_image_id", new TableInfo.Column("port_arrivaldashboard_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_image_url", new TableInfo.Column("port_arrivaldashboard_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_image_alt", new TableInfo.Column("port_arrivaldashboard_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_image_title", new TableInfo.Column("port_arrivaldashboard_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivaldashboard_card_image_type", new TableInfo.Column("port_arrivaldashboard_card_image_type", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_buttons", new TableInfo.Column("port_arrivalacknowledged_card_buttons", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_title", new TableInfo.Column("port_arrivalacknowledged_card_content_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_subtitle", new TableInfo.Column("port_arrivalacknowledged_card_content_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_descriptions", new TableInfo.Column("port_arrivalacknowledged_card_content_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_accessibility_title", new TableInfo.Column("port_arrivalacknowledged_card_content_accessibility_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_accessibility_subtitle", new TableInfo.Column("port_arrivalacknowledged_card_content_accessibility_subtitle", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_content_accessibility_descriptions", new TableInfo.Column("port_arrivalacknowledged_card_content_accessibility_descriptions", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_image_id", new TableInfo.Column("port_arrivalacknowledged_card_image_id", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_image_url", new TableInfo.Column("port_arrivalacknowledged_card_image_url", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_image_alt", new TableInfo.Column("port_arrivalacknowledged_card_image_alt", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_image_title", new TableInfo.Column("port_arrivalacknowledged_card_image_title", "TEXT", false, 0, (String) null, 1));
                map2.put("port_arrivalacknowledged_card_image_type", new TableInfo.Column("port_arrivalacknowledged_card_image_type", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("reservation", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "reservation");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "reservation(com.go.disney.disneycruise.athome.database.reservations.entities.ReservationItemEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(5);
                map3.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "TEXT", true, 1, (String) null, 1));
                map3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, new TableInfo.Column(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT", false, 0, (String) null, 1));
                map3.put("character_large", new TableInfo.Column("character_large", "TEXT", false, 0, (String) null, 1));
                map3.put("type", new TableInfo.Column("type", "TEXT", false, 0, (String) null, 1));
                map3.put(OnBoardMetricsAnalyticsConstants.MEDIA, new TableInfo.Column(OnBoardMetricsAnalyticsConstants.MEDIA, "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("res_profile", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "res_profile");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "res_profile(com.go.disney.disneycruise.athome.database.reservations.entities.ResProfileEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(2);
                map4.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "TEXT", true, 1, (String) null, 1));
                map4.put("resMap", new TableInfo.Column("resMap", "TEXT", true, 0, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo("links_journey", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, "links_journey");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "links_journey(com.go.disney.disneycruise.athome.database.reservations.entities.LinkJourneyEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(5);
                map5.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map5.put("upcomingVoyages", new TableInfo.Column("upcomingVoyages", "TEXT", false, 0, (String) null, 1));
                map5.put("pastVoyages", new TableInfo.Column("pastVoyages", "TEXT", false, 0, (String) null, 1));
                map5.put("addReservationButton", new TableInfo.Column("addReservationButton", "TEXT", false, 0, (String) null, 1));
                map5.put("noReservationCard", new TableInfo.Column("noReservationCard", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo9 = new TableInfo("reservation_list_labels", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(db, "reservation_list_labels");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "reservation_list_labels(com.go.disney.disneycruise.athome.database.reservations.entities.ReservationListLabelsEntity).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(7);
                map6.put(AnalyticsConstants.EVENT_ID, new TableInfo.Column(AnalyticsConstants.EVENT_ID, "INTEGER", true, 1, (String) null, 1));
                map6.put(ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER, new TableInfo.Column(ProhibitedItemsDetailsFragment.ARG_CONFIRMATION_NUMBER, "TEXT", false, 0, (String) null, 1));
                map6.put("start_date", new TableInfo.Column("start_date", "TEXT", false, 0, (String) null, 1));
                map6.put("end_date", new TableInfo.Column("end_date", "TEXT", false, 0, (String) null, 1));
                map6.put("stateroom", new TableInfo.Column("stateroom", "TEXT", false, 0, (String) null, 1));
                map6.put(OnBoardMetricsAnalyticsConstants.SHIP, new TableInfo.Column(OnBoardMetricsAnalyticsConstants.SHIP, "TEXT", true, 0, (String) null, 1));
                map6.put("selected", new TableInfo.Column("selected", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo11 = new TableInfo("pastVoyages", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(db, "pastVoyages");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "pastVoyages(com.go.disney.disneycruise.athome.database.reservations.entities.PastVoyageItemEntity).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "9833bec4fb1b62773e7c6a9e3d04b84d", "fabff7f38fc17be8a388e6352db4a5e3")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"res_asset", "reservation", "res_profile", "links_journey", "reservation_list_labels", "pastVoyages"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `res_asset`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `res_asset`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `reservation`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `reservation`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `res_profile`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `res_profile`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `links_journey`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `links_journey`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `reservation_list_labels`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `reservation_list_labels`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `pastVoyages`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `pastVoyages`");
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
        map.put(ReservationItemDao.class, ReservationItemDao_Impl.getRequiredConverters());
        map.put(ResProfileDao.class, ResProfileDao_Impl.getRequiredConverters());
        map.put(ResAssetDao.class, ResAssetDao_Impl.getRequiredConverters());
        map.put(ItemStateroomDao.class, ItemStateroomDao_Impl.getRequiredConverters());
        map.put(LinksDao.class, LinksDao_Impl.getRequiredConverters());
        map.put(LabelsDao.class, LabelsDao_Impl.getRequiredConverters());
        map.put(PastVoyageItemDao.class, PastVoyageItemDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public ReservationItemDao reservationItemDao() {
        ReservationItemDao reservationItemDao;
        if (this._reservationItemDao != null) {
            return this._reservationItemDao;
        }
        synchronized (this) {
            try {
                if (this._reservationItemDao == null) {
                    this._reservationItemDao = new ReservationItemDao_Impl(this);
                }
                reservationItemDao = this._reservationItemDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return reservationItemDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public ResProfileDao resProfileDao() {
        ResProfileDao resProfileDao;
        if (this._resProfileDao != null) {
            return this._resProfileDao;
        }
        synchronized (this) {
            try {
                if (this._resProfileDao == null) {
                    this._resProfileDao = new ResProfileDao_Impl(this);
                }
                resProfileDao = this._resProfileDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return resProfileDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public ResAssetDao resAssetDao() {
        ResAssetDao resAssetDao;
        if (this._resAssetDao != null) {
            return this._resAssetDao;
        }
        synchronized (this) {
            try {
                if (this._resAssetDao == null) {
                    this._resAssetDao = new ResAssetDao_Impl(this);
                }
                resAssetDao = this._resAssetDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return resAssetDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public ItemStateroomDao itemStateroomsDao() {
        ItemStateroomDao itemStateroomDao;
        if (this._itemStateroomDao != null) {
            return this._itemStateroomDao;
        }
        synchronized (this) {
            try {
                if (this._itemStateroomDao == null) {
                    this._itemStateroomDao = new ItemStateroomDao_Impl(this);
                }
                itemStateroomDao = this._itemStateroomDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return itemStateroomDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public LinksDao linksDao() {
        LinksDao linksDao;
        if (this._linksDao != null) {
            return this._linksDao;
        }
        synchronized (this) {
            try {
                if (this._linksDao == null) {
                    this._linksDao = new LinksDao_Impl(this);
                }
                linksDao = this._linksDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return linksDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public LabelsDao labelsDao() {
        LabelsDao labelsDao;
        if (this._labelsDao != null) {
            return this._labelsDao;
        }
        synchronized (this) {
            try {
                if (this._labelsDao == null) {
                    this._labelsDao = new LabelsDao_Impl(this);
                }
                labelsDao = this._labelsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return labelsDao;
    }

    @Override // com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase
    public PastVoyageItemDao pastVoyageItemDao() {
        PastVoyageItemDao pastVoyageItemDao;
        if (this._pastVoyageItemDao != null) {
            return this._pastVoyageItemDao;
        }
        synchronized (this) {
            try {
                if (this._pastVoyageItemDao == null) {
                    this._pastVoyageItemDao = new PastVoyageItemDao_Impl(this);
                }
                pastVoyageItemDao = this._pastVoyageItemDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pastVoyageItemDao;
    }
}
