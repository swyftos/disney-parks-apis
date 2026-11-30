package com.google.zxing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class k implements p {
    private static final p[] c = new p[0];
    private Map<e, ?> a;
    private p[] b;

    private r c(c cVar) throws m {
        p[] pVarArr = this.b;
        if (pVarArr != null) {
            for (p pVar : pVarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw m.a();
                }
                try {
                    return pVar.a(cVar, this.a);
                } catch (q unused) {
                }
            }
            Map<e, ?> map = this.a;
            if (map != null && map.containsKey(e.ALSO_INVERTED)) {
                cVar.a().d();
                for (p pVar2 : this.b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw m.a();
                    }
                    try {
                        return pVar2.a(cVar, this.a);
                    } catch (q unused2) {
                    }
                }
            }
        }
        throw m.a();
    }

    @Override // com.google.zxing.p
    public r a(c cVar, Map<e, ?> map) throws m {
        e(map);
        return c(cVar);
    }

    @Override // com.google.zxing.p
    public r b(c cVar) throws m {
        e(null);
        return c(cVar);
    }

    public r d(c cVar) throws m {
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
                arrayList.add(new rd0.p(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new ae0.a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new ld0.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new bd0.b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new vd0.b());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new pd0.a());
            }
            if (z2 && z) {
                arrayList.add(new rd0.p(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z) {
                arrayList.add(new rd0.p(map));
            }
            arrayList.add(new ae0.a());
            arrayList.add(new ld0.a());
            arrayList.add(new bd0.b());
            arrayList.add(new vd0.b());
            arrayList.add(new pd0.a());
            if (z) {
                arrayList.add(new rd0.p(map));
            }
        }
        this.b = (p[]) arrayList.toArray(c);
    }

    @Override // com.google.zxing.p
    public void reset() {
        p[] pVarArr = this.b;
        if (pVarArr != null) {
            for (p pVar : pVarArr) {
                pVar.reset();
            }
        }
    }
}
