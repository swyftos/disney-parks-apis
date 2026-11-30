package com.disney.wdpro.mmdp.manage.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.mmdp.common.adapter.DividerDelegateAdapter;
import com.disney.wdpro.mmdp.common.adapter.MmdpHyperionDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.manage.MmdpManagePassesFragment;
import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import com.disney.wdpro.mmdp.manage.adapter.ManagePassesLearnMoreDelegateAdapter;
import com.disney.wdpro.mmdp.manage.adapter.MmdpYourPassesSectionHeaderAdapter;
import com.disney.wdpro.mmdp.manage.adapter.NoPassesDelegateAdapter;
import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactory;
import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactoryImpl;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesAligatorNavigationHelper;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesNavigationHelper;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006H\u0001¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010&\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010.\u001a\u00020+H\u0001¢\u0006\u0004\b,\u0010-J\u001d\u00105\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b3\u00104J\u0017\u0010;\u001a\u0002082\u0006\u00107\u001a\u000206H\u0001¢\u0006\u0004\b9\u0010:J\u0017\u0010A\u001a\u00020>2\u0006\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b?\u0010@J\u0017\u0010G\u001a\u00020D2\u0006\u0010C\u001a\u00020BH\u0001¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/di/MmdpManagePassesModule;", "", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "", "kotlin.jvm.PlatformType", "provideManagePassesCallingClass$mmdp_lib_release", "()Ljava/lang/String;", "provideManagePassesCallingClass", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter;", "impl", "Lcom/disney/wdpro/commons/adapter/c;", "provideGuestDigitalPass$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideGuestDigitalPass", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter;", "provideLearnMoreDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideLearnMoreDelegateAdapter", "Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter;", "provideGenericDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/adapter/NoPassesDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideGenericDelegateAdapter", "Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter;", "provideDividerDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/DividerDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideDividerDelegateAdapter", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter;", "hyperionDelegateAdapter", "provideHyperionButtonDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpHyperionDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideHyperionButtonDelegateAdapter", "Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter;", "yourPassesSectionHeaderAdapter", "provideYourPassesSectionHeader$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/adapter/MmdpYourPassesSectionHeaderAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideYourPassesSectionHeader", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$mmdp_lib_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "dataSource", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "provideBannerCopyDataSource$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;)Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "provideBannerCopyDataSource", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "defaultImageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "provideImageLoader", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactoryImpl;", "factory", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;", "provideManagePassesViewFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactoryImpl;)Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;", "provideManagePassesViewFactory", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesAligatorNavigationHelper;", "aligatorNavigationHelper", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;", "provideManagePassesNavigation$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesAligatorNavigationHelper;)Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;", "provideManagePassesNavigation", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePassesModule {

    @NotNull
    public static final String MANAGE_PASSES_CALLING_CLASS = "MANAGE_PASSES_CALLING_CLASS";

    @NotNull
    public static final String MANAGE_PASSES_DELEGATE_MAP = "MANAGE_PASSES_DELEGATE_MAP";

    @NotNull
    private final Fragment fragment;

    public MmdpManagePassesModule(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @NotNull
    public final Fragment getFragment() {
        return this.fragment;
    }

    @NotNull
    public final BannerMessagesDataSource<MmdpUiErrors> provideBannerCopyDataSource$mmdp_lib_release(@NotNull MmdpErrorBannerMessagesDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        return dataSource;
    }

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$mmdp_lib_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$mmdp_lib_release() {
        r activity = this.fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideDividerDelegateAdapter$mmdp_lib_release(@NotNull DividerDelegateAdapter impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideGenericDelegateAdapter$mmdp_lib_release(@NotNull NoPassesDelegateAdapter impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideGuestDigitalPass$mmdp_lib_release(@NotNull GuestDigitalPassDelegateAdapter impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideHyperionButtonDelegateAdapter$mmdp_lib_release(@NotNull MmdpHyperionDelegateAdapter hyperionDelegateAdapter) {
        Intrinsics.checkNotNullParameter(hyperionDelegateAdapter, "hyperionDelegateAdapter");
        return hyperionDelegateAdapter;
    }

    @NotNull
    public final MAImageLoader provideImageLoader$mmdp_lib_release(@NotNull MADefaultImageLoader defaultImageLoader) {
        Intrinsics.checkNotNullParameter(defaultImageLoader, "defaultImageLoader");
        return defaultImageLoader;
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideLearnMoreDelegateAdapter$mmdp_lib_release(@NotNull ManagePassesLearnMoreDelegateAdapter impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Named(MANAGE_PASSES_CALLING_CLASS)
    public final String provideManagePassesCallingClass$mmdp_lib_release() {
        return MmdpManagePassesFragment.class.getSimpleName();
    }

    @NotNull
    public final MmdpManagePassesNavigationHelper provideManagePassesNavigation$mmdp_lib_release(@NotNull MmdpManagePassesAligatorNavigationHelper aligatorNavigationHelper) {
        Intrinsics.checkNotNullParameter(aligatorNavigationHelper, "aligatorNavigationHelper");
        return aligatorNavigationHelper;
    }

    @NotNull
    public final MmdpManagePassesViewFactory provideManagePassesViewFactory$mmdp_lib_release(@NotNull MmdpManagePassesViewFactoryImpl factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return factory;
    }

    @Named(MANAGE_PASSES_DELEGATE_MAP)
    @NotNull
    public final c<?, ?> provideYourPassesSectionHeader$mmdp_lib_release(@NotNull MmdpYourPassesSectionHeaderAdapter yourPassesSectionHeaderAdapter) {
        Intrinsics.checkNotNullParameter(yourPassesSectionHeaderAdapter, "yourPassesSectionHeaderAdapter");
        return yourPassesSectionHeaderAdapter;
    }
}
