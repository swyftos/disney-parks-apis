package com.disney.wdpro.opp.dine.common.data.config;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.g;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/config/CBSipAndSavorConfigDAO;", "Lcom/disney/wdpro/opp/dine/common/data/config/SipAndSavorConfigRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/opp/dine/common/data/config/SipAndSavorConfiguration;", "getSipAndSavorConfiguration", "()Lcom/disney/wdpro/opp/dine/common/data/config/SipAndSavorConfiguration;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBSipAndSavorConfigDAO implements SipAndSavorConfigRepository {

    @NotNull
    private static final String COPY_DOC_ID = "mobile-order-sipandsavor-config";

    @NotNull
    private static final String FACILITIES_RESULT_PROPERTY = "facilities";

    @NotNull
    private final i channel;

    @NotNull
    private final w database;
    public static final int $stable = 8;

    public CBSipAndSavorConfigDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository
    @Nullable
    public SipAndSavorConfiguration getSipAndSavorConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(FACILITIES_RESULT_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(COPY_DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (SipAndSavorConfiguration) CollectionsKt.lastOrNull(new g(where, SipAndSavorConfiguration.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
    }
}
