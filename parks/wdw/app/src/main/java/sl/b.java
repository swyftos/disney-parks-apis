package sl;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.park.analytics.f;
import com.disney.wdpro.park.util.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements e<a> {
    private final j<f> analyticsUtilProvider;
    private final j<Context> contextProvider;
    private final j<o> localizationUtilsProvider;
    private final j<com.disney.wdpro.android.mdx.dashboard.commands.a> myPlansIDCManagerProvider;
    private final j<ResortCardManager> resortCardManagerProvider;
    private final j<x> timeProvider;

    private b(j<Context> jVar, j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar2, j<ResortCardManager> jVar3, j<x> jVar4, j<f> jVar5, j<o> jVar6) {
        this.contextProvider = jVar;
        this.myPlansIDCManagerProvider = jVar2;
        this.resortCardManagerProvider = jVar3;
        this.timeProvider = jVar4;
        this.analyticsUtilProvider = jVar5;
        this.localizationUtilsProvider = jVar6;
    }

    public static b a(j<Context> jVar, j<com.disney.wdpro.android.mdx.dashboard.commands.a> jVar2, j<ResortCardManager> jVar3, j<x> jVar4, j<f> jVar5, j<o> jVar6) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static a c(Context context, com.disney.wdpro.android.mdx.dashboard.commands.a aVar, ResortCardManager resortCardManager, x xVar, f fVar, o oVar) {
        return new a(context, aVar, resortCardManager, xVar, fVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.android.mdx.dashboard.commands.a) this.myPlansIDCManagerProvider.get(), (ResortCardManager) this.resortCardManagerProvider.get(), (x) this.timeProvider.get(), (f) this.analyticsUtilProvider.get(), (o) this.localizationUtilsProvider.get());
    }
}
