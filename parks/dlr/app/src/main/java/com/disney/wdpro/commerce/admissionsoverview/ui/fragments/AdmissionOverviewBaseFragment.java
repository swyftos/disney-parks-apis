package com.disney.wdpro.commerce.admissionsoverview.ui.fragments;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.utils.EntitlementErrorHelper;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.support.accessibility.a;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.google.android.material.appbar.AppBarLayout;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0015\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\u0003R$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionOverviewBaseFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "TAG", "", "throwable", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "showErrorBanner$admissions_overview_commerce_ui_release", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "showErrorBanner", "hideErrorBanner$admissions_overview_commerce_ui_release", "hideErrorBanner", "showSnowBallHeader$admissions_overview_commerce_ui_release", "showSnowBallHeader", "hideSnowBallHeader$admissions_overview_commerce_ui_release", "hideSnowBallHeader", "Lcom/disney/wdpro/support/accessibility/a;", "accessibilityListener", "Lcom/disney/wdpro/support/accessibility/a;", "getAccessibilityListener$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/support/accessibility/a;", "setAccessibilityListener$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/support/accessibility/a;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "specialEventCommerceConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "getSpecialEventCommerceConfiguration", "()Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "setSpecialEventCommerceConfiguration", "(Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;)V", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "errorBannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "isErrorBannerDismissed$admissions_overview_commerce_ui_release", "()Z", "isErrorBannerDismissed", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AdmissionOverviewBaseFragment extends f {

    @NotNull
    public static final String screenContentDescription = "NO_HEADER_CONTENT_DESCRIPTION";

    @Nullable
    private a accessibilityListener;

    @Nullable
    private ErrorBannerFragment errorBannerFragment;

    @Inject
    public AdmissionOverviewConfiguration specialEventCommerceConfiguration;

    @Nullable
    /* JADX INFO: renamed from: getAccessibilityListener$admissions_overview_commerce_ui_release, reason: from getter */
    public final a getAccessibilityListener() {
        return this.accessibilityListener;
    }

    @NotNull
    public final AdmissionOverviewConfiguration getSpecialEventCommerceConfiguration() {
        AdmissionOverviewConfiguration admissionOverviewConfiguration = this.specialEventCommerceConfiguration;
        if (admissionOverviewConfiguration != null) {
            return admissionOverviewConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("specialEventCommerceConfiguration");
        return null;
    }

    public final void hideErrorBanner$admissions_overview_commerce_ui_release() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment != null) {
            Intrinsics.checkNotNull(errorBannerFragment);
            if (errorBannerFragment.getContext() != null) {
                ErrorBannerFragment errorBannerFragment2 = this.errorBannerFragment;
                Intrinsics.checkNotNull(errorBannerFragment2);
                errorBannerFragment2.dismiss();
            }
        }
    }

    public final void hideSnowBallHeader$admissions_overview_commerce_ui_release() {
        if (getActivity() != null) {
            com.disney.wdpro.support.activities.f activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.getStackComponent().hideHeaderNoAnimation();
        }
    }

    public final boolean isErrorBannerDismissed$admissions_overview_commerce_ui_release() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment == null) {
            return true;
        }
        Intrinsics.checkNotNull(errorBannerFragment);
        return !errorBannerFragment.isAdded();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        showSnowBallHeader$admissions_overview_commerce_ui_release();
        a aVar = this.accessibilityListener;
        if (aVar != null) {
            Intrinsics.checkNotNull(aVar);
            aVar.announceScreenName(screenContentDescription);
            a aVar2 = this.accessibilityListener;
            Intrinsics.checkNotNull(aVar2);
            aVar2.setScreenTitleContentDescription(screenContentDescription);
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
    }

    public final void setAccessibilityListener$admissions_overview_commerce_ui_release(@Nullable a aVar) {
        this.accessibilityListener = aVar;
    }

    public final void setSpecialEventCommerceConfiguration(@NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration) {
        Intrinsics.checkNotNullParameter(admissionOverviewConfiguration, "<set-?>");
        this.specialEventCommerceConfiguration = admissionOverviewConfiguration;
    }

    public final void showErrorBanner$admissions_overview_commerce_ui_release(@Nullable String TAG, @Nullable Throwable throwable, @Nullable ErrorBannerFragment.d errorBannerListener) {
        if (isAdded()) {
            c.b builderFromException = new EntitlementErrorHelper(getSpecialEventCommerceConfiguration().getTicketCommerceHelpDeskPhoneNumber(), TAG, getActivity()).getBuilderFromException(throwable);
            Intrinsics.checkNotNull(builderFromException);
            ErrorBannerFragment errorBannerFragmentF = builderFromException.c(errorBannerListener).f();
            this.errorBannerFragment = errorBannerFragmentF;
            Intrinsics.checkNotNull(errorBannerFragmentF);
            errorBannerFragmentF.show(getChildFragmentManager(), TAG);
        }
    }

    public final void showSnowBallHeader$admissions_overview_commerce_ui_release() {
        if (getActivity() != null) {
            com.disney.wdpro.support.activities.f activity = getActivity();
            Intrinsics.checkNotNull(activity);
            activity.getStackComponent().showHeaderNoAnimation(false);
            TypedArray typedArrayObtainStyledAttributes = requireContext().getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            com.disney.wdpro.support.activities.f activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            AppBarLayout appBarLayoutFindViewById = activity2.findViewById(R.id.toolbar_container);
            if (appBarLayoutFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = appBarLayoutFindViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
                ((ViewGroup.MarginLayoutParams) fVar).height = dimension;
                appBarLayoutFindViewById.setLayoutParams(fVar);
                com.disney.wdpro.support.activities.f activity3 = getActivity();
                Intrinsics.checkNotNull(activity3);
                TextSwitcher headerViewTitle = activity3.getStackComponent().getToolbar().getHeaderViewTitle();
                if (headerViewTitle != null) {
                    headerViewTitle.setMeasureAllChildren(false);
                }
            }
        }
    }
}
