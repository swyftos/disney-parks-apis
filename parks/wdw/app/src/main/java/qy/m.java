package qy;

import android.content.Context;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements jm0.e<MAAccessibilityManager> {
    private final jm0.j<Context> contextProvider;
    private final g module;

    private m(g gVar, jm0.j<Context> jVar) {
        this.module = gVar;
        this.contextProvider = jVar;
    }

    public static m a(g gVar, jm0.j<Context> jVar) {
        return new m(gVar, jVar);
    }

    public static MAAccessibilityManager c(g gVar, Context context) {
        return (MAAccessibilityManager) jm0.i.e(gVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAAccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
