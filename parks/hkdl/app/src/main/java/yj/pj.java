package yj;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nViewEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/ViewEventProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1855#2,2:41\n*S KotlinDebug\n*F\n+ 1 ViewEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/ViewEventProvider\n*L\n38#1:41,2\n*E\n"})
public final class pj implements t, i3 {
    public final dj.e a;
    public final sm b;

    public pj(dj.e eVar) {
        sm smVar = new sm();
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(smVar, "mutationDetector");
        this.a = eVar;
        this.b = smVar;
    }

    @Override // yj.t
    public final ArrayList a(wi.c cVar, long j) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        b(cVar);
        return this.b.a(cVar, j);
    }

    @Override // yj.t
    public final void b() {
        this.b.b = true;
    }

    @Override // yj.i3
    public final void a() {
        sm smVar = this.b;
        synchronized (smVar) {
            try {
                wi.c cVar = smVar.a;
                if (cVar != null) {
                    wi.c.INSTANCE.d(cVar);
                }
                smVar.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(wi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        cVar.j0(this.a.t(cVar.getPosX()));
        cVar.k0(this.a.t(cVar.getPosY()));
        cVar.u0(this.a.t(cVar.getWidth()));
        cVar.Z(this.a.t(cVar.getHeight()));
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            b((wi.c) it.next());
        }
    }
}
