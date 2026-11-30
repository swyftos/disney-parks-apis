package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasCmsChannel;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDatabase;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/s8;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "b", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "a", "()Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "c", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class s8 {
    @DasCmsChannel
    @Singleton
    @NotNull
    public final com.disney.wdpro.dash.couchbase.i a() {
        return com.disney.wdpro.android.mdx.application.settings.d.MAGIC_ACCESS;
    }

    @Singleton
    @DasDatabase
    @NotNull
    public final com.disney.wdpro.dash.couchbase.w b(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return finderDB;
    }

    @Singleton
    @NotNull
    public final FdsEnvironment c(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
