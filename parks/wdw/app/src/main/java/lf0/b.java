package lf0;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes36.dex */
public class b extends RecyclerView.j {
    private final WeakReference<a> a;
    private final WeakReference<RecyclerView.h> b;
    private final Object c;

    public interface a {
        void G(RecyclerView.h hVar, Object obj, int i, int i2);

        void J(RecyclerView.h hVar, Object obj, int i, int i2, Object obj2);

        void L(RecyclerView.h hVar, Object obj);

        void O(RecyclerView.h hVar, Object obj, int i, int i2, int i3);

        void W(RecyclerView.h hVar, Object obj, int i, int i2);

        void t(RecyclerView.h hVar, Object obj, int i, int i2);
    }

    public b(a aVar, RecyclerView.h hVar, Object obj) {
        this.a = new WeakReference<>(aVar);
        this.b = new WeakReference<>(hVar);
        this.c = obj;
    }

    public void onChanged() {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.L(hVar, this.c);
    }

    public void onItemRangeChanged(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.t(hVar, this.c, i, i2);
    }

    public void onItemRangeInserted(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.W(hVar, this.c, i, i2);
    }

    public void onItemRangeMoved(int i, int i2, int i3) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.O(hVar, this.c, i, i2, i3);
    }

    public void onItemRangeRemoved(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.G(hVar, this.c, i, i2);
    }

    public void onItemRangeChanged(int i, int i2, Object obj) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.J(hVar, this.c, i, i2, obj);
    }
}
