package kq0;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class k {
    public static int h = 8138;
    public static int i = 2443;
    private static final k j = new k();
    private volatile Context a = null;
    private final AtomicReference b = new AtomicReference();
    private final AtomicReference c = new AtomicReference();

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private final AtomicReference d = new AtomicReference();
    private final AtomicReference e = new AtomicReference();
    private final AtomicReference f = new AtomicReference();
    private final GeI g = new AtomicReference();

    private synchronized void a() {
        try {
            try {
                SharedPreferences sharedPreferencesD = d();
                if (sharedPreferencesD == null) {
                    return;
                }
                SharedPreferences.Editor editorEdit = sharedPreferencesD.edit();
                editorEdit.putString(s0.b("Rxv|Zp~GK]I"), (String) this.b.get());
                editorEdit.putString(s0.b("RnG|\\eOBF"), (String) this.c.get());
                String str = (String) this.d.get();
                if (str != null && !str.isEmpty() && !"0".equals(str)) {
                    editorEdit.putString(s0.b("BmjPAmJFD"), str);
                }
                String str2 = (String) this.e.get();
                if (str2 != null && !str2.isEmpty() && !"0".equals(str2)) {
                    editorEdit.putString(s0.b("BmjPFkFMKE"), str2);
                }
                String str3 = (String) this.f.get();
                if (str3 != null && !str3.isEmpty()) {
                    editorEdit.putString(s0.b("UjnPPlBQSY\\BJr\\Jz\\Aid"), str3);
                }
                String str4 = (String) this.g.get();
                if (str4 != null && !str4.isEmpty() && !"0".equals(str4) && !s0.b("\f,").equals(str4)) {
                    editorEdit.putString(s0.b("ExnfVg~JN"), str4);
                }
                editorEdit.apply();
            } catch (Exception e) {
                a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("R|njqcUB\nLPDK]XBl^"), new Throwable[]{e});
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x007e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00b7, please report this as an issue */
    private String b() {
        String str;
        String strG;
        Exception e;
        String strW;
        String strH = "0";
        String strO = "";
        try {
            com.cyberfend.cyfsecurity.b bVarT = com.cyberfend.cyfsecurity.c.t();
            try {
                if (bVarT != null) {
                    p0 p0VarI = bVarT.I();
                    if (p0VarI != null) {
                        strG = p0VarI.X();
                        String strZ = p0VarI.Z();
                        String strA0 = p0VarI.a0();
                        if (strG == null) {
                            strG = "0";
                        }
                        strH = strZ != null ? strZ : "0";
                        if (strA0 != null) {
                            strO = strA0;
                        }
                    } else {
                        strG = g();
                        strH = h();
                    }
                    strW = w();
                    if (!strO.isEmpty()) {
                        return strG + s0.b("\u0007;>") + strW + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004");
                    }
                    return strG + s0.b("\u0007;>") + strW + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004") + s0.b("\u0007;>") + strO;
                }
                strG = g();
                strH = h();
                strO = o();
            } catch (Exception unused) {
                str = strH;
                strH = strG;
                try {
                    strG = g();
                    try {
                        strH = h();
                        try {
                            strO = o();
                        } catch (Exception e2) {
                            e = e2;
                            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("g|qcPf\u0001WE\tOBZ\rOJ`XKl sba\u001a]YC_"), new Throwable[]{e});
                        }
                    } catch (Exception e3) {
                        String str2 = str;
                        e = e3;
                        strH = str2;
                    }
                } catch (Exception e4) {
                    strG = strH;
                    strH = str;
                    e = e4;
                }
            }
        } catch (Exception unused2) {
            str = "0";
        }
        strW = w();
        if (!strO.isEmpty()) {
            return strG + s0.b("\u0007;>") + strW + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004");
        }
        return strG + s0.b("\u0007;>") + strW + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004") + s0.b("\u0007;>") + strO;
    }

    private synchronized void c() {
        try {
            try {
                SharedPreferences sharedPreferencesD = d();
                if (sharedPreferencesD == null) {
                    return;
                }
                this.b.set(sharedPreferencesD.getString(s0.b("Rxv|Zp~GK]I"), null));
                this.c.set(sharedPreferencesD.getString(s0.b("RnG|\\eOBF"), null));
                String string = sharedPreferencesD.getString(s0.b("BmjPAmJFD"), null);
                if (string == null || string.isEmpty() || "0".equals(string)) {
                    this.d.set(null);
                } else {
                    this.d.set(string);
                }
                String string2 = sharedPreferencesD.getString(s0.b("BmjPFkFMKE"), null);
                if (string2 == null || string2.isEmpty() || "0".equals(string2)) {
                    this.e.set(null);
                } else {
                    this.e.set(string2);
                }
                String string3 = sharedPreferencesD.getString(s0.b("UjnPPlBQSY\\BJr\\Jz\\Aid"), null);
                if (string3 == null || string3.isEmpty()) {
                    this.f.set(null);
                } else {
                    this.f.set(string3);
                }
                String string4 = sharedPreferencesD.getString(s0.b("ExnfVg~JN"), null);
                if (string4 == null || string4.isEmpty() || "0".equals(string4) || s0.b("\f,").equals(string4)) {
                    this.g.set(null);
                } else {
                    this.g.set(string4);
                }
            } catch (Exception e) {
                a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("MrykqcUB\nLPDK]XBl^"), new Throwable[]{e});
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private SharedPreferences d() {
        try {
            if (this.a != null) {
                return this.a.getSharedPreferences(s0.b("Bru!Ti@NK@\u0006EAYAJm\u001e^zeVWA_W[RM"), 0);
            }
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("ruy}PfqQOOMUKCONp\u0010OkcUA@\u001a_Y^RXX\u0001\u0012boP@D|w*`{'`x`g"), new Throwable[0]);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static k j() {
        return j;
    }

    private void p() {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String strB = s0.b("rxv|ZpeB^HkFMEI");
        String strB2 = s0.b("hsq{\\cMJP@F@\u000eNMHkU");
        if (i <= 2442) {
            do {
                i2 = i;
                i3 = i2 + 13;
                if (i3 == 69) {
                    do {
                        i = (i ^ 3843) >> 113;
                    } while ((h ^ 8138) == 0);
                    while (true) {
                        int i7 = h;
                        int i8 = i7 + 39;
                        if (i8 != 77) {
                            if (i8 == 242) {
                                h = ((i7 * 83) ^ 1074) % 26;
                            } else if (i8 == 410) {
                                h *= 6100;
                            } else if (i8 == 544) {
                                h = ((h % 55) + i7) % 45;
                                h *= 6100;
                            }
                        }
                        h = ((h * 24) + i7) % 26;
                        h = ((h % 55) + i7) % 45;
                        h *= 6100;
                    }
                }
            } while (i3 != 197);
            int i9 = i2 ^ 1552;
            if ((h ^ 8138) != 0) {
                do {
                    i5 = h;
                    i6 = i5 + 65;
                    if (i6 == 72) {
                        while (true) {
                            h = (h * 2) % 3;
                        }
                    } else if (i6 == 142) {
                        while (true) {
                            h = (h >> 5) * 112;
                        }
                    }
                } while (i6 != 239);
                h = ((i5 >> 13) * 77) >> 126;
            }
            i = (i9 >> OppErrorCodes.SERVICES_ERROR_RETRYABLE) + i2;
            if ((h ^ 8138) != 0) {
                do {
                    int i11 = h;
                    i4 = i11 + 13;
                    if (i4 == 1) {
                        h = ((i11 * 114) % 125) * 42;
                        break;
                    } else if (i4 == 18) {
                        while (true) {
                            h = h + i11 + i11;
                        }
                    }
                } while (i4 != 116);
                h = (h >> 4) % 26;
            }
        }
        a.a.g(strB, strB2, new Throwable[0]);
        c();
    }

    private String v(String str) {
        int i2;
        int i3;
        if (str != null) {
            return str;
        }
        if (i > 2442) {
            return "";
        }
        do {
            i2 = i;
        } while (i2 + 26 != 71);
        while (true) {
            i = (i >> 69) + i2;
            if ((h ^ 8138) != 0) {
                do {
                    i3 = h;
                } while (i3 + 52 != 31);
                h = (i3 + i3) ^ 1722;
            }
        }
    }

    private String w() {
        String strS;
        int i2;
        int i3;
        int i4;
        try {
            String strF = f();
            if (strF != null && !strF.isEmpty() && !"0".equals(strF) && !s0.b("\f,").equals(strF)) {
                return strF;
            }
            if ((i ^ 2443) != 0) {
                do {
                    i2 = i;
                } while (i2 + 26 != 19);
                i = ((i2 + i2) >> 20) ^ 2629;
                if ((h ^ 8138) != 0) {
                    while (true) {
                        i3 = h;
                        int i5 = i3 + 26;
                        if (i5 == 27) {
                            i4 = (i3 ^ 3202) + i3 + i3;
                        } else {
                            if (i5 == 195) {
                                break;
                            }
                            if (i5 == 348) {
                                while (true) {
                                    h = ((h % 17) + i3) % 29;
                                }
                            } else if (i5 == 382) {
                                i4 = (i3 % 19) >> 37;
                            }
                        }
                        h = i4;
                        break;
                    }
                    h = ((h % 23) ^ 5435) + i3;
                }
            }
            try {
                com.cyberfend.cyfsecurity.b bVarT = com.cyberfend.cyfsecurity.c.t();
                if (bVarT != null && bVarT.M() != null && (strS = bVarT.M().s()) != null && !strS.isEmpty() && !s0.b("\f,").equals(strS) && !"0".equals(strS)) {
                    try {
                        y(strS);
                    } catch (Throwable unused) {
                    }
                    return strS;
                }
            } catch (Exception unused2) {
            }
            return "0";
        } catch (Throwable unused3) {
        }
    }

    public String e() {
        String str = (String) this.b.get();
        return str != null ? str : "";
    }

    public String f() {
        String str = (String) this.g.get();
        return (str == null || str.isEmpty() || s0.b("\f,").equals(str)) ? "0" : str;
    }

    public String g() {
        String str = (String) this.e.get();
        return (str == null || str.isEmpty()) ? "0" : str;
    }

    public String h() {
        String str = (String) this.d.get();
        return (str == null || str.isEmpty()) ? "0" : str;
    }

    public String i() {
        try {
            String strM = m();
            if (strM != null && !strM.isEmpty()) {
                return strM + "$" + v(l0.i().l()) + "$" + v(m0.B().C()) + "$" + n() + "$" + b();
            }
            return s0.b("Ex~n@nU\u000eGFJNBH");
        } catch (Exception e) {
            f0.b(e);
            return s0.b("Ex~n@nU\u000eGFJNBH");
        }
    }

    public synchronized String k() {
        try {
            SharedPreferences sharedPreferencesD = d();
            if (sharedPreferencesD == null) {
                return "";
            }
            String string = sharedPreferencesD.getString(s0.b("RnGgTqI"), null);
            if (string == null) {
                string = "";
            }
            return string;
        } catch (Exception e) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("FxlCTqUpyaITF\rIS`U^|i_\\"), new Throwable[]{e});
            return "";
        }
        throw th;
    }

    public String l() {
        String string;
        try {
            SharedPreferences sharedPreferencesD = d();
            return (sharedPreferencesD == null || (string = sharedPreferencesD.getString(s0.b("QroPGgRSEG[B"), null)) == null) ? "" : string;
        } catch (Exception e) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Fxl_ZUsFYYGI]H\fN{SKxtY]]"), new Throwable[]{e});
            return "";
        }
    }

    public String m() {
        int i2;
        int i3;
        if (this.b.get() == null) {
            return "";
        }
        String str = (String) this.b.get();
        if ((i ^ 2443) == 0) {
            return str;
        }
        do {
            i2 = i;
            i3 = i2 + 26;
            if (i3 == 26) {
                i = ((i2 ^ 2738) + i2) * 81;
                break;
            }
        } while (i3 != 93);
        while (true) {
            i = ((i % OppErrorCodes.SERVICES_ERROR_RETRYABLE) ^ 4809) + i2;
        }
    }

    public String n() {
        return this.c.get() != null ? (String) this.c.get() : "";
    }

    public String o() {
        String str = (String) this.f.get();
        return (str == null || str.isEmpty()) ? "" : str;
    }

    public final void q(Context context) {
        if (context == null) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Hsq{\\cMJPL\u0012\u0007mBB_fHZ(pB]ES]]S\u001eTO\u001b\\TlR"), new Throwable[0]);
        } else {
            this.a = context.getApplicationContext();
            p();
        }
    }

    public boolean r() {
        return this.b.get() != null;
    }

    public void s(String str, String str2, String str3, String str4) {
        try {
            this.b.set(str);
            this.c.set(str2);
            boolean z = (str3 == null || str3.isEmpty() || "0".equals(str3)) ? false : true;
            boolean z2 = (str4 == null || str4.isEmpty() || "0".equals(str4)) ? false : true;
            if (z && z2) {
                this.d.set(str3);
                this.e.set(str4);
            }
            a();
        } catch (Exception e) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Qhl/PzBFZ]AH@"), new Throwable[]{e});
        }
    }

    public synchronized void t(String str) {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD == null) {
            return;
        }
        try {
            sharedPreferencesD.edit().putString(s0.b("QroPGgRSEG[B"), str).apply();
        } catch (Exception e) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("R|njemvqOZXH@^I\u000bfHMmpD[\\T"), new Throwable[]{e});
        }
    }

    public synchronized void u(String str) {
        try {
            SharedPreferences sharedPreferencesD = d();
            if (sharedPreferencesD == null) {
            } else {
                sharedPreferencesD.edit().putString(s0.b("RnGgTqI"), str).apply();
            }
        } catch (Exception e) {
            a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("R|njfQiBYA\bBVNI[wYAf"), new Throwable[]{e});
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public synchronized void x(String str, String str2) {
        boolean z;
        try {
            if (str != null) {
                try {
                    if (str.isEmpty() || "0".equals(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (Exception e) {
                    a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Tm|nAgbSXyIN\\\rIS`U^|i_\\"), new Throwable[]{e});
                }
            } else {
                z = false;
            }
            boolean z2 = (str2 == null || str2.isEmpty() || "0".equals(str2)) ? false : true;
            if (z && z2) {
                this.d.set(str);
                this.e.set(str2);
                SharedPreferences sharedPreferencesD = d();
                if (sharedPreferencesD == null) {
                    return;
                }
                sharedPreferencesD.edit().putString(s0.b("BmjPAmJFD"), (String) this.d.get()).putString(s0.b("BmjPFkFMKE"), (String) this.e.get()).apply();
                return;
            }
            a.a.c(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Tm|nAgbSXyIN\\\r_@j@^md\n\u0012ZTOY[WY\u001c_SUa\u001e\u001cUkhog^fbdh6") + z + s0.b("\r={i\\KOEE\u007fIKGI\u0011") + z2 + ")", new Throwable[0]);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void y(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !"0".equals(str) && !s0.b("\f,").equals(str)) {
                    this.g.set(str);
                    SharedPreferences sharedPreferencesD = d();
                    if (sharedPreferencesD == null) {
                    } else {
                        sharedPreferencesD.edit().putString(s0.b("ExnfVg~JN"), str).apply();
                    }
                }
            } catch (Exception e) {
                a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Tm|nAgeF\\@KBgI\fN{SKxtY]]"), new Throwable[]{e});
            }
        }
    }

    public synchronized void z(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    this.f.set(str);
                    SharedPreferences sharedPreferencesD = d();
                    if (sharedPreferencesD == null) {
                    } else {
                        sharedPreferencesD.edit().putString(s0.b("UjnPPlBQSY\\BJr\\Jz\\Aid"), str).apply();
                    }
                }
            } catch (Exception e) {
                a.a.d(s0.b("rxv|ZpeB^HkFMEI"), s0.b("Tm|nAguT\\lFD\\T\\_fT~iy\\]R^\u0019]O]XLO[Nn"), new Throwable[]{e});
            }
        }
    }
}
