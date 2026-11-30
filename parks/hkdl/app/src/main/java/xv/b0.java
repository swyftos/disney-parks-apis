package xv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import java.util.Locale;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lxv/b0;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/park/model/AnalyticsConfiguration;", "config", "Lso/a;", "disneyLocale", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lb30/k;", "geofencePolygonVerticesProviderImpl", "Lqm/n;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/park/model/AnalyticsConfiguration;Lso/a;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/monitor/l;Lb30/k;)Lqm/n;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 {
    public static final b0 INSTANCE = new b0();

    private b0() {
    }

    @Singleton
    public final qm.n a(Context context, AnalyticsConfiguration config, so.a disneyLocale, @Named("ioDispatcher") kotlinx.coroutines.l0 ioDispatcher, com.disney.wdpro.commons.monitor.l locationMonitor, b30.k geofencePolygonVerticesProviderImpl) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(locationMonitor, "locationMonitor");
        Intrinsics.checkNotNullParameter(geofencePolygonVerticesProviderImpl, "geofencePolygonVerticesProviderImpl");
        String versionName = config.getVersionName();
        if (!StringsKt.contains$default(config.getVersionName(), config.getNonReleaseSuffix(), false, 2, (Object) null) && !Intrinsics.areEqual(config.getProductionEnvironmentName(), config.getEnvironmentName())) {
            versionName = versionName + config.getNonReleaseSuffix();
        }
        String str = versionName;
        String newRelicToken = config.getNewRelicToken();
        String buildInfo = config.getBuildInfo();
        String strD = disneyLocale.d();
        Intrinsics.checkNotNullExpressionValue(strD, "toLocaleString(...)");
        String lowerCase = strD.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        pv.t tVar = new pv.t(context, newRelicToken, str, buildInfo, ioDispatcher, locationMonitor, geofencePolygonVerticesProviderImpl, MapsKt.mapOf(TuplesKt.to("appLocale", lowerCase)));
        v80.b0.u(tVar);
        return tVar;
    }
}
