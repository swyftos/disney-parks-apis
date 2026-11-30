package com.disney.wdpro.mmdp.learnmore.di;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.adapter.BulletPointItemDA;
import com.disney.wdpro.mmdp.common.adapter.DisclaimerTextDA;
import com.disney.wdpro.mmdp.common.adapter.SpacerDA;
import com.disney.wdpro.mmdp.common.adapter.TitleDelegateAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.Size;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.adapter.FeatureListDA;
import com.disney.wdpro.mmdp.learnmore.MmdpLearnMoreFragment;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010$\u001a\n !*\u0004\u0018\u00010 0 H\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010(\u001a\u00020%H\u0001¢\u0006\u0004\b&\u0010'J\u0017\u0010.\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-J\u000f\u00102\u001a\u00020/H\u0001¢\u0006\u0004\b0\u00101J\u000f\u00106\u001a\u000203H\u0001¢\u0006\u0004\b4\u00105J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/mmdp/learnmore/di/MmdpLearnMoreModule;", "", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment;", "fragment", "<init>", "(Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment;)V", "Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;", "delegate", "Lcom/disney/wdpro/commons/adapter/c;", "provideTitleDelegateAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/TitleDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "provideTitleDelegateAdapter", "Lcom/disney/wdpro/mmdp/common/adapter/BulletPointItemDA;", "bulletPointItemDA", "provideBulletPointsItemDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/BulletPointItemDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideBulletPointsItemDA", "Lcom/disney/wdpro/mmdp/landing/adapter/FeatureListDA;", "featureListDA", "provideLandingFeatureInfoDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/landing/adapter/FeatureListDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideLandingFeatureInfoDA", "Lcom/disney/wdpro/mmdp/common/adapter/SpacerDA;", "spacerDAMmdp", "provideLearnMoreSpacer$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/SpacerDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideLearnMoreSpacer", "Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;", "disclaimerTextDA", "provideDisclaimerTextDA$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/adapter/DisclaimerTextDA;)Lcom/disney/wdpro/commons/adapter/c;", "provideDisclaimerTextDA", "", "kotlin.jvm.PlatformType", "provideLearnMoreCallingClass$mmdp_lib_release", "()Ljava/lang/String;", "provideLearnMoreCallingClass", "", "provideFeatureListTextColor$mmdp_lib_release", "()I", "provideFeatureListTextColor", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/mmdp/common/model/Size;", "provideSpacerWidthAndHeight$mmdp_lib_release", "(Landroid/content/Context;)Lcom/disney/wdpro/mmdp/common/model/Size;", "provideSpacerWidthAndHeight", "Landroidx/fragment/app/r;", "provideBannerParentActivity$mmdp_lib_release", "()Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$mmdp_lib_release", "()Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "dataSource", "Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "provideBannerCopyDataSource$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;)Lcom/disney/wdpro/ma/support/banner/datasource/BannerMessagesDataSource;", "provideBannerCopyDataSource", "Lcom/disney/wdpro/mmdp/learnmore/MmdpLearnMoreFragment;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLearnMoreModule {

    @NotNull
    public static final String ADAPTER_MAP = "LEARN_MORE_ADAPTER_MAP";

    @NotNull
    public static final String LEARN_MORE_CALLING_CLASS = "LEARN_MORE_CALLING_CLASS";

    @NotNull
    public static final String LEARN_MORE_SPACER_SIZE = "LEARN_MORE_SPACER_SIZE";

    @NotNull
    public static final String TEMPORAL_FEATURE_LIST_TEXT_COLOR = "TEMPORAL_FEATURE_LIST_TEXT_COLOR";

    @NotNull
    private final MmdpLearnMoreFragment fragment;

    public MmdpLearnMoreModule(@NotNull MmdpLearnMoreFragment mmdpLearnMoreFragment) {
        Intrinsics.checkNotNullParameter(mmdpLearnMoreFragment, "fragment");
        this.fragment = mmdpLearnMoreFragment;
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

    @Named(ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideBulletPointsItemDA$mmdp_lib_release(@NotNull BulletPointItemDA bulletPointItemDA) {
        Intrinsics.checkNotNullParameter(bulletPointItemDA, "bulletPointItemDA");
        return bulletPointItemDA;
    }

    @Named(ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideDisclaimerTextDA$mmdp_lib_release(@NotNull DisclaimerTextDA disclaimerTextDA) {
        Intrinsics.checkNotNullParameter(disclaimerTextDA, "disclaimerTextDA");
        return disclaimerTextDA;
    }

    @Named("TEMPORAL_FEATURE_LIST_TEXT_COLOR")
    public final int provideFeatureListTextColor$mmdp_lib_release() {
        return -16777216;
    }

    @Named(ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLandingFeatureInfoDA$mmdp_lib_release(@NotNull FeatureListDA featureListDA) {
        Intrinsics.checkNotNullParameter(featureListDA, "featureListDA");
        return featureListDA;
    }

    @Named(LEARN_MORE_CALLING_CLASS)
    public final String provideLearnMoreCallingClass$mmdp_lib_release() {
        return MmdpLearnMoreFragment.class.getSimpleName();
    }

    @Named(ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLearnMoreSpacer$mmdp_lib_release(@NotNull SpacerDA spacerDAMmdp) {
        Intrinsics.checkNotNullParameter(spacerDAMmdp, "spacerDAMmdp");
        return spacerDAMmdp;
    }

    @Named(LEARN_MORE_SPACER_SIZE)
    @NotNull
    public final Size provideSpacerWidthAndHeight$mmdp_lib_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Size(-1, context.getResources().getDimensionPixelSize(R.dimen.mmdp_learn_more_spacer_size));
    }

    @Named(ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideTitleDelegateAdapter$mmdp_lib_release(@NotNull TitleDelegateAdapter delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate;
    }
}
