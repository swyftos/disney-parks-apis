package W1;

import android.view.ViewGroup;
import androidx.transition.R$id;

/* JADX INFO: renamed from: W1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scene.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C1970j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f12522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f12523b;

    public static C1970j b(ViewGroup viewGroup) {
        return (C1970j) viewGroup.getTag(R$id.transition_current_scene);
    }

    static void c(ViewGroup viewGroup, C1970j c1970j) {
        viewGroup.setTag(R$id.transition_current_scene, c1970j);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f12522a) != this || (runnable = this.f12523b) == null) {
            return;
        }
        runnable.run();
    }
}
