package com.disney.wdpro.mmdp.data.dynamic_data.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseDatabase;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.di.MmdpDatabase;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/di/MmdpDynamicDataConfigurationModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "providesDocumentDatabase$mmdp_data_release", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "providesDocumentDatabase", "", "provideCMSDocumentId$mmdp_data_release", "()Ljava/lang/String;", "provideCMSDocumentId", "provideConfigDocumentId$mmdp_data_release", "provideConfigDocumentId", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpDynamicDataConfigurationModule {

    @NotNull
    public static final String CMS_DOCUMENT_ID = "CMS_DOCUMENT_ID";

    @NotNull
    public static final String CONFIG_DOCUMENT_ID = "CONFIG_DOCUMENT_ID";

    @Singleton
    @Named(CMS_DOCUMENT_ID)
    @NotNull
    public final String provideCMSDocumentId$mmdp_data_release() {
        return "mobile-digital-pass-module-android";
    }

    @Singleton
    @Named(CONFIG_DOCUMENT_ID)
    @NotNull
    public final String provideConfigDocumentId$mmdp_data_release() {
        return "mobile-digital-pass-config";
    }

    @Singleton
    @NotNull
    public final MmdpDocumentDatabase providesDocumentDatabase$mmdp_data_release(@MmdpDatabase @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new MmdpCouchbaseDatabase(database);
    }
}
