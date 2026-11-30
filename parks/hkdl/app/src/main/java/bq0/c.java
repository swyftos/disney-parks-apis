package bq0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c extends ArrayList<org.jsoup.nodes.h> {
    public c() {
    }

    @Override // java.util.ArrayList
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c(size());
        Iterator<org.jsoup.nodes.h> it = iterator();
        while (it.hasNext()) {
            cVar.add(it.next().m());
        }
        return cVar;
    }

    public String c() {
        StringBuilder sbB = aq0.b.b();
        for (org.jsoup.nodes.h hVar : this) {
            if (sbB.length() != 0) {
                sbB.append("\n");
            }
            sbB.append(hVar.z());
        }
        return aq0.b.m(sbB);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return c();
    }

    public c(int i) {
        super(i);
    }

    public c(List<org.jsoup.nodes.h> list) {
        super(list);
    }
}
