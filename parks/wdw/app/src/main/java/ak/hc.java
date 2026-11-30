package ak;

import android.os.Handler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nFilteredViewEventForFlutterProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n800#2,11:59\n*S KotlinDebug\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n*L\n33#1:59,11\n*E\n"})
public final class hc implements t, i3 {

    @NotNull
    public final sm a;

    @NotNull
    public final di.a b;

    @NotNull
    public final Handler c;

    public hc(di.a aVar, Handler handler) {
        sm smVar = new sm();
        Intrinsics.checkNotNullParameter(smVar, "mutationDetector");
        Intrinsics.checkNotNullParameter(aVar, "bridgeManager");
        Intrinsics.checkNotNullParameter(handler, "mainHandler");
        this.a = smVar;
        this.b = aVar;
        this.c = handler;
    }

    public static final void c(hc hcVar) {
        Intrinsics.checkNotNullParameter(hcVar, "this$0");
        hcVar.b.v();
    }

    @Override // ak.i3
    public final void a() {
        sm smVar = this.a;
        synchronized (smVar) {
            try {
                yi.c cVar = smVar.a;
                if (cVar != null) {
                    yi.c.INSTANCE.d(cVar);
                }
                smVar.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // ak.t
    @NotNull
    public final ArrayList b(@NotNull yi.c cVar, long j) {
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
            d();
        }
        return arrayList;
    }

    public final void d() {
        this.c.post(new Runnable() { // from class: ak.gc
            @Override // java.lang.Runnable
            public final void run() {
                hc.c(this.a);
            }
        });
    }

    @Override // ak.t
    public final void b() {
        this.a.b = true;
    }
}
