package com.disney.wdpro.secommerce.ui.fragments;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.android.material.appbar.AppBarLayout;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBaseFragment extends f {
    private static final String NO_HEADER_CONTENT_DESCRIPTION = "NO_HEADER_CONTENT_DESCRIPTION";

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;

    @Inject
    protected j commonsEnvironment;

    @Inject
    protected SpecialEventCommerceConfiguration configuration;
    private ErrorBannerFragment errorBannerFragment;

    @Inject
    protected RemoteConfiguration remoteConfiguration;

    public interface NavigationListener {
        void navigateToSalesChatScreen();
    }

    public static /* synthetic */ void R(TextSwitcher textSwitcher) {
        View currentView = textSwitcher.getCurrentView();
        if (currentView instanceof TextView) {
            TextView textView = (TextView) currentView;
            textView.setFocusable(true);
            textView.setImportantForAccessibility(1);
            textView.setAccessibilityHeading(true);
        }
    }

    public String getScreenContentDescription() {
        return NO_HEADER_CONTENT_DESCRIPTION;
    }

    protected void hideErrorBanner() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment == null || errorBannerFragment.getContext() == null) {
            return;
        }
        this.errorBannerFragment.dismiss();
    }

    protected void hideHeaderNoAnimation() {
        if (getActivity() != null) {
            getActivity().getStackComponent().hideHeaderNoAnimation();
        }
    }

    protected boolean isErrorBannerDismissed() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        return errorBannerFragment == null || !errorBannerFragment.isAdded();
    }

    protected void setScreenTitle(String str) {
        if (getActivity() != null) {
            getActivity().getStackComponent().setTitleAndContentDescription(str, str);
            final TextSwitcher headerViewTitle = getActivity().getStackComponent().getToolbar().getHeaderViewTitle();
            if (headerViewTitle != null) {
                headerViewTitle.post(new Runnable() { // from class: com.disney.wdpro.secommerce.ui.fragments.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEventCommerceBaseFragment.R(headerViewTitle);
                    }
                });
            }
        }
    }

    protected void showErrorBanner(String str, Throwable th, ErrorBannerFragment.d dVar) {
        if (getActivity() != null) {
            ErrorBannerFragment errorBannerFragmentF = new EntitlementErrorHelper(this.configuration.getTicketCommerceHelpDeskPhoneNumber(), str, getActivity(), this.cbCommerceSpecialEventsManager).getBuilderFromException(th).c(dVar).f();
            this.errorBannerFragment = errorBannerFragmentF;
            errorBannerFragmentF.show(getChildFragmentManager(), str);
        }
    }

    protected void showHeader() {
        if (getActivity() != null) {
            getActivity().getStackComponent().showHeaderNoAnimation(true);
            int dimension = (int) getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize}).getDimension(0, 0.0f);
            AppBarLayout appBarLayoutFindViewById = getActivity().findViewById(R.id.toolbar_container);
            if (appBarLayoutFindViewById != null) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) appBarLayoutFindViewById.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) fVar).height = dimension;
                appBarLayoutFindViewById.setLayoutParams(fVar);
                TextSwitcher headerViewTitle = getActivity().getStackComponent().getToolbar().getHeaderViewTitle();
                if (headerViewTitle != null) {
                    headerViewTitle.setMeasureAllChildren(false);
                }
            }
        }
    }
}
