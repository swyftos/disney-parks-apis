package zc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.internal.util.m;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import ld.k0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lzc/d;", "", "<init>", "()V", "Ljava/io/File;", "d", "()Ljava/io/File;", "", "c", "a", "", "hash", "timestampMS", "", "b", "(JJ)Z", "from", "to", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "e", "(JJJ)Lcom/adobe/marketing/mobile/EventHistoryResult;", "Ljava/lang/Object;", "dbMutex", "Ljava/io/File;", "databaseFile", "Landroid/database/sqlite/SQLiteDatabase;", "Landroid/database/sqlite/SQLiteDatabase;", "database", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Object dbMutex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final File databaseFile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private SQLiteDatabase database;

    public d() throws g {
        Object obj = new Object();
        this.dbMutex = obj;
        File fileD = d();
        this.databaseFile = fileD;
        synchronized (obj) {
            if (!m.c(fileD.getPath(), "CREATE TABLE IF NOT EXISTS Events (eventHash INTEGER, timestamp INTEGER);")) {
                throw new g("An error occurred while creating the Events table in the Android Event History database.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void a() {
        m.b(this.database);
        this.database = null;
    }

    private final void c() {
        this.database = m.e(this.databaseFile.getPath(), m.a.READ_WRITE);
    }

    private final File d() throws g {
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            throw new g("Failed to create/open database com.adobe.module.core.eventhistory, error message: ApplicationContext is null");
        }
        File databasePath = applicationContext.getDatabasePath("com.adobe.module.core.eventhistory");
        if (databasePath.exists()) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "database");
            return databasePath;
        }
        File fileS = k0.f().e().s();
        if (fileS == null) {
            Intrinsics.checkNotNullExpressionValue(databasePath, "database");
            return databasePath;
        }
        try {
            File file = new File(fileS, "EventHistory");
            if (file.exists()) {
                Intrinsics.checkNotNullExpressionValue(databasePath, "database");
                com.adobe.marketing.mobile.internal.util.g.f(file, databasePath);
                t.a("MobileCore", "AndroidEventHistoryDatabase", "Successfully moved database EventHistory from cache directory to database directory", new Object[0]);
            }
        } catch (Exception unused) {
            t.a("MobileCore", "AndroidEventHistoryDatabase", "Failed to move database EventHistory from cache directory to database directory", new Object[0]);
        }
        Intrinsics.checkNotNullExpressionValue(databasePath, "database");
        return databasePath;
    }

    public boolean b(long hash, long timestampMS) {
        boolean z;
        synchronized (this.dbMutex) {
            try {
                try {
                    c();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("eventHash", Long.valueOf(hash));
                    contentValues.put("timestamp", Long.valueOf(timestampMS));
                    SQLiteDatabase sQLiteDatabase = this.database;
                    z = (sQLiteDatabase != null ? SQLiteInstrumentation.insert(sQLiteDatabase, "Events", (String) null, contentValues) : -1L) > 0;
                    a();
                } catch (Exception e) {
                    t.f("MobileCore", "AndroidEventHistoryDatabase", "Failed to insert rows into the table (%s)", e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage());
                    a();
                    return false;
                }
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        return z;
    }

    @NotNull
    public EventHistoryResult e(long hash, long from, long to) {
        synchronized (this.dbMutex) {
            try {
                try {
                    c();
                    String[] strArr = {String.valueOf(hash), String.valueOf(from), String.valueOf(to)};
                    SQLiteDatabase sQLiteDatabase = this.database;
                    Cursor cursorRawQuery = sQLiteDatabase != null ? SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT COUNT(*) as count, min(timestamp) as oldest, max(timestamp) as newest FROM Events WHERE eventHash = ? AND timestamp >= ? AND timestamp <= ?", strArr) : null;
                    if (cursorRawQuery == null) {
                        EventHistoryResult eventHistoryResult = new EventHistoryResult(-1, null, null, 6, null);
                        a();
                        return eventHistoryResult;
                    }
                    Intrinsics.checkNotNullExpressionValue(cursorRawQuery, "database?.rawQuery(rawQu…sult(EVENT_HISTORY_ERROR)");
                    try {
                        cursorRawQuery.moveToFirst();
                        int i = cursorRawQuery.getInt(0);
                        if (i == 0) {
                            EventHistoryResult eventHistoryResult2 = new EventHistoryResult(0, null, null, 6, null);
                            CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
                            a();
                            return eventHistoryResult2;
                        }
                        EventHistoryResult eventHistoryResult3 = new EventHistoryResult(i, Long.valueOf(cursorRawQuery.getLong(1)), Long.valueOf(cursorRawQuery.getLong(2)));
                        CloseableKt.closeFinally(cursorRawQuery, (Throwable) null);
                        a();
                        return eventHistoryResult3;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(cursorRawQuery, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            } catch (Exception e) {
                t.f("MobileCore", "AndroidEventHistoryDatabase", "Failed to execute query (%s)", e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage());
                EventHistoryResult eventHistoryResult4 = new EventHistoryResult(-1, null, null, 6, null);
                a();
                return eventHistoryResult4;
            }
        }
    }
}
