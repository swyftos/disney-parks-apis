package gq;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class d implements e<c> {
    private final j<Context> contextProvider;

    private d(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static d a(j<Context> jVar) {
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
