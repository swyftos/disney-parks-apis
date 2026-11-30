package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import i.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1091a;

    private a(Context context) {
        this.f1091a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f1091a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f1091a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f1091a.getResources().getConfiguration();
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
        return this.f1091a.getResources().getDimensionPixelSize(i.d.f12183b);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f1091a.obtainStyledAttributes(null, j.f12286a, i.a.f12149c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(j.f12331j, 0);
        Resources resources = this.f1091a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(i.d.f12182a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f1091a.getResources().getBoolean(i.b.f12173a);
    }

    public boolean h() {
        return true;
    }
}
