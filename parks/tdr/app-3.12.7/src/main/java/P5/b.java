package P5;

import I5.q;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class b implements h {
    b() {
    }

    static d b(q qVar) {
        return new d(qVar.a() + ((long) 3600000), new d.b(8, 4), new d.a(true, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // P5.h
    public d a(q qVar, JSONObject jSONObject) {
        return b(qVar);
    }
}
