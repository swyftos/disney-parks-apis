package p062v4;

import B4.e;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class f {
    private final h a;
    private final e b;
    private long c;
    private long d;
    private boolean e;
    private final Map<Class<? extends g>, g> f;
    private final List<Object> g;

    @VisibleForTesting
    f(h hVar, e eVar) {
        C0819m.l(hVar);
        C0819m.l(eVar);
        this.a = hVar;
        this.b = eVar;
        this.c = 1800000L;
        this.d = 3024000000L;
        this.f = new HashMap();
        this.g = new ArrayList();
    }

    @VisibleForTesting
    final void a() {
        this.e = true;
    }
}
