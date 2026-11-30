package ep;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i implements e<h> {
    private final j<Context> contextProvider;

    private i(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static i a(j<Context> jVar) {
        return new i(jVar);
    }

    public static h c(Context context) {
        return new h(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((Context) this.contextProvider.get());
    }
}
