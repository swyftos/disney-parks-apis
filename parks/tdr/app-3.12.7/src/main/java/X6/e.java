package X6;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class e extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SQLiteDatabase f13194a;

    public e(Context context) {
        super(context, "log_db.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public SQLiteDatabase a() {
        return this.f13194a;
    }

    public void c() {
        this.f13194a = getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public void close() {
        SQLiteDatabase sQLiteDatabase = this.f13194a;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
            this.f13194a = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onUpgrade(sQLiteDatabase, 0, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        try {
            sQLiteDatabase.execSQL("drop table audit_log");
        } catch (Exception unused) {
        }
        sQLiteDatabase.execSQL(String.format("create table audit_log (%s)", "_id INTEGER PRIMARY KEY AUTOINCREMENT,date INTEGER,room_type INTEGER(1),battery INTEGER(1),ng_count INTEGER(1),dead_status INTEGER(1),room INTEGER,error INTEGER(1)"));
    }
}
