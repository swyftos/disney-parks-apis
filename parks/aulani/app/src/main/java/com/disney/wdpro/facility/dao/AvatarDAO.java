package com.disney.wdpro.facility.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.disney.wdpro.database.DisneySqliteOpenHelper;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.AvatarEntries;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AvatarDAO {
    private static final String SELECT_ALL_AVATARS = "SELECT * FROM Avatars  ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_ID = "SELECT * FROM Avatars WHERE Avatars.avatarId = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_ID_AND_MEDIA_KEY = "SELECT * FROM Avatars WHERE Avatars.avatarId = ? and Avatars.mediaKey = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_MEDIA_KEY = "SELECT * FROM Avatars WHERE Avatars.mediaKey = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_FROM_AVATARS = "SELECT * FROM Avatars ";
    private DisneySqliteOpenHelper databaseHelper;

    @Inject
    public AvatarDAO(DisneySqliteOpenHelper disneySqliteOpenHelper) {
        this.databaseHelper = disneySqliteOpenHelper;
    }

    public int insertAvatars(List<Avatar> list) {
        SQLiteDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        int i = 0;
        if (list != null) {
            for (Avatar avatar : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(TableDefinition.Tables.AVATARS.COLUMN_AVATAR_ID.getColumnName(), avatar.getId());
                contentValues.put(TableDefinition.Tables.AVATARS.COLUMN_AVATAR_NAME.getColumnName(), avatar.getName());
                Map<String, MobileThumbnailUrl> media = avatar.getMedia();
                if (media != null) {
                    for (Map.Entry<String, MobileThumbnailUrl> entry : media.entrySet()) {
                        MobileThumbnailUrl value = entry.getValue();
                        String key = entry.getKey();
                        if (value != null && key != null) {
                            contentValues.put(TableDefinition.Tables.AVATARS.COLUMN_MEDIA_KEY.getColumnName(), key);
                            contentValues.put(TableDefinition.Tables.AVATARS.COLUMN_URL.getColumnName(), value.getUrl());
                            if (Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey().equals(key) || Avatar.AvatarMedia.CHARACTER_TRANSPARENT.getKey().equals(key)) {
                                String str = TableDefinition.Tables.AVATARS.name;
                                if ((!(writableDatabase instanceof SQLiteDatabase) ? writableDatabase.replace(str, null, contentValues) : SQLiteInstrumentation.replace(writableDatabase, str, (String) null, contentValues)) != -1) {
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
            DLog.d("Finished inserting %d avatars", Integer.valueOf(i));
        }
        return i;
    }

    public AvatarEntries getAllAvatars() {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        Cursor cursorRawQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.rawQuery(SELECT_ALL_AVATARS, null) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_ALL_AVATARS, (String[]) null);
        if (cursorRawQuery == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            while (cursorRawQuery.moveToNext()) {
                Avatar avatarFromCursor = getAvatarFromCursor(cursorRawQuery, Maps.newHashMap());
                if (map.containsKey(avatarFromCursor.getId())) {
                    ((Avatar) map.get(avatarFromCursor.getId())).getMedia().putAll(avatarFromCursor.getMedia());
                } else {
                    map.put(avatarFromCursor.getId(), avatarFromCursor);
                }
            }
            return new AvatarEntries(Lists.newArrayList(map.values()));
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public AvatarEntries getAllAvatarsByMedia(Avatar.AvatarMedia avatarMedia) {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {avatarMedia.getKey()};
        Cursor cursorRawQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.rawQuery(SELECT_AVATAR_BY_MEDIA_KEY, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_MEDIA_KEY, strArr);
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        if (cursorRawQuery == null) {
            return null;
        }
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayListNewArrayList.add(getAvatarFromCursor(cursorRawQuery, Maps.newHashMap()));
            } catch (Throwable th) {
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        AvatarEntries avatarEntries = new AvatarEntries(arrayListNewArrayList);
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return avatarEntries;
    }

    public Avatar getAvatarByIdAndMediaKey(String str, Avatar.AvatarMedia avatarMedia) {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {str, avatarMedia.getKey()};
        Cursor cursorRawQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.rawQuery(SELECT_AVATAR_BY_ID_AND_MEDIA_KEY, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_ID_AND_MEDIA_KEY, strArr);
        Avatar avatarFromCursor = null;
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                avatarFromCursor = getAvatarFromCursor(cursorRawQuery, Maps.newHashMap());
            }
            cursorRawQuery.close();
        }
        return avatarFromCursor;
    }

    public Avatar getAvatarById(String str) {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {str};
        Cursor cursorRawQuery = !(readableDatabase instanceof SQLiteDatabase) ? readableDatabase.rawQuery(SELECT_AVATAR_BY_ID, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_ID, strArr);
        Avatar avatarFromCursor = null;
        if (cursorRawQuery != null) {
            HashMap mapNewHashMap = Maps.newHashMap();
            while (cursorRawQuery.moveToNext()) {
                avatarFromCursor = getAvatarFromCursor(cursorRawQuery, mapNewHashMap);
            }
            cursorRawQuery.close();
        }
        return avatarFromCursor;
    }

    private Avatar getAvatarFromCursor(Cursor cursor, Map<String, MobileThumbnailUrl> map) {
        String string = cursor.getString(cursor.getColumnIndex(TableDefinition.Tables.AVATARS.COLUMN_AVATAR_ID.getColumnName()));
        String string2 = cursor.getString(cursor.getColumnIndex(TableDefinition.Tables.AVATARS.COLUMN_MEDIA_KEY.getColumnName()));
        String string3 = cursor.getString(cursor.getColumnIndex(TableDefinition.Tables.AVATARS.COLUMN_AVATAR_NAME.getColumnName()));
        map.put(string2, new MobileThumbnailUrl(cursor.getString(cursor.getColumnIndex(TableDefinition.Tables.AVATARS.COLUMN_URL.getColumnName())), string2, null));
        return new Avatar(string, string3, map);
    }
}
