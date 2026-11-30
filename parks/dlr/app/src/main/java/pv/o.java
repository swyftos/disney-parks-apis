package pv;

import android.content.Context;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.coroutines.MAKotlinCoroutinesDispatchers;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.support.util.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&¨\u0006("}, d2 = {"Lpv/o;", "", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "b", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "f", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "", "c", "()I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "e", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "defaultRenderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "a", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;)Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Landroid/content/Context;", "context", "dimensionTransformer", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "g", "(Landroid/content/Context;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$d;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "d", "()Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "Companion", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o {
    private static final int THEMES_DISPLAY_COLUMN_COUNT = 3;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final androidx.lifecycle.u lifecycle;
    public static final int $stable = 8;

    public o(@NotNull androidx.appcompat.app.d dVar, @NotNull androidx.lifecycle.u uVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    @NotNull
    public final MAAssetTypeRendererFactory a(@NotNull MADefaultAssetTypeRendererFactory defaultRenderersFactory) {
        Intrinsics.checkNotNullParameter(defaultRenderersFactory, "defaultRenderersFactory");
        return defaultRenderersFactory;
    }

    @NotNull
    public final MABannerFactory b() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @DefaultPeptasiaIconColor
    public final int c() {
        return gu.h.hyperion_color_blue_900;
    }

    @NotNull
    public final MADispatchers d() {
        return new MAKotlinCoroutinesDispatchers();
    }

    @MAAssetViewImageRendererLoader
    @NotNull
    public final MAImageLoader e(@NotNull MADefaultImageLoader defaultLoader) {
        Intrinsics.checkNotNullParameter(defaultLoader, "defaultLoader");
        return defaultLoader;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> f() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration g(@NotNull Context context, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        int iM = e0.m(context);
        int px2 = ((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, new MADimensionSpec.MADimensionInDp(16.0f))).getPx();
        return new HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration(3, (((iM - px2) - ((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, new MADimensionSpec.MADimensionInDp(16.0f))).getPx()) - (((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, new MADimensionSpec.MADimensionInDp(16.0f))).getPx() * 2)) / 3);
    }
}
