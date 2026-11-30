package com.disney.wdpro.mmdp.allset.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.mmdp.allset.MmdpAllSetFragment;
import com.disney.wdpro.mmdp.allset.adapter.AllSetAdapter;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000e\u001a\u00020\u000b2!\b\u0001\u0010\n\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b¢\u0006\u0002\b\t0\u0006H\u0001¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\"\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010&\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010*\u001a\u00020'H\u0001¢\u0006\u0004\b(\u0010)J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/mmdp/allset/di/MmdpAllSetFragmentModule;", "", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/mmdp/allset/MmdpAllSetFragment;)V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/mmdp/allset/adapter/AllSetAdapter;", "providesAdapter$mmdp_lib_release", "(Ljava/util/Map;)Lcom/disney/wdpro/mmdp/allset/adapter/AllSetAdapter;", "providesAdapter", "Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;", "mmdpTitleDelegateAdapter", "provideAllSetTitleDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideAllSetTitleDA", "Lcom/disney/wdpro/mmdp/common/adapter/BulletPointItemDA;", "bulletPointItemDA", "provideBulletPointsItemDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/BulletPointItemDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideBulletPointsItemDA", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA;", "ctaDA", "provideCtaDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideCtaDA", "", "kotlin.jvm.PlatformType", "provideAllSetCallingClass$mmdp_lib_release", "()Ljava/lang/String;", "provideAllSetCallingClass", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$mmdp_lib_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "dataSource", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "provideBannerCopyDataSource$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;)Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "provideBannerCopyDataSource", "Lcom/disney/wdpro/mmdp/allset/MmdpAllSetFragment;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpAllSetFragmentModule {

    @NotNull
    public static final String ALL_SET_CALLING_CLASS = "ALL_SET_CALLING_CLASS";

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "ALLSET_FRAGMENT_ADAPTER_MAP";

    @NotNull
    private final MmdpAllSetFragment fragment;

    public MmdpAllSetFragmentModule(@NotNull MmdpAllSetFragment mmdpAllSetFragment) {
        Intrinsics.checkNotNullParameter(mmdpAllSetFragment, "fragment");
        this.fragment = mmdpAllSetFragment;
    }

    @Named(ALL_SET_CALLING_CLASS)
    public final String provideAllSetCallingClass$mmdp_lib_release() {
        return MmdpAllSetFragment.class.getSimpleName();
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideAllSetTitleDA$mmdp_lib_release(@NotNull TitleDelegateAdapter mmdpTitleDelegateAdapter) {
        Intrinsics.checkNotNullParameter(mmdpTitleDelegateAdapter, "mmdpTitleDelegateAdapter");
        return mmdpTitleDelegateAdapter;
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

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideBulletPointsItemDA$mmdp_lib_release(@NotNull BulletPointItemDA bulletPointItemDA) {
        Intrinsics.checkNotNullParameter(bulletPointItemDA, "bulletPointItemDA");
        return bulletPointItemDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCtaDA$mmdp_lib_release(@NotNull MmdpCtaDA ctaDA) {
        Intrinsics.checkNotNullParameter(ctaDA, "ctaDA");
        return ctaDA;
    }

    @NotNull
    public final AllSetAdapter providesAdapter$mmdp_lib_release(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new AllSetAdapter(map);
    }
}
