package androidx.recyclerview.widget;

import Ta.Q;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.R$id;

/* JADX INFO: compiled from: ItemTouchUIUtilImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final m f12488a = new n();

    n() {
    }

    private static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f5 = 0.0f;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = recyclerView.getChildAt(i5);
            if (childAt != view) {
                float fT = Q.t(childAt);
                if (fT > f5) {
                    f5 = fT;
                }
            }
        }
        return f5;
    }

    @Override // androidx.recyclerview.widget.m
    public void a(View view) {
        Object tag = view.getTag(R$id.item_touch_helper_previous_elevation);
        if (tag instanceof Float) {
            Q.s0(view, ((Float) tag).floatValue());
        }
        view.setTag(R$id.item_touch_helper_previous_elevation, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.m
    public void c(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f6, int i5, boolean z4) {
        if (z4 && view.getTag(R$id.item_touch_helper_previous_elevation) == null) {
            Float fValueOf = Float.valueOf(Q.t(view));
            Q.s0(view, e(recyclerView, view) + 1.0f);
            view.setTag(R$id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f5);
        view.setTranslationY(f6);
    }

    @Override // androidx.recyclerview.widget.m
    public void b(View view) {
    }

    @Override // androidx.recyclerview.widget.m
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f5, float f6, int i5, boolean z4) {
    }
}
