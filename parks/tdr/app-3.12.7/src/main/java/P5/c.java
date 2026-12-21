package P5;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M5.b f9783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F5.f f9784c;

    public c(String str, M5.b bVar) {
        this(str, bVar, F5.f.f());
    }

    private M5.a b(M5.a aVar, j jVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", jVar.f9812a);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", I5.l.i());
        c(aVar, "Accept", "application/json");
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", jVar.f9813b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", jVar.f9814c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", jVar.f9815d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", jVar.f9816e.a());
        return aVar;
    }

    private void c(M5.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e10) {
            this.f9784c.l("Failed to parse settings JSON from " + this.f9782a, e10);
            this.f9784c.k("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> f(j jVar) {
        HashMap map = new HashMap();
        map.put("build_version", jVar.f9819h);
        map.put("display_version", jVar.f9818g);
        map.put("source", Integer.toString(jVar.f9820i));
        String str = jVar.f9817f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // P5.k
    public JSONObject a(j jVar, boolean z10) {
        if (!z10) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(jVar);
            M5.a aVarB = b(d(mapF), jVar);
            this.f9784c.b("Requesting settings from " + this.f9782a);
            this.f9784c.i("Settings query params were: " + mapF);
            return g(aVarB.c());
        } catch (IOException e10) {
            this.f9784c.e("Settings request failed.", e10);
            return null;
        }
    }

    protected M5.a d(Map<String, String> map) {
        return this.f9783b.a(this.f9782a, map).d("User-Agent", "Crashlytics Android SDK/" + I5.l.i()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    JSONObject g(M5.c cVar) {
        int iB = cVar.b();
        this.f9784c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(cVar.a());
        }
        this.f9784c.d("Settings request failed; (status: " + iB + ") from " + this.f9782a);
        return null;
    }

    boolean h(int i10) {
        return i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203;
    }

    c(String str, M5.b bVar, F5.f fVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f9784c = fVar;
        this.f9783b = bVar;
        this.f9782a = str;
    }
}
