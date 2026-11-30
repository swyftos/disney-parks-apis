package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDynamicDataDAO;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.support.core.serialization.MASealedClassTypeAdapter;
import com.disney.wdpro.ma.support.couchbase.MagicAccessCouchbaseDatabase;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDatabase;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00122\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/di/MADetailDynamicDataModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "documentIdSlug", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "dynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "provideCMSDynamicData", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase$ma_detail_cms_release", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailDynamicDataModule {
    @MADetailDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<MADetailCMSDocument> provideCMSDynamicData(@MADetailCMSDatabase @NotNull w database, @NotNull MADetailCouchbaseChannel channel, @NotNull o crashHelper, @MADetailCMSDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        Intrinsics.checkNotNull(gsonCreate);
        MADetailCMSDynamicDataDAO mADetailCMSDynamicDataDAO = new MADetailCMSDynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug);
        mADetailCMSDynamicDataDAO.refreshDocument();
        return mADetailCMSDynamicDataDAO;
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MagicAccessDocumentDatabase providesDocumentDatabase$ma_detail_cms_release(@MADetailCMSDatabase @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new MagicAccessCouchbaseDatabase(database);
    }
}
