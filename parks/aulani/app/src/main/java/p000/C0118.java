package p000;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςςςςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"formatStackTrace", "", "", "mobilekeys-api"}, k = 2, mv = {1, 1, 16})
public final class C0118 {
    /* JADX INFO: renamed from: Ъ042A042A042A042A042AЪ, reason: contains not printable characters */
    public static final String m732042A042A042A042A042A(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, C0441.m1559040F040F040F("R$\u0019\u001b&W\u001b%)%\u001a.\u000e0\u001e!*\u00143#&)", (char) (C0419.m1520046D046D046D() ^ 402053432), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, C0441.m1559040F040F040F("halm`gbUe]eWi&ie>`[S]W\u0015\u0017", (char) (C0421.m1523046D046D046D046D() ^ (-2116079777)), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        return string;
    }
}
