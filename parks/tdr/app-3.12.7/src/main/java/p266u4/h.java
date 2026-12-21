package p266u4;

import A4.d;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import p266u4.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h<T extends h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f55020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f55021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f55022c;

    @VisibleForTesting
    protected h(n nVar, d dVar) {
        C2608m.l(nVar);
        this.f55020a = nVar;
        this.f55022c = new ArrayList();
        f fVar = new f(this, dVar);
        fVar.a();
        this.f55021b = fVar;
    }
}
