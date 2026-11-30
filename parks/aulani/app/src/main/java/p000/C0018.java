package p000;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράάρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0018 {

    /* JADX INFO: renamed from: ѝ045D045D045Dѝѝ045D, reason: contains not printable characters */
    public static int f123045D045D045D045D = 43;

    /* JADX INFO: renamed from: ѝ045Dѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f124045D045D045D = 2;

    /* JADX INFO: renamed from: ѝѝѝѝ045Dѝ045D, reason: contains not printable characters */
    public static int f125045D045D = 1;

    /* JADX INFO: renamed from: Ѫ046A046A046AѪ046AѪ, reason: contains not printable characters */
    private final JSONObject f126046A046A046A046A;

    public C0018(JSONObject jSONObject) {
        this.f126046A046A046A046A = jSONObject;
    }

    /* JADX INFO: renamed from: ѝ045D045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int m184045D045D045D045D() {
        return 0;
    }

    /* JADX INFO: renamed from: ѝѝ045Dѝ045Dѝ045D, reason: contains not printable characters */
    public static int m185045D045D045D() {
        return 11;
    }

    /* JADX INFO: renamed from: ѝѝѝ045D045Dѝ045D, reason: contains not printable characters */
    public static int m186045D045D045D() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѕ040504050405Ѕ04050405, reason: contains not printable characters */
    public void m18704050405040504050405(EnumC0001 enumC0001, Object[] objArr) throws Exception {
        JSONArray jSONArray;
        Object jSONArray2;
        int i = f123045D045D045D045D;
        if ((i * (f125045D045D + i)) % f124045D045D045D != 0) {
            f123045D045D045D045D = m185045D045D045D();
            f125045D045D = m185045D045D045D();
        }
        if (!this.f126046A046A046A046A.has(enumC0001.toString())) {
            if (objArr == null) {
                jSONArray2 = new JSONObject();
            } else {
                jSONArray2 = new JSONArray();
                int i2 = f123045D045D045D045D;
                if ((i2 * (f125045D045D + i2)) % f124045D045D045D != 0) {
                    f123045D045D045D045D = 8;
                    f125045D045D = 52;
                }
            }
            try {
                try {
                    this.f126046A046A046A046A.put(enumC0001.toString(), jSONArray2);
                } catch (Exception e) {
                    throw e;
                }
            } catch (JSONException unused) {
            }
        }
        if (objArr != null) {
            try {
                jSONArray = (JSONArray) this.f126046A046A046A046A.get(enumC0001.toString());
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            for (Object obj : objArr) {
                jSONArray.put(obj);
            }
        }
    }

    /* JADX INFO: renamed from: ЅЅ04050405Ѕ04050405, reason: contains not printable characters */
    public void m1880405040504050405(EnumC0001 enumC0001, Object obj) throws Exception {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2 = this.f126046A046A046A046A;
        if (((f123045D045D045D045D + m186045D045D045D()) * f123045D045D045D045D) % f124045D045D045D != m184045D045D045D045D()) {
            int i = f123045D045D045D045D;
            if ((i * (f125045D045D + i)) % f124045D045D045D != 0) {
                f123045D045D045D045D = 71;
                f125045D045D = 4;
            }
            f123045D045D045D045D = m185045D045D045D();
            f125045D045D = m185045D045D045D();
        }
        if (jSONObject2.has(enumC0001.toString())) {
            return;
        }
        try {
            try {
                if (obj == null) {
                    jSONObject = this.f126046A046A046A046A;
                    string = enumC0001.toString();
                    obj = new JSONObject();
                } else {
                    try {
                        jSONObject = this.f126046A046A046A046A;
                        string = enumC0001.toString();
                    } catch (Exception e) {
                        throw e;
                    }
                }
                jSONObject.put(string, obj);
            } catch (JSONException unused) {
            }
        } catch (Exception e2) {
            throw e2;
        }
    }
}
