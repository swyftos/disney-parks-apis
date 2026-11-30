package s70;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.dto.ThemeableHeaderDataDTO;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import ep.m;
import ep.w;
import hp.h;
import hp.i;
import hp.k;
import hp.t0;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kp.d;
import q10.b;
import q10.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b\"\u0010#RD\u0010+\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0013\u0012\u00110(¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b()\u0012\u0004\u0012\u00020*0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lw10/p0;", "", "<init>", "()V", "Lep/w;", "publicDB", "Lhp/i;", "Lcom/disney/wdpro/facility/dto/ThemeableHeaderDataDTO;", "e", "(Lep/w;)Lhp/i;", "semiPrivateDB", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lhp/k;", "f", "(Lep/w;Lep/w;Lcom/disney/wdpro/park/analytics/i;)Lhp/k;", "Lep/m;", "dbManager", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lkp/d;", "cbAuthStorage", "Lhp/h;", "d", "(Lep/w;Lep/m;Lcom/disney/wdpro/dash/dash_secure/b;Lkp/d;)Lhp/h;", "publicDao", "semiPrivateDao", "privateDao", "Lhp/t0;", "c", "(Lhp/i;Lhp/k;Lhp/h;)Lhp/t0;", "Lq10/c;", "themeableHeaderNewRelicHelper", "Lq10/b;", "b", "(Lq10/c;)Lq10/b;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "database", "", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lkotlin/jvm/functions/Function2;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class p0 {
    private final Function2<w, String, Query> query = new Function2() { // from class: w10.o0
        public final Object invoke(Object obj, Object obj2) {
            return p0.g((w) obj, (String) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Where g(w wVar, String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "metaId");
        return QueryBuilder.select(new SelectResult[]{SelectResult.property("analyticsListValue"), SelectResult.property("id"), SelectResult.property("lastUpdate"), SelectResult.property("maxAppVersion"), SelectResult.property("minAppVersion"), SelectResult.property("name"), SelectResult.property("logo"), SelectResult.property("profile"), SelectResult.property("theme"), SelectResult.expression(Meta.revisionID).as("_rev")}).from(DataSource.database(wVar.H())).where(Meta.id.equalTo(Expression.string(str)));
    }

    @Singleton
    public final b b(c themeableHeaderNewRelicHelper) {
        Intrinsics.checkNotNullParameter(themeableHeaderNewRelicHelper, "themeableHeaderNewRelicHelper");
        return new b(themeableHeaderNewRelicHelper);
    }

    @Singleton
    public final t0 c(i<ThemeableHeaderDataDTO> publicDao, k<ThemeableHeaderDataDTO> semiPrivateDao, h<ThemeableHeaderDataDTO> privateDao) {
        Intrinsics.checkNotNullParameter(publicDao, "publicDao");
        Intrinsics.checkNotNullParameter(semiPrivateDao, "semiPrivateDao");
        Intrinsics.checkNotNullParameter(privateDao, "privateDao");
        return new t0(publicDao, semiPrivateDao, privateDao);
    }

    @Singleton
    public final h<ThemeableHeaderDataDTO> d(@Named("finderDB") w publicDB, m dbManager, com.disney.wdpro.dash.dash_secure.b dashSecureConfig, d cbAuthStorage) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(cbAuthStorage, "cbAuthStorage");
        ep.i iVarF = publicDB.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new h<>("themeheader", iVarF, ThemeableHeaderDataDTO.class, dbManager, dashSecureConfig, (Function2) null, cbAuthStorage);
    }

    @Singleton
    public final i<ThemeableHeaderDataDTO> e(@Named("finderDB") w publicDB) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        ep.i iVarF = publicDB.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new i<>(publicDB, "themeheader", iVarF, ThemeableHeaderDataDTO.class, this.query);
    }

    @Singleton
    public final k<ThemeableHeaderDataDTO> f(@Named("finderDB") w publicDB, @Named("finderSemiPrivateDb") w semiPrivateDB, com.disney.wdpro.park.analytics.i appInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(publicDB, "publicDB");
        Intrinsics.checkNotNullParameter(semiPrivateDB, "semiPrivateDB");
        Intrinsics.checkNotNullParameter(appInstanceIdProvider, "appInstanceIdProvider");
        String appId = appInstanceIdProvider.getAppId();
        ep.i iVarF = publicDB.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new k<>(appId, semiPrivateDB, "themeheader", iVarF, ThemeableHeaderDataDTO.class, this.query);
    }
}
