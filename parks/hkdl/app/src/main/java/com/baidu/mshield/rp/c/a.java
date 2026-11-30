package com.baidu.mshield.rp.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.mshield.ac.F;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a {
    public static a a;
    public C0109a b;
    public SQLiteDatabase c;
    public Context d;

    /* JADX INFO: renamed from: com.baidu.mshield.rp.c.a$a, reason: collision with other inner class name */
    @Instrumented
    public class C0109a extends SQLiteOpenHelper {
        public C0109a(a aVar, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "create table if not exists c(a integer primary key autoincrement, b text); ");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    public a(Context context) {
        this.d = context;
        this.b = new C0109a(this, context);
        com.baidu.mshield.sharedpreferences.a.a(context);
        d();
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

    public boolean b(String str) {
        boolean z = true;
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {str};
                SQLiteDatabase sQLiteDatabase = this.c;
                cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("c", null, "b=?", strArr, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "c", (String[]) null, "b=?", strArr, (String) null, (String) null, (String) null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    z = false;
                }
                if (cursorQuery == null) {
                    return z;
                }
                cursorQuery.close();
                return z;
            } catch (Throwable th2) {
                try {
                    com.baidu.mshield.utility.a.a(th2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return true;
                } catch (Throwable th3) {
                    if (cursorQuery == null) {
                        throw th3;
                    }
                    try {
                        cursorQuery.close();
                        throw th3;
                    } catch (Throwable th4) {
                        com.baidu.mshield.utility.a.a(th4);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th5) {
            com.baidu.mshield.utility.a.a(th5);
            return true;
        }
    }

    public List<com.baidu.mshield.rp.d.a> c() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.c;
                cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("r", null, "i=5", null, null, null, "d desc", "100") : SQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, "i=5", (String[]) null, (String) null, (String) null, "d desc", "100");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                        aVar.a = cursorQuery.getInt(cursorQuery.getColumnIndex("a"));
                        aVar.b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        aVar.c = cursorQuery.getInt(cursorQuery.getColumnIndex("c"));
                        aVar.e = cursorQuery.getLong(cursorQuery.getColumnIndex(d.a));
                        aVar.f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        aVar.g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        aVar.h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        aVar.i = cursorQuery.getInt(cursorQuery.getColumnIndex("i"));
                        aVar.j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("h"));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception e) {
                            com.baidu.mshield.utility.a.a(e);
                        }
                        aVar.d = string;
                        arrayList.add(aVar);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                com.baidu.mshield.utility.a.a(th2);
            }
        } catch (Throwable th3) {
            try {
                com.baidu.mshield.utility.a.a(th3);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th4) {
                if (cursorQuery == null) {
                    throw th4;
                }
                try {
                    cursorQuery.close();
                    throw th4;
                } catch (Throwable th5) {
                    com.baidu.mshield.utility.a.a(th5);
                    throw th4;
                }
            }
        }
        return arrayList;
    }

    public final void d() {
        try {
            this.c = this.b.getWritableDatabase();
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public long a(com.baidu.mshield.rp.d.a aVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", aVar.b);
            contentValues.put("c", Integer.valueOf(aVar.c));
            contentValues.put(d.a, Long.valueOf(aVar.e));
            contentValues.put("e", Integer.valueOf(aVar.g));
            contentValues.put("g", Integer.valueOf(aVar.f));
            contentValues.put("f", Integer.valueOf(aVar.h));
            contentValues.put("i", Integer.valueOf(aVar.i));
            contentValues.put("j", aVar.j);
            String strEncodeToString = aVar.d;
            try {
                strEncodeToString = Base64.encodeToString(F.getInstance().ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
            } catch (Exception e) {
                com.baidu.mshield.utility.a.a(e);
            }
            contentValues.put("h", strEncodeToString);
            try {
                SQLiteDatabase sQLiteDatabase = this.c;
                return sQLiteDatabase == null ? sQLiteDatabase.insert("r", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "r", (String) null, contentValues);
            } catch (Throwable th2) {
                com.baidu.mshield.utility.a.a(th2);
                return -1L;
            }
        } catch (Throwable th3) {
            com.baidu.mshield.utility.a.a(th3);
        }
    }

    public List<com.baidu.mshield.rp.d.a> b(int i) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.d);
            int iF = aVarA.F() * 3600000;
            if (i == 2) {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or " + d.a + "<=" + (jCurrentTimeMillis - ((long) iF)) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i == 2) {
                        SQLiteDatabase sQLiteDatabase = this.c;
                        String string = Integer.toString(100);
                        cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", string) : SQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string);
                    } else {
                        int iH = aVarA.h();
                        SQLiteDatabase sQLiteDatabase2 = this.c;
                        String string2 = Integer.toString(iH);
                        cursorQuery = sQLiteDatabase2 == null ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string2) : SQLiteInstrumentation.query(sQLiteDatabase2, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string2);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                                aVar.a = cursor.getInt(cursor.getColumnIndex("a"));
                                aVar.b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.c = cursor.getInt(cursor.getColumnIndex("c"));
                                aVar.e = cursor.getLong(cursor.getColumnIndex(d.a));
                                aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.i = cursor.getInt(cursor.getColumnIndex("i"));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string3 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string3 = new String(F.getInstance().ad(Base64.decode(string3, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e) {
                                    com.baidu.mshield.utility.a.a(e);
                                }
                                aVar.d = string3;
                                arrayList.add(aVar);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th3) {
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            com.baidu.mshield.utility.a.a(th4);
                                            throw th3;
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor = null;
                }
            } catch (Throwable th6) {
                com.baidu.mshield.utility.a.a(th6);
            }
        } catch (Throwable th7) {
            com.baidu.mshield.utility.a.a(th7);
        }
        return arrayList;
    }

    public long a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            SQLiteDatabase sQLiteDatabase = this.c;
            return sQLiteDatabase == null ? sQLiteDatabase.insert("c", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabase, "c", (String) null, contentValues);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return -1L;
        }
    }

    public int a(int i) {
        try {
            SQLiteDatabase sQLiteDatabase = this.c;
            String[] strArr = {i + ""};
            return sQLiteDatabase == null ? sQLiteDatabase.delete("r", "a=?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, "r", "a=?", strArr);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return -1;
        }
    }

    public int a(List<Integer> list) {
        int iA = -1;
        try {
            this.c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iA = a(it.next().intValue());
                if (iA <= 0) {
                    com.baidu.mshield.rp.f.a.a = System.currentTimeMillis();
                }
            }
            this.c.setTransactionSuccessful();
            try {
                this.c.endTransaction();
            } catch (Throwable th2) {
                com.baidu.mshield.utility.a.a(th2);
                com.baidu.mshield.rp.f.a.a = System.currentTimeMillis();
            }
        } catch (Throwable th3) {
            try {
                com.baidu.mshield.utility.a.a(th3);
                com.baidu.mshield.rp.f.a.a = System.currentTimeMillis();
            } finally {
                try {
                    this.c.endTransaction();
                } catch (Throwable th4) {
                    com.baidu.mshield.utility.a.a(th4);
                    com.baidu.mshield.rp.f.a.a = System.currentTimeMillis();
                }
            }
        }
        return iA;
    }

    public List<com.baidu.mshield.rp.d.a> a(boolean z, int i) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                str = "(d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i == 2) {
                        SQLiteDatabase sQLiteDatabase = this.c;
                        cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("r", null, str2, null, null, null, "d desc", "100") : SQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", "100");
                    } else {
                        int iH = com.baidu.mshield.sharedpreferences.a.a(this.d).h();
                        com.baidu.mshield.b.c.a.b("sj-trigger report 3g limit" + Integer.toString(iH));
                        SQLiteDatabase sQLiteDatabase2 = this.c;
                        String string = Integer.toString(iH);
                        cursorQuery = sQLiteDatabase2 == null ? sQLiteDatabase2.query("r", null, str2, null, null, null, "d desc", string) : SQLiteInstrumentation.query(sQLiteDatabase2, "r", (String[]) null, str2, (String[]) null, (String) null, (String) null, "d desc", string);
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
                                aVar.a = cursor.getInt(cursor.getColumnIndex("a"));
                                aVar.b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.c = cursor.getInt(cursor.getColumnIndex("c"));
                                aVar.e = cursor.getLong(cursor.getColumnIndex(d.a));
                                aVar.f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.i = cursor.getInt(cursor.getColumnIndex("i"));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string2 = cursor.getString(cursor.getColumnIndex("h"));
                                try {
                                    string2 = new String(F.getInstance().ad(Base64.decode(string2, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e) {
                                    com.baidu.mshield.utility.a.a(e);
                                }
                                aVar.d = string2;
                                arrayList.add(aVar);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th3) {
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                            throw th3;
                                        } catch (Throwable th4) {
                                            com.baidu.mshield.utility.a.a(th4);
                                            throw th3;
                                        }
                                    }
                                    throw th3;
                                    return arrayList;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor = null;
                }
            } catch (Throwable th6) {
                com.baidu.mshield.utility.a.a(th6);
            }
        } catch (Throwable th7) {
            com.baidu.mshield.utility.a.a(th7);
        }
        return arrayList;
    }

    public int b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = this.c;
                cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("r", null, null, null, null, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "r", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery == null) {
                    return count;
                }
                cursorQuery.close();
                return count;
            } catch (Throwable th2) {
                try {
                    com.baidu.mshield.utility.a.a(th2);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return count;
                } catch (Throwable th3) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                            throw th3;
                        } catch (Throwable th4) {
                            com.baidu.mshield.utility.a.a(th4);
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            com.baidu.mshield.utility.a.a(th5);
            return count;
        }
    }

    public int a() {
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str = "(d <= ? or (d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ";
            String[] strArr = {String.valueOf(jCurrentTimeMillis - ((long) (aVarA.I() * 86400000)))};
            SQLiteDatabase sQLiteDatabase = this.c;
            return sQLiteDatabase == null ? sQLiteDatabase.delete("r", str, strArr) : SQLiteInstrumentation.delete(sQLiteDatabase, "r", str, strArr);
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
            return -1;
        }
    }
}
