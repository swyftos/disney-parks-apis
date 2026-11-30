package fx;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<xs.a> {
    private final k module;
    private final jm0.j<Set<zs.a>> rulesProvider;

    private l(k kVar, jm0.j<Set<zs.a>> jVar) {
        this.module = kVar;
        this.rulesProvider = jVar;
    }

    public static l a(k kVar, jm0.j<Set<zs.a>> jVar) {
        return new l(kVar, jVar);
    }

    public static xs.a c(k kVar, Set<zs.a> set) {
        return (xs.a) jm0.i.e(kVar.a(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public xs.a get() {
        return c(this.module, (Set) this.rulesProvider.get());
    }
}
