package Z3;

import android.os.Build;
import java.io.IOException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p221qb.B;
import p221qb.D;
import p221qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LZ3/k;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class k implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f14118b;

    /* JADX INFO: renamed from: Z3.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HTTPInterceptors.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LZ3/k$a;", "", "<init>", "()V", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String value) throws IOException {
            StringBuilder sb2 = new StringBuilder();
            int length = value.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = value.charAt(i10);
                if (cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)) {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            C4448t.e(string, "filterTo(StringBuilder(), predicate).toString()");
            return string;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        String strB = companion.b("4.10.3");
        String RELEASE = Build.VERSION.RELEASE;
        C4448t.e(RELEASE, "RELEASE");
        String strB2 = companion.b(RELEASE);
        String MANUFACTURER = Build.MANUFACTURER;
        C4448t.e(MANUFACTURER, "MANUFACTURER");
        String strB3 = companion.b(MANUFACTURER);
        String MODEL = Build.MODEL;
        C4448t.e(MODEL, "MODEL");
        f14118b = "OneID/" + strB + " (Build 231032019; Android " + strB2 + "; " + strB3 + " " + companion.b(MODEL) + ")";
    }

    @Override // p221qb.w
    public D a(w.a chain) throws IOException {
        C4448t.f(chain, "chain");
        B.a aVarH = chain.request().h();
        aVarH.a("User-Agent", f14118b);
        D dB = chain.b(aVarH.b());
        C4448t.e(dB, "chain.proceed(request)");
        return dB;
    }
}
