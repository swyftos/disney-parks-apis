package ak;

import android.view.View;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTargetPositionResolverForViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetPositionResolverForViews.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/view/position/TargetPositionResolverForViews\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n533#2,6:79\n*S KotlinDebug\n*F\n+ 1 TargetPositionResolverForViews.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/view/position/TargetPositionResolverForViews\n*L\n28#1:79,6\n*E\n"})
public final class v8 implements l7 {

    @NotNull
    public final fj.e a;

    @NotNull
    public final cj.c b;

    public v8(@NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = eVar;
        this.b = new cj.c("TargetPositionResolverForViews");
    }

    @Override // ak.l7
    @NotNull
    public final j0 a(@NotNull dl dlVar, int i, int i2) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(dlVar, "gestureTarget");
        this.b.f("Tap " + dlVar.a.getClass().getSimpleName() + ", " + i + ", " + i2);
        View view = dlVar.a;
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (view == null) {
                break;
            }
            cj.c cVar = lc.f;
            si.a aVarA = lc.a.a(view);
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        this.b.f("Parent scrollers: " + CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((si.a) objPrevious).getIsMain());
        si.a aVar = (si.a) objPrevious;
        r4 r4Var = aVar instanceof r4 ? (r4) aVar : null;
        View view2 = r4Var != null ? (View) r4Var.i.get() : null;
        if (aVar == null || view2 == null) {
            int iT = this.a.t(i);
            int iT2 = this.a.t(i2);
            this.b.f("Final pos " + iT + ", " + iT2);
            Intrinsics.checkNotNullParameter("[root]", "ref");
            return new j0(new j0.b("[root]", new j0.a(iT, iT2)));
        }
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        r4 r4Var2 = (r4) aVar;
        int iT3 = this.a.t(r4Var2.getViewScrollX() + (i - iArr[0]));
        int iT4 = this.a.t(r4Var2.f() + (i2 - iArr[1]));
        this.b.f("Final pos " + iT3 + ", " + iT4 + " inside " + view2.getClass().getSimpleName() + ": pos " + iArr[0] + ", " + iArr[1] + " / scroll " + r4Var2.getViewScrollX() + ", " + r4Var2.f());
        String str = (r4Var2.g() && zi.c.a(pi.a.INSTANCE.a(), "disable_analytics_tap_on_scrolling")) ? "[cs_internal_discard]" : "0";
        Intrinsics.checkNotNullParameter(str, "ref");
        return new j0(new j0.b(str, new j0.a(iT3, iT4)));
    }
}
