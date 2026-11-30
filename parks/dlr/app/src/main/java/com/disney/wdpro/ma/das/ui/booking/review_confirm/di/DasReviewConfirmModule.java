package com.disney.wdpro.ma.das.ui.booking.review_confirm.di;

import android.content.ActivityNotFoundException;
import androidx.fragment.app.r;
import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.party_selection.di.MANavigationClass;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.DasReviewConfirmFragment;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.model.DasJamGuestModelToReviewSelectionGuestModelTransformer;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.di.BannerOwnerLifecycle;
import com.disney.wdpro.ma.support.banner.di.BannerParentActivity;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.google.common.base.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010%\u001a(\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001ej\u0002`!0\u001bj\u0002`\"2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010)\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/di/DasReviewConfirmModule;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;", "fragment", "Landroidx/fragment/app/r;", "provideBannerParentActivity$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;)Landroidx/fragment/app/r;", "provideBannerParentActivity", "Landroidx/lifecycle/u;", "provideBannerLifecycleOwner$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;)Landroidx/lifecycle/u;", "provideBannerLifecycleOwner", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;", "provideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_release", "()Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/model/DasJamGuestModelToReviewSelectionGuestModelTransformer;", "provideDasJamGuestModelToReviewSelectionGuestModelTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "provideDimensionTransformer$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;)Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "provideDimensionTransformer", "Ljava/lang/Class;", "provideNavigationClass$ma_das_ui_release", "()Ljava/lang/Class;", "provideNavigationClass", "Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "Lcom/disney/wdpro/ma/support/navigation/MAGraphAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasScreenActionModifier;", "Lcom/disney/wdpro/ma/support/navigation/MANavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenType;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationFlow;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasGraphActionController;", "provideScreenActionController$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;)Lcom/disney/wdpro/ma/support/navigation/MAGraphActionController;", "provideScreenActionController", "", "provideCallingClass$ma_das_ui_release", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/DasReviewConfirmFragment;)Ljava/lang/String;", "provideCallingClass", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasReviewConfirmModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewConfirmModule.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/di/DasReviewConfirmModule\n+ 2 MAFragmentExtensions.kt\ncom/disney/wdpro/ma/view_commons/extensions/MAFragmentExtensionsKt\n*L\n1#1,59:1\n12#2,3:60\n*S KotlinDebug\n*F\n+ 1 DasReviewConfirmModule.kt\ncom/disney/wdpro/ma/das/ui/booking/review_confirm/di/DasReviewConfirmModule\n*L\n52#1:60,3\n*E\n"})
public final class DasReviewConfirmModule {
    public static final int $stable = 0;

    @BannerOwnerLifecycle
    @NotNull
    public final u provideBannerLifecycleOwner$ma_das_ui_release(@NotNull DasReviewConfirmFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        u lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @BannerParentActivity
    @NotNull
    public final r provideBannerParentActivity$ma_das_ui_release(@NotNull DasReviewConfirmFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        r activity = fragment.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new ActivityNotFoundException();
    }

    @MACallingClass
    @NotNull
    public final String provideCallingClass$ma_das_ui_release(@NotNull DasReviewConfirmFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final DasJamGuestModelToReviewSelectionGuestModelTransformer provideDasJamGuestModelToReviewSelectionGuestModelTransformer$ma_das_ui_release() {
        return new DasJamGuestModelToReviewSelectionGuestModelTransformer();
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> provideDimensionTransformer$ma_das_ui_release(@NotNull DasReviewConfirmFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new MADimensionToPixelTransformer();
    }

    @MANavigationClass
    @NotNull
    public final Class<?> provideNavigationClass$ma_das_ui_release() {
        return DasReviewConfirmFragment.class;
    }

    @NotNull
    public final MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> provideScreenActionController$ma_das_ui_release(@NotNull DasReviewConfirmFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> mAGraphActionControllerRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(mAGraphActionControllerRequireActivity, "requireActivity(...)");
        s.F(mAGraphActionControllerRequireActivity instanceof MAGraphActionController, mAGraphActionControllerRequireActivity + " must implement " + MAGraphActionController.class.getName(), new Object[0]);
        if (mAGraphActionControllerRequireActivity != null) {
            return mAGraphActionControllerRequireActivity;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.ma.support.navigation.MAGraphActionController<com.disney.wdpro.ma.support.navigation.MAGraphAction, com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier, com.disney.wdpro.ma.support.navigation.MANavigationFlow<com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType, com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction>>");
    }
}
