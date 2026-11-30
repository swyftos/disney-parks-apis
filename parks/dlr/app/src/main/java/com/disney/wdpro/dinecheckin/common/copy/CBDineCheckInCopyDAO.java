package com.disney.wdpro.dinecheckin.common.copy;

import com.couchbase.lite.DataSource;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.dinecheckin.common.config.DineCheckInInfo;
import com.disney.wdpro.dinecheckin.common.copy.entity.DineCheckInCopy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/CBDineCheckInCopyDAO;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy;", "getRemoteCopy", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy;", "Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "getDineCheckInConfiguration", "()Lcom/disney/wdpro/dinecheckin/common/config/DineCheckInInfo$Config;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBDineCheckInCopyDAO implements DineCheckInCopyRepository {

    @NotNull
    private static final String CONFIG_PROPERTY = "config";

    @NotNull
    private static final String COPY_DOC_ID = "dine-checkin-copy";

    @NotNull
    private static final String COPY_RESULT_PROPERTY = "screens";

    @NotNull
    private static final String DOC_ID = "dine-checkin-config";

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/CBDineCheckInCopyDAO$Companion;", "", "<init>", "()V", "COPY_RESULT_PROPERTY", "", "COPY_DOC_ID", "CONFIG_PROPERTY", "DOC_ID", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CBDineCheckInCopyDAO(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository
    @Nullable
    public DineCheckInInfo.Config getDineCheckInConfiguration() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(CONFIG_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        DineCheckInInfo dineCheckInInfo = (DineCheckInInfo) CollectionsKt.lastOrNull(new com.disney.wdpro.dash.couchbase.g(where, DineCheckInInfo.class, (com.disney.wdpro.dash.couchbase.b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
        if (dineCheckInInfo != null) {
            return dineCheckInInfo.getConfig();
        }
        return null;
    }

    @Override // com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyRepository
    @Nullable
    public DineCheckInCopy getRemoteCopy() {
        Where where = QueryBuilder.select(new SelectResult[]{SelectResult.property(COPY_RESULT_PROPERTY)}).from(DataSource.database(this.database.H())).where(Meta.id.equalTo(Expression.string(this.database.getDocumentMetaId(COPY_DOC_ID, this.channel))));
        Intrinsics.checkNotNullExpressionValue(where, "where(...)");
        return (DineCheckInCopy) CollectionsKt.lastOrNull(new com.disney.wdpro.dash.couchbase.g(where, DineCheckInCopy.class, (com.disney.wdpro.dash.couchbase.b0) null, (Long) null, 12, (DefaultConstructorMarker) null));
    }
}
