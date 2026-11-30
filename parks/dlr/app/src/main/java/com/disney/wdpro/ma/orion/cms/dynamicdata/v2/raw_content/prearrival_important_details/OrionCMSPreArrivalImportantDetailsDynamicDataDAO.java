package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDynamicDataDAO;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessLocalizedDynamicDataDAO;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "documentChangeNotifier", "", "documentIdSlug", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;Ljava/lang/String;)V", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCMSPreArrivalImportantDetailsDynamicDataDAO extends MagicAccessLocalizedDynamicDataDAO<OrionCMSPreArrivalImportantDetailsDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrionCMSPreArrivalImportantDetailsDynamicDataDAO(@NotNull w wVar, @NotNull i iVar, @NotNull o oVar, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalImportantDetailsDocument> magicAccessDynamicDataChangeNotifier, @NotNull String str) {
        super(wVar, iVar, oVar, magicAccessDynamicDataChangeNotifier, str, OrionCMSPreArrivalImportantDetailsDocument.class);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
    }
}
