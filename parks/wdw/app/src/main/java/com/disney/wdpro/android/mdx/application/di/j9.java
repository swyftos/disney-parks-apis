package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailCMSDatabase;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0015¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/j9;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "c", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/w;", "b", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "a", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class j9 {
    @Singleton
    @NotNull
    public final MADetailCouchbaseChannel a() {
        return MADetailCouchbaseChannel.WDW;
    }

    @Singleton
    @MADetailCMSDatabase
    @NotNull
    protected com.disney.wdpro.dash.couchbase.w b(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e("finder.82610");
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        return wVarE;
    }

    @Singleton
    @NotNull
    public final MADetailEnvironment c(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
