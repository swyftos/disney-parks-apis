package com.disney.cruise.disneycruise.db.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.converters.CtaTypeConverter;
import com.disney.cruise.disneycruise.db.entities.HeroImage;
import com.disney.cruise.disneycruise.db.entities.Icon;
import com.disney.cruise.disneycruise.db.entities.IconContentImage;
import com.disney.cruise.disneycruise.db.entities.Thumbnail;
import com.disney.cruise.disneycruise.model.Venue;
import com.go.disney.disneycruise.db.converters.DBConverters;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class VenueDao_Impl implements VenueDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Venue> __deletionAdapterOfVenue;
    private final EntityInsertionAdapter<Venue> __insertionAdapterOfVenue;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Venue> __updateAdapterOfVenue;

    public VenueDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfVenue = new EntityInsertionAdapter<Venue>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VenueDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Venue` (`venueId`,`venueName`,`venueDescription`,`venueType`,`area`,`onShip`,`mainDining`,`roomService`,`venueCategories`,`ctas`,`venueicon_id`,`venueicon_title`,`venueicon_hex_code`,`venuethumbnail_url`,`venuehero_image_url`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Venue venue) {
                supportSQLiteStatement.bindString(1, venue.getId());
                if (venue.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, venue.getName());
                }
                if (venue.getDescription() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, venue.getDescription());
                }
                if (venue.getType() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, venue.getType());
                }
                if (venue.getArea() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, venue.getArea());
                }
                supportSQLiteStatement.bindLong(6, venue.isOnShip() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, venue.isMainDining() ? 1L : 0L);
                supportSQLiteStatement.bindLong(8, venue.isRoomService() ? 1L : 0L);
                String strStringListToString = DBConverters.stringListToString(venue.getCategories());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, strStringListToString);
                }
                supportSQLiteStatement.bindString(10, CtaTypeConverter.ctaListToString(venue.getCtas()));
                IconContentImage images = venue.getImages();
                if (images != null) {
                    Icon icon = images.getIcon();
                    if (icon != null) {
                        if (icon.getId() == null) {
                            supportSQLiteStatement.bindNull(11);
                        } else {
                            supportSQLiteStatement.bindString(11, icon.getId());
                        }
                        if (icon.getTitle() == null) {
                            supportSQLiteStatement.bindNull(12);
                        } else {
                            supportSQLiteStatement.bindString(12, icon.getTitle());
                        }
                        if (icon.getHexCharacter() == null) {
                            supportSQLiteStatement.bindNull(13);
                        } else {
                            supportSQLiteStatement.bindString(13, icon.getHexCharacter());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(11);
                        supportSQLiteStatement.bindNull(12);
                        supportSQLiteStatement.bindNull(13);
                    }
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        supportSQLiteStatement.bindNull(14);
                    } else {
                        supportSQLiteStatement.bindString(14, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero != null) {
                        if (hero.getUrl() == null) {
                            supportSQLiteStatement.bindNull(15);
                            return;
                        } else {
                            supportSQLiteStatement.bindString(15, hero.getUrl());
                            return;
                        }
                    }
                    supportSQLiteStatement.bindNull(15);
                    return;
                }
                supportSQLiteStatement.bindNull(11);
                supportSQLiteStatement.bindNull(12);
                supportSQLiteStatement.bindNull(13);
                supportSQLiteStatement.bindNull(14);
                supportSQLiteStatement.bindNull(15);
            }
        };
        this.__deletionAdapterOfVenue = new EntityDeletionOrUpdateAdapter<Venue>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VenueDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Venue` WHERE `venueId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Venue entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfVenue = new EntityDeletionOrUpdateAdapter<Venue>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VenueDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Venue` SET `venueId` = ?,`venueName` = ?,`venueDescription` = ?,`venueType` = ?,`area` = ?,`onShip` = ?,`mainDining` = ?,`roomService` = ?,`venueCategories` = ?,`ctas` = ?,`venueicon_id` = ?,`venueicon_title` = ?,`venueicon_hex_code` = ?,`venuethumbnail_url` = ?,`venuehero_image_url` = ? WHERE `venueId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Venue venue) {
                supportSQLiteStatement.bindString(1, venue.getId());
                if (venue.getName() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, venue.getName());
                }
                if (venue.getDescription() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, venue.getDescription());
                }
                if (venue.getType() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, venue.getType());
                }
                if (venue.getArea() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, venue.getArea());
                }
                supportSQLiteStatement.bindLong(6, venue.isOnShip() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, venue.isMainDining() ? 1L : 0L);
                supportSQLiteStatement.bindLong(8, venue.isRoomService() ? 1L : 0L);
                String strStringListToString = DBConverters.stringListToString(venue.getCategories());
                if (strStringListToString == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, strStringListToString);
                }
                supportSQLiteStatement.bindString(10, CtaTypeConverter.ctaListToString(venue.getCtas()));
                IconContentImage images = venue.getImages();
                if (images != null) {
                    Icon icon = images.getIcon();
                    if (icon != null) {
                        if (icon.getId() == null) {
                            supportSQLiteStatement.bindNull(11);
                        } else {
                            supportSQLiteStatement.bindString(11, icon.getId());
                        }
                        if (icon.getTitle() == null) {
                            supportSQLiteStatement.bindNull(12);
                        } else {
                            supportSQLiteStatement.bindString(12, icon.getTitle());
                        }
                        if (icon.getHexCharacter() == null) {
                            supportSQLiteStatement.bindNull(13);
                        } else {
                            supportSQLiteStatement.bindString(13, icon.getHexCharacter());
                        }
                    } else {
                        supportSQLiteStatement.bindNull(11);
                        supportSQLiteStatement.bindNull(12);
                        supportSQLiteStatement.bindNull(13);
                    }
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        supportSQLiteStatement.bindNull(14);
                    } else {
                        supportSQLiteStatement.bindString(14, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero == null || hero.getUrl() == null) {
                        supportSQLiteStatement.bindNull(15);
                    } else {
                        supportSQLiteStatement.bindString(15, hero.getUrl());
                    }
                } else {
                    supportSQLiteStatement.bindNull(11);
                    supportSQLiteStatement.bindNull(12);
                    supportSQLiteStatement.bindNull(13);
                    supportSQLiteStatement.bindNull(14);
                    supportSQLiteStatement.bindNull(15);
                }
                supportSQLiteStatement.bindString(16, venue.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.VenueDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Venue";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Venue> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfVenue.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
