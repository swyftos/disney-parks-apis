package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.cancel.MACancelPartyFragment;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MACancelPartyScreenFactory;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MAChoosePartyScreenFactory;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager.MACancelPartyManager;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.choose_party.sorting.MAGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.peptasia.di.DefaultPeptasiaIconColor;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010!\u001a\u00020\u001eH\u0001¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010%\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0006H\u0001¢\u0006\u0004\b'\u0010\nJ\u0017\u0010.\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/di/MACancelPartyModule;", "", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment;)V", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideMAImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Landroid/content/Context;", "context", "", "provideDefaultColorForPepatsiaIcons$ma_detail_ui_release", "(Landroid/content/Context;)I", "provideDefaultColorForPepatsiaIcons", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "stickyTitleViewTypeFactory", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuestUiModel;", "provideCancelScreenFactory", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;)Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/factory/MAChoosePartyScreenFactory;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;", "provideCancelPartyManager", "(Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;)Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/manager/MACancelPartyManager;", "provideCancelPartySortingProvider", "()Lcom/disney/wdpro/ma/support/choose_party/sorting/MAGuestPriorityMapSortingProvider;", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_detail_ui_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_detail_ui_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "defaultLoader", "provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release", "provideMAImageTypeRendererWithImageLoader", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "defaultRenderersFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "provideAssetTypeRendererFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;)Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "provideAssetTypeRendererFactory", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MACancelPartyModule {

    @NotNull
    private final MACancelPartyFragment fragment;

    public MACancelPartyModule(@NotNull MACancelPartyFragment mACancelPartyFragment) {
        Intrinsics.checkNotNullParameter(mACancelPartyFragment, "fragment");
        this.fragment = mACancelPartyFragment;
    }

    @NotNull
    public final MAAssetTypeRendererFactory provideAssetTypeRendererFactory$ma_detail_ui_release(@NotNull MADefaultAssetTypeRendererFactory defaultRenderersFactory) {
        Intrinsics.checkNotNullParameter(defaultRenderersFactory, "defaultRenderersFactory");
        return defaultRenderersFactory;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_detail_ui_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_detail_ui_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @NotNull
    public final MACancelPartyManager provideCancelPartyManager(@NotNull MAGuestPriorityMapSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return new MACancelPartyManager(sortingProvider);
    }

    @NotNull
    public final MAGuestPriorityMapSortingProvider provideCancelPartySortingProvider() {
        return new MADefaultGuestPriorityMapSortingProvider();
    }

    @NotNull
    public final MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> provideCancelScreenFactory(@NotNull MAStickySectionTitleViewTypeFactory stickyTitleViewTypeFactory) {
        Intrinsics.checkNotNullParameter(stickyTitleViewTypeFactory, "stickyTitleViewTypeFactory");
        return new MACancelPartyScreenFactory(stickyTitleViewTypeFactory);
    }

    @DefaultPeptasiaIconColor
    public final int provideDefaultColorForPepatsiaIcons$ma_detail_ui_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getColor(R.color.disney_blue, context.getTheme());
    }

    @NotNull
    public final MAImageLoader provideMAImageLoader(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @MAAssetViewImageRendererLoader
    @NotNull
    public final MAImageLoader provideMAImageTypeRendererWithImageLoader$ma_detail_ui_release(@NotNull MADefaultImageLoader defaultLoader) {
        Intrinsics.checkNotNullParameter(defaultLoader, "defaultLoader");
        return defaultLoader;
    }
}
