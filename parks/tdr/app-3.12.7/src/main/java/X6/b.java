package X6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f13171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f13172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected byte[] f13173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected byte[] f13174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected byte[] f13175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f13176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected long f13177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected List<Long> f13178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Date f13179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected Date f13180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f13181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected long f13182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f13183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected String f13184n;

    public static class a {
        public static int a(int i10) {
            if (i10 < 0) {
                return -1;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i10 == 1) {
                return 1;
            }
            if (i10 <= 10) {
                return 2;
            }
            if (i10 <= 99) {
                return 11;
            }
            if (i10 <= 199) {
                return 100;
            }
            if (i10 == 250) {
                return 250;
            }
            return i10 == 255 ? 255 : -1;
        }
    }

    public b() {
        this.f13172b = new byte[28];
        this.f13173c = new byte[48];
        this.f13174d = new byte[48];
        this.f13175e = new byte[96];
        this.f13176f = new byte[48];
        this.f13178h = new ArrayList();
    }

    public static void c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("alv2_key", null, null);
    }

    public static void d(SQLiteDatabase sQLiteDatabase) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(11, -1);
        sQLiteDatabase.delete("alv2_key", "co<?", new String[]{String.valueOf(calendar.getTime().getTime())});
        X6.a.a(sQLiteDatabase, calendar.getTime());
    }

    public static b f(SQLiteDatabase sQLiteDatabase, long j10) {
        b bVar;
        Cursor cursorQuery = sQLiteDatabase.query("alv2_key", null, "_id=?", new String[]{String.valueOf(j10)}, null, null, null);
        h.d(sQLiteDatabase);
        if (cursorQuery.moveToNext()) {
            bVar = new b(cursorQuery);
            bVar.a(sQLiteDatabase);
            if (bVar.k() == 0) {
                try {
                    bVar.f13182l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.f13183m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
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
                    bVar.f13182l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.f13183m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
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
                    bVar.f13182l = Long.parseLong(new String(bVar.j(), 1, 6).trim(), 10);
                    bVar.f13183m = Integer.parseInt(new String(bVar.j(), 7, 3).trim(), 10);
                } catch (Exception unused) {
                }
            }
            arrayList.add(bVar);
        }
        cursorQuery.close();
        return arrayList;
    }

    protected void a(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = this.f13172b;
        if (bArr == null || bArr.length < 1) {
            return;
        }
        h hVarD = h.d(sQLiteDatabase);
        W6.a.EnumC0146a enumC0146a = W6.a.EnumC0146a.Decrypt;
        this.f13172b = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13172b);
        this.f13173c = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13173c);
        this.f13174d = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13174d);
        this.f13175e = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13175e);
        this.f13176f = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13176f);
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("alv2_key", "_id=?", new String[]{String.valueOf(this.f13171a)});
    }

    protected void e(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = this.f13172b;
        if (bArr == null || bArr.length < 1) {
            return;
        }
        h hVarD = h.d(sQLiteDatabase);
        W6.a.EnumC0146a enumC0146a = W6.a.EnumC0146a.Encrypt;
        this.f13172b = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13172b);
        this.f13173c = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13173c);
        this.f13174d = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13174d);
        this.f13175e = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13175e);
        this.f13176f = W6.a.f(enumC0146a, hVarD.f(), hVarD.c(), this.f13176f);
    }

    public Date g() {
        return this.f13179i;
    }

    public Date h() {
        return this.f13180j;
    }

    public String i() {
        return this.f13184n;
    }

    public byte[] j() {
        return this.f13176f;
    }

    public long k() {
        return this.f13177g;
    }

    public List<Long> l() {
        return this.f13178h;
    }

    public int m() {
        return this.f13181k;
    }

    public long n() {
        return this.f13171a;
    }

    public long o(SQLiteDatabase sQLiteDatabase) {
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5 = this.f13172b;
        if (bArr5 == null || bArr5.length != 28 || (bArr = this.f13173c) == null || bArr.length != 48 || (bArr2 = this.f13174d) == null || bArr2.length != 48 || (bArr3 = this.f13175e) == null || bArr3.length != 96 || (bArr4 = this.f13176f) == null || bArr4.length != 48 || p(sQLiteDatabase).size() >= 10) {
            return -1L;
        }
        e(sQLiteDatabase);
        ContentValues contentValues = new ContentValues();
        contentValues.put("basic", this.f13172b);
        contentValues.put("ext1", this.f13173c);
        contentValues.put("ext2", this.f13174d);
        contentValues.put("free", this.f13175e);
        contentValues.put("pos", this.f13176f);
        contentValues.put("room", Long.valueOf(this.f13177g));
        List<Long> list = this.f13178h;
        if (list != null) {
            contentValues.put("room2_1", Long.valueOf(list.size() > 0 ? this.f13178h.get(0).longValue() : 0L));
            contentValues.put("room2_2", Long.valueOf(this.f13178h.size() > 1 ? this.f13178h.get(1).longValue() : 0L));
            contentValues.put("room2_3", Long.valueOf(this.f13178h.size() > 2 ? this.f13178h.get(2).longValue() : 0L));
            contentValues.put("room2_4", Long.valueOf(this.f13178h.size() > 3 ? this.f13178h.get(3).longValue() : 0L));
            contentValues.put("room2_5", Long.valueOf(this.f13178h.size() > 4 ? this.f13178h.get(4).longValue() : 0L));
        }
        Date date = this.f13179i;
        contentValues.put("ci", Long.valueOf(date == null ? 0L : date.getTime()));
        Date date2 = this.f13180j;
        contentValues.put("co", Long.valueOf(date2 != null ? date2.getTime() : 0L));
        contentValues.put("tz", Integer.valueOf(this.f13181k));
        contentValues.put("key_name", this.f13184n);
        long jInsert = sQLiteDatabase.insert("alv2_key", null, contentValues);
        this.f13171a = jInsert;
        return jInsert;
    }

    public void r(Date date) {
        this.f13179i = date;
    }

    public void s(Date date) {
        this.f13180j = date;
    }

    public void t(String str) {
        this.f13184n = str;
    }

    public void u(byte[] bArr) {
        this.f13176f = bArr;
    }

    public void v(long j10) {
        this.f13177g = j10;
    }

    public void w(List<Long> list) {
        this.f13178h = list;
    }

    void x(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("basic", this.f13172b);
        contentValues.put("ext1", this.f13173c);
        contentValues.put("ext2", this.f13174d);
        contentValues.put("free", this.f13175e);
        contentValues.put("pos", this.f13176f);
        sQLiteDatabase.update("alv2_key", contentValues, "_id=?", new String[]{String.valueOf(this.f13171a)});
    }

    public b(Cursor cursor) {
        this.f13171a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f13172b = cursor.getBlob(cursor.getColumnIndex("basic"));
        this.f13173c = cursor.getBlob(cursor.getColumnIndex("ext1"));
        this.f13174d = cursor.getBlob(cursor.getColumnIndex("ext2"));
        this.f13175e = cursor.getBlob(cursor.getColumnIndex("free"));
        this.f13176f = cursor.getBlob(cursor.getColumnIndex("pos"));
        this.f13177g = cursor.getLong(cursor.getColumnIndex("room"));
        this.f13179i = new Date(cursor.getLong(cursor.getColumnIndex("ci")));
        this.f13180j = new Date(cursor.getLong(cursor.getColumnIndex("co")));
        this.f13181k = cursor.getInt(cursor.getColumnIndex("tz"));
        this.f13184n = cursor.getString(cursor.getColumnIndex("key_name"));
        this.f13178h = new ArrayList();
        long j10 = cursor.getLong(cursor.getColumnIndex("room2_1"));
        if (j10 != 0) {
            this.f13178h.add(Long.valueOf(j10));
        }
        long j11 = cursor.getLong(cursor.getColumnIndex("room2_2"));
        if (j11 != 0) {
            this.f13178h.add(Long.valueOf(j11));
        }
        long j12 = cursor.getLong(cursor.getColumnIndex("room2_3"));
        if (j12 != 0) {
            this.f13178h.add(Long.valueOf(j12));
        }
        long j13 = cursor.getLong(cursor.getColumnIndex("room2_4"));
        if (j13 != 0) {
            this.f13178h.add(Long.valueOf(j13));
        }
        long j14 = cursor.getLong(cursor.getColumnIndex("room2_5"));
        if (j14 != 0) {
            this.f13178h.add(Long.valueOf(j14));
        }
        if (this.f13177g == 0) {
            try {
                this.f13182l = Long.parseLong(new String(this.f13176f, 1, 6).trim(), 10);
                this.f13183m = Integer.parseInt(new String(this.f13176f, 7, 3).trim(), 10);
            } catch (Exception unused) {
            }
        }
    }

    public b(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr.length == 220) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byte[] bArr3 = new byte[28];
            this.f13172b = bArr3;
            byteBufferWrap.get(bArr3);
            byte[] bArr4 = new byte[48];
            this.f13173c = bArr4;
            byteBufferWrap.get(bArr4);
            byte[] bArr5 = new byte[48];
            this.f13174d = bArr5;
            byteBufferWrap.get(bArr5);
            byte[] bArr6 = new byte[96];
            this.f13175e = bArr6;
            byteBufferWrap.get(bArr6);
        }
        if (bArr2 == null || bArr2.length != 120) {
            return;
        }
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
        byte[] bArr7 = new byte[48];
        this.f13176f = bArr7;
        byteBufferWrap2.get(bArr7);
        this.f13177g = byteBufferWrap2.getInt();
        ArrayList arrayList = new ArrayList();
        this.f13178h = arrayList;
        arrayList.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.f13178h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.f13178h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.f13178h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.f13178h.add(Long.valueOf(byteBufferWrap2.getInt()));
        this.f13179i = new Date(byteBufferWrap2.getLong());
        this.f13180j = new Date(byteBufferWrap2.getLong());
        this.f13181k = byteBufferWrap2.getShort();
        byte[] bArr8 = new byte[30];
        byteBufferWrap2.get(bArr8);
        this.f13184n = W6.a.g(bArr8);
        if (this.f13177g == 0) {
            try {
                this.f13182l = Long.parseLong(new String(this.f13176f, 1, 6).trim(), 10);
                this.f13183m = Integer.parseInt(new String(this.f13176f, 7, 3).trim(), 10);
            } catch (Exception unused) {
            }
        }
    }

    public b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f13172b = bArr;
        this.f13173c = bArr2;
        this.f13174d = bArr3;
        this.f13175e = new byte[96];
        this.f13176f = new byte[48];
        this.f13178h = new ArrayList();
    }
}
