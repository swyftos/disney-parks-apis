package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0011¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dlr/di/n0;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "environment", "Lcom/disney/wdpro/hawkeye/services/environment/a;", "b", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/hawkeye/services/environment/a;", "Lcom/disney/wdpro/dash/couchbase/i;", "a", "()Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/w;", "d", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/dash/couchbase/w;", "Lay/a;", "e", "()Lay/a;", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "mdxSecretSettings", "Lqs/a;", "c", "(Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;)Lqs/a;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class n0 {
    @Singleton
    @NotNull
    public final com.disney.wdpro.dash.couchbase.i a() {
        return DLRCouchBaseChannel.MAGIC_ACCESS;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.hawkeye.services.environment.a b(@NotNull DLREnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final qs.a c(@NotNull DLRSecretConfig mdxSecretSettings) {
        Intrinsics.checkNotNullParameter(mdxSecretSettings, "mdxSecretSettings");
        return mdxSecretSettings;
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.dash.couchbase.w d(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e(DLRCouchbaseDBName.FINDER);
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        return wVarE;
    }

    @Singleton
    @NotNull
    public final ay.a e() {
        return new kn.a();
    }
}
