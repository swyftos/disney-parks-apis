package X1;

import android.view.ViewGroup;
import androidx.transition.R$id;

/* JADX INFO: renamed from: X1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0732j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f5027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f5028b;

    public static C0732j b(ViewGroup viewGroup) {
        return (C0732j) viewGroup.getTag(R$id.transition_current_scene);
    }

    static void c(ViewGroup viewGroup, C0732j c0732j) {
        viewGroup.setTag(R$id.transition_current_scene, c0732j);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f5027a) != this || (runnable = this.f5028b) == null) {
            return;
        }
        runnable.run();
    }
}
