package com.disney.wdpro.mmdp.data.dynamic_data.config;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataDAO;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDynamicDataDAO;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataDAO;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "", "documentIdSlug", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "documentChangeNotifier", "<init>", "(Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;)V", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpConfigDynamicDataDAO extends MmdpDynamicDataDAO<MmdpConfigDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpConfigDynamicDataDAO(@NotNull MmdpDocumentDatabase mmdpDocumentDatabase, @NotNull i iVar, @NotNull o oVar, @NotNull Gson gson, @NotNull String str, @NotNull MmdpDynamicDataChangeNotifier<MmdpConfigDocument> mmdpDynamicDataChangeNotifier) {
        super(mmdpDocumentDatabase, iVar, oVar, gson, str, mmdpDynamicDataChangeNotifier);
        Intrinsics.checkNotNullParameter(mmdpDocumentDatabase, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
        Intrinsics.checkNotNullParameter(mmdpDynamicDataChangeNotifier, "documentChangeNotifier");
    }

    @Override // com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataDAO
    @NotNull
    public Class<MmdpConfigDocument> getClazz() {
        return MmdpConfigDocument.class;
    }
}
