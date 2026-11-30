package sw;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<ks.a> {
    private final k module;
    private final tk0.j<Set<ms.a>> rulesProvider;

    private l(k kVar, tk0.j<Set<ms.a>> jVar) {
        this.module = kVar;
        this.rulesProvider = jVar;
    }

    public static l a(k kVar, tk0.j<Set<ms.a>> jVar) {
        return new l(kVar, jVar);
    }

    public static ks.a c(k kVar, Set<ms.a> set) {
        return (ks.a) tk0.i.e(kVar.a(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ks.a get() {
        return c(this.module, (Set) this.rulesProvider.get());
    }
}
