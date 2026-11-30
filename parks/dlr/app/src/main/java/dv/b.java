package dv;

import android.content.Context;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class b implements e<String> {
    private final j<Context> contextProvider;
    private final a module;

    private b(a aVar, j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static b a(a aVar, j<Context> jVar) {
        return new b(aVar, jVar);
    }

    public static String c(a aVar, Context context) {
        return (String) i.e(aVar.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
