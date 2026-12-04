package B3;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f255d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f256i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f259c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f261e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f260d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f262f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f263g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f264h = 4194304;

        public a(Context context) {
            this.f261e = f256i;
            this.f257a = context;
            this.f258b = (ActivityManager) context.getSystemService("activity");
            this.f259c = new b(context.getResources().getDisplayMetrics());
            if (i.e(this.f258b)) {
                this.f261e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f265a;

        b(DisplayMetrics displayMetrics) {
            this.f265a = displayMetrics;
        }

        @Override // B3.i.c
        public int a() {
            return this.f265a.heightPixels;
        }

        @Override // B3.i.c
        public int b() {
            return this.f265a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f254c = aVar.f257a;
        int i5 = e(aVar.f258b) ? aVar.f264h / 2 : aVar.f264h;
        this.f255d = i5;
        int iC = c(aVar.f258b, aVar.f262f, aVar.f263g);
        float fB = aVar.f259c.b() * aVar.f259c.a() * 4;
        int iRound = Math.round(aVar.f261e * fB);
        int iRound2 = Math.round(fB * aVar.f260d);
        int i6 = iC - i5;
        int i7 = iRound2 + iRound;
        if (i7 <= i6) {
            this.f253b = iRound2;
            this.f252a = iRound;
        } else {
            float f5 = i6;
            float f6 = aVar.f261e;
            float f7 = aVar.f260d;
            float f8 = f5 / (f6 + f7);
            this.f253b = Math.round(f7 * f8);
            this.f252a = Math.round(f8 * aVar.f261e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f253b));
            sb.append(", pool size: ");
            sb.append(f(this.f252a));
            sb.append(", byte array size: ");
            sb.append(f(i5));
            sb.append(", memory class limited? ");
            sb.append(i7 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(aVar.f258b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(aVar.f258b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f5, float f6) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f5 = f6;
        }
        return Math.round(memoryClass * f5);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i5) {
        return Formatter.formatFileSize(this.f254c, i5);
    }

    public int a() {
        return this.f255d;
    }

    public int b() {
        return this.f252a;
    }

    public int d() {
        return this.f253b;
    }
}
