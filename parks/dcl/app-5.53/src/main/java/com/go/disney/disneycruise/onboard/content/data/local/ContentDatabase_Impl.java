package com.go.disney.disneycruise.onboard.content.data.local;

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
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.local.DebarkationInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.local.DebarkationInfoDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local.DeckPlansDao;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local.DeckPlansDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.local.DestinationInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.local.DestinationInfoDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local.GoingAshoreInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local.GoingAshoreInfoDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local.HelpCenterDao;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local.HelpCenterDao_Impl;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.local.ShipTipsDao;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.local.ShipTipsDao_Impl;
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
public final class ContentDatabase_Impl extends ContentDatabase {
    private volatile ContentDao _contentDao;
    private volatile DaySelectorDao _daySelectorDao;
    private volatile DebarkationInfoDao _debarkationInfoDao;
    private volatile DeckPlansDao _deckPlansDao;
    private volatile DestinationInfoDao _destinationInfoDao;
    private volatile DisneyPortMapDao _disneyPortMapDao;
    private volatile GoingAshoreInfoDao _goingAshoreInfoDao;
    private volatile HelpCenterDao _helpCenterDao;
    private volatile ShipTipsDao _shipTipsDao;

    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase_Impl.1
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            public void createAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ShipDeck` (`deck_number` INTEGER NOT NULL, `deck_image_url` TEXT, PRIMARY KEY(`deck_number`))");
                } else {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ShipDeck` (`deck_number` INTEGER NOT NULL, `deck_image_url` TEXT, PRIMARY KEY(`deck_number`))");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `VoyageCalendarDay` (`voyageDay_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `voyageDay_day` TEXT, `voyageDay_date` TEXT, `voyageDay_port_id` TEXT, `voyageDay_eveningAttire` TEXT, `voyageDay_allAshore_time` TEXT, `voyageDay_allAboard_time` TEXT, `voyageDay_embarkationDay` INTEGER NOT NULL, `voyageDay_debarkationDay` INTEGER NOT NULL, `voyageDay_portDay` INTEGER NOT NULL, `voyageDay_seaDay` INTEGER NOT NULL, `voyageDay_weather_description` TEXT, `voyageDay_weather_sunrise_time` TEXT, `voyageDay_weather_sunset_time` TEXT, `voyageDay_weather_high_temperature_fahrenheit` INTEGER, `voyageDay_weather_high_temperature_celsius` INTEGER, `voyageDay_weather_low_temperature_fahrenheit` INTEGER, `voyageDay_weather_low_temperature_celsius` INTEGER)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `VoyageCalendarDay` (`voyageDay_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `voyageDay_day` TEXT, `voyageDay_date` TEXT, `voyageDay_port_id` TEXT, `voyageDay_eveningAttire` TEXT, `voyageDay_allAshore_time` TEXT, `voyageDay_allAboard_time` TEXT, `voyageDay_embarkationDay` INTEGER NOT NULL, `voyageDay_debarkationDay` INTEGER NOT NULL, `voyageDay_portDay` INTEGER NOT NULL, `voyageDay_seaDay` INTEGER NOT NULL, `voyageDay_weather_description` TEXT, `voyageDay_weather_sunrise_time` TEXT, `voyageDay_weather_sunset_time` TEXT, `voyageDay_weather_high_temperature_fahrenheit` INTEGER, `voyageDay_weather_high_temperature_celsius` INTEGER, `voyageDay_weather_low_temperature_fahrenheit` INTEGER, `voyageDay_weather_low_temperature_celsius` INTEGER)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Port` (`port_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `port_id` TEXT, `port_name` TEXT, `port_mapAvailable` INTEGER NOT NULL, `port_mapType` TEXT, `port_hero_image_id` TEXT, `port_hero_image_url` TEXT, `port_thumbnail_image_id` TEXT, `port_thumbnail_image_url` TEXT, `port_map_image_id` TEXT, `port_map_image_url` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Port` (`port_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `port_id` TEXT, `port_name` TEXT, `port_mapAvailable` INTEGER NOT NULL, `port_mapType` TEXT, `port_hero_image_id` TEXT, `port_hero_image_url` TEXT, `port_thumbnail_image_id` TEXT, `port_thumbnail_image_url` TEXT, `port_map_image_id` TEXT, `port_map_image_url` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `Article` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `article_id` TEXT, `article_type` TEXT, `article_title` TEXT, `article_contents` TEXT, `article_hero_image_id` TEXT, `article_hero_image_url` TEXT, `article_thumbnail_image_id` TEXT, `article_thumbnail_image_url` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `Article` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `article_id` TEXT, `article_type` TEXT, `article_title` TEXT, `article_contents` TEXT, `article_hero_image_id` TEXT, `article_hero_image_url` TEXT, `article_thumbnail_image_id` TEXT, `article_thumbnail_image_url` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `DestinationInfoTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `destinationInfoTopic_article_id` TEXT, `destinationInfoTopic_sortOrder` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `DestinationInfoTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `destinationInfoTopic_article_id` TEXT, `destinationInfoTopic_sortOrder` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `SpotlightTopic` (`spotlightTopic_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `spotlightTopic_id` TEXT, `spotlightTopic_element` TEXT, `spotlightTopic_sort_order` INTEGER NOT NULL, `voyageDay_id` TEXT, `voyageDay_date` TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `SpotlightTopic` (`spotlightTopic_primaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `spotlightTopic_id` TEXT, `spotlightTopic_element` TEXT, `spotlightTopic_sort_order` INTEGER NOT NULL, `voyageDay_id` TEXT, `voyageDay_date` TEXT)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `PortTipsTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `portTipsTopic_article_id` TEXT, `portTipsTopic_sortOrder` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `PortTipsTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `voyageDay_id` TEXT, `portTipsTopic_article_id` TEXT, `portTipsTopic_sortOrder` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `HelpCenterTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `helpCenterTopic_article_id` TEXT, `helpCenterTopic_sort_order` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `HelpCenterTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `helpCenterTopic_article_id` TEXT, `helpCenterTopic_sort_order` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS `ShipTipsTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `shipTipsTopic_article_id` TEXT, `shipTipsTopic_sortOrder` INTEGER NOT NULL)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS `ShipTipsTopic` (`room_auto_generated_key` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `shipTipsTopic_article_id` TEXT, `shipTipsTopic_sortOrder` INTEGER NOT NULL)");
                }
                if (!z) {
                    db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                }
                if (!z) {
                    db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '302aa3bf591876642273a6db1d30ea7e')");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '302aa3bf591876642273a6db1d30ea7e')");
                }
            }

            public void dropAllTables(final SupportSQLiteDatabase db) {
                boolean z = db instanceof SQLiteDatabase;
                if (z) {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ShipDeck`");
                } else {
                    db.execSQL("DROP TABLE IF EXISTS `ShipDeck`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `VoyageCalendarDay`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `VoyageCalendarDay`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Port`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Port`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `Article`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `Article`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `DestinationInfoTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `DestinationInfoTopic`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `SpotlightTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `SpotlightTopic`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `PortTipsTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `PortTipsTopic`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `HelpCenterTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `HelpCenterTopic`");
                }
                if (!z) {
                    db.execSQL("DROP TABLE IF EXISTS `ShipTipsTopic`");
                } else {
                    SQLiteInstrumentation.execSQL((SQLiteDatabase) db, "DROP TABLE IF EXISTS `ShipTipsTopic`");
                }
                List list = ((RoomDatabase) ContentDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(db);
                    }
                }
            }

            public void onCreate(final SupportSQLiteDatabase db) {
                List list = ((RoomDatabase) ContentDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(db);
                    }
                }
            }

            public void onOpen(final SupportSQLiteDatabase db) {
                ((RoomDatabase) ContentDatabase_Impl.this).mDatabase = db;
                ContentDatabase_Impl.this.internalInitInvalidationTracker(db);
                List list = ((RoomDatabase) ContentDatabase_Impl.this).mCallbacks;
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
                HashMap map = new HashMap(2);
                map.put("deck_number", new TableInfo.Column("deck_number", "INTEGER", true, 1, (String) null, 1));
                map.put("deck_image_url", new TableInfo.Column("deck_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("ShipDeck", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(db, "ShipDeck");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "ShipDeck(com.go.disney.disneycruise.data.content.model.ShipDeck).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(19);
                map2.put("voyageDay_primaryKey", new TableInfo.Column("voyageDay_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map2.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_day", new TableInfo.Column("voyageDay_day", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_date", new TableInfo.Column("voyageDay_date", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_port_id", new TableInfo.Column("voyageDay_port_id", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_eveningAttire", new TableInfo.Column("voyageDay_eveningAttire", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_allAshore_time", new TableInfo.Column("voyageDay_allAshore_time", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_allAboard_time", new TableInfo.Column("voyageDay_allAboard_time", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_embarkationDay", new TableInfo.Column("voyageDay_embarkationDay", "INTEGER", true, 0, (String) null, 1));
                map2.put("voyageDay_debarkationDay", new TableInfo.Column("voyageDay_debarkationDay", "INTEGER", true, 0, (String) null, 1));
                map2.put("voyageDay_portDay", new TableInfo.Column("voyageDay_portDay", "INTEGER", true, 0, (String) null, 1));
                map2.put("voyageDay_seaDay", new TableInfo.Column("voyageDay_seaDay", "INTEGER", true, 0, (String) null, 1));
                map2.put("voyageDay_weather_description", new TableInfo.Column("voyageDay_weather_description", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_sunrise_time", new TableInfo.Column("voyageDay_weather_sunrise_time", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_sunset_time", new TableInfo.Column("voyageDay_weather_sunset_time", "TEXT", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_high_temperature_fahrenheit", new TableInfo.Column("voyageDay_weather_high_temperature_fahrenheit", "INTEGER", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_high_temperature_celsius", new TableInfo.Column("voyageDay_weather_high_temperature_celsius", "INTEGER", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_low_temperature_fahrenheit", new TableInfo.Column("voyageDay_weather_low_temperature_fahrenheit", "INTEGER", false, 0, (String) null, 1));
                map2.put("voyageDay_weather_low_temperature_celsius", new TableInfo.Column("voyageDay_weather_low_temperature_celsius", "INTEGER", false, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("VoyageCalendarDay", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(db, "VoyageCalendarDay");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "VoyageCalendarDay(com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(11);
                map3.put("port_primaryKey", new TableInfo.Column("port_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map3.put("port_id", new TableInfo.Column("port_id", "TEXT", false, 0, (String) null, 1));
                map3.put("port_name", new TableInfo.Column("port_name", "TEXT", false, 0, (String) null, 1));
                map3.put("port_mapAvailable", new TableInfo.Column("port_mapAvailable", "INTEGER", true, 0, (String) null, 1));
                map3.put("port_mapType", new TableInfo.Column("port_mapType", "TEXT", false, 0, (String) null, 1));
                map3.put("port_hero_image_id", new TableInfo.Column("port_hero_image_id", "TEXT", false, 0, (String) null, 1));
                map3.put("port_hero_image_url", new TableInfo.Column("port_hero_image_url", "TEXT", false, 0, (String) null, 1));
                map3.put("port_thumbnail_image_id", new TableInfo.Column("port_thumbnail_image_id", "TEXT", false, 0, (String) null, 1));
                map3.put("port_thumbnail_image_url", new TableInfo.Column("port_thumbnail_image_url", "TEXT", false, 0, (String) null, 1));
                map3.put("port_map_image_id", new TableInfo.Column("port_map_image_id", "TEXT", false, 0, (String) null, 1));
                map3.put("port_map_image_url", new TableInfo.Column("port_map_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo5 = new TableInfo("Port", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(db, "Port");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "Port(com.go.disney.disneycruise.onboard.data.content.model.Port).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(9);
                map4.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map4.put("article_id", new TableInfo.Column("article_id", "TEXT", false, 0, (String) null, 1));
                map4.put("article_type", new TableInfo.Column("article_type", "TEXT", false, 0, (String) null, 1));
                map4.put("article_title", new TableInfo.Column("article_title", "TEXT", false, 0, (String) null, 1));
                map4.put("article_contents", new TableInfo.Column("article_contents", "TEXT", false, 0, (String) null, 1));
                map4.put("article_hero_image_id", new TableInfo.Column("article_hero_image_id", "TEXT", false, 0, (String) null, 1));
                map4.put("article_hero_image_url", new TableInfo.Column("article_hero_image_url", "TEXT", false, 0, (String) null, 1));
                map4.put("article_thumbnail_image_id", new TableInfo.Column("article_thumbnail_image_id", "TEXT", false, 0, (String) null, 1));
                map4.put("article_thumbnail_image_url", new TableInfo.Column("article_thumbnail_image_url", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo7 = new TableInfo("Article", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(db, "Article");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "Article(com.go.disney.disneycruise.onboard.data.content.model.Article).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(4);
                map5.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map5.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map5.put("destinationInfoTopic_article_id", new TableInfo.Column("destinationInfoTopic_article_id", "TEXT", false, 0, (String) null, 1));
                map5.put("destinationInfoTopic_sortOrder", new TableInfo.Column("destinationInfoTopic_sortOrder", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo9 = new TableInfo("DestinationInfoTopic", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(db, "DestinationInfoTopic");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(false, "DestinationInfoTopic(com.go.disney.disneycruise.onboard.data.content.model.DestinationInfoTopic).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                HashMap map6 = new HashMap(6);
                map6.put("spotlightTopic_primaryKey", new TableInfo.Column("spotlightTopic_primaryKey", "INTEGER", true, 1, (String) null, 1));
                map6.put("spotlightTopic_id", new TableInfo.Column("spotlightTopic_id", "TEXT", false, 0, (String) null, 1));
                map6.put("spotlightTopic_element", new TableInfo.Column("spotlightTopic_element", "TEXT", false, 0, (String) null, 1));
                map6.put("spotlightTopic_sort_order", new TableInfo.Column("spotlightTopic_sort_order", "INTEGER", true, 0, (String) null, 1));
                map6.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map6.put("voyageDay_date", new TableInfo.Column("voyageDay_date", "TEXT", false, 0, (String) null, 1));
                TableInfo tableInfo11 = new TableInfo("SpotlightTopic", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(db, "SpotlightTopic");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenHelper.ValidationResult(false, "SpotlightTopic(com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                HashMap map7 = new HashMap(4);
                map7.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map7.put("voyageDay_id", new TableInfo.Column("voyageDay_id", "TEXT", false, 0, (String) null, 1));
                map7.put("portTipsTopic_article_id", new TableInfo.Column("portTipsTopic_article_id", "TEXT", false, 0, (String) null, 1));
                map7.put("portTipsTopic_sortOrder", new TableInfo.Column("portTipsTopic_sortOrder", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo13 = new TableInfo("PortTipsTopic", map7, new HashSet(0), new HashSet(0));
                TableInfo tableInfo14 = TableInfo.read(db, "PortTipsTopic");
                if (!tableInfo13.equals(tableInfo14)) {
                    return new RoomOpenHelper.ValidationResult(false, "PortTipsTopic(com.go.disney.disneycruise.onboard.data.content.model.PortTipsTopic).\n Expected:\n" + tableInfo13 + "\n Found:\n" + tableInfo14);
                }
                HashMap map8 = new HashMap(3);
                map8.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map8.put("helpCenterTopic_article_id", new TableInfo.Column("helpCenterTopic_article_id", "TEXT", false, 0, (String) null, 1));
                map8.put("helpCenterTopic_sort_order", new TableInfo.Column("helpCenterTopic_sort_order", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo15 = new TableInfo("HelpCenterTopic", map8, new HashSet(0), new HashSet(0));
                TableInfo tableInfo16 = TableInfo.read(db, "HelpCenterTopic");
                if (!tableInfo15.equals(tableInfo16)) {
                    return new RoomOpenHelper.ValidationResult(false, "HelpCenterTopic(com.go.disney.disneycruise.onboard.data.content.model.HelpCenterTopic).\n Expected:\n" + tableInfo15 + "\n Found:\n" + tableInfo16);
                }
                HashMap map9 = new HashMap(3);
                map9.put("room_auto_generated_key", new TableInfo.Column("room_auto_generated_key", "INTEGER", true, 1, (String) null, 1));
                map9.put("shipTipsTopic_article_id", new TableInfo.Column("shipTipsTopic_article_id", "TEXT", false, 0, (String) null, 1));
                map9.put("shipTipsTopic_sortOrder", new TableInfo.Column("shipTipsTopic_sortOrder", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo17 = new TableInfo("ShipTipsTopic", map9, new HashSet(0), new HashSet(0));
                TableInfo tableInfo18 = TableInfo.read(db, "ShipTipsTopic");
                if (!tableInfo17.equals(tableInfo18)) {
                    return new RoomOpenHelper.ValidationResult(false, "ShipTipsTopic(com.go.disney.disneycruise.onboard.data.content.model.ShipTipsTopic).\n Expected:\n" + tableInfo17 + "\n Found:\n" + tableInfo18);
                }
                return new RoomOpenHelper.ValidationResult(true, (String) null);
            }
        }, "302aa3bf591876642273a6db1d30ea7e", "7cadb0464af6abe9d585c412695085af")).build());
    }

    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"ShipDeck", "VoyageCalendarDay", "Port", "Article", "DestinationInfoTopic", "SpotlightTopic", "PortTipsTopic", "HelpCenterTopic", "ShipTipsTopic"});
    }

    public void clearAllTables() {
        boolean zInTransaction;
        super.assertNotMainThread();
        SQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ShipDeck`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ShipDeck`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `VoyageCalendarDay`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `VoyageCalendarDay`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Port`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Port`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `Article`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `Article`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `DestinationInfoTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `DestinationInfoTopic`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `SpotlightTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `SpotlightTopic`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `PortTipsTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `PortTipsTopic`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `HelpCenterTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `HelpCenterTopic`");
            }
            if (!(writableDatabase instanceof SQLiteDatabase)) {
                writableDatabase.execSQL("DELETE FROM `ShipTipsTopic`");
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, "DELETE FROM `ShipTipsTopic`");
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
        map.put(ContentDao.class, ContentDao_Impl.getRequiredConverters());
        map.put(DaySelectorDao.class, DaySelectorDao_Impl.getRequiredConverters());
        map.put(DeckPlansDao.class, DeckPlansDao_Impl.getRequiredConverters());
        map.put(DestinationInfoDao.class, DestinationInfoDao_Impl.getRequiredConverters());
        map.put(GoingAshoreInfoDao.class, GoingAshoreInfoDao_Impl.getRequiredConverters());
        map.put(DisneyPortMapDao.class, DisneyPortMapDao_Impl.getRequiredConverters());
        map.put(ShipTipsDao.class, ShipTipsDao_Impl.getRequiredConverters());
        map.put(DebarkationInfoDao.class, DebarkationInfoDao_Impl.getRequiredConverters());
        map.put(HelpCenterDao.class, HelpCenterDao_Impl.getRequiredConverters());
        return map;
    }

    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public ContentDao contentDao() {
        ContentDao contentDao;
        if (this._contentDao != null) {
            return this._contentDao;
        }
        synchronized (this) {
            try {
                if (this._contentDao == null) {
                    this._contentDao = new ContentDao_Impl(this);
                }
                contentDao = this._contentDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return contentDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public DaySelectorDao daySelectorDao() {
        DaySelectorDao daySelectorDao;
        if (this._daySelectorDao != null) {
            return this._daySelectorDao;
        }
        synchronized (this) {
            try {
                if (this._daySelectorDao == null) {
                    this._daySelectorDao = new DaySelectorDao_Impl(this);
                }
                daySelectorDao = this._daySelectorDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return daySelectorDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public DeckPlansDao deckPlansDao() {
        DeckPlansDao deckPlansDao;
        if (this._deckPlansDao != null) {
            return this._deckPlansDao;
        }
        synchronized (this) {
            try {
                if (this._deckPlansDao == null) {
                    this._deckPlansDao = new DeckPlansDao_Impl(this);
                }
                deckPlansDao = this._deckPlansDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return deckPlansDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public DestinationInfoDao destinationInfoDao() {
        DestinationInfoDao destinationInfoDao;
        if (this._destinationInfoDao != null) {
            return this._destinationInfoDao;
        }
        synchronized (this) {
            try {
                if (this._destinationInfoDao == null) {
                    this._destinationInfoDao = new DestinationInfoDao_Impl(this);
                }
                destinationInfoDao = this._destinationInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return destinationInfoDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public GoingAshoreInfoDao goingAshoreInfoDao() {
        GoingAshoreInfoDao goingAshoreInfoDao;
        if (this._goingAshoreInfoDao != null) {
            return this._goingAshoreInfoDao;
        }
        synchronized (this) {
            try {
                if (this._goingAshoreInfoDao == null) {
                    this._goingAshoreInfoDao = new GoingAshoreInfoDao_Impl(this);
                }
                goingAshoreInfoDao = this._goingAshoreInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return goingAshoreInfoDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public DisneyPortMapDao disneyPortMapDao() {
        DisneyPortMapDao disneyPortMapDao;
        if (this._disneyPortMapDao != null) {
            return this._disneyPortMapDao;
        }
        synchronized (this) {
            try {
                if (this._disneyPortMapDao == null) {
                    this._disneyPortMapDao = new DisneyPortMapDao_Impl(this);
                }
                disneyPortMapDao = this._disneyPortMapDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return disneyPortMapDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public ShipTipsDao shipTipsDao() {
        ShipTipsDao shipTipsDao;
        if (this._shipTipsDao != null) {
            return this._shipTipsDao;
        }
        synchronized (this) {
            try {
                if (this._shipTipsDao == null) {
                    this._shipTipsDao = new ShipTipsDao_Impl(this);
                }
                shipTipsDao = this._shipTipsDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return shipTipsDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public DebarkationInfoDao debarkationInfoDao() {
        DebarkationInfoDao debarkationInfoDao;
        if (this._debarkationInfoDao != null) {
            return this._debarkationInfoDao;
        }
        synchronized (this) {
            try {
                if (this._debarkationInfoDao == null) {
                    this._debarkationInfoDao = new DebarkationInfoDao_Impl(this);
                }
                debarkationInfoDao = this._debarkationInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return debarkationInfoDao;
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase
    public HelpCenterDao helpCenterDao() {
        HelpCenterDao helpCenterDao;
        if (this._helpCenterDao != null) {
            return this._helpCenterDao;
        }
        synchronized (this) {
            try {
                if (this._helpCenterDao == null) {
                    this._helpCenterDao = new HelpCenterDao_Impl(this);
                }
                helpCenterDao = this._helpCenterDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return helpCenterDao;
    }
}
