package rrdmyaixwdidvtq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000¨\u0006\u0004"}, d2 = {"bio", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class t0 {
    public static int a = 67;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 2;
    }

    public static int b() {
        return 98;
    }

    public static final void c(@NotNull Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        int i = a;
        if (((c + i) * i) % a() != b) {
            a = 70;
            b = b();
        }
        s0.a.d(exc);
        int i2 = a;
        if (((c + i2) * i2) % d != b) {
            a = b();
            b = b();
        }
    }
}
