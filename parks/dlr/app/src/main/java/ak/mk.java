package ak;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nAnimationSupervisor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n483#2,7:79\n215#3,2:86\n1747#4,2:88\n1749#4:91\n1#5:90\n*S KotlinDebug\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n*L\n49#1:79,7\n50#1:86,2\n61#1:88,2\n61#1:91\n*E\n"})
public final class mk {

    @NotNull
    public final gj.t a;

    @NotNull
    public final nk b;

    @NotNull
    public final LinkedHashMap c;

    public mk(@NotNull gj.t tVar, @NotNull ck ckVar, @NotNull nk nkVar) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(ckVar, "animationStateChecker");
        Intrinsics.checkNotNullParameter(nkVar, "animationTelemetrySender");
        this.a = tVar;
        this.b = nkVar;
        this.c = new LinkedHashMap();
    }

    public final void a() {
        LinkedHashMap linkedHashMap = this.c;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((WeakReference) entry.getValue()).get() == null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            this.c.remove(((Map.Entry) it.next()).getKey());
        }
    }

    public final boolean b(@NotNull View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "root");
        Collection collectionValues = this.c.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                View view2 = (View) ((WeakReference) it.next()).get();
                if (view2 != null) {
                    Intrinsics.checkNotNullExpressionValue(view2, "it");
                    if (ck.a(view2) && Intrinsics.areEqual(view2.getRootView(), view)) {
                        z = true;
                        break;
                    }
                }
            }
        } else {
            z = false;
            break;
        }
        nk nkVar = this.b;
        if (z && nkVar.c == null) {
            nkVar.c = new nk.a(nkVar.b.a());
        } else if (!z) {
            nkVar.c = null;
        }
        nk.a aVar = nkVar.c;
        if (aVar != null && nkVar.b.a() - aVar.a > 1000 && !aVar.b) {
            ub.a.a("Session Replay detected long animation", MapsKt.mapOf(TuplesKt.to("srLink", nkVar.a.a())));
            nk.a aVar2 = nkVar.c;
            if (aVar2 != null) {
                aVar2.b = true;
            }
        }
        return z;
    }
}
