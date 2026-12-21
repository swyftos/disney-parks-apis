package P5;

import I5.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f9811a;

    g(q qVar) {
        this.f9811a = qVar;
    }

    private static h a(int i10) {
        if (i10 == 3) {
            return new l();
        }
        F5.f.f().d("Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.");
        return new b();
    }

    public d b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.f9811a, jSONObject);
    }
}
