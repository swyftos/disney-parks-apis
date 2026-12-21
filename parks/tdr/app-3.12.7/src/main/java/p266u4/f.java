package p266u4;

import A4.d;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f55013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f55014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f55015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Class<? extends g>, g> f55018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<Object> f55019g;

    @VisibleForTesting
    f(h hVar, d dVar) {
        C2608m.l(hVar);
        C2608m.l(dVar);
        this.f55013a = hVar;
        this.f55014b = dVar;
        this.f55015c = 1800000L;
        this.f55016d = 3024000000L;
        this.f55018f = new HashMap();
        this.f55019g = new ArrayList();
    }

    @VisibleForTesting
    final void a() {
        this.f55017e = true;
    }
}
