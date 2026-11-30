package com.disney.wdpro.dash.dao;

import android.content.Context;
import com.disney.wdpro.facility.model.FeaturedHappeningItem;
import com.disney.wdpro.facility.model.FeaturedHappeningModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u000fB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dash/dao/y;", "Lyn/o;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lyn/l;Lcom/disney/wdpro/commons/utils/a;Landroid/content/Context;)V", "Lcom/disney/wdpro/facility/model/FeaturedHappeningModule;", "a", "()Lcom/disney/wdpro/facility/model/FeaturedHappeningModule;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lyn/l;", "Lcom/disney/wdpro/commons/utils/a;", "Landroid/content/Context;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBFeatureHappeningDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBFeatureHappeningDAO.kt\ncom/disney/wdpro/dash/dao/CBFeatureHappeningDAO\n+ 2 CBUtils.kt\ncom/disney/wdpro/dash/util/CBUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n33#2:111\n774#3:112\n865#3,2:113\n*S KotlinDebug\n*F\n+ 1 CBFeatureHappeningDAO.kt\ncom/disney/wdpro/dash/dao/CBFeatureHappeningDAO\n*L\n43#1:111\n46#1:112\n46#1:113,2\n*E\n"})
public final class y implements yn.o {

    @NotNull
    private static final String DOC_FEATURED_HAPPENINGS_MODULE_ID = "featured-happenings";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.i channel;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    @NotNull
    private final yn.l facilityRepository;

    public y(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull yn.l lVar, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(context, "context");
        this.database = wVar;
        this.channel = iVar;
        this.facilityRepository = lVar;
        this.appVersionUtils = aVar;
        this.context = context;
    }

    @Nullable
    public FeaturedHappeningModule a() {
        com.disney.wdpro.dash.couchbase.w wVar = this.database;
        String documentMetaId = wVar.getDocumentMetaId(DOC_FEATURED_HAPPENINGS_MODULE_ID, this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        com.disney.wdpro.dash.g document = wVar.getDocument(documentMetaId, FeaturedHappeningModule.class, new u0(this.facilityRepository, this.context));
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        FeaturedHappeningModule featuredHappeningModule = (FeaturedHappeningModule) CollectionsKt.firstOrNull(document);
        if (featuredHappeningModule == null) {
            return null;
        }
        List featuredHappeningItems = featuredHappeningModule.getFeaturedHappeningItems();
        Intrinsics.checkNotNullExpressionValue(featuredHappeningItems, "getFeaturedHappeningItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : featuredHappeningItems) {
            FeaturedHappeningItem featuredHappeningItem = (FeaturedHappeningItem) obj;
            if (featuredHappeningItem != null && this.appVersionUtils.b(featuredHappeningItem.getMinAppVersion(), false)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < featuredHappeningModule.getFeaturedHappeningItems().size()) {
            featuredHappeningModule.getFeaturedHappeningItems().clear();
            featuredHappeningModule.getFeaturedHappeningItems().addAll(arrayList);
        }
        return featuredHappeningModule;
    }
}
