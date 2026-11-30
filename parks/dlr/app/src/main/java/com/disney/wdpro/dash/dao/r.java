package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Collection;
import com.couchbase.lite.DataSource;
import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.couchbase.lite.Meta;
import com.couchbase.lite.QueryBuilder;
import com.couchbase.lite.SelectResult;
import com.couchbase.lite.Where;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.facility.model.DynamicActionSheetModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dash/dao/r;", "Lyn/h;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "dynamicActionSheetChannel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/facility/model/DynamicActionSheetModel;", "a", "()Lcom/disney/wdpro/facility/model/DynamicActionSheetModel;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/analytics/o;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDynamicActionSheetDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDynamicActionSheetDAO.kt\ncom/disney/wdpro/dash/dao/CBDynamicActionSheetDAO\n+ 2 SelectAllDeserializer.kt\ncom/disney/wdpro/dash/util/SelectAllDeserializer$Companion\n*L\n1#1,66:1\n23#2:67\n*S KotlinDebug\n*F\n+ 1 CBDynamicActionSheetDAO.kt\ncom/disney/wdpro/dash/dao/CBDynamicActionSheetDAO\n*L\n52#1:67\n*E\n"})
public final class r implements yn.h {

    @NotNull
    public static final String ACTIONSHEET_ITEMS_DOC_ID = "action-sheet-items";

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i dynamicActionSheetChannel;

    public r(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "dynamicActionSheetChannel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.database = wVar;
        this.dynamicActionSheetChannel = iVar;
        this.crashHelper = oVar;
    }

    @NotNull
    public DynamicActionSheetModel a() {
        DynamicActionSheetModel dynamicActionSheetModel = new DynamicActionSheetModel((List) null, (CtaDTO) null, 3, (DefaultConstructorMarker) null);
        if (!this.database.T()) {
            Database databaseH = this.database.H();
            Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
            if (com.disney.wdpro.dash.util.f.b(databaseH)) {
                try {
                    Collection defaultCollection = this.database.H().getDefaultCollection();
                    String documentMetaId = this.database.getDocumentMetaId(ACTIONSHEET_ITEMS_DOC_ID, this.dynamicActionSheetChannel);
                    Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
                    Where where = QueryBuilder.select(new SelectResult[]{SelectResult.all()}).from(DataSource.collection(defaultCollection)).where(Meta.id.equalTo(Expression.string(documentMetaId)));
                    Intrinsics.checkNotNullExpressionValue(where, "where(...)");
                    DynamicActionSheetModel dynamicActionSheetModel2 = (DynamicActionSheetModel) CollectionsKt.firstOrNull(new com.disney.wdpro.dash.couchbase.g(where, DynamicActionSheetModel.class, new com.disney.wdpro.dash.util.j(DynamicActionSheetModel.class), null, 8, null));
                    if (dynamicActionSheetModel2 != null) {
                        return dynamicActionSheetModel2;
                    }
                } catch (Exception unused) {
                    this.crashHelper.recordHandledException(new Exception("DASH - Error trying to CBDynamicActionSheetDAO::getActionSheet, DB is corrupted or null"));
                }
            }
        }
        return dynamicActionSheetModel;
    }
}
