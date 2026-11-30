package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetBrcCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetBundleBannerDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetModifyMultiPassDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetModifyPremierDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetModifySinglePassDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPreArrivalMediaDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierCommonDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionAssetPremierMediaDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2AssetBannerDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper.OrionV2AssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSEncryptionDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.banner.OrionCMSBannerGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.brc_common.OrionCMSBrcCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.bundle_banner.OrionCMSBundleBannerDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_multi_pass.OrionCMSModifyMultiPassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_premier.OrionCMSModifyPremierDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.modify_single_pass.OrionCMSModifySinglePassDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_conflicts_messages.OrionCMSPreArrivalConflictMessageDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_important_details.OrionCMSPreArrivalImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_important_details.OrionCMSPremierImportantDetailsDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fJ\r\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0007J'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00160\u0015H\u0001¢\u0006\u0002\b\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001aH\u0007J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001cH\u0007J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0007J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001c2\u0006\u0010\u001d\u001a\u00020$H\u0007J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\"0\u001aH\u0007J'\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00160\u0015H\u0001¢\u0006\u0002\b'J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020)0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020)0\u001cH\u0007J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001c2\u0006\u0010\u001d\u001a\u00020+H\u0007J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020)0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020)0\u001aH\u0007J'\u0010-\u001a\b\u0012\u0004\u0012\u00020)0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00160\u0015H\u0001¢\u0006\u0002\b.J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0012H\u0001¢\u0006\u0002\b1J\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002030 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002030\u001cH\u0007J\u0016\u00104\u001a\b\u0012\u0004\u0012\u0002030\u001c2\u0006\u0010\u001d\u001a\u000205H\u0007J\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002030\u001aH\u0007J'\u00107\u001a\b\u0012\u0004\u0012\u0002030\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00160\u0015H\u0001¢\u0006\u0002\b8J\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020:0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020:0\u001cH\u0007J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u001c2\u0006\u0010\u001d\u001a\u00020<H\u0007J\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020:0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020:0\u001aH\u0007J'\u0010>\u001a\b\u0012\u0004\u0012\u00020:0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00160\u0015H\u0001¢\u0006\u0002\b?J\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020A0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020A0\u001cH\u0007J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u001c2\u0006\u0010\u001d\u001a\u00020CH\u0007J\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020A0\u001aH\u0007J'\u0010E\u001a\b\u0012\u0004\u0012\u00020A0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00160\u0015H\u0001¢\u0006\u0002\bFJ\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020H0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020H0\u001cH\u0007J\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u001c2\u0006\u0010\u001d\u001a\u00020JH\u0007J\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020H0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020H0\u001aH\u0007J'\u0010L\u001a\b\u0012\u0004\u0012\u00020H0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u00160\u0015H\u0001¢\u0006\u0002\bMJ\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020O0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020O0\u001cH\u0007J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u001c2\u0006\u0010\u001d\u001a\u00020QH\u0007J\u001c\u0010R\u001a\b\u0012\u0004\u0012\u00020O0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020O0\u001aH\u0007J'\u0010S\u001a\b\u0012\u0004\u0012\u00020O0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0\u00160\u0015H\u0001¢\u0006\u0002\bTJ\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020V0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020V0\u001cH\u0007J\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u001c2\u0006\u0010\u001d\u001a\u00020XH\u0007J\u001c\u0010Y\u001a\b\u0012\u0004\u0012\u00020V0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020V0\u001aH\u0007J'\u0010Z\u001a\b\u0012\u0004\u0012\u00020V0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u00160\u0015H\u0001¢\u0006\u0002\b[J\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020]0\u001cH\u0007J\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\u001c2\u0006\u0010\u001d\u001a\u00020_H\u0007J\u001c\u0010`\u001a\b\u0012\u0004\u0012\u00020]0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020]0\u001aH\u0007J'\u0010a\u001a\b\u0012\u0004\u0012\u00020]0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\u00160\u0015H\u0001¢\u0006\u0002\bbJ\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020d0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020d0\u001cH\u0007J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u001c2\u0006\u0010\u001d\u001a\u00020fH\u0007J\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020d0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020d0\u001aH\u0007J'\u0010h\u001a\b\u0012\u0004\u0012\u00020i0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0\u00160\u0015H\u0001¢\u0006\u0002\bjJ\u0016\u0010k\u001a\b\u0012\u0004\u0012\u00020i0\u001c2\u0006\u0010\u001d\u001a\u00020lH\u0007J\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020i0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020i0\u001aH\u0007J\u001c\u0010n\u001a\b\u0012\u0004\u0012\u00020i0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020i0\u001cH\u0007J'\u0010o\u001a\b\u0012\u0004\u0012\u00020d0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0\u00160\u0015H\u0001¢\u0006\u0002\bpJ\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020r0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020r0\u001cH\u0007J\u0016\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u001c2\u0006\u0010\u001d\u001a\u00020tH\u0007J\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020r0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020r0\u001aH\u0007J'\u0010v\u001a\b\u0012\u0004\u0012\u00020r0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0\u00160\u0015H\u0001¢\u0006\u0002\bwJ\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020y0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020y0\u001cH\u0007J\u0016\u0010z\u001a\b\u0012\u0004\u0012\u00020y0\u001c2\u0006\u0010\u001d\u001a\u00020{H\u0007J\u001c\u0010|\u001a\b\u0012\u0004\u0012\u00020y0\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020y0\u001aH\u0007J'\u0010}\u001a\b\u0012\u0004\u0012\u00020y0\u00122\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0\u00160\u0015H\u0001¢\u0006\u0002\b~J\u0018\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u001c2\u0007\u0010\u001d\u001a\u00030\u0081\u0001H\u0007J\u001f\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010 2\r\u0010\u001d\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u001cH\u0007J\u001f\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00162\r\u0010\u0019\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u001aH\u0007J+\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00122\u0013\u0010\u0014\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u00160\u0015H\u0001¢\u0006\u0003\b\u0085\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/di/OrionDynamicDataConfigurationModule;", "", "<init>", "()V", "provideDeviceDpi", "", "context", "Landroid/content/Context;", "provideDeviceDpi$orion_cms_release", "provideCMSDocumentId", "channel", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "provideCMSDocumentId$orion_cms_release", "provideCMSDocumentIdSlug", "provideCMSDocumentIdSlug$orion_cms_release", "provideDefaultLoopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "provideConfigDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "listeners", "", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "provideConfigDynamicDataChangeNotifier$orion_cms_release", "provideMAAssetCacheDocumentRefreshListener", "documentChangeListener", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;", "provideOrionAssetDocumentMapper", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "assetTypeMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetDocumentToAssetTypeMapper;", "provideMAAssetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "provideMAAssetCacheGeniePlusV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "provideOrionAssetV2DocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2AssetDocumentToAssetTypeMapper;", "provideMAAssetCacheV2DocumentRefreshListener", "provideConfigDynamicDataChangeNotifierV2", "provideConfigDynamicDataChangeNotifierV2$orion_cms_release", "provideMAAssetCacheGeniePlusBannerV2", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/banner/OrionCMSBannerGeniePlusV2Document;", "provideOrionAssetBannerV2DocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2AssetBannerDocumentToAssetTypeMapper;", "provideMAAssetCacheBannerV2DocumentRefreshListener", "provideConfigDynamicBannerDataChangeNotifierV2", "provideConfigDynamicBannerDataChangeNotifierV2$orion_cms_release", "provideEncryptionDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSEncryptionDocument;", "provideEncryptionDynamicDataChangeNotifier$orion_cms_release", "provideMAAssetCacheBundleBanner", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/bundle_banner/OrionCMSBundleBannerDocument;", "provideOrionAssetBundleBannerDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetBundleBannerDocumentToAssetTypeMapper;", "provideMAAssetCacheBundleBannerDocumentRefreshListener", "provideConfigDynamicBundleBannerDataChangeNotifier", "provideConfigDynamicBundleBannerDataChangeNotifier$orion_cms_release", "provideMAAssetCacheModifyPremier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_premier/OrionCMSModifyPremierDocument;", "provideOrionAssetModifyPremierDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetModifyPremierDocumentToAssetTypeMapper;", "provideMAAssetCacheModifyPremierDocumentRefreshListener", "provideConfigDynamicModifyPremierDataChangeNotifier", "provideConfigDynamicModifyPremierDataChangeNotifier$orion_cms_release", "provideMAAssetCacheModifyMultiPass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_multi_pass/OrionCMSModifyMultiPassDocument;", "provideOrionAssetModifyMultiPassDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetModifyMultiPassDocumentToAssetTypeMapper;", "provideMAAssetCacheModifyMultiPassDocumentRefreshListener", "provideConfigDynamicModifyMultiPassDataChangeNotifier", "provideConfigDynamicModifyMultiPassDataChangeNotifier$orion_cms_release", "provideMAAssetCacheModifySinglePass", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/modify_single_pass/OrionCMSModifySinglePassDocument;", "provideOrionAssetModifySinglePassDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetModifySinglePassDocumentToAssetTypeMapper;", "provideMAAssetCacheModifySinglePassDocumentRefreshListener", "provideConfigDynamicModifySinglePassDataChangeNotifier", "provideConfigDynamicModifySinglePassDataChangeNotifier$orion_cms_release", "provideMAAssetCachePreArrivalCommon", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/OrionCMSPreArrivalCommonDocument;", "provideOrionAssetPreArrivalCommonDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPreArrivalCommonDocumentToAssetTypeMapper;", "provideMAAssetCachePreArrivalCommonDocumentRefreshListener", "provideConfigDynamicPreArrivalCommonDataChangeNotifier", "provideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_release", "provideMAAssetCachePremierCommon", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_common/OrionCMSPremierCommonDocument;", "provideOrionAssetPremierCommonDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPremierCommonDocumentToAssetTypeMapper;", "provideMAAssetCachePremierCommonDocumentRefreshListener", "provideConfigDynamicPremierCommonDataChangeNotifier", "provideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_release", "provideMAAssetCachePreArrivalConflictMessage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_conflicts_messages/OrionCMSPreArrivalConflictMessageDocument;", "provideOrionAssetPreArrivalConflictMessageDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper;", "provideMAAssetCachePreArrivalConflictMessageDocumentRefreshListener", "provideConfigDynamicPreArrivalConflictMessageDataChangeNotifier", "provideConfigDynamicPreArrivalConflictMessageDataChangeNotifier$orion_cms_release", "provideMAAssetCachePreArrivalImportantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_important_details/OrionCMSPreArrivalImportantDetailsDocument;", "provideOrionAssetPreArrivalImportantDetailsDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper;", "provideMAAssetCachePreArrivalImportantDetailsDocumentRefreshListener", "provideConfigDynamicPremierImportantDetailDataChangeNotifier", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_important_details/OrionCMSPremierImportantDetailsDocument;", "provideConfigDynamicPremierImportantDetailDataChangeNotifier$orion_cms_release", "provideOrionAssetPremierImportantDetailsDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper;", "provideMAAssetCachePremierImportantDetailsDocumentRefreshListener", "provideMAAssetCachePremierImportantDetails", "provideConfigDynamicPreArrivalImportantDetailsDataChangeNotifier", "provideConfigDynamicPreArrivalImportantDetailsDataChangeNotifier$orion_cms_release", "provideMAAssetCachePreArrivalMedia", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/OrionCMSPreArrivalMediaDocument;", "provideOrionAssetPreArrivalMediaDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPreArrivalMediaDocumentToAssetTypeMapper;", "provideMAAssetCachePreArrivalMediaDocumentRefreshListener", "provideConfigDynamicPreArrivalMediaDataChangeNotifier", "provideConfigDynamicPreArrivalMediaDataChangeNotifier$orion_cms_release", "provideMAAssetCachePremierMedia", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/premier_media/OrionCMSPremierMediaDocument;", "provideOrionAssetPremierMediaDocumentMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetPremierMediaDocumentToAssetTypeMapper;", "provideMAAssetCachePremierMediaDocumentRefreshListener", "provideConfigDynamicPremierMediaDataChangeNotifier", "provideConfigDynamicPremierMediaDataChangeNotifier$orion_cms_release", "provideBrcCommonDocumentAssetTypeMapper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/brc_common/OrionCMSBrcCommonDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionAssetBrcCommonDocumentToAssetTypeMapper;", "provideMAAssetCacheBrcCommon", "provideBrcCommonDocumentRefreshListener", "provideConfigDynamicBrcCommonDataChangeNotifier", "provideConfigDynamicBrcCommonDataChangeNotifier$orion_cms_release", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDynamicDataConfigurationModule {
    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBrcCommonDocument> provideBrcCommonDocumentAssetTypeMapper(@NotNull OrionAssetBrcCommonDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSBrcCommonDocument> provideBrcCommonDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSBrcCommonDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @OrionCMSDocumentId
    @NotNull
    public final String provideCMSDocumentId$orion_cms_release(@NotNull OrionCouchbaseChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel.getCompleteName() + ".orion-android";
    }

    @OrionCMSDocumentIdSlug
    @OrionDynamicDataScope
    @NotNull
    public final String provideCMSDocumentIdSlug$orion_cms_release() {
        return "orion-android";
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document> provideConfigDynamicBannerDataChangeNotifierV2$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSBannerGeniePlusV2Document>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicBannerDataChangeNotifierV2$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSBrcCommonDocument> provideConfigDynamicBrcCommonDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSBrcCommonDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSBrcCommonDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicBrcCommonDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument> provideConfigDynamicBundleBannerDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSBundleBannerDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSBundleBannerDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicBundleBannerDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSDocument> provideConfigDynamicDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document> provideConfigDynamicDataChangeNotifierV2$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSGeniePlusV2Document>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicDataChangeNotifierV2$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSModifyMultiPassDocument> provideConfigDynamicModifyMultiPassDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSModifyMultiPassDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSModifyMultiPassDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicModifyMultiPassDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSModifyPremierDocument> provideConfigDynamicModifyPremierDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSModifyPremierDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSModifyPremierDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicModifyPremierDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSModifySinglePassDocument> provideConfigDynamicModifySinglePassDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSModifySinglePassDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSModifySinglePassDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicModifySinglePassDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument> provideConfigDynamicPreArrivalCommonDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalCommonDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPreArrivalCommonDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalConflictMessageDocument> provideConfigDynamicPreArrivalConflictMessageDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalConflictMessageDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalConflictMessageDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPreArrivalConflictMessageDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalImportantDetailsDocument> provideConfigDynamicPreArrivalImportantDetailsDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalImportantDetailsDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalImportantDetailsDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPreArrivalImportantDetailsDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalMediaDocument> provideConfigDynamicPreArrivalMediaDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalMediaDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPreArrivalMediaDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPreArrivalMediaDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument> provideConfigDynamicPremierCommonDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPremierCommonDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPremierCommonDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument> provideConfigDynamicPremierImportantDetailDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierImportantDetailsDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPremierImportantDetailsDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPremierImportantDetailDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSPremierMediaDocument> provideConfigDynamicPremierMediaDataChangeNotifier$orion_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<OrionCMSPremierMediaDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSPremierMediaDocument>(listeners) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideConfigDynamicPremierMediaDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetType.MAVideoLoopMode provideDefaultLoopMode() {
        return MAAssetType.MAVideoLoopMode.ONCE;
    }

    @OrionDynamicDataScope
    @NotNull
    public final String provideDeviceDpi$orion_cms_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return ResourcesExtensionsKt.getDeviceDpi(resources);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument> provideEncryptionDynamicDataChangeNotifier$orion_cms_release() {
        final Set setEmptySet = SetsKt.emptySet();
        return new MagicAccessDynamicDataChangeNotifier<OrionCMSEncryptionDocument>(setEmptySet) { // from class: com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDynamicDataConfigurationModule$provideEncryptionDynamicDataChangeNotifier$1
        };
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSDocument> provideMAAssetCache(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSBannerGeniePlusV2Document> provideMAAssetCacheBannerV2DocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSBannerGeniePlusV2Document> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSBrcCommonDocument> provideMAAssetCacheBrcCommon(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBrcCommonDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSBundleBannerDocument> provideMAAssetCacheBundleBanner(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBundleBannerDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSBundleBannerDocument> provideMAAssetCacheBundleBannerDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSBundleBannerDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSDocument> provideMAAssetCacheDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSBannerGeniePlusV2Document> provideMAAssetCacheGeniePlusBannerV2(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSGeniePlusV2Document> provideMAAssetCacheGeniePlusV2(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSModifyMultiPassDocument> provideMAAssetCacheModifyMultiPass(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyMultiPassDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSModifyMultiPassDocument> provideMAAssetCacheModifyMultiPassDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSModifyMultiPassDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSModifyPremierDocument> provideMAAssetCacheModifyPremier(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyPremierDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSModifyPremierDocument> provideMAAssetCacheModifyPremierDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSModifyPremierDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSModifySinglePassDocument> provideMAAssetCacheModifySinglePass(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifySinglePassDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSModifySinglePassDocument> provideMAAssetCacheModifySinglePassDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSModifySinglePassDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPreArrivalCommonDocument> provideMAAssetCachePreArrivalCommon(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalCommonDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalCommonDocument> provideMAAssetCachePreArrivalCommonDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPreArrivalCommonDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPreArrivalConflictMessageDocument> provideMAAssetCachePreArrivalConflictMessage(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalConflictMessageDocument> provideMAAssetCachePreArrivalConflictMessageDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPreArrivalConflictMessageDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPreArrivalImportantDetailsDocument> provideMAAssetCachePreArrivalImportantDetails(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalImportantDetailsDocument> provideMAAssetCachePreArrivalImportantDetailsDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPreArrivalImportantDetailsDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPreArrivalMediaDocument> provideMAAssetCachePreArrivalMedia(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalMediaDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPreArrivalMediaDocument> provideMAAssetCachePreArrivalMediaDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPreArrivalMediaDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPremierCommonDocument> provideMAAssetCachePremierCommon(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierCommonDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPremierCommonDocument> provideMAAssetCachePremierCommonDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPremierCommonDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPremierImportantDetailsDocument> provideMAAssetCachePremierImportantDetails(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierImportantDetailsDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPremierImportantDetailsDocument> provideMAAssetCachePremierImportantDetailsDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPremierImportantDetailsDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MAAssetCache<OrionCMSPremierMediaDocument> provideMAAssetCachePremierMedia(@NotNull MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSPremierMediaDocument> provideMAAssetCachePremierMediaDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSPremierMediaDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<OrionCMSGeniePlusV2Document> provideMAAssetCacheV2DocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<OrionCMSGeniePlusV2Document> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBannerGeniePlusV2Document> provideOrionAssetBannerV2DocumentMapper(@NotNull OrionV2AssetBannerDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSBundleBannerDocument> provideOrionAssetBundleBannerDocumentMapper(@NotNull OrionAssetBundleBannerDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSDocument> provideOrionAssetDocumentMapper(@NotNull OrionAssetDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyMultiPassDocument> provideOrionAssetModifyMultiPassDocumentMapper(@NotNull OrionAssetModifyMultiPassDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifyPremierDocument> provideOrionAssetModifyPremierDocumentMapper(@NotNull OrionAssetModifyPremierDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSModifySinglePassDocument> provideOrionAssetModifySinglePassDocumentMapper(@NotNull OrionAssetModifySinglePassDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalCommonDocument> provideOrionAssetPreArrivalCommonDocumentMapper(@NotNull OrionAssetPreArrivalCommonDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalConflictMessageDocument> provideOrionAssetPreArrivalConflictMessageDocumentMapper(@NotNull OrionAssetPreArrivalConflictMessageDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalImportantDetailsDocument> provideOrionAssetPreArrivalImportantDetailsDocumentMapper(@NotNull OrionAssetPreArrivalImportantDetailsDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPreArrivalMediaDocument> provideOrionAssetPreArrivalMediaDocumentMapper(@NotNull OrionAssetPreArrivalMediaDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierCommonDocument> provideOrionAssetPremierCommonDocumentMapper(@NotNull OrionAssetPremierCommonDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierImportantDetailsDocument> provideOrionAssetPremierImportantDetailsDocumentMapper(@NotNull OrionAssetPremierImportantDetailsDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSPremierMediaDocument> provideOrionAssetPremierMediaDocumentMapper(@NotNull OrionAssetPremierMediaDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }

    @OrionDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<OrionCMSGeniePlusV2Document> provideOrionAssetV2DocumentMapper(@NotNull OrionV2AssetDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }
}
