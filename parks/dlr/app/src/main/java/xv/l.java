package xv;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class l implements tk0.e<MAAccessibilityManager> {
    private final tk0.j<Context> contextProvider;
    private final d module;

    private l(d dVar, tk0.j<Context> jVar) {
        this.module = dVar;
        this.contextProvider = jVar;
    }

    public static l a(d dVar, tk0.j<Context> jVar) {
        return new l(dVar, jVar);
    }

    public static MAAccessibilityManager c(d dVar, Context context) {
        return (MAAccessibilityManager) tk0.i.e(dVar.h(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
