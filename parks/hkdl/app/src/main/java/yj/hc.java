package yj;

import android.os.Handler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nFilteredViewEventForFlutterProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n800#2,11:59\n*S KotlinDebug\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n*L\n33#1:59,11\n*E\n"})
public final class hc implements t, i3 {
    public final sm a;
    public final bi.a b;
    public final Handler c;

    public hc(bi.a aVar, Handler handler) {
        sm smVar = new sm();
        Intrinsics.checkNotNullParameter(smVar, "mutationDetector");
        Intrinsics.checkNotNullParameter(aVar, "bridgeManager");
        Intrinsics.checkNotNullParameter(handler, "mainHandler");
        this.a = smVar;
        this.b = aVar;
        this.c = handler;
    }

    @Override // yj.t
    public final ArrayList a(wi.c cVar, long j) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        if (!this.b.o()) {
            return this.a.a(cVar, j);
        }
        sm smVar = this.a;
        boolean z = smVar.b;
        ArrayList arrayListA = smVar.a(cVar, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (obj instanceof n) {
                arrayList.add(obj);
            }
        }
        if (z) {
            c();
        }
        return arrayList;
    }

    @Override // yj.t
    public final void b() {
        this.a.b = true;
    }

    public final void c() {
        this.c.post(new Runnable() { // from class: yj.gc
            @Override // java.lang.Runnable
            public final void run() {
                hc.b(this.a);
            }
        });
    }

    public static final void b(hc hcVar) {
        Intrinsics.checkNotNullParameter(hcVar, "this$0");
        hcVar.b.v();
    }

    @Override // yj.i3
    public final void a() {
        sm smVar = this.a;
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
}
