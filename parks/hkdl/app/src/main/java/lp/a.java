package lp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Iterator;
import java.util.Locale;
import mp.c;
import mp.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public final class a extends SQLiteOpenHelper {
    private static final so.a DEFAULT_LOCALE = new so.a("en", "us");
    private static a mInstance;
    private so.a locale;

    private a(Context context, so.a aVar) {
        super(context, a(aVar), (SQLiteDatabase.CursorFactory) null, d.DATABASE.version);
        mInstance = this;
        this.locale = aVar;
    }

    private static String a(so.a aVar) {
        return String.format(Locale.US, "facilities_%s_%s.db", aVar, Integer.valueOf(d.DATABASE.version));
    }

    public static synchronized a b(Context context, so.a aVar) {
        try {
            a aVar2 = mInstance;
            if (aVar2 == null) {
                mInstance = new a(context, aVar);
            } else if (!aVar2.locale.equals(aVar)) {
                mInstance.close();
                mInstance = new a(context, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase readableDatabase = super.getReadableDatabase();
        readableDatabase.enableWriteAheadLogging();
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase = super.getWritableDatabase();
        writableDatabase.enableWriteAheadLogging();
        return writableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Iterator<c> it = d.p.a().iterator();
        while (it.hasNext()) {
            String strE = it.next().e();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(strE);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, strE);
            }
        }
        for (String str : d.DATABASE.c()) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
