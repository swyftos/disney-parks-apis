package X6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f13195g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f13200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13201f;

    private f() {
    }

    public static f a(Context context) {
        if (f13195g == null) {
            f fVar = new f();
            f13195g = fVar;
            fVar.h(context);
        }
        return f13195g;
    }

    public int b() {
        return this.f13199d;
    }

    public Date c() {
        return this.f13200e;
    }

    public int d() {
        return this.f13196a;
    }

    public long e() {
        return this.f13201f;
    }

    public int f() {
        return this.f13197b;
    }

    public int g() {
        return this.f13198c;
    }

    public void h(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ng.dat", 0);
        this.f13196a = sharedPreferences.getInt("ng.error", 0);
        this.f13197b = sharedPreferences.getInt("ng.room_type", 0);
        this.f13198c = sharedPreferences.getInt("ng.sp_no", 0);
        this.f13199d = sharedPreferences.getInt("ng.battery", 1);
        this.f13200e = new Date(sharedPreferences.getLong("ng.date", 0L));
        this.f13201f = sharedPreferences.getLong("ng.room", -1L);
    }

    public void i(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ng.dat", 0).edit();
        editorEdit.putInt("ng.error", this.f13196a);
        editorEdit.putInt("ng.room_type", this.f13197b);
        editorEdit.putInt("ng.sp_no", this.f13198c);
        editorEdit.putInt("ng.battery", this.f13199d);
        editorEdit.putLong("ng.date", this.f13200e.getTime());
        editorEdit.putLong("ng.room", this.f13201f);
        editorEdit.commit();
    }

    public void j(byte[] bArr) {
        if (bArr.length == 16) {
            this.f13196a = bArr[0] & 255;
            this.f13197b = bArr[1] & 255;
            this.f13198c = bArr[2] & 255;
            this.f13199d = bArr[3] & 255;
            byte b10 = bArr[4];
            int i10 = (b10 & 255) >>> 1;
            byte b11 = bArr[5];
            int i11 = ((b10 & 1) << 3) | ((b11 & 255) >>> 5);
            int i12 = b11 & 31;
            byte b12 = bArr[6];
            int i13 = ((b12 & 7) << 3) | ((bArr[7] & 255) >>> 5);
            Calendar calendar = Calendar.getInstance();
            calendar.set(i10 + 2000, i11 - 1, i12, (b12 & 255) >>> 3, i13);
            this.f13200e = calendar.getTime();
            this.f13201f = (bArr[11] & 255) | ((bArr[10] & 255) << 8) | ((bArr[9] & 255) << 16) | ((bArr[8] & 255) << 24);
        }
    }
}
