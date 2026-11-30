package ak;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSnapshotConfigCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotConfigCreator.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/SnapshotConfigCreator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n1#2:202\n*E\n"})
public final class z6 {

    @NotNull
    public final e7.b a;

    @NotNull
    public final qk b;

    @NotNull
    public final l1 c;

    @NotNull
    public final kg d;

    @NotNull
    public final cj.c e;

    public z6(e7.b bVar, qk qkVar, l1 l1Var) {
        kg kgVar = new kg();
        Intrinsics.checkNotNullParameter(bVar, "composeInterfaceProvider");
        Intrinsics.checkNotNullParameter(qkVar, "gestureStorage");
        Intrinsics.checkNotNullParameter(l1Var, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(kgVar, "classNameResolver");
        this.a = bVar;
        this.b = qkVar;
        this.c = l1Var;
        this.d = kgVar;
        this.e = new cj.c("SnapshotConfigCreator");
    }

    @Nullable
    public static zd b(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "scrollContainer");
        boolean z2 = view.canScrollVertically(-1) || view.canScrollVertically(1);
        boolean z3 = view.canScrollHorizontally(-1) || view.canScrollHorizontally(1);
        if (z2 && z3 && !z) {
            return new zd.c(view);
        }
        if (z2) {
            return new zd.b(view);
        }
        if (!z3 || z) {
            return null;
        }
        return new zd.a(view);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[EDGE_INSN: B:48:0x00ef->B:49:0x00f0 BREAK  A[LOOP:1: B:16:0x007c->B:94:?]] */
    @NotNull
    public final l6 a(@NotNull ViewGroup viewGroup, boolean z) {
        l6 l6VarB;
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        ui.a aVar = (ui.a) this.a.invoke();
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        qk.a aVar2 = this.b.b;
        if (aVar2 == null) {
            l6VarB = null;
            break;
        }
        if (!Intrinsics.areEqual(aVar2.c.get(), viewGroup.getWindowToken())) {
            aVar2 = null;
        }
        if (aVar2 == null) {
            l6VarB = null;
            break;
        }
        l1 l1Var = this.c;
        int i = aVar2.a;
        int i2 = aVar2.b;
        l1Var.getClass();
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        w3 w3Var = new w3();
        z0 z0Var = new z0(w3Var, i, i2);
        x4.k<View> kVar = l1Var.a;
        Intrinsics.checkNotNullParameter(z0Var, "processor");
        Intrinsics.checkNotNullParameter(kVar, "viewFilter");
        new ka(z0Var, kVar).a(viewGroup);
        ArrayList arrayList = new ArrayList();
        for (w3.a aVar3 = w3Var.b; aVar3 != null; aVar3 = aVar3.c) {
            Object obj = aVar3.a.get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                l6VarB = null;
                break;
            }
            View view = (View) it.next();
            Intrinsics.checkNotNullParameter(view, "view");
            if (aVar != null && aVar.b(view)) {
                qk.a aVar4 = this.b.b;
                ui.d dVarD = aVar.d(view, aVar4 != null ? new Pair<>(Integer.valueOf(aVar4.a), Integer.valueOf(aVar4.b)) : null);
                if (dVarD != null) {
                    l6VarB = new g0.a(dVarD);
                } else {
                    l6VarB = null;
                }
            } else if (!(view.isScrollContainer() || (view instanceof ScrollView) || (view instanceof NestedScrollView)) || (view instanceof HorizontalScrollView) || (view instanceof WebView) || gj.g.h(view, "NavigationMenuView") || StringsKt.startsWith$default((String) this.d.invoke(view), "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                l6VarB = null;
            } else {
                l6VarB = b(view, z);
            }
        } while (l6VarB == null);
        this.e.f("Searched last scrolled: " + l6VarB);
        if (l6VarB == null && aVar != null) {
            ui.d dVarA = ui.a.C0319a.a(aVar, viewGroup, null, 2, null);
            l6VarB = dVarA != null ? new g0.a(dVarA) : null;
            this.e.f("Searched Compose: " + l6VarB);
        }
        if (l6VarB == null) {
            List listMutableListOf = CollectionsKt.mutableListOf(new View[]{viewGroup});
            do {
                View view2 = (View) listMutableListOf.remove(0);
                if ((view2.isScrollContainer() || (view2 instanceof ScrollView) || (view2 instanceof NestedScrollView)) && !(view2 instanceof HorizontalScrollView) && !(view2 instanceof WebView) && !gj.g.h(view2, "NavigationMenuView") && !StringsKt.startsWith$default((String) this.d.invoke(view2), "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                    l6VarB = b(view2, z);
                }
                if (view2 instanceof ViewGroup) {
                    CollectionsKt.addAll(listMutableListOf, androidx.core.view.x0.a((ViewGroup) view2));
                }
                if (l6VarB != null) {
                    break;
                }
            } while (!listMutableListOf.isEmpty());
            this.e.f("Searched view tree: " + l6VarB);
        }
        return l6VarB == null ? l6.a.a : l6VarB;
    }
}
