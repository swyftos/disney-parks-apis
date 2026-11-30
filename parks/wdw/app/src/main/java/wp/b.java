package wp;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements e<a> {
    private final j<Context> contextProvider;

    private b(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static b a(j<Context> jVar) {
        return new b(jVar);
    }

    public static a c(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get());
    }
}
