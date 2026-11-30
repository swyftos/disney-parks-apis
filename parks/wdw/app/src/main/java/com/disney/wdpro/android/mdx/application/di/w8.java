package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;
import com.disney.wdpro.mmdp.data.di.MmdpDatabase;
import com.disney.wdpro.mmdp.services.MmdpEnvironment;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/w8;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/mmdp/services/MmdpEnvironment;", "d", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/mmdp/services/MmdpEnvironment;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/w;", "c", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/android/mdx/application/di/c5;", "secretConfig", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "b", "(Lcom/disney/wdpro/android/mdx/application/di/c5;)Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseChannel;", "a", "()Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseChannel;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class w8 {
    @Singleton
    @NotNull
    public final MmdpCouchbaseChannel a() {
        return MmdpCouchbaseChannel.MMDP_WDW;
    }

    @Singleton
    @NotNull
    public final MmdpSecretConfig b(@NotNull c5 secretConfig) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        return secretConfig;
    }

    @Singleton
    @MmdpDatabase
    @NotNull
    public com.disney.wdpro.dash.couchbase.w c(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e("finder.82610");
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        return wVarE;
    }

    @Singleton
    @NotNull
    public final MmdpEnvironment d(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
