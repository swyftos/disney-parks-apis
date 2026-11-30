package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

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
import ep.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00122\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/di/MADetailDynamicDataModule;", "", "<init>", "()V", "Lep/w;", "database", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "channel", "Lqm/n;", "crashHelper", "", "documentIdSlug", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "dynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "provideCMSDynamicData", "(Lep/w;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;Lqm/n;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase$ma_detail_cms_release", "(Lep/w;)Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase", "ma-detail-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADetailDynamicDataModule {
    @MADetailDynamicDataScope
    public final MagicAccessDynamicData<MADetailCMSDocument> provideCMSDynamicData(@MADetailCMSDatabase w database, MADetailCouchbaseChannel channel, n crashHelper, @MADetailCMSDocumentIdSlug String documentIdSlug, MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> dynamicDataChangeNotifier) {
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
    public final MagicAccessDocumentDatabase providesDocumentDatabase$ma_detail_cms_release(@MADetailCMSDatabase w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new MagicAccessCouchbaseDatabase(database);
    }
}
