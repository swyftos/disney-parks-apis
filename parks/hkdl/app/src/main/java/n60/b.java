package n60;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements dl0.e<a> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;
    private final j<f> refUnifyMessagingConfigProvider;

    private b(j<Context> jVar, j<f> jVar2, j<qm.j> jVar3) {
        this.contextProvider = jVar;
        this.refUnifyMessagingConfigProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static b a(j<Context> jVar, j<f> jVar2, j<qm.j> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(Context context, f fVar, qm.j jVar) {
        return new a(context, fVar, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (f) this.refUnifyMessagingConfigProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
