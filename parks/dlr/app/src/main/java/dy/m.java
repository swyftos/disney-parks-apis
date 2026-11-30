package dy;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;

/* JADX INFO: loaded from: classes32.dex */
public final class m implements tk0.e<MAAccessibilityManager> {
    private final tk0.j<Context> contextProvider;
    private final g module;

    private m(g gVar, tk0.j<Context> jVar) {
        this.module = gVar;
        this.contextProvider = jVar;
    }

    public static m a(g gVar, tk0.j<Context> jVar) {
        return new m(gVar, jVar);
    }

    public static MAAccessibilityManager c(g gVar, Context context) {
        return (MAAccessibilityManager) tk0.i.e(gVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
