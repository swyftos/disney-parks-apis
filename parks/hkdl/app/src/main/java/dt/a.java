package dt;

import com.disney.wdpro.support.views.j;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.List;
import zs.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a implements b {
    private final b[] ctaProviders;

    public a(b... bVarArr) {
        this.ctaProviders = (b[]) p.s(bVarArr);
    }

    @Override // dt.b
    public List<j> a(n nVar) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.ctaProviders) {
            arrayList.addAll(bVar.a(nVar));
        }
        return arrayList;
    }
}
