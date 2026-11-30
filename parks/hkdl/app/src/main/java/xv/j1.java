package xv;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.Query;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.dto.DashboardDTO;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.Optional;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018RD\u0010!\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lxv/j1;", "", "<init>", "()V", "Lep/m;", "dbManager", "Lhp/i;", "Lcom/disney/wdpro/facility/dto/DashboardDTO;", "d", "(Lep/m;)Lhp/i;", "publicDao", "Lhp/y0;", "e", "(Lhp/i;)Lhp/y0;", "Lq10/a;", "b", "()Lq10/a;", "secureRepository", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/h;", "dashSecureManager", "channelHelper", "Lcom/disney/wdpro/dash/dash_secure/z;", "c", "(Lhp/y0;Ljava/util/Optional;Lq10/a;)Lcom/disney/wdpro/dash/dash_secure/z;", "Lkotlin/Function2;", "Lep/w;", "Lkotlin/ParameterName;", "name", "database", "", "metaId", "Lcom/couchbase/lite/Query;", "query", "Lkotlin/jvm/functions/Function2;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j1 {
    private final Function2<ln0.w, String, Query> query = new Function2() { // from class: xv.i1
        public final Object invoke(Object obj, Object obj2) {
            return j1.f((ln0.w) obj, (String) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Where f(ln0.w wVar, String str) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "metaId");
        return QueryBuilder.select(new SelectResult[]{SelectResult.property("analyticsListValue"), SelectResult.property(NotificationCenterActivity.NOTIFICATION_ID), SelectResult.property("lastUpdate"), SelectResult.property("maxAppVersion"), SelectResult.property("minAppVersion"), SelectResult.property("modules")}).from(DataSource.database(wVar.H())).where(Meta.id.equalTo(Expression.string(str)));
    }

    @Singleton
    public final q10.a b() {
        return new q10.a();
    }

    @Singleton
    public final com.disney.wdpro.dash.dash_secure.z c(hp.y0 secureRepository, Optional<com.disney.wdpro.dash.dash_secure.h> dashSecureManager, q10.a channelHelper) {
        Intrinsics.checkNotNullParameter(secureRepository, "secureRepository");
        Intrinsics.checkNotNullParameter(dashSecureManager, "dashSecureManager");
        Intrinsics.checkNotNullParameter(channelHelper, "channelHelper");
        return new com.disney.wdpro.dash.dash_secure.z(secureRepository, dashSecureManager, channelHelper);
    }

    @Singleton
    public final hp.i<DashboardDTO> d(ln0.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        ln0.w wVarD = dbManager.d("finder.82603");
        Intrinsics.checkNotNull(wVarD);
        ln0.i iVarF = wVarD.F(ep.i.a.DASH_SECURE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new hp.i<>(wVarD, "dashboard", iVarF, DashboardDTO.class, this.query);
    }

    @Singleton
    public final hp.y0 e(hp.i<DashboardDTO> publicDao) {
        Intrinsics.checkNotNullParameter(publicDao, "publicDao");
        return new hp.y0(publicDao);
    }
}
