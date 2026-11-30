package com.disney.wdpro.ticketsandpasses.ui.fragments;

import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesComponent;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.EntitlementsManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.OfflineContentManager;
import com.google.common.base.s;
import java.util.Collections;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class TicketsAndPassesViewBaseFragment extends f {
    protected static final String EMPTY_TITLE_MESSAGE = "";
    protected static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    protected static final String SUCCESS_BANNER_TAG = "BannerSuccessAlertDialog";
    protected AnalyticsManager analyticsManager;
    private ErrorBannerFragment bannerDialog;
    protected EntitlementsManager entitlementsManager;

    @Inject
    protected LinkResourceManager linkResourceManager;
    protected OfflineContentManager offlineContentManager;
    private final com.disney.wdpro.support.radial_spinner.a reportModel = new com.disney.wdpro.support.radial_spinner.a("Loader", getClass().getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP);
    protected x time;
    private VistaRadialLoader vistaRadialLoader;
    protected static final Boolean ENABLE_REFRESH_OPTION = Boolean.TRUE;
    protected static final Boolean DISABLE_REFRESH_OPTION = Boolean.FALSE;

    private void setupVistaRadialModel() {
        this.vistaRadialLoader.i(new g("genie_loader.json", (i) null, h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, (Function0) null, (Function0) null), this.reportModel);
    }

    private void updateVistaLoaderLabel(String str) {
        if (this.vistaRadialLoader != null) {
            this.vistaRadialLoader.x(new i(str, str, Integer.valueOf(getResources().getColor(R.color.dark_blue, requireContext().getTheme()))));
        }
    }

    protected void dismissErrorBanner() {
        ErrorBannerFragment errorBannerFragment = this.bannerDialog;
        if (errorBannerFragment == null || errorBannerFragment.getContext() == null) {
            return;
        }
        this.bannerDialog.dismissAllowingStateLoss();
        this.bannerDialog = null;
    }

    public abstract String getAnalyticsPageName();

    protected String getUserSwid() {
        return ((f) this).authenticationManager.getUserSwid();
    }

    protected void hideProgress() {
        this.vistaRadialLoader.stop();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TicketsAndPassesComponent ticketsAndPassesComponent = getActivity().getApplication().getTicketsAndPassesComponent();
        this.offlineContentManager = ticketsAndPassesComponent.getOfflineContentManager();
        this.analyticsManager = ticketsAndPassesComponent.getAnalyticsManager();
        this.time = ticketsAndPassesComponent.getTime();
        this.entitlementsManager = ticketsAndPassesComponent.getEntitlementsManager();
    }

    public void onPause() {
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(8);
            this.vistaRadialLoader.stop();
        }
        dismissErrorBanner();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        ((f) this).analyticsHelper.d(getAnalyticsPageName(), getClass().getSimpleName(), ((f) this).analyticsHelper.r());
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.vistaRadialLoader = requireActivity().findViewById(R.id.tickets_and_passes_vista_loader);
        setupVistaRadialModel();
    }

    protected void showBannerSuccess(String str, String str2) {
        com.disney.wdpro.support.dialog.c.b bVarG = new com.disney.wdpro.support.dialog.c.b(str2, SUCCESS_BANNER_TAG, getActivity()).g();
        if (str != null) {
            bVarG.C(str);
        }
        this.bannerDialog = bVarG.f();
        this.bannerDialog.show(getActivity().getSupportFragmentManager(), SUCCESS_BANNER_TAG);
    }

    protected void showErrorBanner(String str, ErrorBannerFragment.d dVar, Boolean bool) {
        showErrorBanner(null, str, dVar, bool);
    }

    protected void showProgress(String str) {
        updateVistaLoaderLabel(str);
        this.vistaRadialLoader.setVisibility(0);
        this.vistaRadialLoader.u();
    }

    protected void showErrorBanner(String str, String str2, ErrorBannerFragment.d dVar, Boolean bool) {
        s.t(str2, "errorMessage cannot be null!");
        if (bool == null) {
            bool = DISABLE_REFRESH_OPTION;
        }
        dismissErrorBanner();
        com.disney.wdpro.support.dialog.c.b bVarG = new com.disney.wdpro.support.dialog.c.b(str2, ERROR_BANNER_TAG, getActivity()).g();
        if (str != null) {
            bVarG.C(str);
        }
        if (dVar != null) {
            bVarG.c(dVar);
        }
        if (bool.booleanValue()) {
            bVarG.B();
        }
        this.bannerDialog = bVarG.f();
        this.bannerDialog.show(getActivity().getSupportFragmentManager(), ERROR_BANNER_TAG);
    }
}
