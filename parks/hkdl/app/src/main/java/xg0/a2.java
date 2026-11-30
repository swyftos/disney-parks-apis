package xg0;

import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class a2 {
    public final double a;
    public final h1 b;
    public final h1 c;

    public a2(JSONObject jSONObject, String str) {
        this.a = 1.0d;
        String[] strArrSplit = str.split("::");
        String str2 = strArrSplit[1];
        String str3 = strArrSplit[0];
        if (jSONObject.has("zeroCopyBufferAllowed")) {
            this.b = new h1(jSONObject.getString("zeroCopyBufferAllowed"));
        }
        if (jSONObject.has("eglPbufferNotSupported")) {
            this.c = new h1(jSONObject.getString("eglPbufferNotSupported"));
        }
        if (jSONObject.has("frameQualityFactor")) {
            this.a = jSONObject.getDouble("frameQualityFactor");
        }
    }
}
