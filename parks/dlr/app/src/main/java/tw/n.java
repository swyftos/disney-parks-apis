package tw;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class n implements tk0.e<MAAccessibilityManager> {
    private final tk0.j<Context> contextProvider;
    private final h module;

    private n(h hVar, tk0.j<Context> jVar) {
        this.module = hVar;
        this.contextProvider = jVar;
    }

    public static n a(h hVar, tk0.j<Context> jVar) {
        return new n(hVar, jVar);
    }

    public static MAAccessibilityManager c(h hVar, Context context) {
        return (MAAccessibilityManager) tk0.i.e(hVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
