package mw;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class o implements tk0.e<MAAccessibilityManager> {
    private final tk0.j<Context> contextProvider;
    private final j module;

    private o(j jVar, tk0.j<Context> jVar2) {
        this.module = jVar;
        this.contextProvider = jVar2;
    }

    public static o a(j jVar, tk0.j<Context> jVar2) {
        return new o(jVar, jVar2);
    }

    public static MAAccessibilityManager c(j jVar, Context context) {
        return (MAAccessibilityManager) tk0.i.e(jVar.e(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
