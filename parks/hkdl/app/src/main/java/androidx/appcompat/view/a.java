package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import i.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1171a;

    private a(Context context) {
        this.f1171a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f1171a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f1171a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f1171a.getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i6 > 600) {
            return 5;
        }
        if (i6 > 960 && i7 > 720) {
            return 5;
        }
        if (i6 > 720 && i7 > 960) {
            return 5;
        }
        if (i6 >= 500) {
            return 4;
        }
        if (i6 > 640 && i7 > 480) {
            return 4;
        }
        if (i6 <= 480 || i7 <= 640) {
            return i6 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int e() {
        return this.f1171a.getResources().getDimensionPixelSize(i.d.f16798b);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f1171a.obtainStyledAttributes(null, j.f16901a, i.a.f16764c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(j.f16946j, 0);
        Resources resources = this.f1171a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(i.d.f16797a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f1171a.getResources().getBoolean(i.b.f16788a);
    }

    public boolean h() {
        return true;
    }
}
