package dd;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class m<T> implements j<T> {
    private final i a;
    private final Class<T> b;

    public m(String str, Class<T> cls) {
        List<r> listA = w.a(str);
        this.a = (listA.size() <= 0 || !(listA.get(0) instanceof t)) ? null : ((t) listA.get(0)).b();
        this.b = cls;
    }

    @Override // dd.j
    public T a(c cVar) {
        i iVar = this.a;
        if (iVar == null) {
            return null;
        }
        try {
            return this.b.cast(iVar.a(cVar.a, cVar.c));
        } catch (ClassCastException unused) {
            return null;
        }
    }
}
