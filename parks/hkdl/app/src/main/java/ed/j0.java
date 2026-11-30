package ed;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
final class j0 implements e {
    private final String a;
    private final String b;
    private boolean c = false;
    private final Object d = new Object();

    j0(String str, String str2) {
        this.a = "SQLiteDataQueue-" + str;
        this.b = str2;
        f();
    }

    public static /* synthetic */ boolean c(j0 j0Var, int i, SQLiteDatabase sQLiteDatabase) {
        j0Var.getClass();
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("DELETE FROM TB_AEP_DATA_ENTITY WHERE id in (SELECT id from TB_AEP_DATA_ENTITY order by id ASC limit " + i + ')');
            try {
                int iExecuteUpdateDelete = sQLiteStatementCompileStatement.executeUpdateDelete();
                t.e("Services", j0Var.a, String.format("remove n - Removed %d DataEntities", Integer.valueOf(iExecuteUpdateDelete)), new Object[0]);
                boolean z = iExecuteUpdateDelete > -1;
                sQLiteStatementCompileStatement.close();
                return z;
            } catch (Throwable th) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException e) {
            t.f("Services", j0Var.a, String.format("removeRows - Error in deleting rows from table. Returning 0. Error: (%s)", e.getMessage()), new Object[0]);
            return false;
        }
    }

    public static /* synthetic */ boolean d(j0 j0Var, d dVar, SQLiteDatabase sQLiteDatabase) {
        j0Var.getClass();
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("INSERT INTO TB_AEP_DATA_ENTITY (uniqueIdentifier, timestamp, data) VALUES (?, ?, ?)");
            try {
                sQLiteStatementCompileStatement.bindString(1, dVar.c());
                sQLiteStatementCompileStatement.bindLong(2, dVar.b().getTime());
                sQLiteStatementCompileStatement.bindString(3, dVar.a() != null ? dVar.a() : "");
                boolean z = sQLiteStatementCompileStatement.executeInsert() >= 0;
                sQLiteStatementCompileStatement.close();
                return z;
            } catch (Throwable th) {
                if (sQLiteStatementCompileStatement != null) {
                    try {
                        sQLiteStatementCompileStatement.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            t.a("Services", j0Var.a, "add - Returning false: " + e.getLocalizedMessage(), new Object[0]);
            return false;
        }
    }

    public static /* synthetic */ boolean e(j0 j0Var, int i, List list, SQLiteDatabase sQLiteDatabase) {
        j0Var.getClass();
        if (sQLiteDatabase == null) {
            return false;
        }
        try {
            Cursor cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, "TB_AEP_DATA_ENTITY", new String[]{"timestamp", "uniqueIdentifier", "data"}, (String) null, (String[]) null, (String) null, (String) null, "id ASC", String.valueOf(i));
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                        list.add(contentValues);
                    } while (cursorQuery.moveToNext());
                }
                t.e("Services", j0Var.a, String.format("query - Successfully read %d rows from table.", Integer.valueOf(list.size())), new Object[0]);
                cursorQuery.close();
                return true;
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLiteException e) {
            t.f("Services", j0Var.a, String.format("query - Error in querying database table. Error: (%s)", e.getLocalizedMessage()), new Object[0]);
            return false;
        }
    }

    private void f() {
        synchronized (this.d) {
            try {
                if (com.adobe.marketing.mobile.internal.util.m.c(this.b, "CREATE TABLE IF NOT EXISTS TB_AEP_DATA_ENTITY (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE, uniqueIdentifier TEXT NOT NULL UNIQUE, timestamp INTEGER NOT NULL, data TEXT);")) {
                    t.e("Services", this.a, "createTableIfNotExists - Successfully created/already existed table.", new Object[0]);
                } else {
                    t.f("Services", this.a, "createTableIfNotExists - Error creating/accessing table.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h() {
        t.f("Services", this.a, "resetDatabase - Resetting database (%s) as it is corrupted", this.b);
        try {
            com.adobe.marketing.mobile.internal.util.g.b(new File(this.b), false);
            f();
        } catch (Exception unused) {
            t.f("Services", this.a, "resetDatabase - Error resetting database (%s)  ", this.b);
        }
    }

    private boolean i(final d dVar) {
        return com.adobe.marketing.mobile.internal.util.m.f(this.b, com.adobe.marketing.mobile.internal.util.m.a.READ_WRITE, new com.adobe.marketing.mobile.internal.util.d() { // from class: ed.g0
            @Override // com.adobe.marketing.mobile.internal.util.d
            public final boolean a(SQLiteDatabase sQLiteDatabase) {
                return j0.d(this.a, dVar, sQLiteDatabase);
            }
        });
    }

    @Override // ed.e
    public boolean a(d dVar) {
        if (dVar == null) {
            t.a("Services", this.a, "add - Returning false, DataEntity is null.", new Object[0]);
            return false;
        }
        synchronized (this.d) {
            try {
                if (this.c) {
                    t.a("Services", this.a, "add - Returning false, DataQueue is closed.", new Object[0]);
                    return false;
                }
                boolean zI = i(dVar);
                if (!zI) {
                    h();
                    zI = i(dVar);
                }
                return zI;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ed.e
    public List<d> b(final int i) {
        if (i <= 0) {
            t.f("Services", this.a, "peek n - Returning null, n <= 0.", new Object[0]);
            return null;
        }
        final ArrayList<ContentValues> arrayList = new ArrayList();
        synchronized (this.d) {
            try {
                if (this.c) {
                    t.f("Services", this.a, "peek n - Returning null, DataQueue is closed.", new Object[0]);
                    return null;
                }
                com.adobe.marketing.mobile.internal.util.m.f(this.b, com.adobe.marketing.mobile.internal.util.m.a.READ_ONLY, new com.adobe.marketing.mobile.internal.util.d() { // from class: ed.h0
                    @Override // com.adobe.marketing.mobile.internal.util.d
                    public final boolean a(SQLiteDatabase sQLiteDatabase) {
                        return j0.e(this.a, i, arrayList, sQLiteDatabase);
                    }
                });
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (ContentValues contentValues : arrayList) {
                    arrayList2.add(new d(contentValues.getAsString("uniqueIdentifier"), new Date(contentValues.getAsLong("timestamp").longValue()), contentValues.getAsString("data")));
                }
                t.e("Services", this.a, String.format("peek n - Successfully returned %d DataEntities", Integer.valueOf(arrayList2.size())), new Object[0]);
                return arrayList2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ed.e
    public boolean clear() {
        synchronized (this.d) {
            try {
                if (this.c) {
                    t.f("Services", this.a, "clear - Returning false, DataQueue is closed", new Object[0]);
                    return false;
                }
                boolean zA = com.adobe.marketing.mobile.internal.util.m.a(this.b, "TB_AEP_DATA_ENTITY");
                t.e("Services", this.a, String.format("clear - %s in clearing table", zA ? "Successful" : "Failed"), new Object[0]);
                if (!zA) {
                    h();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ed.e
    public void close() {
        synchronized (this.d) {
            this.c = true;
        }
    }

    @Override // ed.e
    public int count() {
        synchronized (this.d) {
            try {
                if (this.c) {
                    t.f("Services", this.a, "count - Returning 0, DataQueue is closed", new Object[0]);
                    return 0;
                }
                return com.adobe.marketing.mobile.internal.util.m.d(this.b, "TB_AEP_DATA_ENTITY");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean g(final int i) {
        if (i <= 0) {
            t.a("Services", this.a, "remove n - Returning false, n <= 0", new Object[0]);
            return false;
        }
        synchronized (this.d) {
            try {
                if (this.c) {
                    t.f("Services", this.a, "remove n - Returning false, DataQueue is closed", new Object[0]);
                    return false;
                }
                boolean zF = com.adobe.marketing.mobile.internal.util.m.f(this.b, com.adobe.marketing.mobile.internal.util.m.a.READ_WRITE, new com.adobe.marketing.mobile.internal.util.d() { // from class: ed.i0
                    @Override // com.adobe.marketing.mobile.internal.util.d
                    public final boolean a(SQLiteDatabase sQLiteDatabase) {
                        return j0.c(this.a, i, sQLiteDatabase);
                    }
                });
                if (!zF) {
                    h();
                }
                return zF;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ed.e
    public d peek() {
        List<d> listB = b(1);
        if (listB == null) {
            t.a("Services", this.a, "peek - Unable to fetch DataEntity, returning null", new Object[0]);
            return null;
        }
        if (listB.isEmpty()) {
            t.a("Services", this.a, "peek - 0 DataEntities fetch, returning null", new Object[0]);
            return null;
        }
        t.e("Services", this.a, String.format("peek - Successfully returned DataEntity (%s)", listB.get(0).toString()), new Object[0]);
        return listB.get(0);
    }

    @Override // ed.e
    public boolean remove() {
        return g(1);
    }
}
