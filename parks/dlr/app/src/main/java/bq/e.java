package bq;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements tk0.e<d> {
    private final j<Context> contextProvider;

    private e(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static e a(j<Context> jVar) {
        return new e(jVar);
    }

    public static d c(Context context) {
        return new d(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get());
    }
}
