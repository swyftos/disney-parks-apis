package p062v4;

import B4.e;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import p062v4.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h<T extends h> {
    private final n a;
    protected final f b;
    private final List<Object> c;

    @VisibleForTesting
    protected h(n nVar, e eVar) {
        C0819m.l(nVar);
        this.a = nVar;
        this.c = new ArrayList();
        f fVar = new f(this, eVar);
        fVar.a();
        this.b = fVar;
    }
}
