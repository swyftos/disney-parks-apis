package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes13.dex */
public class j {
    private ViewGroup a;
    private Runnable b;

    public static j b(ViewGroup viewGroup) {
        return (j) viewGroup.getTag(h.transition_current_scene);
    }

    static void c(ViewGroup viewGroup, j jVar) {
        viewGroup.setTag(h.transition_current_scene, jVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.a) != this || (runnable = this.b) == null) {
            return;
        }
        runnable.run();
    }
}
