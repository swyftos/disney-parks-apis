package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class a0 {

    static class a {
        static int a(ViewGroup viewGroup, int i) {
            return viewGroup.getChildDrawingOrder(i);
        }

        static void b(ViewGroup viewGroup, boolean z) {
            viewGroup.suppressLayout(z);
        }
    }

    static void a(ViewGroup viewGroup, boolean z) {
        a.b(viewGroup, z);
    }
}
