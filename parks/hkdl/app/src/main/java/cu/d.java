package cu;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final dl0.j<Context> contextProvider;

    private d(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static d a(dl0.j<Context> jVar) {
        return new d(jVar);
    }

    public static c c(Context context) {
        return new c(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get());
    }
}
