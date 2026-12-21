package R8;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.NoSuchElementException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OlcDebugPref.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u00198F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010'\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\"8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010-\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00100\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u00061"}, d2 = {"LR8/e;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "h", "(Landroid/content/Context;)V", "Landroid/content/SharedPreferences;", "b", "Landroid/content/SharedPreferences;", "preferences", "LR8/a;", "value", "()LR8/a;", "j", "(LR8/a;)V", "locationState", "LR8/d;", "g", "()LR8/d;", "o", "(LR8/d;)V", "tpsState", "LR8/c;", "a", "()LR8/c;", "i", "(LR8/c;)V", "landState", "f", "n", "seaState", "LR8/b;", "c", "()LR8/b;", "k", "(LR8/b;)V", "maintenanceState", "", "e", "()Z", "m", "(Z)V", "photoDisabilityMode", "d", "l", "photoConfirmDisabilityMode", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f10734a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static SharedPreferences preferences;

    private e() {
    }

    public final c a() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        int i10 = sharedPreferences.getInt("key_land_debug_state", 0);
        for (c cVar : c.values()) {
            if (cVar.getState() == i10) {
                return cVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final a b() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        int i10 = sharedPreferences.getInt("key_location_debug_state", 0);
        for (a aVar : a.values()) {
            if (aVar.getState() == i10) {
                return aVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final b c() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        int i10 = sharedPreferences.getInt("key_maintainance_debug_pref", 0);
        for (b bVar : b.values()) {
            if (bVar.getState() == i10) {
                return bVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final boolean d() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean("key_photo_confirm_disability_mode", false);
    }

    public final boolean e() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean("key_photo_disability_mode", false);
    }

    public final c f() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        int i10 = sharedPreferences.getInt("key_sea_debug_state", 0);
        for (c cVar : c.values()) {
            if (cVar.getState() == i10) {
                return cVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final d g() {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        int i10 = sharedPreferences.getInt("key_tps_debug_state", 0);
        for (d dVar : d.values()) {
            if (dVar.getState() == i10) {
                return dVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void h(Context context) {
        C4448t.f(context, "context");
        preferences = context.getSharedPreferences("key_olc_debug_pref", 0);
    }

    public final void i(c value) {
        C4448t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_land_debug_state", value.getState()).apply();
    }

    public final void j(a value) {
        C4448t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_location_debug_state", value.ordinal()).apply();
    }

    public final void k(b value) {
        C4448t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_maintainance_debug_pref", value.getState()).apply();
    }

    public final void l(boolean z10) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putBoolean("key_photo_confirm_disability_mode", z10).apply();
    }

    public final void m(boolean z10) {
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putBoolean("key_photo_disability_mode", z10).apply();
    }

    public final void n(c value) {
        C4448t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_sea_debug_state", value.getState()).apply();
    }

    public final void o(d value) {
        C4448t.f(value, "value");
        SharedPreferences sharedPreferences = preferences;
        if (sharedPreferences == null) {
            C4448t.w("preferences");
            sharedPreferences = null;
        }
        sharedPreferences.edit().putInt("key_tps_debug_state", value.getState()).apply();
    }
}
