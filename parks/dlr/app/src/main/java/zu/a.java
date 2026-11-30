package zu;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocumentChangeListener;
import com.disney.wdpro.ma.assets.adapter.MADefaultAssetDocumentToAssetTypeMapper;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultPeptasiaIconSize;
import com.disney.wdpro.ma.assets.adapter.di.MADefaultUrlImagePlaceholder;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\b\u0001\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\b\b\u0001\u0010\u0019\u001a\u00020\t2\b\b\u0001\u0010\u001a\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001bH\u0007¢\u0006\u0004\b \u0010!J#\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\"H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lzu/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "c", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;", "Lyr/l;", "documentChangeListener", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "f", "(Lcom/disney/wdpro/ma/assets/adapter/MAAssetDocumentChangeListener;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/common/base/p;", "", "placeholderImage", "", "defaultPeptasiaIconSize", "defaultVideoLoopMode", "deviceDpi", "Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "a", "(Lcom/disney/wdpro/analytics/o;Lcom/google/common/base/p;Lcom/google/common/base/p;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;Ljava/lang/String;)Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "e", "(Lcom/disney/wdpro/ma/assets/adapter/MADefaultAssetDocumentToAssetTypeMapper;)Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lzq/a;", "g", "(Lzq/a;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeListener;", "Lyq/c;", "d", "()Lyq/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final MADefaultAssetDocumentToAssetTypeMapper<yr.l> a(@NotNull com.disney.wdpro.analytics.o crashHelper, @MADefaultUrlImagePlaceholder @NotNull com.google.common.base.p<Integer> placeholderImage, @MADefaultPeptasiaIconSize @NotNull com.google.common.base.p<Float> defaultPeptasiaIconSize, @NotNull MAAssetType.MAVideoLoopMode defaultVideoLoopMode, @NotNull String deviceDpi) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(placeholderImage, "placeholderImage");
        Intrinsics.checkNotNullParameter(defaultPeptasiaIconSize, "defaultPeptasiaIconSize");
        Intrinsics.checkNotNullParameter(defaultVideoLoopMode, "defaultVideoLoopMode");
        Intrinsics.checkNotNullParameter(deviceDpi, "deviceDpi");
        return new uq.a(crashHelper, placeholderImage.d() ? (Integer) placeholderImage.c() : null, defaultPeptasiaIconSize.d() ? (Float) defaultPeptasiaIconSize.c() : null, defaultVideoLoopMode, deviceDpi);
    }

    @Singleton
    @NotNull
    public final MAAssetType.MAVideoLoopMode b() {
        return MAAssetType.MAVideoLoopMode.ONCE;
    }

    @Singleton
    @NotNull
    public final String c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return ResourcesExtensionsKt.getDeviceDpi(resources);
    }

    @Singleton
    @NotNull
    public final yq.c d() {
        return new yq.c();
    }

    @Singleton
    @NotNull
    public final MAAssetCache<yr.l> e(@NotNull MADefaultAssetDocumentToAssetTypeMapper<yr.l> assetTypeMapper) {
        Intrinsics.checkNotNullParameter(assetTypeMapper, "assetTypeMapper");
        return new MAAssetCache<>(assetTypeMapper);
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeListener<yr.l> f(@NotNull MAAssetDocumentChangeListener<yr.l> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicDataChangeListener<yr.l> g(@NotNull zq.a<yr.l> documentChangeListener) {
        Intrinsics.checkNotNullParameter(documentChangeListener, "documentChangeListener");
        return documentChangeListener;
    }
}
