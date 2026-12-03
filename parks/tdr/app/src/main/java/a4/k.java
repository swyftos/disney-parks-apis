package a4;

import android.os.Build;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.B;
import qb.D;
import qb.w;

/* JADX INFO: compiled from: HTTPInterceptors.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La4/k;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class k implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5657b;

    /* JADX INFO: renamed from: a4.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HTTPInterceptors.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"La4/k$a;", "", "<init>", "()V", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String value) throws IOException {
            StringBuilder sb = new StringBuilder();
            int length = value.length();
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = value.charAt(i5);
                if (cCharAt == '\t' || (' ' <= cCharAt && cCharAt < 127)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            t.e(string, "filterTo(StringBuilder(), predicate).toString()");
            return string;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        String strB = companion.b("4.10.3");
        String str = Build.VERSION.RELEASE;
        t.e(str, "RELEASE");
        String strB2 = companion.b(str);
        String str2 = Build.MANUFACTURER;
        t.e(str2, "MANUFACTURER");
        String strB3 = companion.b(str2);
        String str3 = Build.MODEL;
        t.e(str3, "MODEL");
        f5657b = "OneID/" + strB + " (Build 231032019; Android " + strB2 + "; " + strB3 + " " + companion.b(str3) + ")";
    }

    public D a(w.a chain) {
        t.f(chain, "chain");
        B.a aVarH = chain.request().h();
        aVarH.a("User-Agent", f5657b);
        D dB = chain.b(aVarH.b());
        t.e(dB, "chain.proceed(request)");
        return dB;
    }
}
