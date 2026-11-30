package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.r0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class n implements m {
    static final m a = new n();

    n() {
    }

    private static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != view) {
                float fU = r0.u(childAt);
                if (fU > f) {
                    f = fU;
                }
            }
        }
        return f;
    }

    @Override // androidx.recyclerview.widget.m
    public void a(View view) {
    }

    @Override // androidx.recyclerview.widget.m
    public void b(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
        if (z && view.getTag(f9.c.a) == null) {
            Float fValueOf = Float.valueOf(r0.u(view));
            r0.u0(view, e(recyclerView, view) + 1.0f);
            view.setTag(f9.c.a, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // androidx.recyclerview.widget.m
    public void c(View view) {
        Object tag = view.getTag(f9.c.a);
        if (tag instanceof Float) {
            r0.u0(view, ((Float) tag).floatValue());
        }
        view.setTag(f9.c.a, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.m
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }
}
