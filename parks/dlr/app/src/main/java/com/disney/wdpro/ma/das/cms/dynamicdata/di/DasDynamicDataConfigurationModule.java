package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper.DasAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.google.common.base.p;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\bH\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/di/DasDynamicDataConfigurationModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "listeners", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "provideCmsDynamicDataChangeNotifier$ma_das_cms_release", "(Ljava/util/Set;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "provideCmsDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", "provideConfigDynamicDataChangeNotifier$ma_das_cms_release", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "provideConfigDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "provideDetailMainDynamicDataChangeNotifier$ma_das_cms_release", "provideDetailMainDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;", "documentChangeListener", "provideMAAssetCacheDocumentRefreshListener", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "provideAssetDocumentMapper", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "provideMAAssetCache", "(Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;)Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDynamicDataConfigurationModule {
    @Singleton
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> provideAssetDocumentMapper(@NotNull Context context, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        p pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        p pVarA2 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        MAAssetType.MAVideoLoopMode mAVideoLoopMode = MAAssetType.MAVideoLoopMode.ONCE;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new DasAssetDocumentToAssetTypeMapper(crashHelper, pVarA, pVarA2, mAVideoLoopMode, ResourcesExtensionsKt.getDeviceDpi(resources));
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<DasCMSDocument> provideCmsDynamicDataChangeNotifier$ma_das_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<DasCMSDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<DasCMSDocument>(listeners) { // from class: com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDynamicDataConfigurationModule$provideCmsDynamicDataChangeNotifier$1
        };
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> provideConfigDynamicDataChangeNotifier$ma_das_cms_release() {
        final Set setEmptySet = SetsKt.emptySet();
        return new MagicAccessDynamicDataChangeNotifier<FdsConfigDocument>(setEmptySet) { // from class: com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDynamicDataConfigurationModule$provideConfigDynamicDataChangeNotifier$1
        };
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> provideDetailMainDynamicDataChangeNotifier$ma_das_cms_release() {
        final Set setEmptySet = SetsKt.emptySet();
        return new MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument>(setEmptySet) { // from class: com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDynamicDataConfigurationModule$provideDetailMainDynamicDataChangeNotifier$1
        };
    }

    @Singleton
    @NotNull
    public final MAAssetCache<DasCMSDocument> provideMAAssetCache(@NotNull MADefaultAssetDocumentToAssetTypeMapper<DasCMSDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeListener<DasCMSDocument> provideMAAssetCacheDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<DasCMSDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }
}
