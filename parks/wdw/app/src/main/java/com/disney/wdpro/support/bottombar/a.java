package com.disney.wdpro.support.bottombar;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.analytics.p;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import com.disney.wdpro.support.util.f0;
import java.util.Locale;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/di/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/model/AnalyticsConfiguration;", "config", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/analytics/o;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/park/model/AnalyticsConfiguration;Lcom/disney/wdpro/commons/i18n/a;Lkotlinx/coroutines/l0;)Lcom/disney/wdpro/analytics/o;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    @Singleton
    @NotNull
    public final o a(@NotNull Context context, @NotNull AnalyticsConfiguration config, @NotNull com.disney.wdpro.commons.i18n.a disneyLocale, @Named("ioDispatcher") @NotNull l0 ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(disneyLocale, "disneyLocale");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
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
        p pVar = new p(context, newRelicToken, str, buildInfo, ioDispatcher, MapsKt.mapOf(TuplesKt.to(com.disney.wdpro.park.analytics.a.APP_LOCALE_NR, lowerCase)));
        f0.z(pVar);
        return pVar;
    }
}
