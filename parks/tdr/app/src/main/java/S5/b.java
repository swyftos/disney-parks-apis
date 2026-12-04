package S5;

import L5.q;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class b implements h {
    b() {
    }

    static d b(q qVar) {
        return new d(qVar.a() + ((long) 3600000), new d.b(8, 4), new d.a(true, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // S5.h
    public d a(q qVar, JSONObject jSONObject) {
        return b(qVar);
    }
}
