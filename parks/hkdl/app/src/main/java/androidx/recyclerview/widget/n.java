package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
                float fT = q0.t(childAt);
                if (fT > f) {
                    f = fT;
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
        if (z && view.getTag(y8.c.a) == null) {
            Float fValueOf = Float.valueOf(q0.t(view));
            q0.s0(view, e(recyclerView, view) + 1.0f);
            view.setTag(y8.c.a, fValueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    @Override // androidx.recyclerview.widget.m
    public void c(View view) {
        Object tag = view.getTag(y8.c.a);
        if (tag instanceof Float) {
            q0.s0(view, ((Float) tag).floatValue());
        }
        view.setTag(y8.c.a, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.m
    public void d(Canvas canvas, RecyclerView recyclerView, View view, float f, float f2, int i, boolean z) {
    }
}
