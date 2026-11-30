package p000;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάράράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0022 extends C0055 {

    /* JADX INFO: renamed from: т0442044204420442т0442, reason: contains not printable characters */
    public static int f15204420442044204420442 = 0;

    /* JADX INFO: renamed from: т0442ттт04420442, reason: contains not printable characters */
    public static int f153044204420442 = 2;

    /* JADX INFO: renamed from: тт0442тт04420442, reason: contains not printable characters */
    public static int f154044204420442 = 29;

    /* JADX INFO: renamed from: ттттт04420442, reason: contains not printable characters */
    public static int f15504420442 = 1;

    /* JADX INFO: renamed from: ьь044C044Cь044C044C, reason: contains not printable characters */
    public static final int f156044C044C044C044C = 8000;

    public C0022(C0026 c0026, JSONObject jSONObject) throws JSONException {
        super(c0026, C0441.m1557040F040F040F040F("\"X\u00043$\u001a,\u0018\u001be)V5\nCM", (char) (C0420.m1522046D046D() ^ 831682878), (char) (C0418.m1516046D046D046D() ^ 1672317669), (char) (C0418.m1516046D046D046D() ^ 1672317495)), m2600446044604460446(jSONObject));
    }

    /* JADX INFO: renamed from: тт044204420442т0442, reason: contains not printable characters */
    public static int m2590442044204420442() {
        return 70;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0077  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[EDGE_INSN: B:35:0x0089->B:23:0x0089 BREAK  A[LOOP:1: B:13:0x0031->B:22:0x0086], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ba -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:37:0x0086
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ццц0446044604460446, reason: contains not printable characters */
    private static java.lang.String m2600446044604460446(org.json.JSONObject r10) throws org.json.JSONException {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            boolean r1 = r10 instanceof org.json.JSONObject
            if (r1 != 0) goto Lb
            java.lang.String r10 = r10.toString()
            goto L12
        Lb:
            r1 = r10
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r10 = com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation.toString(r10)
        L12:
            r0.<init>(r10)
            boolean r10 = r0 instanceof org.json.JSONObject
            if (r10 != 0) goto L1e
        L19:
            java.lang.String r10 = r0.toString()
            goto L25
        L1e:
            r10 = r0
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            java.lang.String r10 = com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation.toString(r0)
        L25:
            int r1 = p000.C0033.m336044604460446(r10)
            r2 = 8000(0x1f40, float:1.121E-41)
            if (r1 <= r2) goto Lbe
            r1 = 0
            r3 = r1
            r4 = r3
            r5 = r4
        L31:
            org.json.JSONArray r6 = r0.names()
            int r6 = r6.length()
            int r7 = m2590442044204420442()
            int r8 = p000.C0022.f15504420442
            int r7 = r7 + r8
            int r8 = m2590442044204420442()
            int r7 = r7 * r8
            int r8 = p000.C0022.f153044204420442
            int r7 = r7 % r8
            int r8 = p000.C0022.f15204420442044204420442
            if (r7 == r8) goto L52
            int r7 = m2590442044204420442()
            p000.C0022.f15204420442044204420442 = r7
        L52:
            if (r3 >= r6) goto L89
            org.json.JSONArray r6 = r0.names()
            java.lang.Object r6 = r6.get(r3)
            java.lang.String r6 = r6.toString()
            java.lang.Object r6 = r0.get(r6)
            java.lang.String r6 = r6.toString()
            int r7 = r6.length()
            int r8 = p000.C0022.f154044204420442
            int r9 = p000.C0022.f15504420442
            int r9 = r9 + r8
            int r8 = r8 * r9
            int r9 = p000.C0022.f153044204420442
            int r8 = r8 % r9
            if (r8 == 0) goto L7f
            r8 = 43
            p000.C0022.f154044204420442 = r8
            r8 = 91
            p000.C0022.f15204420442044204420442 = r8
        L7f:
            if (r7 <= r5) goto L86
            int r5 = r6.length()
            r4 = r3
        L86:
            int r3 = r3 + 1
            goto L31
        L89:
            org.json.JSONArray r3 = r0.names()
            java.lang.Object r3 = r3.get(r4)
            java.lang.String r3 = r3.toString()
            java.lang.Object r4 = r0.get(r3)
            java.lang.String r4 = r4.toString()
            int r10 = p000.C0033.m336044604460446(r10)
            int r10 = r10 - r2
            int r2 = r4.length()
            if (r10 < r2) goto Lac
            r0.remove(r3)
            goto Lb8
        Lac:
            int r2 = r4.length()
            int r2 = r2 - r10
            java.lang.String r10 = r4.substring(r1, r2)
            r0.put(r3, r10)
        Lb8:
            boolean r10 = r0 instanceof org.json.JSONObject
            if (r10 != 0) goto L1e
            goto L19
        Lbe:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0022.m2600446044604460446(org.json.JSONObject):java.lang.String");
    }
}
