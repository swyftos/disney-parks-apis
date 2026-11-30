package rrdmyaixwdidvtq;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000¨\u0006\u0003"}, d2 = {"bio", "", "", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class v0 {
    public static int a = 29;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 14;
    }

    public static final void b(@Nullable Throwable th) {
        if (th == null) {
            return;
        }
        s0.a aVar = s0.a;
        int i = a;
        if (((c + i) * i) % d != b) {
            a = 80;
            b = a();
        }
        aVar.d(th);
    }
}
