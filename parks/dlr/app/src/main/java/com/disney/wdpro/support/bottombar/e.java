package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureConfigDto;
import com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.support.dashboard.CardSource;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/di/e;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureConfigDto;", "a", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource;", "dashSecureSource", "Lcom/disney/wdpro/support/dashboard/CardSource;", "b", "(Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource;)Lcom/disney/wdpro/support/dashboard/CardSource;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 0;

    @NotNull
    public static final String DASH_SECURE_DOC_ID = "dash-secure-card-config";

    @Singleton
    @NotNull
    public final j<DashSecureConfigDto> a(@Named("finderDB") @NotNull w publicDB) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        i iVarF = publicDB.F(i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new j<>(publicDB, DASH_SECURE_DOC_ID, iVarF, DashSecureConfigDto.class, (Function2) null, 16, (DefaultConstructorMarker) null);
    }

    @Named(n1.DASHBOARD_SOURCE)
    @NotNull
    public final CardSource b(@NotNull DashSecureSource dashSecureSource) {
        Intrinsics.checkNotNullParameter(dashSecureSource, "dashSecureSource");
        return dashSecureSource;
    }
}
