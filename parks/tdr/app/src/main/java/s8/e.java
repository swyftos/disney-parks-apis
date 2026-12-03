package S8;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.NoSuchElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: OlcDebugPref.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010'\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010-\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00100\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00061"}, d2 = {"LS8/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "h", "(Landroid/content/Context;)V", "Landroid/content/SharedPreferences;", "b", "Landroid/content/SharedPreferences;", "preferences", "LS8/a;", "value", "()LS8/a;", "j", "(LS8/a;)V", "locationState", "LS8/d;", "g", "()LS8/d;", "o", "(LS8/d;)V", "tpsState", "LS8/c;", "a", "()LS8/c;", "i", "(LS8/c;)V", "landState", "f", "n", "seaState", "LS8/b;", "c", "()LS8/b;", "k", "(LS8/b;)V", "maintenanceState", "", "e", "()Z", "m", "(Z)V", "photoDisabilityMode", "d", "l", "photoConfirmDisabilityMode", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e {
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static SharedPreferences preferences;

    private e() {
    }

    public final c a() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        int i = sharedPreferences.getInt("key_land_debug_state", 0);
        for (c cVar : c.values()) {
            if (cVar.getState() == i) {
                return cVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final a b() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        int i = sharedPreferences.getInt("key_location_debug_state", 0);
        for (a aVar : a.values()) {
            if (aVar.getState() == i) {
                return aVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final b c() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        int i = sharedPreferences.getInt("key_maintainance_debug_pref", 0);
        for (b bVar : b.values()) {
            if (bVar.getState() == i) {
                return bVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final boolean d() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean("key_photo_confirm_disability_mode", false);
    }

    public final boolean e() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean("key_photo_disability_mode", false);
    }

    public final c f() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        int i = sharedPreferences.getInt("key_sea_debug_state", 0);
        for (c cVar : c.values()) {
            if (cVar.getState() == i) {
                return cVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final d g() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        int i = sharedPreferences.getInt("key_tps_debug_state", 0);
        for (d dVar : d.values()) {
            if (dVar.getState() == i) {
                return dVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void h(Context context) {
        C1346t.f(context, "context");
        preferences = context.getSharedPreferences("key_olc_debug_pref", 0);
    }

    public final void i(c value) {
        C1346t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_land_debug_state", value.getState()).apply();
    }

    public final void j(a value) {
        C1346t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_location_debug_state", value.ordinal()).apply();
    }

    public final void k(b value) {
        C1346t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_maintainance_debug_pref", value.getState()).apply();
    }

    public final void l(boolean z) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putBoolean("key_photo_confirm_disability_mode", z).apply();
    }

    public final void m(boolean z) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putBoolean("key_photo_disability_mode", z).apply();
    }

    public final void n(c value) {
        C1346t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_sea_debug_state", value.getState()).apply();
    }

    public final void o(d value) {
        C1346t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C1346t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_tps_debug_state", value.getState()).apply();
    }
}
