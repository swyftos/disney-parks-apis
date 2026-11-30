package zu;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class d implements tk0.e<String> {
    private final tk0.j<Context> contextProvider;
    private final a module;

    private d(a aVar, tk0.j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static d a(a aVar, tk0.j<Context> jVar) {
        return new d(aVar, jVar);
    }

    public static String c(a aVar, Context context) {
        return (String) tk0.i.e(aVar.c(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
