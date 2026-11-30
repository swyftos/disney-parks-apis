package vv;

import android.content.Context;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepository;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<c> {
    private final j<com.disney.wdpro.park.analytics.f> analyticsUtilProvider;
    private final j<DasDashboardCardContentRepository> cardContentRepositoryProvider;
    private final j<Context> contextProvider;
    private final j<DasDisplayDateTimeFormatter> displayDateTimeFormatterProvider;

    private d(j<Context> jVar, j<com.disney.wdpro.park.analytics.f> jVar2, j<DasDashboardCardContentRepository> jVar3, j<DasDisplayDateTimeFormatter> jVar4) {
        this.contextProvider = jVar;
        this.analyticsUtilProvider = jVar2;
        this.cardContentRepositoryProvider = jVar3;
        this.displayDateTimeFormatterProvider = jVar4;
    }

    public static d a(j<Context> jVar, j<com.disney.wdpro.park.analytics.f> jVar2, j<DasDashboardCardContentRepository> jVar3, j<DasDisplayDateTimeFormatter> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(Context context, com.disney.wdpro.park.analytics.f fVar, DasDashboardCardContentRepository dasDashboardCardContentRepository, DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        return new c(context, fVar, dasDashboardCardContentRepository, dasDisplayDateTimeFormatter);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.park.analytics.f) this.analyticsUtilProvider.get(), (DasDashboardCardContentRepository) this.cardContentRepositoryProvider.get(), (DasDisplayDateTimeFormatter) this.displayDateTimeFormatterProvider.get());
    }
}
