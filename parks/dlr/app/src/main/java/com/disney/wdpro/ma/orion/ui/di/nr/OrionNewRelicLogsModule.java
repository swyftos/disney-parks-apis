package com.disney.wdpro.ma.orion.ui.di.nr;

import android.content.Context;
import com.disney.wdpro.analytics.p;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/nr/OrionNewRelicLogsModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfig", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "maDispatchers", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/p;", "provideCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/coroutines/MADispatchers;Landroid/content/Context;)Lcom/disney/wdpro/analytics/p;", "provideCrashHelper", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionNewRelicLogsModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final p provideCrashHelper$orion_ui_release(@NotNull n parkAppConfig, @NotNull MADispatchers maDispatchers, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(parkAppConfig, "parkAppConfig");
        Intrinsics.checkNotNullParameter(maDispatchers, "maDispatchers");
        Intrinsics.checkNotNullParameter(context, "context");
        String strF = parkAppConfig.f();
        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
        String strB = parkAppConfig.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getAppBuildInfo(...)");
        return new p(context, "AA207e81d16227092ec5baa69841929a72d7d9f119", strF, strB, maDispatchers.getIoDispatcher(), (Map) null, 32, (DefaultConstructorMarker) null);
    }
}
