package I5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class v implements w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f2961g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2962h = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f2963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p021b6.f f2966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f2967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2968f;

    public v(Context context, String str, p021b6.f fVar, r rVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f2964b = context;
        this.f2965c = str;
        this.f2966d = fVar;
        this.f2967e = rVar;
        this.f2963a = new x();
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        F5.f.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private String d() {
        try {
            return (String) I.d(this.f2966d.getId());
        } catch (Exception e10) {
            F5.f.f().l("Failed to retrieve Firebase Installations ID.", e10);
            return null;
        }
    }

    private static String e(String str) {
        if (str == null) {
            return null;
        }
        return f2961g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(f2962h, "");
    }

    @Override // I5.w
    public synchronized String a() {
        try {
            String str = this.f2968f;
            if (str != null) {
                return str;
            }
            F5.f.f().i("Determining Crashlytics installation ID...");
            SharedPreferences sharedPreferencesR = C0879g.r(this.f2964b);
            String string = sharedPreferencesR.getString("firebase.installation.id", null);
            F5.f.f().i("Cached Firebase Installation ID: " + string);
            if (this.f2967e.d()) {
                String strD = d();
                F5.f.f().i("Fetched Firebase Installation ID: " + strD);
                if (strD == null) {
                    strD = string == null ? c() : string;
                }
                if (strD.equals(string)) {
                    this.f2968f = l(sharedPreferencesR);
                } else {
                    this.f2968f = b(strD, sharedPreferencesR);
                }
            } else if (k(string)) {
                this.f2968f = l(sharedPreferencesR);
            } else {
                this.f2968f = b(c(), sharedPreferencesR);
            }
            if (this.f2968f == null) {
                F5.f.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
                this.f2968f = b(c(), sharedPreferencesR);
            }
            F5.f.f().i("Crashlytics installation ID: " + this.f2968f);
            return this.f2968f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String f() {
        return this.f2965c;
    }

    public String g() {
        return this.f2963a.a(this.f2964b);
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
