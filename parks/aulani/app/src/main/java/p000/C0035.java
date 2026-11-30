package p000;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άράάάρά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0035 implements InterfaceC0016 {

    /* JADX INFO: renamed from: ѝ045D045Dѝѝѝ045D, reason: contains not printable characters */
    public static int f228045D045D045D = 2;

    /* JADX INFO: renamed from: ѝ045Dѝѝѝѝ045D, reason: contains not printable characters */
    public static int f229045D045D = 82;

    /* JADX INFO: renamed from: ѝѝ045Dѝѝѝ045D, reason: contains not printable characters */
    public static int f230045D045D = 1;

    /* JADX INFO: renamed from: ѝѝѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int f231045D045D;

    /* JADX INFO: renamed from: ѪѪ046A046AѪ046AѪ, reason: contains not printable characters */
    private final JSONObject f232046A046A046A = new JSONObject();

    /* JADX INFO: renamed from: ѝ045Dѝ045Dѝѝ045D, reason: contains not printable characters */
    public static int m346045D045D045D() {
        return 56;
    }

    /* JADX INFO: renamed from: ѝѝ045D045Dѝѝ045D, reason: contains not printable characters */
    public static int m347045D045D045D() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѕ0405Ѕ0405Ѕ04050405, reason: contains not printable characters */
    public C0018 m3480405040504050405(EnumC0049 enumC0049) throws Exception {
        if (!this.f232046A046A046A.has(enumC0049.toString())) {
            int i = f229045D045D;
            if ((i * (f230045D045D + i)) % f228045D045D045D != 0) {
                f229045D045D = 11;
                f230045D045D = 77;
            }
            try {
                try {
                    try {
                        this.f232046A046A046A.put(enumC0049.toString(), new JSONObject());
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (JSONException unused) {
            }
        }
        try {
            C0018 c0018 = new C0018((JSONObject) this.f232046A046A046A.get(enumC0049.toString()));
            int i2 = f229045D045D;
            if (((f230045D045D + i2) * i2) % f228045D045D045D != f231045D045D) {
                f229045D045D = m346045D045D045D();
                f231045D045D = m346045D045D045D();
            }
            return c0018;
        } catch (JSONException unused2) {
            return null;
        }
    }

    @Override // p000.InterfaceC0016
    /* JADX INFO: renamed from: ццц04460446ц0446 */
    public C0039 mo176044604460446(C0026 c0026) {
        int i = f229045D045D;
        if (((f230045D045D + i) * i) % f228045D045D045D != f231045D045D) {
            f229045D045D = 98;
            f231045D045D = 77;
        }
        String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("GMI:L[]<P_bZcc", (char) (C0420.m1522046D046D() ^ 831683004), (char) (C0421.m1523046D046D046D046D() ^ (-2116079620)), (char) (C0418.m1516046D046D046D() ^ 1672317488));
        JSONObject jSONObject = this.f232046A046A046A;
        C0055 c0055 = new C0055(c0026, strM1557040F040F040F040F, !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        int i2 = f229045D045D;
        if (((f230045D045D + i2) * i2) % m347045D045D045D() != f231045D045D) {
            f229045D045D = 40;
            f231045D045D = 7;
        }
        return c0055;
    }
}
