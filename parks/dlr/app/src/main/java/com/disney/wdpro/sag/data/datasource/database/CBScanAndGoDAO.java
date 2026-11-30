package com.disney.wdpro.sag.data.datasource.database;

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
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/CBScanAndGoDAO;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "getScanAndGoConfiguration", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$Config;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "getFindMerchandiseConfiguration", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoInfo$FindMerchandiseConfig;", "Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy;", "getRemoteCopy", "()Lcom/disney/wdpro/sag/data/datasource/database/ScanAndGoCopy;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CBScanAndGoDAO implements ScanAndGoRepository {

    @NotNull
    private static final String CONFIG_PROPERTY = "config";

    @NotNull
    private static final String COPY_DOC_ID = "mobile-checkout-copy";

    @NotNull
    private static final String COPY_PROPERTY = "screens";

    @NotNull
    private static final String DOC_ID = "mobile-checkout-config";

    @NotNull
    private static final String FIND_MERCHANDISE_CONFIG_PROPERTY = "findMerchandiseConfig";

    @NotNull
    private final i channel;

    @NotNull
    private final w database;
    public static final int $stable = 8;

    public CBScanAndGoDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository
    @Nullable
    public ScanAndGoInfo.FindMerchandiseConfig getFindMerchandiseConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(FIND_MERCHANDISE_CONFIG_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ScanAndGoInfo scanAndGoInfo = (ScanAndGoInfo) CollectionsKt.lastOrNull(new g(where, ScanAndGoInfo.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
        if (scanAndGoInfo != null) {
            return scanAndGoInfo.getFindMerchandiseConfig();
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository
    @Nullable
    public ScanAndGoCopy getRemoteCopy() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(COPY_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(COPY_DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (ScanAndGoCopy) CollectionsKt.lastOrNull(new g(where, ScanAndGoCopy.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository
    @Nullable
    public ScanAndGoInfo.Config getScanAndGoConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(CONFIG_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        ScanAndGoInfo scanAndGoInfo = (ScanAndGoInfo) CollectionsKt.lastOrNull(new g(where, ScanAndGoInfo.class, (b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
        if (scanAndGoInfo != null) {
            return scanAndGoInfo.getConfig();
        }
        return null;
    }
}
