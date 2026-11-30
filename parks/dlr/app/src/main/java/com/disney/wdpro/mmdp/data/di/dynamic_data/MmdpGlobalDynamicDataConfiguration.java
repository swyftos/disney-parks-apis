package com.disney.wdpro.mmdp.data.di.dynamic_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDynamicDataDAO;
import com.disney.wdpro.mmdp.data.dynamic_data.di.MmdpDynamicDataConfigurationModule;
import com.google.gson.Gson;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u000f0\u0011j\u0002`\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/di/dynamic_data/MmdpGlobalDynamicDataConfiguration;", "", "<init>", "()V", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "documentDatabase", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseChannel;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "", "documentId", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "dynamicDataChangeNotifier", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDynamicData;", "providesConfigDynamicData$mmdp_data_release", "(Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseChannel;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;)Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "providesConfigDynamicData", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpGlobalDynamicDataConfiguration {
    @Singleton
    @NotNull
    public final MmdpDynamicData<MmdpConfigDocument> providesConfigDynamicData$mmdp_data_release(@NotNull MmdpDocumentDatabase documentDatabase, @NotNull MmdpCouchbaseChannel channel, @NotNull o crashHelper, @NotNull Gson gson, @Named(MmdpDynamicDataConfigurationModule.CONFIG_DOCUMENT_ID) @NotNull String documentId, @NotNull MmdpDynamicDataChangeNotifier<MmdpConfigDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(documentDatabase, "documentDatabase");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        return new MmdpConfigDynamicDataDAO(documentDatabase, channel, crashHelper, gson, documentId, dynamicDataChangeNotifier);
    }
}
