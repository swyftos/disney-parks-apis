package ey;

import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, d2 = {"Ley/e;", "", "Landroidx/fragment/app/r;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Landroidx/fragment/app/r;Landroidx/lifecycle/u;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "c", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "e", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "", "d", "()I", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "h", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "defaultRenderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "a", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;)Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lfy/b;", "diffUtilItemFactory", "Lfy/a;", "f", "(Lfy/b;)Lfy/a;", "Lay/b;", "g", "()Lay/b;", "", "b", "()Ljava/lang/String;", "Landroidx/fragment/app/r;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 8;

    @NotNull
    private final r activity;

    @NotNull
    private final u lifecycle;

    public e(@NotNull r rVar, @NotNull u uVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.activity = rVar;
        this.lifecycle = uVar;
    }

    @NotNull
    public final MAAssetTypeRendererFactory a(@NotNull MADefaultAssetTypeRendererFactory defaultRenderersFactory) {
        Intrinsics.checkNotNullParameter(defaultRenderersFactory, "defaultRenderersFactory");
        return defaultRenderersFactory;
    }

    @MACallingClass
    @NotNull
    public final String b() {
        return HawkeyeScanTabFragment.class.getSimpleName();
    }

    @NotNull
    public final MABannerFactory c() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @DefaultPeptasiaIconColor
    public final int d() {
        return gu.h.hyperion_color_blue_900;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> e() {
        return new MADimensionToPixelTransformer();
    }

    @NotNull
    public final fy.a f(@NotNull fy.b diffUtilItemFactory) {
        Intrinsics.checkNotNullParameter(diffUtilItemFactory, "diffUtilItemFactory");
        return diffUtilItemFactory;
    }

    @NotNull
    public final ay.b g() {
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = daggerOptionalFoundationStackActivity instanceof DaggerOptionalFoundationStackActivity ? daggerOptionalFoundationStackActivity : null;
        if (daggerOptionalFoundationStackActivity2 != null) {
            return new ay.d(daggerOptionalFoundationStackActivity2);
        }
        com.disney.wdpro.support.activities.f fVar = this.activity;
        Intrinsics.checkNotNull(fVar, "null cannot be cast to non-null type com.disney.wdpro.support.activities.FoundationStackActivity");
        return new ay.c(fVar);
    }

    @MAAssetViewImageRendererLoader
    @NotNull
    public final MAImageLoader h(@NotNull MADefaultImageLoader defaultLoader) {
        Intrinsics.checkNotNullParameter(defaultLoader, "defaultLoader");
        return defaultLoader;
    }
}
