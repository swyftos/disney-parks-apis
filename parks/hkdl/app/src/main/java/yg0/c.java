package yg0;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.microblink.blinkcard.uisettings.CameraSettings;
import sf0.h;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class c<ScanOverlayType extends h> {
    private static final String b = j("Common", "usingFlagSecure");
    private static final String c = j("Common", "filterTouchesWhenObscured");
    private static final String d = j("Common", "cameraSettings");
    private static final String e = j("Common", "activityTheme");
    private final Bundle a;

    public c() {
        this.a = new Bundle();
    }

    static String j(String str, String str2) {
        return "mb." + str + "." + str2;
    }

    final int a(String str, int i) {
        return this.a.getInt(str, i);
    }

    final long b(String str, long j) {
        return this.a.getLong(str, j);
    }

    final Parcelable c(String str, Parcelable parcelable) {
        Parcelable parcelable2 = this.a.getParcelable(str);
        return parcelable2 == null ? parcelable : parcelable2;
    }

    final boolean d(String str, boolean z) {
        return this.a.getBoolean(str, z);
    }

    public final int e() {
        return this.a.getInt(e, 0);
    }

    public final boolean f() {
        return this.a.getBoolean(c, false);
    }

    public abstract Class<?> g();

    public final boolean h() {
        return this.a.getBoolean(b, false);
    }

    final Parcelable i(String str) {
        return this.a.getParcelable(str);
    }

    final yf0.a k() {
        CameraSettings cameraSettings = (CameraSettings) this.a.getParcelable(d);
        yf0.a.C0076a c0076a = new yf0.a.C0076a();
        if (cameraSettings != null) {
            c0076a.b(cameraSettings.c);
            c0076a.f(cameraSettings.d);
            c0076a.c(cameraSettings.f);
            c0076a.d(cameraSettings.b);
            c0076a.e(cameraSettings.g);
            c0076a.g(cameraSettings.e);
            c0076a.h(cameraSettings.a);
            c0076a.i(cameraSettings.h);
        }
        return c0076a.a();
    }

    final void l(String str, int i) {
        this.a.putInt(str, i);
    }

    final void m(String str, boolean z) {
        this.a.putBoolean(str, z);
    }

    public void n(Intent intent) {
        intent.putExtra("com.microblink.blinkcard.activity.extras.settingsBundle", this.a);
    }

    c(Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("com.microblink.blinkcard.activity.extras.settingsBundle");
        this.a = bundleExtra;
        if (bundleExtra == null) {
            this.a = new Bundle();
        }
    }
}
