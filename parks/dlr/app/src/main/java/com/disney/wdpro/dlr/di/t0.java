package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailCMSDatabase;
import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/di/t0;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "environment", "Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "c", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/ma/detail/services/environment/MADetailEnvironment;", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "b", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "a", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t0 {
    @Singleton
    @NotNull
    public final MADetailCouchbaseChannel a() {
        return MADetailCouchbaseChannel.DLR;
    }

    @Singleton
    @MADetailCMSDatabase
    @NotNull
    public final com.disney.wdpro.dash.couchbase.w b(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return finderDB;
    }

    @Singleton
    @NotNull
    public final MADetailEnvironment c(@NotNull DLREnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
