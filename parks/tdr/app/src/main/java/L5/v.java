package L5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class v implements w {
    private static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    private static final String h = Pattern.quote("/");
    private final x a;
    private final Context b;
    private final String c;
    private final p011e6.f d;
    private final r e;
    private String f;

    public v(Context context, String str, p011e6.f fVar, r rVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.b = context;
        this.c = str;
        this.d = fVar;
        this.e = rVar;
        this.a = new x();
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        I5.f.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private String d() {
        try {
            return (String) I.d(this.d.getId());
        } catch (Exception e) {
            I5.f.f().l("Failed to retrieve Firebase Installations ID.", e);
            return null;
        }
    }

    private static String e(String str) {
        if (str == null) {
            return null;
        }
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(h, "");
    }

    @Override // L5.w
    public synchronized String a() {
        try {
            String str = this.f;
            if (str != null) {
                return str;
            }
            I5.f.f().i("Determining Crashlytics installation ID...");
            SharedPreferences sharedPreferencesR = C0223g.r(this.b);
            String string = sharedPreferencesR.getString("firebase.installation.id", null);
            I5.f.f().i("Cached Firebase Installation ID: " + string);
            if (this.e.d()) {
                String strD = d();
                I5.f.f().i("Fetched Firebase Installation ID: " + strD);
                if (strD == null) {
                    strD = string == null ? c() : string;
                }
                if (strD.equals(string)) {
                    this.f = l(sharedPreferencesR);
                } else {
                    this.f = b(strD, sharedPreferencesR);
                }
            } else if (k(string)) {
                this.f = l(sharedPreferencesR);
            } else {
                this.f = b(c(), sharedPreferencesR);
            }
            if (this.f == null) {
                I5.f.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
                this.f = b(c(), sharedPreferencesR);
            }
            I5.f.f().i("Crashlytics installation ID: " + this.f);
            return this.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
