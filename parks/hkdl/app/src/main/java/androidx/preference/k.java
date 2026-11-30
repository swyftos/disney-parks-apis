package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Deprecated
public class k extends w {
    final RecyclerView a;
    final androidx.core.view.a b;
    final androidx.core.view.a c;

    class a extends androidx.core.view.a {
        a() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, u4.j jVar) {
            Preference preferenceL;
            k.this.b.onInitializeAccessibilityNodeInfo(view, jVar);
            int iX0 = k.this.a.x0(view);
            RecyclerView.h adapter = k.this.a.getAdapter();
            if ((adapter instanceof h) && (preferenceL = ((h) adapter).L(iX0)) != null) {
                preferenceL.X(jVar);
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
