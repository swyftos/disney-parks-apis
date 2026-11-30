package j30;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class m {
    private boolean center = false;
    private q previewScalingStrategy = new n();
    private int rotation;
    private i30.k viewfinderSize;

    public m(int i, i30.k kVar) {
        this.rotation = i;
        this.viewfinderSize = kVar;
    }

    public i30.k a(List<i30.k> list, boolean z) {
        return this.previewScalingStrategy.b(list, b(z));
    }

    public i30.k b(boolean z) {
        i30.k kVar = this.viewfinderSize;
        if (kVar == null) {
            return null;
        }
        return z ? kVar.c() : kVar;
    }

    public int c() {
        return this.rotation;
    }

    public Rect d(i30.k kVar) {
        return this.previewScalingStrategy.d(kVar, this.viewfinderSize);
    }

    public void e(q qVar) {
        this.previewScalingStrategy = qVar;
    }
}
