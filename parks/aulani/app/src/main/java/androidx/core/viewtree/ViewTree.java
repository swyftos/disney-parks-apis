package androidx.core.viewtree;

import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewTree.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¨\u0006\u0006"}, d2 = {"getParentOrViewTreeDisjointParent", "Landroid/view/ViewParent;", "Landroid/view/View;", "setViewTreeDisjointParent", "", "parent", "core-viewtree_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewTree {
    public static final void setViewTreeDisjointParent(View r1, ViewParent r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.setTag(R.id.view_tree_disjoint_parent, r2);
    }

    public static final ViewParent getParentOrViewTreeDisjointParent(View r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        ViewParent r0 = r1.getParent();
        if (r0 == null) goto L5;
        return r0;
    L5:
        Object r2 = r1.getTag(R.id.view_tree_disjoint_parent);
        if ((r2 instanceof ViewParent) == true) goto L8;
        return null;
    L8:
        return (ViewParent) r2;
    }
}
