package androidx.activity;

import android.view.View;
import androidx.core.viewtree.ViewTree;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewTreeOnBackPressedDispatcherOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"findViewTreeOnBackPressedDispatcherOwner", "Landroidx/activity/OnBackPressedDispatcherOwner;", "Landroid/view/View;", "get", "setViewTreeOnBackPressedDispatcherOwner", "", "onBackPressedDispatcherOwner", "set", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ViewTreeOnBackPressedDispatcherOwner {
    public static final void set(View r1, OnBackPressedDispatcherOwner r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "onBackPressedDispatcherOwner");
        r1.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, r2);
    }

    public static final OnBackPressedDispatcherOwner get(View r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
    L4:
        if (r3 == null) goto L15;
        Object r1 = r3.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
        if ((r1 instanceof OnBackPressedDispatcherOwner) == false) goto L8;
        OnBackPressedDispatcherOwner r2 = (OnBackPressedDispatcherOwner) r1;
    L9:
        if (r2 != null) goto L10;
        Object r4 = ViewTree.getParentOrViewTreeDisjointParent(r3);
        if ((r4 instanceof View) == true) goto L13;
        r3 = null;
        goto L4
    L13:
        r3 = (View) r4;
        goto L4
    L10:
        return r2;
    L8:
        r2 = null;
        goto L9
    L15:
        return null;
    }
}
