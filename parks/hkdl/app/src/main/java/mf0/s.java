package mf0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class s implements p {
    private final Map<LDContext, o> a = new HashMap();

    s() {
    }

    @Override // mf0.p
    public List<o.b> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<o> it = this.a.values().iterator();
        while (it.hasNext()) {
            o.b bVarB = it.next().b();
            if (!bVarB.b()) {
                arrayList.add(bVarB);
            }
        }
        this.a.clear();
        return arrayList;
    }

    @Override // mf0.p
    public void b(List<o.b> list) {
        this.a.clear();
        for (o.b bVar : list) {
            if (bVar.d != null && !bVar.b()) {
                o oVar = new o(bVar.d);
                oVar.d(bVar);
                this.a.put(bVar.d, oVar);
            }
        }
    }

    @Override // mf0.p
    public void c(long j, String str, int i, int i2, LDValue lDValue, LDValue lDValue2, LDContext lDContext) {
        this.a.computeIfAbsent(lDContext, new Function() { // from class: mf0.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return new o((LDContext) obj);
            }
        }).e(j, str, i, i2, lDValue, lDValue2, lDContext);
    }

    @Override // mf0.p
    public void clear() {
        this.a.clear();
    }

    @Override // mf0.p
    public boolean isEmpty() {
        Iterator<o> it = this.a.values().iterator();
        while (it.hasNext()) {
            if (!it.next().c()) {
                return false;
            }
        }
        return true;
    }
}
