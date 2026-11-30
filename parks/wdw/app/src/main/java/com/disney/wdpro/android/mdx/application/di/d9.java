package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/d9;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/hawkeye/services/environment/a;", "b", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/hawkeye/services/environment/a;", "Lcom/disney/wdpro/dash/couchbase/i;", "a", "()Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/w;", "d", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "linkManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Loy/a;", "e", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;Landroid/content/Context;)Loy/a;", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "mdxSecretSettings", "Ldt/a;", "c", "(Lcom/disney/wdpro/android/mdx/application/di/c5;)Ldt/a;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class d9 {
    @Singleton
    @NotNull
    public final com.disney.wdpro.dash.couchbase.i a() {
        return com.disney.wdpro.android.mdx.application.settings.d.MAGIC_ACCESS;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.services.environment.a b(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final dt.a c(@NotNull c5 mdxSecretSettings) {
        Intrinsics.checkNotNullParameter(mdxSecretSettings, "mdxSecretSettings");
        return mdxSecretSettings;
    }

    @Singleton
    @NotNull
    protected com.disney.wdpro.dash.couchbase.w d(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e("finder.82610");
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        return wVarE;
    }

    @Singleton
    @NotNull
    public final oy.a e(@NotNull KLinkManager linkManager, @NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.commons.n parkAppConfiguration, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(linkManager, "linkManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new com.disney.wdpro.android.mdx.hawkeye.navigation.a(linkManager, authenticationManager, parkAppConfiguration, context);
    }
}
