package yo;

import dl0.e;
import dl0.j;
import java.util.Optional;
import js.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements e<b> {
    private final j<Optional<w>> repositoryProvider;

    private c(j<Optional<w>> jVar) {
        this.repositoryProvider = jVar;
    }

    public static c a(j<Optional<w>> jVar) {
        return new c(jVar);
    }

    public static b c(Optional<w> optional) {
        return new b(optional);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Optional) this.repositoryProvider.get());
    }
}
