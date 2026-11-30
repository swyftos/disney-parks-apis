package ep;

import dl0.e;
import dl0.j;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l implements e<k> {
    private final j<js.j> experienceRepositoryProvider;

    private l(j<js.j> jVar) {
        this.experienceRepositoryProvider = jVar;
    }

    public static l a(j<js.j> jVar) {
        return new l(jVar);
    }

    public static k c(Provider<js.j> provider) {
        return new k(provider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.experienceRepositoryProvider);
    }
}
