package p004b7;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class f {
    private static f g;
    private int a;
    private int b;
    private int c;
    private int d;
    private Date e;
    private long f;

    private f() {
    }

    public static f a(Context context) {
        if (g == null) {
            f fVar = new f();
            g = fVar;
            fVar.h(context);
        }
        return g;
    }

    public int b() {
        return this.d;
    }

    public Date c() {
        return this.e;
    }

    public int d() {
        return this.a;
    }

    public long e() {
        return this.f;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public void h(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("ng.dat", 0);
        this.a = sharedPreferences.getInt("ng.error", 0);
        this.b = sharedPreferences.getInt("ng.room_type", 0);
        this.c = sharedPreferences.getInt("ng.sp_no", 0);
        this.d = sharedPreferences.getInt("ng.battery", 1);
        this.e = new Date(sharedPreferences.getLong("ng.date", 0L));
        this.f = sharedPreferences.getLong("ng.room", -1L);
    }

    public void i(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("ng.dat", 0).edit();
        editorEdit.putInt("ng.error", this.a);
        editorEdit.putInt("ng.room_type", this.b);
        editorEdit.putInt("ng.sp_no", this.c);
        editorEdit.putInt("ng.battery", this.d);
        editorEdit.putLong("ng.date", this.e.getTime());
        editorEdit.putLong("ng.room", this.f);
        editorEdit.commit();
    }

    public void j(byte[] bArr) {
        if (bArr.length == 16) {
            this.a = bArr[0] & 255;
            this.b = bArr[1] & 255;
            this.c = bArr[2] & 255;
            this.d = bArr[3] & 255;
            byte b = bArr[4];
            int i = (b & 255) >>> 1;
            byte b2 = bArr[5];
            int i2 = ((b & 1) << 3) | ((b2 & 255) >>> 5);
            int i3 = b2 & 31;
            byte b3 = bArr[6];
            int i4 = ((b3 & 7) << 3) | ((bArr[7] & 255) >>> 5);
            Calendar calendar = Calendar.getInstance();
            calendar.set(i + 2000, i2 - 1, i3, (b3 & 255) >>> 3, i4);
            this.e = calendar.getTime();
            this.f = (bArr[11] & 255) | ((bArr[10] & 255) << 8) | ((bArr[9] & 255) << 16) | ((bArr[8] & 255) << 24);
        }
    }
}
