package com.disney.wdpro.support.bottombar;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.dash.dao.x0;
import com.disney.wdpro.dash.dash_secure.c0;
import com.disney.wdpro.dash.dash_secure.e;
import com.disney.wdpro.dash.dash_secure.k;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.facility.dto.DashboardDTO;
import com.disney.wdpro.park.dashboard.utils.a;
import java.util.Optional;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J-\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010&\u001a\u00020\u001fH\u0007¢\u0006\u0004\b(\u0010)RD\u00101\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u0002000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/di/i;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "e", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/dao/j;", "semiPrivateDB", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/dash/dao/l;", "f", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/park/analytics/i;)Lcom/disney/wdpro/dash/dao/l;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Lcom/disney/wdpro/dash/dao/i;", "d", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/dash/util/d;)Lcom/disney/wdpro/dash/dao/i;", "publicDao", "semiPrivateDao", "privateDao", "Lcom/disney/wdpro/dash/dao/x0;", "g", "(Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/dash/dao/l;Lcom/disney/wdpro/dash/dao/i;)Lcom/disney/wdpro/dash/dao/x0;", "Lcom/disney/wdpro/park/dashboard/utils/a;", "b", "()Lcom/disney/wdpro/park/dashboard/utils/a;", "secureRepository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/k;", "dashSecureManager", "channelHelper", "Lcom/disney/wdpro/dash/dash_secure/c0;", "c", "(Lcom/disney/wdpro/dash/dao/x0;Ljava/util/Optional;Lcom/disney/wdpro/park/dashboard/utils/a;)Lcom/disney/wdpro/dash/dash_secure/c0;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "database", "", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lkotlin/jvm/functions/Function2;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i {
    public static final int $stable = 0;

    @NotNull
    public static final String DOC_ID = "dashboard";

    @NotNull
    private final Function2<w, String, Query> query = new Function2() { // from class: com.disney.wdpro.park.di.h
        public final Object invoke(Object obj, Object obj2) {
            return i.h((w) obj, (String) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Where h(w wVar, String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "metaId");
        return QueryBuilder.select(new SelectResult[]{SelectResult.property("analyticsListValue"), SelectResult.property("id"), SelectResult.property("lastUpdate"), SelectResult.property("maxAppVersion"), SelectResult.property("minAppVersion"), SelectResult.property("modules")}).from(DataSource.database(wVar.H())).where(Meta.id.equalTo(Expression.string(str)));
    }

    @Singleton
    @NotNull
    public final a b() {
        return new a();
    }

    @Singleton
    @NotNull
    public final c0 c(@NotNull x0 secureRepository, @NotNull Optional<k> dashSecureManager, @NotNull a channelHelper) {
        Intrinsics.checkNotNullParameter(secureRepository, "secureRepository");
        Intrinsics.checkNotNullParameter(dashSecureManager, "dashSecureManager");
        Intrinsics.checkNotNullParameter(channelHelper, "channelHelper");
        return new c0(secureRepository, dashSecureManager, channelHelper);
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.dash.dao.i<DashboardDTO> d(@Named("finderDB") @NotNull w publicDB, @NotNull m dbManager, @NotNull e dashSecureConfig, @NotNull d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new com.disney.wdpro.dash.dao.i<>("dashboard", iVarF, DashboardDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }

    @Singleton
    @NotNull
    public final j<DashboardDTO> e(@Named("finderDB") @NotNull w publicDB) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new j<>(publicDB, "dashboard", iVarF, DashboardDTO.class, this.query);
    }

    @Singleton
    @NotNull
    public final l<DashboardDTO> f(@Named("finderDB") @NotNull w publicDB, @Named("finderSemiPrivateDb") @NotNull w semiPrivateDB, @NotNull com.disney.wdpro.park.analytics.i appInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(semiPrivateDB, "semiPrivateDB");
        Intrinsics.checkNotNullParameter(appInstanceIdProvider, "appInstanceIdProvider");
        String appId = appInstanceIdProvider.getAppId();
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new l<>(appId, semiPrivateDB, "dashboard", iVarF, DashboardDTO.class, this.query);
    }

    @Singleton
    @NotNull
    public final x0 g(@NotNull j<DashboardDTO> publicDao, @NotNull l<DashboardDTO> semiPrivateDao, @NotNull com.disney.wdpro.dash.dao.i<DashboardDTO> privateDao) {
        Intrinsics.checkNotNullParameter(publicDao, "publicDao");
        Intrinsics.checkNotNullParameter(semiPrivateDao, "semiPrivateDao");
        Intrinsics.checkNotNullParameter(privateDao, "privateDao");
        return new x0(publicDao, semiPrivateDao, privateDao);
    }
}
