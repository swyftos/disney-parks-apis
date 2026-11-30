package com.go.disney.disneycruise.onboard.content.data.local;

import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.data.model.ContentTmp;
import com.go.disney.disneycruise.onboard.data.content.model.Article;
import com.go.disney.disneycruise.onboard.data.content.model.DestinationInfoTopic;
import com.go.disney.disneycruise.onboard.data.content.model.HelpCenterTopic;
import com.go.disney.disneycruise.onboard.data.content.model.ImageAsset;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.PortTipsTopic;
import com.go.disney.disneycruise.onboard.data.content.model.ShipTipsTopic;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.go.disney.disneycruise.onboard.data.content.model.Weather;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ContentDao_Impl extends ContentDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<Article> __insertionAdapterOfArticle;
    private final EntityInsertionAdapter<DestinationInfoTopic> __insertionAdapterOfDestinationInfoTopic;
    private final EntityInsertionAdapter<HelpCenterTopic> __insertionAdapterOfHelpCenterTopic;
    private final EntityInsertionAdapter<Port> __insertionAdapterOfPort;
    private final EntityInsertionAdapter<PortTipsTopic> __insertionAdapterOfPortTipsTopic;
    private final EntityInsertionAdapter<ShipDeck> __insertionAdapterOfShipDeck;
    private final EntityInsertionAdapter<ShipTipsTopic> __insertionAdapterOfShipTipsTopic;
    private final EntityInsertionAdapter<SpotlightTopic> __insertionAdapterOfSpotlightTopic;
    private final EntityInsertionAdapter<VoyageCalendarDay> __insertionAdapterOfVoyageCalendarDay;
    private final SharedSQLiteStatement __preparedStmtOfDeleteArticles;
    private final SharedSQLiteStatement __preparedStmtOfDeleteDestinationInfoTopics;
    private final SharedSQLiteStatement __preparedStmtOfDeleteHelpCenterTopics;
    private final SharedSQLiteStatement __preparedStmtOfDeletePortTipsTopics;
    private final SharedSQLiteStatement __preparedStmtOfDeletePorts;
    private final SharedSQLiteStatement __preparedStmtOfDeleteShipDecks;
    private final SharedSQLiteStatement __preparedStmtOfDeleteShipTipsTopics;
    private final SharedSQLiteStatement __preparedStmtOfDeleteSpotlightTopics;
    private final SharedSQLiteStatement __preparedStmtOfDeleteVoyageDays;

    public ContentDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfShipDeck = new EntityInsertionAdapter<ShipDeck>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ShipDeck` (`deck_number`,`deck_image_url`) VALUES (?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ShipDeck entity) {
                statement.bindLong(1, entity.getNumber());
                if (entity.getImageUrl() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getImageUrl());
                }
            }
        };
        this.__insertionAdapterOfVoyageCalendarDay = new EntityInsertionAdapter<VoyageCalendarDay>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `VoyageCalendarDay` (`voyageDay_primaryKey`,`voyageDay_id`,`voyageDay_day`,`voyageDay_date`,`voyageDay_port_id`,`voyageDay_eveningAttire`,`voyageDay_allAshore_time`,`voyageDay_allAboard_time`,`voyageDay_embarkationDay`,`voyageDay_debarkationDay`,`voyageDay_portDay`,`voyageDay_seaDay`,`voyageDay_weather_description`,`voyageDay_weather_sunrise_time`,`voyageDay_weather_sunset_time`,`voyageDay_weather_high_temperature_fahrenheit`,`voyageDay_weather_high_temperature_celsius`,`voyageDay_weather_low_temperature_fahrenheit`,`voyageDay_weather_low_temperature_celsius`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, VoyageCalendarDay voyageCalendarDay) {
                supportSQLiteStatement.bindLong(1, voyageCalendarDay.getPrimaryKey());
                if (voyageCalendarDay.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, voyageCalendarDay.getId());
                }
                if (voyageCalendarDay.getDay() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, voyageCalendarDay.getDay());
                }
                if (voyageCalendarDay.getDateStr() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, voyageCalendarDay.getDateStr());
                }
                if (voyageCalendarDay.getPortId() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, voyageCalendarDay.getPortId());
                }
                if (voyageCalendarDay.getEveningAttire() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, voyageCalendarDay.getEveningAttire());
                }
                if (voyageCalendarDay.getAllAshoreTimeStr() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, voyageCalendarDay.getAllAshoreTimeStr());
                }
                if (voyageCalendarDay.getAllAboardTimeStr() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, voyageCalendarDay.getAllAboardTimeStr());
                }
                supportSQLiteStatement.bindLong(9, voyageCalendarDay.isEmbarkationDay() ? 1L : 0L);
                supportSQLiteStatement.bindLong(10, voyageCalendarDay.isDebarkationDay() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, voyageCalendarDay.isPortDay() ? 1L : 0L);
                supportSQLiteStatement.bindLong(12, voyageCalendarDay.isSeaDay() ? 1L : 0L);
                Weather weather = voyageCalendarDay.getWeather();
                if (weather != null) {
                    if (weather.getDescription() == null) {
                        supportSQLiteStatement.bindNull(13);
                    } else {
                        supportSQLiteStatement.bindString(13, weather.getDescription());
                    }
                    if (weather.getSunriseTimeStr() == null) {
                        supportSQLiteStatement.bindNull(14);
                    } else {
                        supportSQLiteStatement.bindString(14, weather.getSunriseTimeStr());
                    }
                    if (weather.getSunsetTimeStr() == null) {
                        supportSQLiteStatement.bindNull(15);
                    } else {
                        supportSQLiteStatement.bindString(15, weather.getSunsetTimeStr());
                    }
                    Weather.Temperature highTemperature = weather.getHighTemperature();
                    if (highTemperature != null) {
                        supportSQLiteStatement.bindLong(16, highTemperature.getFahrenheit());
                        supportSQLiteStatement.bindLong(17, highTemperature.getCelsius());
                    } else {
                        supportSQLiteStatement.bindNull(16);
                        supportSQLiteStatement.bindNull(17);
                    }
                    Weather.Temperature lowTemperature = weather.getLowTemperature();
                    if (lowTemperature != null) {
                        supportSQLiteStatement.bindLong(18, lowTemperature.getFahrenheit());
                        supportSQLiteStatement.bindLong(19, lowTemperature.getCelsius());
                        return;
                    } else {
                        supportSQLiteStatement.bindNull(18);
                        supportSQLiteStatement.bindNull(19);
                        return;
                    }
                }
                supportSQLiteStatement.bindNull(13);
                supportSQLiteStatement.bindNull(14);
                supportSQLiteStatement.bindNull(15);
                supportSQLiteStatement.bindNull(16);
                supportSQLiteStatement.bindNull(17);
                supportSQLiteStatement.bindNull(18);
                supportSQLiteStatement.bindNull(19);
            }
        };
        this.__insertionAdapterOfPort = new EntityInsertionAdapter<Port>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Port` (`port_primaryKey`,`port_id`,`port_name`,`port_mapAvailable`,`port_mapType`,`port_hero_image_id`,`port_hero_image_url`,`port_thumbnail_image_id`,`port_thumbnail_image_url`,`port_map_image_id`,`port_map_image_url`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Port port) {
                supportSQLiteStatement.bindLong(1, port.getPrimaryKey());
                if (port.getId() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, port.getId());
                }
                if (port.getName() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, port.getName());
                }
                supportSQLiteStatement.bindLong(4, port.isMapAvailable() ? 1L : 0L);
                if (port.getMapType() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, port.getMapType());
                }
                Port.Images images = port.getImages();
                if (images != null) {
                    ImageAsset hero = images.getHero();
                    if (hero != null) {
                        if (hero.getId() == null) {
                            supportSQLiteStatement.bindNull(6);
                        } else {
                            supportSQLiteStatement.bindString(6, hero.getId());
                        }
                        if (hero.getUrl() == null) {
                            supportSQLiteStatement.bindNull(7);
                        } else {
                            supportSQLiteStatement.bindString(7, hero.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(6);
                        supportSQLiteStatement.bindNull(7);
                    }
                    ImageAsset thumbnail = images.getThumbnail();
                    if (thumbnail != null) {
                        if (thumbnail.getId() == null) {
                            supportSQLiteStatement.bindNull(8);
                        } else {
                            supportSQLiteStatement.bindString(8, thumbnail.getId());
                        }
                        if (thumbnail.getUrl() == null) {
                            supportSQLiteStatement.bindNull(9);
                        } else {
                            supportSQLiteStatement.bindString(9, thumbnail.getUrl());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(8);
                        supportSQLiteStatement.bindNull(9);
                    }
                    ImageAsset map = images.getMap();
                    if (map != null) {
                        if (map.getId() == null) {
                            supportSQLiteStatement.bindNull(10);
                        } else {
                            supportSQLiteStatement.bindString(10, map.getId());
                        }
                        if (map.getUrl() == null) {
                            supportSQLiteStatement.bindNull(11);
                            return;
                        } else {
                            supportSQLiteStatement.bindString(11, map.getUrl());
                            return;
                        }
                    }
                    supportSQLiteStatement.bindNull(10);
                    supportSQLiteStatement.bindNull(11);
                    return;
                }
                supportSQLiteStatement.bindNull(6);
                supportSQLiteStatement.bindNull(7);
                supportSQLiteStatement.bindNull(8);
                supportSQLiteStatement.bindNull(9);
                supportSQLiteStatement.bindNull(10);
                supportSQLiteStatement.bindNull(11);
            }
        };
        this.__insertionAdapterOfArticle = new EntityInsertionAdapter<Article>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Article` (`room_auto_generated_key`,`article_id`,`article_type`,`article_title`,`article_contents`,`article_hero_image_id`,`article_hero_image_url`,`article_thumbnail_image_id`,`article_thumbnail_image_url`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Article entity) {
                statement.bindLong(1, entity.getRoomAutoGeneratedKey());
                if (entity.getId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getId());
                }
                if (entity.getType() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getType());
                }
                if (entity.getTitle() == null) {
                    statement.bindNull(4);
                } else {
                    statement.bindString(4, entity.getTitle());
                }
                if (entity.getContents() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getContents());
                }
                Article.Images images = entity.getImages();
                if (images != null) {
                    ImageAsset hero = images.getHero();
                    if (hero != null) {
                        if (hero.getId() == null) {
                            statement.bindNull(6);
                        } else {
                            statement.bindString(6, hero.getId());
                        }
                        if (hero.getUrl() == null) {
                            statement.bindNull(7);
                        } else {
                            statement.bindString(7, hero.getUrl());
                        }
                    } else {
                        statement.bindNull(6);
                        statement.bindNull(7);
                    }
                    ImageAsset thumbnail = images.getThumbnail();
                    if (thumbnail != null) {
                        if (thumbnail.getId() == null) {
                            statement.bindNull(8);
                        } else {
                            statement.bindString(8, thumbnail.getId());
                        }
                        if (thumbnail.getUrl() == null) {
                            statement.bindNull(9);
                            return;
                        } else {
                            statement.bindString(9, thumbnail.getUrl());
                            return;
                        }
                    }
                    statement.bindNull(8);
                    statement.bindNull(9);
                    return;
                }
                statement.bindNull(6);
                statement.bindNull(7);
                statement.bindNull(8);
                statement.bindNull(9);
            }
        };
        this.__insertionAdapterOfDestinationInfoTopic = new EntityInsertionAdapter<DestinationInfoTopic>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `DestinationInfoTopic` (`room_auto_generated_key`,`voyageDay_id`,`destinationInfoTopic_article_id`,`destinationInfoTopic_sortOrder`) VALUES (nullif(?, 0),?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final DestinationInfoTopic entity) {
                statement.bindLong(1, entity.getRoomAutoGeneratedKey());
                if (entity.getVoyageDayId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getVoyageDayId());
                }
                if (entity.getArticleId() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getArticleId());
                }
                statement.bindLong(4, entity.getSortOrder());
            }
        };
        this.__insertionAdapterOfSpotlightTopic = new EntityInsertionAdapter<SpotlightTopic>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `SpotlightTopic` (`spotlightTopic_primaryKey`,`spotlightTopic_id`,`spotlightTopic_element`,`spotlightTopic_sort_order`,`voyageDay_id`,`voyageDay_date`) VALUES (nullif(?, 0),?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final SpotlightTopic entity) {
                statement.bindLong(1, entity.getPrimaryKey());
                if (entity.getId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getId());
                }
                if (entity.getElement() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getElement());
                }
                statement.bindLong(4, entity.getSortOrder());
                if (entity.getVoyageDayId() == null) {
                    statement.bindNull(5);
                } else {
                    statement.bindString(5, entity.getVoyageDayId());
                }
                if (entity.getVoyageDayDateStr() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindString(6, entity.getVoyageDayDateStr());
                }
            }
        };
        this.__insertionAdapterOfPortTipsTopic = new EntityInsertionAdapter<PortTipsTopic>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `PortTipsTopic` (`room_auto_generated_key`,`voyageDay_id`,`portTipsTopic_article_id`,`portTipsTopic_sortOrder`) VALUES (nullif(?, 0),?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final PortTipsTopic entity) {
                statement.bindLong(1, entity.getRoomAutoGeneratedKey());
                if (entity.getVoyageDayId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getVoyageDayId());
                }
                if (entity.getArticleId() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getArticleId());
                }
                statement.bindLong(4, entity.getSortOrder());
            }
        };
        this.__insertionAdapterOfHelpCenterTopic = new EntityInsertionAdapter<HelpCenterTopic>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `HelpCenterTopic` (`room_auto_generated_key`,`helpCenterTopic_article_id`,`helpCenterTopic_sort_order`) VALUES (nullif(?, 0),?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final HelpCenterTopic entity) {
                statement.bindLong(1, entity.getRoomAutoGeneratedKey());
                if (entity.getArticleId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getArticleId());
                }
                statement.bindLong(3, entity.getSortOrder());
            }
        };
        this.__insertionAdapterOfShipTipsTopic = new EntityInsertionAdapter<ShipTipsTopic>(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `ShipTipsTopic` (`room_auto_generated_key`,`shipTipsTopic_article_id`,`shipTipsTopic_sortOrder`) VALUES (nullif(?, 0),?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final ShipTipsTopic entity) {
                statement.bindLong(1, entity.getRoomAutoGeneratedKey());
                if (entity.getArticleId() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getArticleId());
                }
                statement.bindLong(3, entity.getSortOrder());
            }
        };
        this.__preparedStmtOfDeleteShipDecks = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ShipDeck";
            }
        };
        this.__preparedStmtOfDeleteVoyageDays = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM VoyageCalendarDay";
            }
        };
        this.__preparedStmtOfDeletePorts = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Port";
            }
        };
        this.__preparedStmtOfDeleteArticles = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Article";
            }
        };
        this.__preparedStmtOfDeleteDestinationInfoTopics = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM DestinationInfoTopic";
            }
        };
        this.__preparedStmtOfDeleteSpotlightTopics = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM SpotlightTopic";
            }
        };
        this.__preparedStmtOfDeletePortTipsTopics = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM PortTipsTopic";
            }
        };
        this.__preparedStmtOfDeleteHelpCenterTopics = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM HelpCenterTopic";
            }
        };
        this.__preparedStmtOfDeleteShipTipsTopics = new SharedSQLiteStatement(__db) { // from class: com.go.disney.disneycruise.onboard.content.data.local.ContentDao_Impl.18
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ShipTipsTopic";
            }
        };
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertShipDecks(final List<ShipDeck> shipDecks) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfShipDeck.insert(shipDecks);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertVoyageDays(final List<VoyageCalendarDay> voyageCalendarDays) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfVoyageCalendarDay.insert(voyageCalendarDays);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertPorts(final List<Port> ports) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPort.insert(ports);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertArticles(final List<Article> articles) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfArticle.insert(articles);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertDestinationInfoTopics(final List<DestinationInfoTopic> destinationInfoTopics) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDestinationInfoTopic.insert(destinationInfoTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertSpotlightTopics(final List<SpotlightTopic> spotlightTopics) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfSpotlightTopic.insert(spotlightTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertPortTipsTopics(final List<PortTipsTopic> portTipsTopics) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPortTipsTopic.insert(portTipsTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertHelpCenterTopics(final List<HelpCenterTopic> helpCenterTopics) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfHelpCenterTopic.insert(helpCenterTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void insertShipTipsTopics(final List<ShipTipsTopic> shipTipsTopics) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfShipTipsTopic.insert(shipTipsTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void update(final ContentTmp contentTmp) {
        this.__db.beginTransaction();
        try {
            super.update(contentTmp);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updateShipDecks(final List<ShipDeck> shipDecks) {
        this.__db.beginTransaction();
        try {
            super.updateShipDecks(shipDecks);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updateVoyageDays(final List<VoyageCalendarDay> voyageCalendarDays) {
        this.__db.beginTransaction();
        try {
            super.updateVoyageDays(voyageCalendarDays);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updatePorts(final List<Port> ports) {
        this.__db.beginTransaction();
        try {
            super.updatePorts(ports);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updateArticles(final List<Article> articles) {
        this.__db.beginTransaction();
        try {
            super.updateArticles(articles);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updateHelpCenterTopics(final List<String> helpCenterTopics) {
        this.__db.beginTransaction();
        try {
            super.updateHelpCenterTopics(helpCenterTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    public void updateShipTipsTopics(final List<String> shipTipsTopics) {
        this.__db.beginTransaction();
        try {
            super.updateShipTipsTopics(shipTipsTopics);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteShipDecks() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteShipDecks.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteShipDecks.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteShipDecks.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteVoyageDays() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteVoyageDays.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteVoyageDays.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteVoyageDays.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deletePorts() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeletePorts.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeletePorts.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeletePorts.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteArticles() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteArticles.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteArticles.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteArticles.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteDestinationInfoTopics() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteDestinationInfoTopics.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteDestinationInfoTopics.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteDestinationInfoTopics.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteSpotlightTopics() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteSpotlightTopics.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteSpotlightTopics.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteSpotlightTopics.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deletePortTipsTopics() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeletePortTipsTopics.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeletePortTipsTopics.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeletePortTipsTopics.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteHelpCenterTopics() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteHelpCenterTopics.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteHelpCenterTopics.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteHelpCenterTopics.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.data.local.ContentDao
    void deleteShipTipsTopics() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteShipTipsTopics.acquire();
        try {
            this.__db.beginTransaction();
            try {
                supportSQLiteStatementAcquire.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteShipTipsTopics.release(supportSQLiteStatementAcquire);
            } catch (Throwable th) {
                this.__db.endTransaction();
                throw th;
            }
        } catch (Throwable th2) {
            this.__preparedStmtOfDeleteShipTipsTopics.release(supportSQLiteStatementAcquire);
            throw th2;
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
