package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDynamicDataDAO;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessLocalizedDynamicDataDAO;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "documentChangeNotifier", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "documentIdSlug", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;Ljava/lang/String;)V", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDetailMainDynamicDataDAO extends MagicAccessLocalizedDynamicDataDAO<DasDetailMainDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DasDetailMainDynamicDataDAO(@NotNull w wVar, @NotNull i iVar, @NotNull o oVar, @NotNull Gson gson, @NotNull MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> magicAccessDynamicDataChangeNotifier, @NotNull String str) {
        super(wVar, iVar, oVar, gson, magicAccessDynamicDataChangeNotifier, str, DasDetailMainDocument.class);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
    }
}
