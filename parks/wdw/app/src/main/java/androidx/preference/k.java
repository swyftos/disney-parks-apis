package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class k extends w {
    final RecyclerView a;
    final androidx.core.view.a b;
    final androidx.core.view.a c;

    class a extends androidx.core.view.a {
        a() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, y4.j jVar) {
            Preference preferenceE0;
            k.this.b.onInitializeAccessibilityNodeInfo(view, jVar);
            int childAdapterPosition = k.this.a.getChildAdapterPosition(view);
            RecyclerView.h adapter = k.this.a.getAdapter();
            if ((adapter instanceof h) && (preferenceE0 = ((h) adapter).e0(childAdapterPosition)) != null) {
                preferenceE0.X(jVar);
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            return k.this.b.performAccessibilityAction(view, i, bundle);
        }
    }

    public k(RecyclerView recyclerView) {
        super(recyclerView);
        this.b = super.getItemDelegate();
        this.c = new a();
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.w
    public androidx.core.view.a getItemDelegate() {
        return this.c;
    }
}
