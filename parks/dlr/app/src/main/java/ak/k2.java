package ak;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class k2 implements ti.b {

    @NotNull
    public final j3 a;

    @NotNull
    public final View b;

    public k2(@NotNull j3 j3Var, @NotNull View view) {
        Intrinsics.checkNotNullParameter(j3Var, "uiNodesContext");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = j3Var;
        this.b = view;
    }

    @Override // ti.b
    @Nullable
    public final si.a c() {
        cj.c cVar = lc.f;
        return lc.a.a(this.b);
    }

    @Override // ti.b
    public final boolean d() {
        cj.c cVar = lc.f;
        return lc.a.b(this.b);
    }

    @Override // ti.b
    @NotNull
    public final List<ti.b> getChildren() {
        ui.a aVar = this.a.a;
        int i = 0;
        if (aVar == null || !aVar.b(this.b)) {
            View view = this.b;
            if (!(view instanceof ViewGroup)) {
                return CollectionsKt.emptyList();
            }
            int childCount = ((ViewGroup) view).getChildCount();
            ArrayList arrayList = new ArrayList(childCount);
            while (i < childCount) {
                j3 j3Var = this.a;
                View childAt = ((ViewGroup) this.b).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "view.getChildAt(index)");
                arrayList.add(new k2(j3Var, childAt));
                i++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ti.b bVarH = this.a.a.h(this.b);
        if (bVarH != null) {
            arrayList2.add(bVarH);
        }
        View view2 = this.b;
        if (view2 instanceof ViewGroup) {
            int childCount2 = ((ViewGroup) view2).getChildCount();
            while (i < childCount2) {
                View childAt2 = ((ViewGroup) this.b).getChildAt(i);
                gj.z zVar = gj.z.a;
                Intrinsics.checkNotNullExpressionValue(childAt2, "child");
                if (!zVar.c(childAt2)) {
                    arrayList2.add(new k2(this.a, childAt2));
                }
                i++;
            }
        }
        return arrayList2;
    }
}
