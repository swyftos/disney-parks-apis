package vs;

import android.content.Context;
import au.z;
import java.util.List;
import qs.u;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<jt.d> facilityDetailNavigationProvider;
    private final dl0.j<u> facilityLocationRuleProvider;
    private final dl0.j<List<z>> themeParksProvider;

    private d(dl0.j<u> jVar, dl0.j<List<z>> jVar2, dl0.j<Context> jVar3, dl0.j<jt.d> jVar4) {
        this.facilityLocationRuleProvider = jVar;
        this.themeParksProvider = jVar2;
        this.contextProvider = jVar3;
        this.facilityDetailNavigationProvider = jVar4;
    }

    public static d a(dl0.j<u> jVar, dl0.j<List<z>> jVar2, dl0.j<Context> jVar3, dl0.j<jt.d> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(u uVar, List<z> list, Context context, jt.d dVar) {
        return new c(uVar, list, context, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((u) this.facilityLocationRuleProvider.get(), (List) this.themeParksProvider.get(), (Context) this.contextProvider.get(), (jt.d) this.facilityDetailNavigationProvider.get());
    }
}
