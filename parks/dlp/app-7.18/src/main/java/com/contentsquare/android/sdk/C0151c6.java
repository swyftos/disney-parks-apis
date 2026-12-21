package com.contentsquare.android.sdk;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Predicate;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.communication.compose.ComposeScroller;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSnapshotConfigCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotConfigCreator.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/SnapshotConfigCreator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
public final class C0151c6 {

    @NotNull
    public final Function0<ComposeInterface> a;

    @NotNull
    public final C0187g2 b;

    @NotNull
    public final F7 c;

    @NotNull
    public final Y0 d;

    @NotNull
    public final Logger e;

    public C0151c6(K0.b bVar, C0187g2 c0187g2, F7 f7) {
        Y0 y0 = new Y0();
        Intrinsics.checkNotNullParameter(bVar, "composeInterfaceProvider");
        Intrinsics.checkNotNullParameter(c0187g2, "gestureStorage");
        Intrinsics.checkNotNullParameter(f7, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(y0, "classNameResolver");
        this.a = bVar;
        this.b = c0187g2;
        this.c = f7;
        this.d = y0;
        this.e = new Logger("SnapshotConfigCreator");
    }

    @VisibleForTesting
    @Nullable
    public static AbstractC0348w5 a(@NotNull View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "scrollContainer");
        boolean z2 = view.canScrollVertically(-1) || view.canScrollVertically(1);
        boolean z3 = view.canScrollHorizontally(-1) || view.canScrollHorizontally(1);
        if (z2 && z3 && !z) {
            return new AbstractC0348w5.c(view);
        }
        if (z2) {
            return new AbstractC0348w5.b(view);
        }
        if (!z3 || z) {
            return null;
        }
        return new AbstractC0348w5.a(view);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff A[EDGE_INSN: B:52:0x00ff->B:53:0x0100 BREAK  A[LOOP:1: B:20:0x008c->B:97:?]] */
    @VisibleForTesting
    @NotNull
    public final AbstractC0141b6 a(@NotNull ViewGroup viewGroup, boolean z) {
        AbstractC0141b6 abstractC0141b6A;
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        ComposeInterface composeInterface = C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.LONG_SNAPSHOT_JETPACK_COMPOSE) ? (ComposeInterface) this.a.invoke() : null;
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        C0187g2.a aVar = this.b.b;
        if (aVar == null) {
            abstractC0141b6A = null;
            break;
        }
        if (!Intrinsics.areEqual(aVar.c.get(), viewGroup.getWindowToken())) {
            aVar = null;
        }
        if (aVar == null) {
            abstractC0141b6A = null;
            break;
        }
        F7 f7 = this.c;
        int i = aVar.a;
        int i2 = aVar.b;
        f7.getClass();
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        x8 x8Var = new x8();
        E7 e7 = new E7(x8Var, i, i2);
        Predicate<View> predicate = f7.a;
        Intrinsics.checkNotNullParameter(e7, "processor");
        Intrinsics.checkNotNullParameter(predicate, "viewFilter");
        new K2(e7, predicate).a(viewGroup);
        ArrayList arrayList = new ArrayList();
        for (x8.a aVar2 = x8Var.b; aVar2 != null; aVar2 = aVar2.c) {
            Object obj = aVar2.a.get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                abstractC0141b6A = null;
                break;
            }
            View view = (View) it.next();
            Intrinsics.checkNotNullParameter(view, "view");
            if (composeInterface != null && composeInterface.isComposeRootView(view)) {
                C0187g2.a aVar3 = this.b.b;
                ComposeScroller composeScroller = composeInterface.getComposeScroller(view, aVar3 != null ? new Pair<>(Integer.valueOf(aVar3.a), Integer.valueOf(aVar3.b)) : null);
                if (composeScroller != null) {
                    abstractC0141b6A = new AbstractC0343w0.a(composeScroller);
                } else {
                    abstractC0141b6A = null;
                }
            } else if (!(view.isScrollContainer() || (view instanceof ScrollView) || (view instanceof NestedScrollView)) || (view instanceof HorizontalScrollView) || (view instanceof WebView) || ExtensionsKt.isDerivedInstanceOf(view, "NavigationMenuView") || StringsKt.startsWith$default((String) this.d.invoke(view), "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                abstractC0141b6A = null;
            } else {
                abstractC0141b6A = a(view, z);
            }
        } while (abstractC0141b6A == null);
        this.e.d("Searched last scrolled: " + abstractC0141b6A);
        if (abstractC0141b6A == null && composeInterface != null) {
            ComposeScroller composeScroller$default = ComposeInterface.DefaultImpls.getComposeScroller$default(composeInterface, viewGroup, null, 2, null);
            abstractC0141b6A = composeScroller$default != null ? new AbstractC0343w0.a(composeScroller$default) : null;
            this.e.d("Searched Compose: " + abstractC0141b6A);
        }
        if (abstractC0141b6A == null) {
            List listMutableListOf = CollectionsKt.mutableListOf(new View[]{viewGroup});
            do {
                View view2 = (View) listMutableListOf.remove(0);
                if ((view2.isScrollContainer() || (view2 instanceof ScrollView) || (view2 instanceof NestedScrollView)) && !(view2 instanceof HorizontalScrollView) && !(view2 instanceof WebView) && !ExtensionsKt.isDerivedInstanceOf(view2, "NavigationMenuView") && !StringsKt.startsWith$default((String) this.d.invoke(view2), "androidx.viewpager2.widget.ViewPager2", false, 2, (Object) null)) {
                    abstractC0141b6A = a(view2, z);
                }
                if (view2 instanceof ViewGroup) {
                    CollectionsKt.addAll(listMutableListOf, ViewGroupKt.getChildren((ViewGroup) view2));
                }
                if (abstractC0141b6A != null) {
                    break;
                }
            } while (!listMutableListOf.isEmpty());
            this.e.d("Searched view tree: " + abstractC0141b6A);
        }
        return abstractC0141b6A == null ? AbstractC0141b6.a.a : abstractC0141b6A;
    }
}
