package X6;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f13187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f13189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13193h;

    public d(byte[] bArr) {
        if (bArr.length == 8) {
            byte b10 = bArr[0];
            int i10 = (b10 & 255) >>> 1;
            byte b11 = bArr[1];
            int i11 = ((b10 & 1) << 3) | ((b11 & 255) >>> 5);
            int i12 = b11 & 31;
            byte b12 = bArr[2];
            int i13 = ((b12 & 7) << 3) | ((bArr[3] & 255) >>> 5);
            Calendar calendar = Calendar.getInstance();
            calendar.set(i10 + 2000, i11 - 1, i12, (b12 & 255) >>> 3, i13);
            this.f13187b = calendar.getTime();
            byte b13 = bArr[3];
            this.f13189d = (byte) ((b13 & 24) >>> 3);
            this.f13190e = 0;
            this.f13191f = (b13 & 1) == 1;
            this.f13188c = bArr[4] & 255;
            int i14 = ((bArr[5] & 255) << 12) | ((bArr[6] & 255) << 4);
            byte b14 = bArr[7];
            this.f13192g = ((b14 & 255) >>> 4) | i14;
            this.f13193h = (b14 & 1) == 1;
        }
    }

    public byte a() {
        return this.f13189d;
    }

    public Date b() {
        return this.f13187b;
    }

    public long c() {
        return this.f13192g;
    }

    public int d() {
        return this.f13188c;
    }

    public void e(SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("date", Long.valueOf(this.f13187b.getTime()));
        contentValues.put("room_type", Integer.valueOf(this.f13188c));
        contentValues.put("battery", Byte.valueOf(this.f13189d));
        contentValues.put("ng_count", Integer.valueOf(this.f13190e));
        contentValues.put("dead_status", Integer.valueOf(this.f13191f ? 1 : 0));
        contentValues.put("room", Long.valueOf(this.f13192g));
        contentValues.put("error", Integer.valueOf(this.f13193h ? 1 : 0));
        this.f13186a = sQLiteDatabase.insert("audit_log", null, contentValues);
    }
}
