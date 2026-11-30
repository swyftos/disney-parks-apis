package wn;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.AvatarEntries;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import qm.c;
import qm.d;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public class a {
    private static final String AVATAR_ID_TOKEN = ";entityType=Avatar";
    private static final String SELECT_ALL_AVATARS = "SELECT * FROM Avatars  ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_ID = "SELECT * FROM Avatars WHERE Avatars.avatarId = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_ID_AND_MEDIA_KEY = "SELECT * FROM Avatars WHERE Avatars.avatarId = ? and Avatars.mediaKey = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_AVATAR_BY_MEDIA_KEY = "SELECT * FROM Avatars WHERE Avatars.mediaKey = ? ORDER BY Avatars.avatarId ASC";
    private static final String SELECT_FROM_AVATARS = "SELECT * FROM Avatars ";
    private pm.a databaseHelper;

    @Inject
    public a(pm.a aVar) {
        this.databaseHelper = aVar;
    }

    private Avatar e(Cursor cursor, Map<String, MobileThumbnailUrl> map) {
        d.c cVar = d.p.AVATARS;
        String string = cursor.getString(cursor.getColumnIndex(cVar.COLUMN_AVATAR_ID.a()));
        String string2 = cursor.getString(cursor.getColumnIndex(cVar.COLUMN_MEDIA_KEY.a()));
        String string3 = cursor.getString(cursor.getColumnIndex(cVar.COLUMN_AVATAR_NAME.a()));
        map.put(string2, new MobileThumbnailUrl(cursor.getString(cursor.getColumnIndex(cVar.COLUMN_URL.a())), string2, null));
        return new Avatar(string, string3, map);
    }

    private String f(String str) {
        if (str.contains(AVATAR_ID_TOKEN)) {
            return str;
        }
        return str + AVATAR_ID_TOKEN;
    }

    public AvatarEntries a() {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(SELECT_ALL_AVATARS, null) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_ALL_AVATARS, (String[]) null);
        if (cursorRawQuery == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            while (cursorRawQuery.moveToNext()) {
                Avatar avatarE = e(cursorRawQuery, q1.t());
                if (map.containsKey(avatarE.getId())) {
                    ((Avatar) map.get(avatarE.getId())).getMedia().putAll(avatarE.getMedia());
                } else {
                    map.put(avatarE.getId(), avatarE);
                }
            }
            return new AvatarEntries(n1.j(map.values()));
        } finally {
            if (!cursorRawQuery.isClosed()) {
                cursorRawQuery.close();
            }
        }
    }

    public AvatarEntries b(Avatar.AvatarMedia avatarMedia) {
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {avatarMedia.getKey()};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(SELECT_AVATAR_BY_MEDIA_KEY, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_MEDIA_KEY, strArr);
        ArrayList arrayListI = n1.i();
        if (cursorRawQuery == null) {
            return null;
        }
        while (cursorRawQuery.moveToNext()) {
            try {
                arrayListI.add(e(cursorRawQuery, q1.t()));
            } catch (Throwable th) {
                if (!cursorRawQuery.isClosed()) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        }
        AvatarEntries avatarEntries = new AvatarEntries(arrayListI);
        if (!cursorRawQuery.isClosed()) {
            cursorRawQuery.close();
        }
        return avatarEntries;
    }

    public Avatar c(String str) {
        String strF = f(str);
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {strF};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(SELECT_AVATAR_BY_ID, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_ID, strArr);
        Avatar avatarE = null;
        if (cursorRawQuery != null) {
            HashMap mapT = q1.t();
            while (cursorRawQuery.moveToNext()) {
                avatarE = e(cursorRawQuery, mapT);
            }
            cursorRawQuery.close();
        }
        return avatarE;
    }

    public Avatar d(String str, Avatar.AvatarMedia avatarMedia) {
        String strF = f(str);
        SQLiteDatabase readableDatabase = this.databaseHelper.getReadableDatabase();
        String[] strArr = {strF, avatarMedia.getKey()};
        Cursor cursorRawQuery = readableDatabase == null ? readableDatabase.rawQuery(SELECT_AVATAR_BY_ID_AND_MEDIA_KEY, strArr) : SQLiteInstrumentation.rawQuery(readableDatabase, SELECT_AVATAR_BY_ID_AND_MEDIA_KEY, strArr);
        Avatar avatarE = null;
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                avatarE = e(cursorRawQuery, q1.t());
            }
            cursorRawQuery.close();
        }
        return avatarE;
    }

    public int g(List<Avatar> list) {
        SQLiteDatabase writableDatabase = this.databaseHelper.getWritableDatabase();
        int i = 0;
        if (list != null) {
            for (Avatar avatar : list) {
                ContentValues contentValues = new ContentValues();
                d.c cVar = d.p.AVATARS;
                contentValues.put(cVar.COLUMN_AVATAR_ID.a(), avatar.getId());
                contentValues.put(cVar.COLUMN_AVATAR_NAME.a(), avatar.getName());
                Map<String, MobileThumbnailUrl> media = avatar.getMedia();
                if (media != null) {
                    for (Map.Entry<String, MobileThumbnailUrl> entry : media.entrySet()) {
                        MobileThumbnailUrl value = entry.getValue();
                        String key = entry.getKey();
                        if (value != null && key != null) {
                            d.c cVar2 = d.p.AVATARS;
                            contentValues.put(cVar2.COLUMN_MEDIA_KEY.a(), key);
                            contentValues.put(cVar2.COLUMN_URL.a(), value.getUrl());
                            if (Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.getKey().equals(key) || Avatar.AvatarMedia.CHARACTER_TRANSPARENT.getKey().equals(key)) {
                                String str = ((c) cVar2).name;
                                if ((writableDatabase == null ? writableDatabase.replace(str, null, contentValues) : SQLiteInstrumentation.replace(writableDatabase, str, (String) null, contentValues)) != -1) {
                                    i++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i;
    }
}
