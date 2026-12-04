package p004b7;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d {
    private long a;
    private Date b;
    private int c;
    private byte d;
    private int e;
    private boolean f;
    private long g;
    private boolean h;

    public d(byte[] bArr) {
        if (bArr.length == 8) {
            byte b = bArr[0];
            int i = (b & 255) >>> 1;
            byte b2 = bArr[1];
            int i2 = ((b & 1) << 3) | ((b2 & 255) >>> 5);
            int i3 = b2 & 31;
            byte b3 = bArr[2];
            int i4 = ((b3 & 7) << 3) | ((bArr[3] & 255) >>> 5);
            Calendar calendar = Calendar.getInstance();
            calendar.set(i + 2000, i2 - 1, i3, (b3 & 255) >>> 3, i4);
            this.b = calendar.getTime();
            byte b4 = bArr[3];
            this.d = (byte) ((b4 & 24) >>> 3);
            this.e = 0;
            this.f = (b4 & 1) == 1;
            this.c = bArr[4] & 255;
            int i9 = ((bArr[5] & 255) << 12) | ((bArr[6] & 255) << 4);
            byte b9 = bArr[7];
            this.g = ((b9 & 255) >>> 4) | i9;
            this.h = (b9 & 1) == 1;
        }
    }

    public byte a() {
        return this.d;
    }

    public Date b() {
        return this.b;
    }

    public long c() {
        return this.g;
    }

    public int d() {
        return this.c;
    }

    public void e(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("date", Long.valueOf(this.b.getTime()));
        contentValues.put("room_type", Integer.valueOf(this.c));
        contentValues.put("battery", Byte.valueOf(this.d));
        contentValues.put("ng_count", Integer.valueOf(this.e));
        contentValues.put("dead_status", Integer.valueOf(this.f ? 1 : 0));
        contentValues.put("room", Long.valueOf(this.g));
        contentValues.put("error", Integer.valueOf(this.h ? 1 : 0));
        this.a = sQLiteDatabase.insert("audit_log", null, contentValues);
    }
}
