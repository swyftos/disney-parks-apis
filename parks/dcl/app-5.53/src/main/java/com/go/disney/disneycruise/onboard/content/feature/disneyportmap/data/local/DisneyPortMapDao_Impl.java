package com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.go.disney.disneycruise.onboard.data.content.model.ImageAsset;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DisneyPortMapDao_Impl implements DisneyPortMapDao {
    private final RoomDatabase __db;

    public DisneyPortMapDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao
    public LiveData<String> getDisneyPortMapImageUrlLiveData(final String portId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Port.port_map_image_url FROM Port WHERE Port.port_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, portId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Port"}, false, new Callable<String>() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao_Impl.1
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                String string = null;
                Cursor cursorQuery = DBUtil.query(DisneyPortMapDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        string = cursorQuery.getString(0);
                    }
                    return string;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao
    public LiveData<String> getPortNameUrlLiveData(final String portId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT Port.port_name FROM Port WHERE Port.port_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, portId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Port"}, false, new Callable<String>() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao_Impl.2
            @Override // java.util.concurrent.Callable
            public String call() throws Exception {
                String string = null;
                Cursor cursorQuery = DBUtil.query(DisneyPortMapDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                        string = cursorQuery.getString(0);
                    }
                    return string;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao
    public LiveData<Port> getPortDataLiveData(final String portId) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM Port WHERE Port.port_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, portId);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Port"}, false, new Callable<Port>() { // from class: com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao_Impl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Port call() throws Exception {
                ImageAsset imageAsset;
                ImageAsset imageAsset2;
                ImageAsset imageAsset3;
                Port.Images images;
                Port port = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(DisneyPortMapDao_Impl.this.__db, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_primaryKey");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_id");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_name");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_mapAvailable");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_mapType");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_hero_image_id");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_hero_image_url");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_thumbnail_image_id");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_thumbnail_image_url");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_map_image_id");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "port_map_image_url");
                    if (cursorQuery.moveToFirst()) {
                        if (cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7) && cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9) && cursorQuery.isNull(columnIndexOrThrow10) && cursorQuery.isNull(columnIndexOrThrow11)) {
                            images = null;
                        } else {
                            if (cursorQuery.isNull(columnIndexOrThrow6) && cursorQuery.isNull(columnIndexOrThrow7)) {
                                imageAsset = null;
                            } else {
                                imageAsset = new ImageAsset();
                                imageAsset.setId(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                                imageAsset.setUrl(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow8) && cursorQuery.isNull(columnIndexOrThrow9)) {
                                imageAsset2 = null;
                            } else {
                                imageAsset2 = new ImageAsset();
                                imageAsset2.setId(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                                imageAsset2.setUrl(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                            }
                            if (cursorQuery.isNull(columnIndexOrThrow10) && cursorQuery.isNull(columnIndexOrThrow11)) {
                                imageAsset3 = null;
                            } else {
                                imageAsset3 = new ImageAsset();
                                imageAsset3.setId(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                                imageAsset3.setUrl(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                            }
                            images = new Port.Images();
                            images.setHero(imageAsset);
                            images.setThumbnail(imageAsset2);
                            images.setMap(imageAsset3);
                        }
                        Port port2 = new Port();
                        port2.setPrimaryKey(cursorQuery.getInt(columnIndexOrThrow));
                        port2.setId(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        port2.setName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        port2.setMapAvailable(cursorQuery.getInt(columnIndexOrThrow4) != 0);
                        if (!cursorQuery.isNull(columnIndexOrThrow5)) {
                            string = cursorQuery.getString(columnIndexOrThrow5);
                        }
                        port2.setMapType(string);
                        port2.setImages(images);
                        port = port2;
                    }
                    return port;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }
}
