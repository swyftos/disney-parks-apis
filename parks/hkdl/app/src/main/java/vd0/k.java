package vd0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k implements o {
    private static final o[] c = new o[0];
    private Map<e, ?> a;
    private o[] b;

    private q c(c cVar) throws m {
        o[] oVarArr = this.b;
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw m.a();
                }
                try {
                    return oVar.a(cVar, this.a);
                } catch (p unused) {
                }
            }
            Map<e, ?> map = this.a;
            if (map != null && map.containsKey(e.ALSO_INVERTED)) {
                cVar.a().d();
                for (o oVar2 : this.b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw m.a();
                    }
                    try {
                        return oVar2.a(cVar, this.a);
                    } catch (p unused2) {
                    }
                }
            }
        }
        throw m.a();
    }

    @Override // vd0.o
    public q a(c cVar, Map<e, ?> map) throws m {
        e(map);
        return c(cVar);
    }

    @Override // vd0.o
    public q b(c cVar) throws m {
        e(null);
        return c(cVar);
    }

    public q d(c cVar) throws m {
        if (this.b == null) {
            e(null);
        }
        return c(cVar);
    }

    public void e(Map<e, ?> map) {
        this.a = map;
        boolean z = map != null && map.containsKey(e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z2 = collection.contains(a.UPC_A) || collection.contains(a.UPC_E) || collection.contains(a.EAN_13) || collection.contains(a.EAN_8) || collection.contains(a.CODABAR) || collection.contains(a.CODE_39) || collection.contains(a.CODE_93) || collection.contains(a.CODE_128) || collection.contains(a.ITF) || collection.contains(a.RSS_14) || collection.contains(a.RSS_EXPANDED);
            if (z2 && !z) {
                arrayList.add(new le0.p(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new ue0.a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new fe0.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new wd0.b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new pe0.b());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new je0.a());
            }
            if (z2 && z) {
                arrayList.add(new le0.p(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z) {
                arrayList.add(new le0.p(map));
            }
            arrayList.add(new ue0.a());
            arrayList.add(new fe0.a());
            arrayList.add(new wd0.b());
            arrayList.add(new pe0.b());
            arrayList.add(new je0.a());
            if (z) {
                arrayList.add(new le0.p(map));
            }
        }
        this.b = (o[]) arrayList.toArray(c);
    }

    @Override // vd0.o
    public void reset() {
        o[] oVarArr = this.b;
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                oVar.reset();
            }
        }
    }
}
