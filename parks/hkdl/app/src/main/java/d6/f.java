package d6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f11933c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b6.b f11934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11935b;

    public f(b6.b bVar) {
        this.f11934a = bVar;
    }

    private static void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private Cursor c() {
        com.google.common.base.p.s(this.f11935b);
        return this.f11934a.getReadableDatabase().query(this.f11935b, f11933c, null, null, null, null, null);
    }

    private static String d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    public Map<String, e> b() throws b6.a {
        try {
            Cursor cursorC = c();
            try {
                HashMap map = new HashMap(cursorC.getCount());
                while (cursorC.moveToNext()) {
                    map.put((String) com.google.common.base.p.s(cursorC.getString(0)), new e(cursorC.getLong(1), cursorC.getLong(2)));
                }
                cursorC.close();
                return map;
            } catch (Throwable th) {
                if (cursorC != null) {
                    try {
                        cursorC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLException e7) {
            throw new b6.a(e7);
        }
    }

    public void e(long j6) throws b6.a {
        try {
            String hexString = Long.toHexString(j6);
            this.f11935b = d(hexString);
            if (b6.d.b(this.f11934a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f11934a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    b6.d.d(writableDatabase, 2, hexString, 1);
                    a(writableDatabase, this.f11935b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f11935b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e7) {
            throw new b6.a(e7);
        }
    }

    public void f(String str) throws b6.a {
        com.google.common.base.p.s(this.f11935b);
        try {
            this.f11934a.getWritableDatabase().delete(this.f11935b, "name = ?", new String[]{str});
        } catch (SQLException e7) {
            throw new b6.a(e7);
        }
    }

    public void g(Set<String> set) throws b6.a {
        com.google.common.base.p.s(this.f11935b);
        try {
            SQLiteDatabase writableDatabase = this.f11934a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f11935b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e7) {
            throw new b6.a(e7);
        }
    }

    public void h(String str, long j6, long j7) throws b6.a {
        com.google.common.base.p.s(this.f11935b);
        try {
            SQLiteDatabase writableDatabase = this.f11934a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j6));
            contentValues.put("last_touch_timestamp", Long.valueOf(j7));
            writableDatabase.replaceOrThrow(this.f11935b, null, contentValues);
        } catch (SQLException e7) {
            throw new b6.a(e7);
        }
    }
}
