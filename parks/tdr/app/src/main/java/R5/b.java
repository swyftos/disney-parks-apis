package R5;

import L5.o;
import N5.A;
import O5.g;
import S5.i;
import X4.AbstractC0766j;
import android.content.Context;
import i4.t;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b {
    private static final g c = new g();
    private static final String d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    private static final String e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    private static final g4.g<A, byte[]> f = new g4.g() { // from class: R5.a
        public final Object apply(Object obj) {
            return b.c.E((A) obj).getBytes(Charset.forName("UTF-8"));
        }
    };
    private final d a;
    private final g4.g<A, byte[]> b;

    b(d dVar, g4.g<A, byte[]> gVar) {
        this.a = dVar;
        this.b = gVar;
    }

    public static b b(Context context, i iVar, L5.A a) {
        t.f(context);
        g4.i iVarG = t.c().g(new com.google.android.datatransport.cct.a(d, e));
        g4.c cVarB = g4.c.b("json");
        g4.g<A, byte[]> gVar = f;
        return new b(new d(iVarG.a("FIREBASE_CRASHLYTICS_REPORT", A.class, cVarB, gVar), iVar.b(), a), gVar);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public AbstractC0766j<o> c(o oVar, boolean z) {
        return this.a.h(oVar, z).a();
    }
}
