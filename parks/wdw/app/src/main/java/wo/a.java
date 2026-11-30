package wo;

import com.disney.wdpro.facilityui.fragments.detail.q;
import com.disney.wdpro.support.views.j;
import com.google.common.base.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a implements b {
    public static final String CTA_COMPOSITE_SECOND_ROW = "CTACompositeSecondRow";
    private final b[] ctaProviders;

    public a(b... bVarArr) {
        this.ctaProviders = (b[]) s.s(bVarArr);
    }

    @Override // wo.b
    public List<j> a(q qVar) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.ctaProviders) {
            arrayList.addAll(bVar.a(qVar));
        }
        return arrayList;
    }
}
