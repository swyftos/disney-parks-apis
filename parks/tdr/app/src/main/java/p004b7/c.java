package p004b7;

import a7.a;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class c extends SQLiteOpenHelper {
    private static final String a = a.class.getSimpleName();

    public c(Context context) {
        super(context, "alv2_key_db.db", (SQLiteDatabase.CursorFactory) null, 16);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onUpgrade(sQLiteDatabase, 0, 1);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:26:0x010b A[LOOP:0: B:24:0x0105->B:26:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0118 A[ORIG_RETURN, RETURN] */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        String str;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        if (i != 0) {
            if (i < 12) {
                sQLiteDatabase2.execSQL("alter table alv2_key add column room2_1 INTEGER default 0");
                sQLiteDatabase2.execSQL("alter table alv2_key add column room2_2 INTEGER default 0");
                sQLiteDatabase2.execSQL("alter table alv2_key add column room2_3 INTEGER default 0");
                sQLiteDatabase2.execSQL("alter table alv2_key add column room2_4 INTEGER default 0");
                sQLiteDatabase2.execSQL("alter table alv2_key add column room2_5 INTEGER default 0");
                Cursor cursorQuery = sQLiteDatabase2.query("alv2_key", new String[]{"_id"}, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                    Cursor cursorQuery2 = sQLiteDatabase.query("room2", new String[]{"alv2_key_id", "room"}, "alv2_Key_id=?", new String[]{String.valueOf(j)}, null, null, null);
                    long[] jArr = new long[5];
                    int i3 = 0;
                    while (cursorQuery2.moveToNext()) {
                        if (i3 < 5) {
                            jArr[i3] = cursorQuery2.getLong(cursorQuery2.getColumnIndex("room"));
                            i3++;
                        }
                    }
                    sQLiteDatabase.execSQL(String.format(Locale.US, "update alv2_key set room2_1=?, room2_2=?, room2_3=?, room2_4=?, room2_5=? where %s=?", "_id"), new String[]{String.valueOf(jArr[0]), String.valueOf(jArr[1]), String.valueOf(jArr[2]), String.valueOf(jArr[3]), String.valueOf(jArr[4]), String.valueOf(j)});
                    cursorQuery2.close();
                }
                sQLiteDatabase2 = sQLiteDatabase;
                cursorQuery.close();
                str = "drop table room2";
            }
            if (i < 14) {
                sQLiteDatabase2.execSQL(String.format("create table aes_key (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,mac TEXT,key BLOB,co INTEGER,created INTEGER"));
                sQLiteDatabase2.execSQL("create index mac_index on aes_key (mac)");
            }
            if (i < 16) {
                sQLiteDatabase2.execSQL(String.format("create table key_encryption_key (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,key BLOB,initialVector BLOB"));
                for (b bVar : b.q(sQLiteDatabase2)) {
                    bVar.e(sQLiteDatabase2);
                    bVar.x(sQLiteDatabase2);
                }
            }
        }
        str = String.format("create table alv2_key (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,basic BLOB,ext1  BLOB,ext2  BLOB,free  BLOB,pos   BLOB,room INTEGER,room2_1 INTEGER,room2_2 INTEGER,room2_3 INTEGER,room2_4 INTEGER,room2_5 INTEGER,ci INTEGER,co INTEGER,tz INTEGER,key_name TEXT,created INTEGER");
        sQLiteDatabase2.execSQL(str);
        if (i < 14) {
            sQLiteDatabase2.execSQL(String.format("create table aes_key (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,mac TEXT,key BLOB,co INTEGER,created INTEGER"));
            sQLiteDatabase2.execSQL("create index mac_index on aes_key (mac)");
        }
        if (i < 16) {
            sQLiteDatabase2.execSQL(String.format("create table key_encryption_key (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,key BLOB,initialVector BLOB"));
            while (r1.hasNext()) {
                bVar.e(sQLiteDatabase2);
                bVar.x(sQLiteDatabase2);
            }
        }
    }
}
