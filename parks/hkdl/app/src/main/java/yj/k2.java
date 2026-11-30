package yj;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k2 implements ri.b {
    public final j3 a;
    public final View b;

    public k2(j3 j3Var, View view) {
        Intrinsics.checkNotNullParameter(j3Var, "uiNodesContext");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = j3Var;
        this.b = view;
    }

    @Override // ri.b
    public final qi.a c() {
        aj.c cVar = lc.f;
        return lc.a.a(this.b);
    }

    @Override // ri.b
    public final boolean d() {
        aj.c cVar = lc.f;
        return lc.a.b(this.b);
    }

    @Override // ri.b
    public final List<ri.b> getChildren() {
        si.a aVar = this.a.a;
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
        ri.b bVarH = this.a.a.h(this.b);
        if (bVarH != null) {
            arrayList2.add(bVarH);
        }
        View view2 = this.b;
        if (view2 instanceof ViewGroup) {
            int childCount2 = ((ViewGroup) view2).getChildCount();
            while (i < childCount2) {
                View childAt2 = ((ViewGroup) this.b).getChildAt(i);
                ej.z zVar = ej.z.a;
                Intrinsics.checkNotNullExpressionValue(childAt2, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
                if (!zVar.c(childAt2)) {
                    arrayList2.add(new k2(this.a, childAt2));
                }
                i++;
            }
        }
        return arrayList2;
    }
}
