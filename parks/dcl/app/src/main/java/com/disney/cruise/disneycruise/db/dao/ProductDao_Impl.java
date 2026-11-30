package com.disney.cruise.disneycruise.db.dao;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.disney.cruise.disneycruise.db.entities.ContentImage;
import com.disney.cruise.disneycruise.db.entities.HeroImage;
import com.disney.cruise.disneycruise.db.entities.Thumbnail;
import com.disney.cruise.disneycruise.model.Product;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ProductDao_Impl implements ProductDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Product> __deletionAdapterOfProduct;
    private final EntityInsertionAdapter<Product> __insertionAdapterOfProduct;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final EntityDeletionOrUpdateAdapter<Product> __updateAdapterOfProduct;

    public ProductDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfProduct = new EntityInsertionAdapter<Product>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ProductDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `Product` (`product_id`,`product_description`,`product_name`,`product_thumbnail_url`,`product_hero_image_url`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final Product entity) {
                statement.bindString(1, entity.getId());
                if (entity.getDescription() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getDescription());
                }
                if (entity.getName() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getName());
                }
                ContentImage images = entity.getImages();
                if (images != null) {
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero != null) {
                        if (hero.getUrl() == null) {
                            statement.bindNull(5);
                            return;
                        } else {
                            statement.bindString(5, hero.getUrl());
                            return;
                        }
                    }
                    statement.bindNull(5);
                    return;
                }
                statement.bindNull(4);
                statement.bindNull(5);
            }
        };
        this.__deletionAdapterOfProduct = new EntityDeletionOrUpdateAdapter<Product>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ProductDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `Product` WHERE `product_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Product entity) {
                statement.bindString(1, entity.getId());
            }
        };
        this.__updateAdapterOfProduct = new EntityDeletionOrUpdateAdapter<Product>(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ProductDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `Product` SET `product_id` = ?,`product_description` = ?,`product_name` = ?,`product_thumbnail_url` = ?,`product_hero_image_url` = ? WHERE `product_id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final Product entity) {
                statement.bindString(1, entity.getId());
                if (entity.getDescription() == null) {
                    statement.bindNull(2);
                } else {
                    statement.bindString(2, entity.getDescription());
                }
                if (entity.getName() == null) {
                    statement.bindNull(3);
                } else {
                    statement.bindString(3, entity.getName());
                }
                ContentImage images = entity.getImages();
                if (images != null) {
                    Thumbnail thumbnail = images.getThumbnail();
                    if (thumbnail == null || thumbnail.getUrl() == null) {
                        statement.bindNull(4);
                    } else {
                        statement.bindString(4, thumbnail.getUrl());
                    }
                    HeroImage hero = images.getHero();
                    if (hero == null || hero.getUrl() == null) {
                        statement.bindNull(5);
                    } else {
                        statement.bindString(5, hero.getUrl());
                    }
                } else {
                    statement.bindNull(4);
                    statement.bindNull(5);
                }
                statement.bindString(6, entity.getId());
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.disney.cruise.disneycruise.db.dao.ProductDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "Delete from Product";
            }
        };
    }

    @Override // com.go.disney.disneycruise.db.dao.BaseDao
    public void insertAll(final List<Product> p0) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfProduct.insert(p0);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
