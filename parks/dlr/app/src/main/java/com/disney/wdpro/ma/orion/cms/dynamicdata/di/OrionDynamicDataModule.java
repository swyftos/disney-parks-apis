package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionCmsConfigurationDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.banner_v2.OrionBannerV2DocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.brc_common.OrionDynamicBrcCommonDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.bundle_banner.OrionBundleBannerDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.configuration.OrionCmsConfigurationDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.encryption.OrionEncryptionDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.genie_plus_v2.OrionGeniePlusV2DocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_multi_pass.OrionModifyMultiPassDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_premier.OrionModifyPremierDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.modify_single_pass.OrionModifySinglePassDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_common.OrionPreArrivalCommonDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_conflicts_messages.OrionPreArrivalConflictMessageDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_important_details.OrionPreArrivalImportantDetailsDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.prearrival_media.OrionPreArrivalMediaDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_common.OrionPremierCommonDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_important_details.OrionDynamicPremierImportantDetailDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.premier_media.OrionPremierMediaDocumentIdSlug;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSV2DynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerV2DynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDynamicDataDAO;
import com.disney.wdpro.ma.support.core.serialization.MASealedClassTypeAdapter;
import com.disney.wdpro.ma.support.couchbase.MagicAccessCouchbaseDatabase;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDatabase;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0014\u001a\f\u0012\u0004\u0012\u00020\u00120\u000fj\u0002`\u00132\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00162\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010\u001c\u001a\f\u0012\u0004\u0012\u00020\u001a0\u000fj\u0002`\u001b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001a0\fH\u0007¢\u0006\u0004\b\u001c\u0010\u0011JK\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u001d0\u000fj\u0002`\u001e2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001d0\fH\u0007¢\u0006\u0004\b\u001f\u0010\u0011JK\u0010\"\u001a\f\u0012\u0004\u0012\u00020 0\u000fj\u0002`!2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020 0\fH\u0007¢\u0006\u0004\b\"\u0010\u0011JK\u0010%\u001a\f\u0012\u0004\u0012\u00020#0\u000fj\u0002`$2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020#0\fH\u0007¢\u0006\u0004\b%\u0010\u0011JK\u0010(\u001a\f\u0012\u0004\u0012\u00020&0\u000fj\u0002`'2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020&0\fH\u0007¢\u0006\u0004\b(\u0010\u0011JK\u0010+\u001a\f\u0012\u0004\u0012\u00020)0\u000fj\u0002`*2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020)0\fH\u0007¢\u0006\u0004\b+\u0010\u0011JK\u0010.\u001a\f\u0012\u0004\u0012\u00020,0\u000fj\u0002`-2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020,0\fH\u0007¢\u0006\u0004\b.\u0010\u0011JK\u00101\u001a\f\u0012\u0004\u0012\u00020/0\u000fj\u0002`02\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020/0\fH\u0007¢\u0006\u0004\b1\u0010\u0011JK\u00104\u001a\f\u0012\u0004\u0012\u0002020\u000fj\u0002`32\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002020\fH\u0007¢\u0006\u0004\b4\u0010\u0011JK\u00107\u001a\f\u0012\u0004\u0012\u0002050\u000fj\u0002`62\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002050\fH\u0007¢\u0006\u0004\b7\u0010\u0011JK\u0010:\u001a\f\u0012\u0004\u0012\u0002080\u000fj\u0002`92\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002080\fH\u0007¢\u0006\u0004\b:\u0010\u0011JK\u0010=\u001a\f\u0012\u0004\u0012\u00020;0\u000fj\u0002`<2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020;0\fH\u0007¢\u0006\u0004\b=\u0010\u0011JK\u0010@\u001a\f\u0012\u0004\u0012\u00020>0\u000fj\u0002`?2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020>0\fH\u0007¢\u0006\u0004\b@\u0010\u0011JK\u0010C\u001a\f\u0012\u0004\u0012\u00020A0\u000fj\u0002`B2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020A0\fH\u0007¢\u0006\u0004\bC\u0010\u0011JK\u0010F\u001a\f\u0012\u0004\u0012\u00020D0\u000fj\u0002`E2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020D0\fH\u0007¢\u0006\u0004\bF\u0010\u0011¨\u0006G"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/di/OrionDynamicDataModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", "documentIdSlug", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "dynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "provideCMSDynamicData", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionRawCmsConfiguration;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/configuration/OrionConfigurationDynamicData;", "provideConfigurationDynamicData", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase$orion_cms_release", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "providesDocumentDatabase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSV2DynamicData;", "provideCMSV2DynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerV2DynamicData;", "provideCMSBannerV2DynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDynamicData;", "provideCMSBundleBannerDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDynamicData;", "provideCMSModifySinglePassDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDynamicData;", "provideCMSModifyMultiPassDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDynamicData;", "provideCMSModifyPremierDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDynamicData;", "provideCMSPremierCommonDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDynamicData;", "provideCMSPreArrivalCommonDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OrionCMSPreArrivalConflictMessageDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OrionCMSPreArrivalConflictMessageDynamicData;", "provideCMSPreArrivalConflictMessageDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDynamicData;", "provideCMSPreArrivalImportantDetailsDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/OrionCMSPremierImportantDetailsDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/OrionCMSPremierImportantDetailsDynamicData;", "provideCMSPremierImportantDetailsDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDynamicData;", "provideCMSPreArrivalMediaDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDynamicData;", "provideCMSPremierMediaDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSEncryptionDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSEncryptionDynamicData;", "provideCMSEncryptionDynamicData", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDynamicData;", "provideCMSBrcCommonDynamicData", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDynamicDataModule {
    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSBannerGeniePlusV2Document> provideCMSBannerV2DynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionBannerV2DocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSBannerV2DynamicDataDAO orionCMSBannerV2DynamicDataDAO = new OrionCMSBannerV2DynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSBannerV2DynamicDataDAO.refreshDocument();
        return orionCMSBannerV2DynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSBrcCommonDocument> provideCMSBrcCommonDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionDynamicBrcCommonDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSBrcCommonDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSBrcCommonDynamicDataDAO orionCMSBrcCommonDynamicDataDAO = new OrionCMSBrcCommonDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSBrcCommonDynamicDataDAO.refreshDocument();
        return orionCMSBrcCommonDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSBundleBannerDocument> provideCMSBundleBannerDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionBundleBannerDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSBundleBannerDynamicDataDAO orionCMSBundleBannerDynamicDataDAO = new OrionCMSBundleBannerDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSBundleBannerDynamicDataDAO.refreshDocument();
        return orionCMSBundleBannerDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSDocument> provideCMSDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionCMSDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        Intrinsics.checkNotNull(gsonCreate);
        OrionCMSDynamicDataDAO orionCMSDynamicDataDAO = new OrionCMSDynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug, OrionCMSDocument.class);
        orionCMSDynamicDataDAO.refreshDocument();
        return orionCMSDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSEncryptionDocument> provideCMSEncryptionDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionEncryptionDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSEncryptionDynamicDataDAO orionCMSEncryptionDynamicDataDAO = new OrionCMSEncryptionDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSEncryptionDynamicDataDAO.refreshDocument();
        return orionCMSEncryptionDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSModifyMultiPassDocument> provideCMSModifyMultiPassDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionModifyMultiPassDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSModifyMultiPassDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSModifyMultiPassDynamicDataDAO orionCMSModifyMultiPassDynamicDataDAO = new OrionCMSModifyMultiPassDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSModifyMultiPassDynamicDataDAO.refreshDocument();
        return orionCMSModifyMultiPassDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSModifyPremierDocument> provideCMSModifyPremierDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionModifyPremierDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSModifyPremierDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSModifyPremierDynamicDataDAO orionCMSModifyPremierDynamicDataDAO = new OrionCMSModifyPremierDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSModifyPremierDynamicDataDAO.refreshDocument();
        return orionCMSModifyPremierDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSModifySinglePassDocument> provideCMSModifySinglePassDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionModifySinglePassDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSModifySinglePassDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSModifySinglePassDynamicDataDAO orionCMSModifySinglePassDynamicDataDAO = new OrionCMSModifySinglePassDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSModifySinglePassDynamicDataDAO.refreshDocument();
        return orionCMSModifySinglePassDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> provideCMSPreArrivalCommonDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPreArrivalCommonDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPreArrivalCommonDynamicDataDAO orionCMSPreArrivalCommonDynamicDataDAO = new OrionCMSPreArrivalCommonDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPreArrivalCommonDynamicDataDAO.refreshDocument();
        return orionCMSPreArrivalCommonDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPreArrivalConflictMessageDocument> provideCMSPreArrivalConflictMessageDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPreArrivalConflictMessageDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalConflictMessageDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPreArrivalConflictMessageDynamicDataDAO orionCMSPreArrivalConflictMessageDynamicDataDAO = new OrionCMSPreArrivalConflictMessageDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPreArrivalConflictMessageDynamicDataDAO.refreshDocument();
        return orionCMSPreArrivalConflictMessageDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPreArrivalImportantDetailsDocument> provideCMSPreArrivalImportantDetailsDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPreArrivalImportantDetailsDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalImportantDetailsDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPreArrivalImportantDetailsDynamicDataDAO orionCMSPreArrivalImportantDetailsDynamicDataDAO = new OrionCMSPreArrivalImportantDetailsDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPreArrivalImportantDetailsDynamicDataDAO.refreshDocument();
        return orionCMSPreArrivalImportantDetailsDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> provideCMSPreArrivalMediaDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPreArrivalMediaDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalMediaDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPreArrivalMediaDynamicDataDAO orionCMSPreArrivalMediaDynamicDataDAO = new OrionCMSPreArrivalMediaDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPreArrivalMediaDynamicDataDAO.refreshDocument();
        return orionCMSPreArrivalMediaDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPremierCommonDocument> provideCMSPremierCommonDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPremierCommonDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPremierCommonDynamicDataDAO orionCMSPremierCommonDynamicDataDAO = new OrionCMSPremierCommonDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPremierCommonDynamicDataDAO.refreshDocument();
        return orionCMSPremierCommonDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPremierImportantDetailsDocument> provideCMSPremierImportantDetailsDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionDynamicPremierImportantDetailDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPremierImportantDetailsDynamicDataDAO orionCMSPremierImportantDetailsDynamicDataDAO = new OrionCMSPremierImportantDetailsDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPremierImportantDetailsDynamicDataDAO.refreshDocument();
        return orionCMSPremierImportantDetailsDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSPremierMediaDocument> provideCMSPremierMediaDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionPremierMediaDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSPremierMediaDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        OrionCMSPremierMediaDynamicDataDAO orionCMSPremierMediaDynamicDataDAO = new OrionCMSPremierMediaDynamicDataDAO(database, channel, crashHelper, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSPremierMediaDynamicDataDAO.refreshDocument();
        return orionCMSPremierMediaDynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionCMSGeniePlusV2Document> provideCMSV2DynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionGeniePlusV2DocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        Intrinsics.checkNotNull(gsonCreate);
        OrionCMSV2DynamicDataDAO orionCMSV2DynamicDataDAO = new OrionCMSV2DynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug);
        orionCMSV2DynamicDataDAO.refreshDocument();
        return orionCMSV2DynamicDataDAO;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicData<OrionRawCmsConfiguration> provideConfigurationDynamicData(@OrionDatabase @NotNull w database, @NotNull OrionCouchbaseChannel channel, @NotNull o crashHelper, @OrionCmsConfigurationDocumentIdSlug @NotNull String documentIdSlug) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        final Set setEmptySet = SetsKt.emptySet();
        return new OrionCmsConfigurationDataDAO(database, channel, crashHelper, new MagicAccessDynamicDataChangeNotifier<OrionRawCmsConfiguration>(setEmptySet) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataModule$provideConfigurationDynamicData$emptyNotifier$1
        }, documentIdSlug);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDocumentDatabase providesDocumentDatabase$orion_cms_release(@OrionDatabase @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return new MagicAccessCouchbaseDatabase(database);
    }
}
