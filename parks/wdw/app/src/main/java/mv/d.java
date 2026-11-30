package mv;

import android.content.Context;

/* JADX INFO: loaded from: classes37.dex */
public final class d implements jm0.e<String> {
    private final jm0.j<Context> contextProvider;
    private final a module;

    private d(a aVar, jm0.j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static d a(a aVar, jm0.j<Context> jVar) {
        return new d(aVar, jVar);
    }

    public static String c(a aVar, Context context) {
        return (String) jm0.i.e(aVar.c(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
