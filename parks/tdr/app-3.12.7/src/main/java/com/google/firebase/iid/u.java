package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SharedPreferences f31881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f31882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Long> f31883c = new S.a();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f31884d = TimeUnit.DAYS.toMillis(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f31885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f31886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f31887c;

        private a(String str, String str2, long j10) {
            this.f31885a = str;
            this.f31886b = str2;
            this.f31887c = j10;
        }

        static String a(String str, String str2, long j10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str);
                jSONObject.put("appVersion", str2);
                jSONObject.put("timestamp", j10);
                return jSONObject.toString();
            } catch (JSONException e10) {
                String strValueOf = String.valueOf(e10);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 24);
                sb2.append("Failed to encode token: ");
                sb2.append(strValueOf);
                Log.w("FirebaseInstanceId", sb2.toString());
                return null;
            }
        }

        static String b(a aVar) {
            if (aVar == null) {
                return null;
            }
            return aVar.f31885a;
        }

        static a d(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!str.startsWith("{")) {
                return new a(str, null, 0L);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new a(jSONObject.getString("token"), jSONObject.getString("appVersion"), jSONObject.getLong("timestamp"));
            } catch (JSONException e10) {
                String strValueOf = String.valueOf(e10);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 23);
                sb2.append("Failed to parse token: ");
                sb2.append(strValueOf);
                Log.w("FirebaseInstanceId", sb2.toString());
                return null;
            }
        }

        boolean c(String str) {
            return System.currentTimeMillis() > this.f31887c + f31884d || !str.equals(this.f31886b);
        }
    }

    public u(Context context) {
        this.f31882b = context;
        this.f31881a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        a("com.google.android.gms.appid-no-backup");
    }

    private void a(String str) {
        File file = new File(androidx.core.content.a.g(this.f31882b), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || i()) {
                return;
            }
            Log.i("FirebaseInstanceId", "App restored, clearing state");
            d();
        } catch (IOException e10) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(e10.getMessage());
                Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    static String b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 6);
        sb2.append(str);
        sb2.append("|S|cre");
        return sb2.toString();
    }

    private String c(String str, String str2, String str3) {
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append(str);
        sb2.append("|T|");
        sb2.append(str2);
        sb2.append("|");
        sb2.append(str3);
        return sb2.toString();
    }

    private long g(String str) {
        String string = this.f31881a.getString(b(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private long l(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f31881a.contains(b(str, "cre"))) {
            return g(str);
        }
        SharedPreferences.Editor editorEdit = this.f31881a.edit();
        editorEdit.putString(b(str, "cre"), String.valueOf(jCurrentTimeMillis));
        editorEdit.commit();
        return jCurrentTimeMillis;
    }

    public synchronized void d() {
        this.f31883c.clear();
        this.f31881a.edit().clear().commit();
    }

    public synchronized void e(String str, String str2, String str3) {
        String strC = c(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.f31881a.edit();
        editorEdit.remove(strC);
        editorEdit.commit();
    }

    public synchronized long f(String str) {
        Long l10 = this.f31883c.get(str);
        if (l10 != null) {
            return l10.longValue();
        }
        return g(str);
    }

    public synchronized a h(String str, String str2, String str3) {
        return a.d(this.f31881a.getString(c(str, str2, str3), null));
    }

    public synchronized boolean i() {
        return this.f31881a.getAll().isEmpty();
    }

    public synchronized void j(String str, String str2, String str3, String str4, String str5) {
        String strA = a.a(str4, str5, System.currentTimeMillis());
        if (strA == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f31881a.edit();
        editorEdit.putString(c(str, str2, str3), strA);
        editorEdit.commit();
    }

    public synchronized long k(String str) {
        long jL;
        jL = l(str);
        this.f31883c.put(str, Long.valueOf(jL));
        return jL;
    }
}
