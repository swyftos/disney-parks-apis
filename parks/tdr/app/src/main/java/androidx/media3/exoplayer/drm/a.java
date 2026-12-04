package androidx.media3.exoplayer.drm;

import N0.G;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClearKeyUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a {
    public static byte[] a(byte[] bArr) {
        return G.f3052a >= 27 ? bArr : G.q0(c(G.G(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (G.f3052a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(G.G(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                if (i5 != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                sb.append("{\"k\":\"");
                sb.append(d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return G.q0(sb.toString());
        } catch (JSONException e5) {
            N0.m.d("ClearKeyUtil", "Failed to adjust response data: " + G.G(bArr), e5);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
