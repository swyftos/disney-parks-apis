package com.baidu.mshield.x0.f;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.baidu.mshield.x0.d.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a {
    public static a a;
    public C0112a d;
    public SQLiteDatabase e;
    public String b = "msvolcano.db";
    public int c = 1;
    public String f = "msal";
    public String g = "CREATE TABLE IF NOT EXISTS " + this.f + "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)";

    /* JADX INFO: renamed from: com.baidu.mshield.x0.f.a$a, reason: collision with other inner class name */
    @Instrumented
    public class C0112a extends SQLiteOpenHelper {
        public C0112a(Context context) {
            super(context, a.this.b, (SQLiteDatabase.CursorFactory) null, a.this.c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                String str = a.this.g;
                if (sQLiteDatabase == null) {
                    sQLiteDatabase.execSQL(str);
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
                }
            } catch (Throwable th2) {
                d.a(th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    public a(Context context) {
        try {
            context.getApplicationContext();
            C0112a c0112a = new C0112a(context.getApplicationContext());
            this.d = c0112a;
            this.e = c0112a.getWritableDatabase();
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public static synchronized a a(Context context) {
        try {
            if (a == null) {
                a = new a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }

    public final boolean b(String str) {
        SQLiteDatabase sQLiteDatabase = this.e;
        boolean z = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase, this.f, (String[]) null, "a=?", new String[]{str}, (String) null, (String) null, (String) null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                z = true;
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z;
            }
        } catch (Throwable th2) {
            try {
                d.a(th2);
                return z;
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return z;
    }

    public int a(com.baidu.mshield.x0.d.a aVar) {
        if (aVar != null && this.e != null) {
            try {
                String strB = d.b(aVar.a);
                if (!TextUtils.isEmpty(strB)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("a", strB);
                    contentValues.put("b", Integer.valueOf(aVar.b));
                    contentValues.put("c", Long.valueOf(aVar.c));
                    if (b(strB)) {
                        SQLiteDatabase sQLiteDatabase = this.e;
                        String str = this.f;
                        String[] strArr = {strB};
                        return sQLiteDatabase == null ? sQLiteDatabase.update(str, contentValues, "a= ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabase, str, contentValues, "a= ?", strArr);
                    }
                    SQLiteDatabase sQLiteDatabase2 = this.e;
                    String str2 = this.f;
                    return (int) (sQLiteDatabase2 == null ? sQLiteDatabase2.insert(str2, null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase2, str2, (String) null, contentValues));
                }
            } catch (Throwable th2) {
                d.a(th2);
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public com.baidu.mshield.x0.d.a a(String str) {
        Throwable th2;
        Cursor cursor;
        Throwable th3;
        com.baidu.mshield.x0.d.a aVar;
        boolean zIsClosed;
        com.baidu.mshield.x0.d.a aVar2 = null;
        if (this.e != null) {
            try {
                String strB = d.b(str);
                if (!TextUtils.isEmpty(strB)) {
                    SQLiteDatabase sQLiteDatabase = this.e;
                    String str2 = this.f;
                    String[] strArr = {strB};
                    Cursor cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(str2, null, "a=?", strArr, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, str2, (String[]) null, "a=?", strArr, (String) null, (String) null, (String) null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                while (cursorQuery.moveToNext()) {
                                    aVar = new com.baidu.mshield.x0.d.a();
                                    try {
                                        aVar.a = d.a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                                        aVar.b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                                        aVar.c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                                        aVar2 = aVar;
                                    } catch (Throwable th4) {
                                        th3 = th4;
                                        try {
                                            d.a(th3);
                                            if (cursorQuery != null) {
                                                return aVar;
                                            }
                                            if (!zIsClosed) {
                                                return aVar;
                                            }
                                            aVar2 = aVar;
                                            return aVar2;
                                        } finally {
                                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                                                cursorQuery.close();
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            cursor = cursorQuery;
                            th2 = th5;
                            th3 = th2;
                            cursorQuery = cursor;
                            aVar = aVar2;
                            d.a(th3);
                            if (cursorQuery != null) {
                                return aVar;
                            }
                            if (!zIsClosed) {
                                return aVar;
                            }
                            aVar2 = aVar;
                            return aVar2;
                        }
                    }
                    if (cursorQuery == null || cursorQuery.isClosed()) {
                        return aVar2;
                    }
                    return aVar2;
                }
            } catch (Throwable th6) {
                th2 = th6;
                cursor = null;
            }
        }
        return null;
    }

    public List<com.baidu.mshield.x0.d.a> a() {
        Cursor cursorQuery = null;
        if (this.e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = this.e;
            String str = this.f;
            cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(str, null, null, null, null, null, "b DESC") : SQLiteInstrumentation.query(sQLiteDatabase, str, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "b DESC");
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    com.baidu.mshield.x0.d.a aVar = new com.baidu.mshield.x0.d.a();
                    aVar.a = d.a(cursorQuery.getString(cursorQuery.getColumnIndex("a")));
                    aVar.b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                    aVar.c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex("c")));
                    arrayList.add(aVar);
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
            }
        } catch (Throwable th2) {
            try {
                d.a(th2);
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }
}
