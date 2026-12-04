package p004b7;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b {
    protected long a;
    protected byte[] b;
    protected byte[] c;
    protected byte[] d;
    protected byte[] e;
    protected byte[] f;
    protected long g;
    protected List<Long> h;
    protected Date i;
    protected Date j;
    protected int k;
    protected long l;
    protected int m;
    protected String n;

    public static class a {
        public static int a(int i) {
            if (i < 0) {
                return -1;
            }
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 1;
            }
            if (i <= 10) {
                return 2;
            }
            if (i <= 99) {
                return 11;
            }
            if (i <= 199) {
                return 100;
            }
            if (i == 250) {
                return 250;
            }
            return i == 255 ? 255 : -1;
        }
    }

    public b() {
        this.b = new byte[28];
        this.c = new byte[48];
        this.d = new byte[48];
        this.e = new byte[96];
        this.f = new byte[48];
        this.h = new ArrayList();
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("alv2_key", null, null);
    }

    public static void d(SQLiteDatabase sQLiteDatabase) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, -1);
        sQLiteDatabase.delete("alv2_key", "co<?", new String[]{String.valueOf(calendar.getTime().getTime())});
        p004b7.a.a(sQLiteDatabase, calendar.getTime());
    }

    public static b f(SQLiteDatabase sQLiteDatabase, long j) {
        b bVar;
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, "_id=?", new String[]{String.valueOf(j)}, null, null, null);
        h.d(sQLiteDatabase);
        if (cursorQuery.moveToNext()) {
            bVar = new b(cursorQuery);
            bVar.a(sQLiteDatabase);
            if (bVar.k() == 0) {
                try {
                    bVar.l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
                } catch (Exception unused) {
                }
            }
        } else {
            bVar = null;
        }
        cursorQuery.close();
        return bVar;
    }

    public static List<b> p(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        h.d(sQLiteDatabase);
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            b bVar = new b(cursorQuery);
            bVar.a(sQLiteDatabase);
            if (bVar.k() == 0) {
                try {
                    bVar.l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
                } catch (Exception unused) {
                }
            }
            arrayList.add(bVar);
        }
        cursorQuery.close();
        return arrayList;
    }

    static List<b> q(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, null, null, null, null, null);
        while (cursorQuery.moveToNext()) {
            b bVar = new b(cursorQuery);
            if (bVar.k() == 0) {
                try {
                    bVar.l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
                } catch (Exception unused) {
                }
            }
            arrayList.add(bVar);
        }
        cursorQuery.close();
        return arrayList;
    }

    protected void a(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = this.b;
        if (bArr == null || bArr.length < 1) {
            return;
        }
        h hVarD = h.d(sQLiteDatabase);
        a7.a.EnumC0046a enumC0046a = a7.a.EnumC0046a.Decrypt;
        this.b = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.b);
        this.c = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.c);
        this.d = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.d);
        this.e = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.e);
        this.f = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.f);
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("alv2_key", "_id=?", new String[]{String.valueOf(this.a)});
    }

    protected void e(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = this.b;
        if (bArr == null || bArr.length < 1) {
            return;
        }
        h hVarD = h.d(sQLiteDatabase);
        a7.a.EnumC0046a enumC0046a = a7.a.EnumC0046a.Encrypt;
        this.b = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.b);
        this.c = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.c);
        this.d = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.d);
        this.e = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.e);
        this.f = a7.a.f(enumC0046a, hVarD.f(), hVarD.c(), this.f);
    }

    public Date g() {
        return this.i;
    }

    public Date h() {
        return this.j;
    }

    public String i() {
        return this.n;
    }

    public byte[] j() {
        return this.f;
    }

    public long k() {
        return this.g;
    }

    public List<Long> l() {
        return this.h;
    }

    public int m() {
        return this.k;
    }

    public long n() {
        return this.a;
    }

    public long o(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5 = this.b;
        if (bArr5 == null || bArr5.length != 28 || (bArr = this.c) == null || bArr.length != 48 || (bArr2 = this.d) == null || bArr2.length != 48 || (bArr3 = this.e) == null || bArr3.length != 96 || (bArr4 = this.f) == null || bArr4.length != 48 || p(sQLiteDatabase).size() >= 10) {
            return -1L;
        }
        e(sQLiteDatabase);
        ContentValues contentValues = new ContentValues();
        contentValues.put("basic", this.b);
        contentValues.put("ext1", this.c);
        contentValues.put("ext2", this.d);
        contentValues.put("free", this.e);
        contentValues.put("pos", this.f);
        contentValues.put("room", Long.valueOf(this.g));
        List<Long> list = this.h;
        if (list != null) {
            contentValues.put("room2_1", Long.valueOf(list.size() > 0 ? this.h.get(0).longValue() : 0L));
            contentValues.put("room2_2", Long.valueOf(this.h.size() > 1 ? this.h.get(1).longValue() : 0L));
            contentValues.put("room2_3", Long.valueOf(this.h.size() > 2 ? this.h.get(2).longValue() : 0L));
            contentValues.put("room2_4", Long.valueOf(this.h.size() > 3 ? this.h.get(3).longValue() : 0L));
            contentValues.put("room2_5", Long.valueOf(this.h.size() > 4 ? this.h.get(4).longValue() : 0L));
        }
        Date date = this.i;
        contentValues.put("ci", Long.valueOf(date == null ? 0L : date.getTime()));
        Date date2 = this.j;
        contentValues.put("co", Long.valueOf(date2 != null ? date2.getTime() : 0L));
        contentValues.put("tz", Integer.valueOf(this.k));
        contentValues.put("key_name", this.n);
        long jInsert = sQLiteDatabase.insert("alv2_key", null, contentValues);
        this.a = jInsert;
        return jInsert;
    }

    public void r(Date date) {
        this.i = date;
    }

    public void s(Date date) {
        this.j = date;
    }

    public void t(String str) {
        this.n = str;
    }

    public void u(byte[] bArr) {
        this.f = bArr;
    }

    public void v(long j) {
        this.g = j;
    }

    public void w(List<Long> list) {
        this.h = list;
    }

    void x(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("basic", this.b);
        contentValues.put("ext1", this.c);
        contentValues.put("ext2", this.d);
        contentValues.put("free", this.e);
        contentValues.put("pos", this.f);
        sQLiteDatabase.update("alv2_key", contentValues, "_id=?", new String[]{String.valueOf(this.a)});
    }

    public b(Cursor cursor) {
        this.a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.b = cursor.getBlob(cursor.getColumnIndex("basic"));
        this.c = cursor.getBlob(cursor.getColumnIndex("ext1"));
        this.d = cursor.getBlob(cursor.getColumnIndex("ext2"));
        this.e = cursor.getBlob(cursor.getColumnIndex("free"));
        this.f = cursor.getBlob(cursor.getColumnIndex("pos"));
        this.g = cursor.getLong(cursor.getColumnIndex("room"));
        this.i = new Date(cursor.getLong(cursor.getColumnIndex("ci")));
        this.j = new Date(cursor.getLong(cursor.getColumnIndex("co")));
        this.k = cursor.getInt(cursor.getColumnIndex("tz"));
        this.n = cursor.getString(cursor.getColumnIndex("key_name"));
        this.h = new ArrayList();
        long j = cursor.getLong(cursor.getColumnIndex("room2_1"));
        if (j != 0) {
            this.h.add(Long.valueOf(j));
        }
        long j2 = cursor.getLong(cursor.getColumnIndex("room2_2"));
        if (j2 != 0) {
            this.h.add(Long.valueOf(j2));
        }
        long j3 = cursor.getLong(cursor.getColumnIndex("room2_3"));
        if (j3 != 0) {
            this.h.add(Long.valueOf(j3));
        }
        long j4 = cursor.getLong(cursor.getColumnIndex("room2_4"));
        if (j4 != 0) {
            this.h.add(Long.valueOf(j4));
        }
        long j9 = cursor.getLong(cursor.getColumnIndex("room2_5"));
        if (j9 != 0) {
            this.h.add(Long.valueOf(j9));
        }
        if (this.g == 0) {
            try {
                this.l = Long.parseLong(new String(this.f, 1, 6).trim(), 10);
                this.m = Integer.parseInt(new String(this.f, 7, 3).trim(), 10);
            } catch (Exception unused) {
            }
        }
    }

    public b(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length == 220) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byte[] bArr3 = new byte[28];
            this.b = bArr3;
            byteBufferWrap.get(bArr3);
            byte[] bArr4 = new byte[48];
            this.c = bArr4;
            byteBufferWrap.get(bArr4);
            byte[] bArr5 = new byte[48];
            this.d = bArr5;
            byteBufferWrap.get(bArr5);
            byte[] bArr6 = new byte[96];
            this.e = bArr6;
            byteBufferWrap.get(bArr6);
        }
        if (bArr2 == null || bArr2.length != 120) {
            return;
        }
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
        byte[] bArr7 = new byte[48];
        this.f = bArr7;
        byteBufferWrap2.get(bArr7);
        this.g = byteBufferWrap2.getInt();
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.i = new Date(byteBufferWrap2.getLong());
        this.j = new Date(byteBufferWrap2.getLong());
        this.k = byteBufferWrap2.getShort();
        byte[] bArr8 = new byte[30];
        byteBufferWrap2.get(bArr8);
        this.n = a7.a.g(bArr8);
        if (this.g == 0) {
            try {
                this.l = Long.parseLong(new String(this.f, 1, 6).trim(), 10);
                this.m = Integer.parseInt(new String(this.f, 7, 3).trim(), 10);
            } catch (Exception unused) {
            }
        }
    }

    public b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.b = bArr;
        this.c = bArr2;
        this.d = bArr3;
        this.e = new byte[96];
        this.f = new byte[48];
        this.h = new ArrayList();
    }
}
