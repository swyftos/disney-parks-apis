package cf0;

import androidx.recyclerview.widget.RecyclerView;
import xe0.f;
import xe0.h;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class e {
    public static <T> T a(RecyclerView.h hVar, Class<T> cls) {
        if (cls.isInstance(hVar)) {
            return cls.cast(hVar);
        }
        if (hVar instanceof xe0.e) {
            return (T) a(((xe0.e) hVar).I(), cls);
        }
        return null;
    }

    public static int b(RecyclerView.h hVar, RecyclerView.h hVar2, int i) {
        return c(hVar, hVar2, null, i, null);
    }

    public static int c(RecyclerView.h hVar, RecyclerView.h hVar2, Object obj, int i, xe0.a aVar) {
        f fVar = new f();
        if (hVar == null) {
            return -1;
        }
        Object obj2 = null;
        while (i != -1 && hVar != hVar2) {
            if (!(hVar instanceof h)) {
                if (hVar2 == null) {
                    break;
                }
                i = -1;
                break;
            }
            fVar.a();
            ((h) hVar).q(fVar, i);
            i = fVar.c;
            obj2 = fVar.b;
            fVar.b();
            hVar = fVar.a;
            if (hVar == null) {
                break;
            }
        }
        if (hVar2 != null && hVar != hVar2) {
            i = -1;
        }
        if (obj == null || obj2 == obj) {
            return i;
        }
        return -1;
    }
}
