package xe0;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class b extends RecyclerView.j {
    private final WeakReference<a> a;
    private final WeakReference<RecyclerView.h> b;
    private final Object c;

    public interface a {
        void F(RecyclerView.h hVar, Object obj, int i, int i2);

        void h(RecyclerView.h hVar, Object obj, int i, int i2);

        void r(RecyclerView.h hVar, Object obj, int i, int i2);

        void s(RecyclerView.h hVar, Object obj, int i, int i2, Object obj2);

        void v(RecyclerView.h hVar, Object obj);

        void y(RecyclerView.h hVar, Object obj, int i, int i2, int i3);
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
        aVar.v(hVar, this.c);
    }

    public void onItemRangeChanged(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.h(hVar, this.c, i, i2);
    }

    public void onItemRangeInserted(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.F(hVar, this.c, i, i2);
    }

    public void onItemRangeMoved(int i, int i2, int i3) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.y(hVar, this.c, i, i2, i3);
    }

    public void onItemRangeRemoved(int i, int i2) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.r(hVar, this.c, i, i2);
    }

    public void onItemRangeChanged(int i, int i2, Object obj) {
        a aVar = this.a.get();
        RecyclerView.h hVar = this.b.get();
        if (aVar == null || hVar == null) {
            return;
        }
        aVar.s(hVar, this.c, i, i2, obj);
    }
}
