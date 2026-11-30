package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper;

import com.disney.wdpro.analytics.o;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<hr.b<List<bs.b>>> themeContentRepositoryProvider;

    private d(jm0.j<hr.b<List<bs.b>>> jVar, jm0.j<o> jVar2) {
        this.themeContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static d a(jm0.j<hr.b<List<bs.b>>> jVar, jm0.j<o> jVar2) {
        return new d(jVar, jVar2);
    }

    public static c c(hr.b<List<bs.b>> bVar, o oVar) {
        return new c(bVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((hr.b) this.themeContentRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}
