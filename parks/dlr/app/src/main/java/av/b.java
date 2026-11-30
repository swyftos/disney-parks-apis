package av;

import android.content.Context;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class b implements e<MAColorType> {
    private final j<Context> contextProvider;
    private final a module;

    private b(a aVar, j<Context> jVar) {
        this.module = aVar;
        this.contextProvider = jVar;
    }

    public static b a(a aVar, j<Context> jVar) {
        return new b(aVar, jVar);
    }

    public static MAColorType c(a aVar, Context context) {
        return (MAColorType) i.e(aVar.a(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MAColorType get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
