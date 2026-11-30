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
import com.disney.wdpro.dash.dao.i;
import com.disney.wdpro.dash.dao.j;
import com.disney.wdpro.dash.dao.l;
import com.disney.wdpro.dash.dao.u0;
import com.disney.wdpro.dash.dash_secure.e;
import com.disney.wdpro.dash.util.d;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.park.dashboard.utils.b;
import com.disney.wdpro.park.dashboard.utils.c;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#RD\u0010+\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110(¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020*0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/di/n1;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDB", "Lcom/disney/wdpro/dash/dao/j;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "e", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/dash/dao/j;", "semiPrivateDB", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/dash/dao/l;", "f", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/park/analytics/i;)Lcom/disney/wdpro/dash/dao/l;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/dash/util/d;", "cbAuthStorage", "Lcom/disney/wdpro/dash/dao/i;", "d", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/dash/util/d;)Lcom/disney/wdpro/dash/dao/i;", "publicDao", "semiPrivateDao", "privateDao", "Lcom/disney/wdpro/dash/dao/u0;", "c", "(Lcom/disney/wdpro/dash/dao/j;Lcom/disney/wdpro/dash/dao/l;Lcom/disney/wdpro/dash/dao/i;)Lcom/disney/wdpro/dash/dao/u0;", "Lcom/disney/wdpro/park/dashboard/utils/c;", "themeableHeaderNewRelicHelper", "Lcom/disney/wdpro/park/dashboard/utils/b;", "b", "(Lcom/disney/wdpro/park/dashboard/utils/c;)Lcom/disney/wdpro/park/dashboard/utils/b;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "database", "", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lkotlin/jvm/functions/Function2;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n1 {
    public static final int $stable = 0;

    @NotNull
    public static final String THEMEABLE_HEADER_DOC_ID = "themeheader";

    @NotNull
    private final Function2<w, String, Query> query = new Function2() { // from class: com.disney.wdpro.park.di.m1
        public final Object invoke(Object obj, Object obj2) {
            return n1.g((w) obj, (String) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Where g(w wVar, String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "metaId");
        return QueryBuilder.select(new SelectResult[]{SelectResult.property("analyticsListValue"), SelectResult.property("id"), SelectResult.property("lastUpdate"), SelectResult.property("maxAppVersion"), SelectResult.property("minAppVersion"), SelectResult.property("name"), SelectResult.property("logo"), SelectResult.property("profile"), SelectResult.property("theme"), SelectResult.expression(Meta.revisionID).as("_rev")}).from(DataSource.database(wVar.H())).where(Meta.id.equalTo(Expression.string(str)));
    }

    @Singleton
    @NotNull
    public final b b(@NotNull c themeableHeaderNewRelicHelper) {
        Intrinsics.checkNotNullParameter(themeableHeaderNewRelicHelper, "themeableHeaderNewRelicHelper");
        return new b(themeableHeaderNewRelicHelper);
    }

    @Singleton
    @NotNull
    public final u0 c(@NotNull j<ThemeableHeaderDataDTO> publicDao, @NotNull l<ThemeableHeaderDataDTO> semiPrivateDao, @NotNull i<ThemeableHeaderDataDTO> privateDao) {
        Intrinsics.checkNotNullParameter(publicDao, "publicDao");
        Intrinsics.checkNotNullParameter(semiPrivateDao, "semiPrivateDao");
        Intrinsics.checkNotNullParameter(privateDao, "privateDao");
        return new u0(publicDao, semiPrivateDao, privateDao);
    }

    @Singleton
    @NotNull
    public final i<ThemeableHeaderDataDTO> d(@Named("finderDB") @NotNull w publicDB, @NotNull m dbManager, @NotNull e dashSecureConfig, @NotNull d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new i<>(THEMEABLE_HEADER_DOC_ID, iVarF, ThemeableHeaderDataDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }

    @Singleton
    @NotNull
    public final j<ThemeableHeaderDataDTO> e(@Named("finderDB") @NotNull w publicDB) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new j<>(publicDB, THEMEABLE_HEADER_DOC_ID, iVarF, ThemeableHeaderDataDTO.class, this.query);
    }

    @Singleton
    @NotNull
    public final l<ThemeableHeaderDataDTO> f(@Named("finderDB") @NotNull w publicDB, @Named("finderSemiPrivateDb") @NotNull w semiPrivateDB, @NotNull com.disney.wdpro.park.analytics.i appInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(semiPrivateDB, "semiPrivateDB");
        Intrinsics.checkNotNullParameter(appInstanceIdProvider, "appInstanceIdProvider");
        String appId = appInstanceIdProvider.getAppId();
        com.disney.wdpro.dash.couchbase.i iVarF = publicDB.F(com.disney.wdpro.dash.couchbase.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new l<>(appId, semiPrivateDB, THEMEABLE_HEADER_DOC_ID, iVarF, ThemeableHeaderDataDTO.class, this.query);
    }
}
