package v10;

import android.content.Context;
import android.os.Handler;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class t implements dl0.e<s> {
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<l0> coroutineDispatcherProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<i> customDeepLinkHandlerProvider;
    private final dl0.j<oo.a> deepLinkManagerProvider;
    private final dl0.j<v> dynamicDeepLinkProcessorProvider;
    private final dl0.j<Handler> handlerProvider;
    private final dl0.j<l0> mainDispatcherProvider;

    private t(dl0.j<Context> jVar, dl0.j<oo.a> jVar2, dl0.j<qm.j> jVar3, dl0.j<qm.n> jVar4, dl0.j<i> jVar5, dl0.j<v> jVar6, dl0.j<Handler> jVar7, dl0.j<l0> jVar8, dl0.j<l0> jVar9) {
        this.contextProvider = jVar;
        this.deepLinkManagerProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.customDeepLinkHandlerProvider = jVar5;
        this.dynamicDeepLinkProcessorProvider = jVar6;
        this.handlerProvider = jVar7;
        this.coroutineDispatcherProvider = jVar8;
        this.mainDispatcherProvider = jVar9;
    }

    public static t a(dl0.j<Context> jVar, dl0.j<oo.a> jVar2, dl0.j<qm.j> jVar3, dl0.j<qm.n> jVar4, dl0.j<i> jVar5, dl0.j<v> jVar6, dl0.j<Handler> jVar7, dl0.j<l0> jVar8, dl0.j<l0> jVar9) {
        return new t(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static s c(Context context, oo.a aVar, qm.j jVar, qm.n nVar, i iVar, v vVar, Handler handler, l0 l0Var, l0 l0Var2) {
        return new s(context, aVar, jVar, nVar, iVar, vVar, handler, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public s get() {
        return c((Context) this.contextProvider.get(), (oo.a) this.deepLinkManagerProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (qm.n) this.crashHelperProvider.get(), (i) this.customDeepLinkHandlerProvider.get(), (v) this.dynamicDeepLinkProcessorProvider.get(), (Handler) this.handlerProvider.get(), (l0) this.coroutineDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
