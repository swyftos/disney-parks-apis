package O5;

import I5.o;
import K5.A;
import L5.g;
import P5.i;
import W4.AbstractC2002j;
import android.content.Context;
import java.nio.charset.Charset;
import p097h4.t;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f9471c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f9472d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f9473e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p071f4.g<A, byte[]> f9474f = new p071f4.g() { // from class: O5.a
        @Override // p071f4.g
        public final Object apply(Object obj) {
            return b.f9471c.E((A) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f9475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p071f4.g<A, byte[]> f9476b;

    b(d dVar, p071f4.g<A, byte[]> gVar) {
        this.f9475a = dVar;
        this.f9476b = gVar;
    }

    public static b b(Context context, i iVar, I5.A a10) {
        t.f(context);
        p071f4.i iVarG = t.c().g(new com.google.android.datatransport.cct.a(f9472d, f9473e));
        p071f4.c cVarB = p071f4.c.b("json");
        p071f4.g<A, byte[]> gVar = f9474f;
        return new b(new d(iVarG.a("FIREBASE_CRASHLYTICS_REPORT", A.class, cVarB, gVar), iVar.b(), a10), gVar);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public AbstractC2002j<o> c(o oVar, boolean z10) {
        return this.f9475a.h(oVar, z10).a();
    }
}
