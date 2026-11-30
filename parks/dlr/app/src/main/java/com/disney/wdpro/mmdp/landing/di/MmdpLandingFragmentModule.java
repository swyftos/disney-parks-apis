package com.disney.wdpro.mmdp.landing.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.lottie.MmdpLottieOwnerLifecycle;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.task.MmdpEasterEggLottieAssetWarmerTask;
import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.LandingNavigator;
import com.disney.wdpro.mmdp.landing.LandingNavigatorImpl;
import com.disney.wdpro.mmdp.landing.adapter.FeatureListDA;
import com.disney.wdpro.mmdp.landing.ui.MmdpLandingFragment;
import java.util.Map;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112!\b\u0001\u0010\u0010\u001a\u001b\u0012\u0004\u0012\u00020\r\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e¢\u0006\u0002\b\u000f0\fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010$\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010'\u001a\u00020\rH\u0001¢\u0006\u0004\b%\u0010&J\u000f\u0010+\u001a\u00020(H\u0001¢\u0006\u0004\b)\u0010*J\u000f\u0010/\u001a\u00020,H\u0001¢\u0006\u0004\b-\u0010.J\u000f\u00101\u001a\u00020,H\u0001¢\u0006\u0004\b0\u0010.J\u001d\u00108\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00103\u001a\u000202H\u0001¢\u0006\u0004\b6\u00107J\u0017\u0010>\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0001¢\u0006\u0004\b<\u0010=J\u0017\u0010D\u001a\u00020A2\u0006\u0010@\u001a\u00020?H\u0001¢\u0006\u0004\bB\u0010CJ\u000f\u0010H\u001a\u00020EH\u0001¢\u0006\u0004\bF\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010I¨\u0006K"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/di/MmdpLandingFragmentModule;", "", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment;)V", "Lcom/disney/wdpro/mmdp/landing/LandingNavigatorImpl;", "impl", "Lcom/disney/wdpro/mmdp/landing/LandingNavigator;", "provideLandingNavigator$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/landing/LandingNavigatorImpl;)Lcom/disney/wdpro/mmdp/landing/LandingNavigator;", "provideLandingNavigator", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "providesAdapter$mmdp_lib_release", "(Ljava/util/Map;)Lcom/disney/wdpro/commons/adapter/e;", "providesAdapter", "Lcom/disney/wdpro/mmdp/landing/adapter/FeatureListDA;", "featureListDA", "provideLandingFeatureInfoDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/landing/adapter/FeatureListDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideLandingFeatureInfoDA", "Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;", "disclaimerTextDA", "provideDisclaimerTextDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideDisclaimerTextDA", "Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA;", "ctaDA", "provideCtaDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/MmdpCtaDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideCtaDA", "provideFeatureListTextColor$mmdp_lib_release", "()I", "provideFeatureListTextColor", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$mmdp_lib_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "provideLottieLifecycleOwner$mmdp_lib_release", "provideLottieLifecycleOwner", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "dataSource", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "provideBannerCopyDataSource$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;)Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "provideBannerCopyDataSource", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/task/MmdpEasterEggLottieAssetWarmerTask;", "easterEggLottieAssetWarmerTask", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer$LottieAssetWarmerTask;", "provideEasterEggLottieAssetWarmer$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/task/MmdpEasterEggLottieAssetWarmerTask;)Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer$LottieAssetWarmerTask;", "provideEasterEggLottieAssetWarmer", "Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "deviceNfcCharacteristics", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;)Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase", "", "provideAnalyticsCallingClass$mmdp_lib_release", "()Ljava/lang/String;", "provideAnalyticsCallingClass", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingFragment;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLandingFragmentModule {

    @NotNull
    public static final String ADAPTER = "LANDING_FRAGMENT_FEATURE_ADAPTER";

    @NotNull
    public static final String CALLING_CLASS = "LANDING_FRAGMENT_CALLING_CLASS";

    @NotNull
    private static final String DELEGATE_ADAPTER_MAP = "LANDING_FRAGMENT_FEATURE_ADAPTER_MAP";

    @NotNull
    public static final String TEMPORAL_FEATURE_LIST_TEXT_COLOR = "TEMPORAL_FEATURE_LIST_TEXT_COLOR";

    @NotNull
    private final MmdpLandingFragment fragment;

    public MmdpLandingFragmentModule(@NotNull MmdpLandingFragment mmdpLandingFragment) {
        Intrinsics.checkNotNullParameter(mmdpLandingFragment, "fragment");
        this.fragment = mmdpLandingFragment;
    }

    @Named(CALLING_CLASS)
    @NotNull
    public final String provideAnalyticsCallingClass$mmdp_lib_release() {
        String simpleName = MmdpLandingFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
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
    public final c<?, ?> provideCtaDA$mmdp_lib_release(@NotNull MmdpCtaDA ctaDA) {
        Intrinsics.checkNotNullParameter(ctaDA, "ctaDA");
        return ctaDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDisclaimerTextDA$mmdp_lib_release(@NotNull DisclaimerTextDA disclaimerTextDA) {
        Intrinsics.checkNotNullParameter(disclaimerTextDA, "disclaimerTextDA");
        return disclaimerTextDA;
    }

    @NotNull
    public final MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask provideEasterEggLottieAssetWarmer$mmdp_lib_release(@NotNull MmdpEasterEggLottieAssetWarmerTask easterEggLottieAssetWarmerTask) {
        Intrinsics.checkNotNullParameter(easterEggLottieAssetWarmerTask, "easterEggLottieAssetWarmerTask");
        return easterEggLottieAssetWarmerTask;
    }

    @Named("TEMPORAL_FEATURE_LIST_TEXT_COLOR")
    public final int provideFeatureListTextColor$mmdp_lib_release() {
        return -1;
    }

    @NotNull
    public final MmdpGetNfcStateUseCase provideGetNfcStateUseCase$mmdp_lib_release(@NotNull MmdpDeviceNfcCharacteristics deviceNfcCharacteristics) {
        Intrinsics.checkNotNullParameter(deviceNfcCharacteristics, "deviceNfcCharacteristics");
        return new MmdpGetNfcStateUseCase(deviceNfcCharacteristics);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLandingFeatureInfoDA$mmdp_lib_release(@NotNull FeatureListDA featureListDA) {
        Intrinsics.checkNotNullParameter(featureListDA, "featureListDA");
        return featureListDA;
    }

    @NotNull
    public final LandingNavigator provideLandingNavigator$mmdp_lib_release(@NotNull LandingNavigatorImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @MmdpLottieOwnerLifecycle
    @NotNull
    public final u provideLottieLifecycleOwner$mmdp_lib_release() {
        u lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Named(ADAPTER)
    @NotNull
    public final e<g> providesAdapter$mmdp_lib_release(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new e<>(map);
    }
}
