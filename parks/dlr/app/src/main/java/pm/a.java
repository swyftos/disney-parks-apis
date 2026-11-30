package pm;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.Iterator;
import java.util.Locale;
import qm.c;
import qm.d;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
public final class a extends SQLiteOpenHelper {
    private static final String DATABASE_ASSET_FORMAT = "facilities_%s_%s.db";
    private static final String DATABASE_ASSET_REGEX = "facilities.*\\.db(-.*)?";
    private static final com.disney.wdpro.commons.i18n.a DEFAULT_LOCALE = new com.disney.wdpro.commons.i18n.a("en", "us");
    private static a mInstance;
    private com.disney.wdpro.commons.i18n.a locale;

    private a(Context context, com.disney.wdpro.commons.i18n.a aVar) {
        super(context, a(aVar), (SQLiteDatabase.CursorFactory) null, d.DATABASE.version);
        mInstance = this;
        this.locale = aVar;
    }

    private static String a(com.disney.wdpro.commons.i18n.a aVar) {
        return String.format(Locale.US, DATABASE_ASSET_FORMAT, aVar, Integer.valueOf(d.DATABASE.version));
    }

    public static synchronized a b(Context context, com.disney.wdpro.commons.i18n.a aVar) {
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
