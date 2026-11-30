package po;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b implements tk0.e<a> {
    private final j<Context> mContextProvider;

    private b(j<Context> jVar) {
        this.mContextProvider = jVar;
    }

    public static b a(j<Context> jVar) {
        return new b(jVar);
    }

    public static a c(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.mContextProvider.get());
    }
}
