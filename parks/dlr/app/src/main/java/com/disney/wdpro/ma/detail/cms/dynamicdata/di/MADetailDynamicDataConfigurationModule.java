package com.disney.wdpro.ma.detail.cms.dynamicdata.di;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCouchbaseChannel;
import com.disney.wdpro.ma.detail.cms.dynamicdata.common.MAAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\r\u0010\t\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\nJ'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00100\u000fH\u0001¢\u0006\u0002\b\u0011J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\b\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0007¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/di/MADetailDynamicDataConfigurationModule;", "", "<init>", "()V", "provideCMSDocumentId", "", "channel", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCouchbaseChannel;", "provideCMSDocumentId$ma_detail_cms_release", "provideCMSDocumentIdSlug", "provideCMSDocumentIdSlug$ma_detail_cms_release", "provideConfigDynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "listeners", "", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "provideConfigDynamicDataChangeNotifier$ma_detail_cms_release", "provideDeviceDpi", "context", "Landroid/content/Context;", "provideDeviceDpi$ma_detail_cms_release", "provideMAAssetCacheDocumentRefreshListener", "documentChangeListener", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;", "provideDefaultLoopMode", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "provideOrionAssetDocumentMapper", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "assetTypeMapper", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/common/MAAssetDocumentToAssetTypeMapper;", "provideMAAssetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailDynamicDataConfigurationModule {
    @MADetailCMSDocumentId
    @MADetailDynamicDataScope
    @NotNull
    public final String provideCMSDocumentId$ma_detail_cms_release(@NotNull MADetailCouchbaseChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel.getCompleteName() + ".detail-android";
    }

    @MADetailCMSDocumentIdSlug
    @MADetailDynamicDataScope
    @NotNull
    public final String provideCMSDocumentIdSlug$ma_detail_cms_release() {
        return "detail-android";
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument> provideConfigDynamicDataChangeNotifier$ma_detail_cms_release(@NotNull final Set<MagicAccessDynamicDataChangeListener<MADetailCMSDocument>> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        return new MagicAccessDynamicDataChangeNotifier<MADetailCMSDocument>(listeners) { // from class: com.disney.wdpro.ma.detail.cms.dynamicdata.di.MADetailDynamicDataConfigurationModule$provideConfigDynamicDataChangeNotifier$1
        };
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MAAssetType.MAVideoLoopMode provideDefaultLoopMode() {
        return MAAssetType.MAVideoLoopMode.ONCE;
    }

    @MADetailDynamicDataScope
    @NotNull
    public final String provideDeviceDpi$ma_detail_cms_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return ResourcesExtensionsKt.getDeviceDpi(resources);
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MAAssetCache<MADetailCMSDocument> provideMAAssetCache(@NotNull MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MagicAccessDynamicDataChangeListener<MADetailCMSDocument> provideMAAssetCacheDocumentRefreshListener(@NotNull MAAssetDocumentChangeListener<MADetailCMSDocument> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @MADetailDynamicDataScope
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<MADetailCMSDocument> provideOrionAssetDocumentMapper(@NotNull MAAssetDocumentToAssetTypeMapper assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return assetTypeMapper;
    }
}
