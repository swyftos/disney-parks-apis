package ak;

import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTargetPositionResolverCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetPositionResolverCompose.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/position/TargetPositionResolverCompose\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n533#2,6:84\n*S KotlinDebug\n*F\n+ 1 TargetPositionResolverCompose.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/position/TargetPositionResolverCompose\n*L\n33#1:84,6\n*E\n"})
public final class j8 implements l7 {

    @NotNull
    public final fj.e a;

    @NotNull
    public final cj.c b;

    public j8(@NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = eVar;
        this.b = new cj.c("TargetPositionResolverCompose");
    }

    @Override // ak.l7
    @Nullable
    public final j0 a(@NotNull dl dlVar, int i, int i2) {
        boolean z;
        Object objPrevious;
        si.a scrollWatcher;
        Intrinsics.checkNotNullParameter(dlVar, "gestureTarget");
        pi.a.Companion companion = pi.a.INSTANCE;
        if (zi.c.a(companion.a(), "heatmap") && zi.c.a(companion.a(), "heatmap_compose")) {
            this.b.f("Tap " + dlVar.a.getClass().getSimpleName() + ", " + i + ", " + i2);
            dl.b bVar = dlVar.b;
            pm pmVar = bVar instanceof pm ? (pm) bVar : null;
            if (pmVar != null) {
                ArrayList arrayList = new ArrayList();
                for (ui.e parent = pmVar.a; parent != null; parent = parent.getParent()) {
                    if (parent.getScrollWatcher() != null) {
                        arrayList.add(parent);
                    }
                }
                this.b.f("Parent Compose scrollers: " + CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                do {
                    z = false;
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    scrollWatcher = ((ui.e) objPrevious).getScrollWatcher();
                } while (!(scrollWatcher != null ? scrollWatcher.getIsMain() : false));
                ui.e eVar = (ui.e) objPrevious;
                if (eVar == null) {
                    return null;
                }
                int i3 = eVar.getBounds().left;
                int i4 = eVar.getBounds().top;
                si.a scrollWatcher2 = eVar.getScrollWatcher();
                int viewScrollX = scrollWatcher2 != null ? scrollWatcher2.getViewScrollX() : 0;
                si.a scrollWatcher3 = eVar.getScrollWatcher();
                int iF = scrollWatcher3 != null ? scrollWatcher3.f() : 0;
                int iT = this.a.t((i - i3) + viewScrollX);
                int iT2 = this.a.t((i2 - i4) + iF);
                this.b.f("Final pos " + iT + ", " + iT2 + " inside " + eVar.getId() + " / " + eVar.getName() + ": pos " + i3 + ", " + i4 + " / scroll " + viewScrollX + ", " + iF);
                si.a scrollWatcher4 = eVar.getScrollWatcher();
                if ((scrollWatcher4 != null && scrollWatcher4.g()) && zi.c.a(pi.a.INSTANCE.a(), "disable_analytics_tap_on_scrolling")) {
                    z = true;
                }
                String str = z ? "[cs_internal_discard]" : "0";
                Intrinsics.checkNotNullParameter(str, "ref");
                return new j0(new j0.b(str, new j0.a(iT, iT2)));
            }
        }
        return null;
    }
}
