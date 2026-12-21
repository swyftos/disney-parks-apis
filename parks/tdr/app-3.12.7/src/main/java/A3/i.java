package A3;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f149d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f150i = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f153c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f155e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f154d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f156f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f157g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f158h = 4194304;

        public a(Context context) {
            this.f155e = f150i;
            this.f151a = context;
            this.f152b = (ActivityManager) context.getSystemService("activity");
            this.f153c = new b(context.getResources().getDisplayMetrics());
            if (i.e(this.f152b)) {
                this.f155e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f159a;

        b(DisplayMetrics displayMetrics) {
            this.f159a = displayMetrics;
        }

        @Override // A3.i.c
        public int a() {
            return this.f159a.heightPixels;
        }

        @Override // A3.i.c
        public int b() {
            return this.f159a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f148c = aVar.f151a;
        int i10 = e(aVar.f152b) ? aVar.f158h / 2 : aVar.f158h;
        this.f149d = i10;
        int iC = c(aVar.f152b, aVar.f156f, aVar.f157g);
        float fB = aVar.f153c.b() * aVar.f153c.a() * 4;
        int iRound = Math.round(aVar.f155e * fB);
        int iRound2 = Math.round(fB * aVar.f154d);
        int i11 = iC - i10;
        int i12 = iRound2 + iRound;
        if (i12 <= i11) {
            this.f147b = iRound2;
            this.f146a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f155e;
            float f12 = aVar.f154d;
            float f13 = f10 / (f11 + f12);
            this.f147b = Math.round(f12 * f13);
            this.f146a = Math.round(f13 * aVar.f155e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f147b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f146a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iC);
            sb2.append(", max size: ");
            sb2.append(f(iC));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f152b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f152b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f148c, i10);
    }

    public int a() {
        return this.f149d;
    }

    public int b() {
        return this.f146a;
    }

    public int d() {
        return this.f147b;
    }
}
