package com.disney.wdpro.commerce.admissionsoverview.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.analytics.AnalyticsContextData;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponentProvider;
import com.disney.wdpro.commerce.admissionsoverview.mvp.models.MediaItem;
import com.disney.wdpro.commerce.admissionsoverview.mvp.presenters.AdmissionsOverviewPresenter;
import com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView;
import com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.AuthenticationCTAItem;
import com.disney.wdpro.commerce.admissionsoverview.utils.ScreenResolutionUtil;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.a;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0003\n\u0002\b\u000e\u0018\u0000 b2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002abB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\rH\u0002J\u0010\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0016J\u0012\u0010,\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0006\u0010-\u001a\u00020'J\u000e\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u000203H\u0007J\b\u00104\u001a\u00020'H\u0016J\b\u00105\u001a\u00020'H\u0016J\b\u00106\u001a\u00020'H\u0016J\b\u00107\u001a\u00020'H\u0016J\b\u00108\u001a\u000200H\u0016J\b\u00109\u001a\u00020'H\u0016J\u0012\u0010:\u001a\u00020'2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u001c\u0010=\u001a\u00020'2\b\u0010>\u001a\u0004\u0018\u0001002\b\u0010?\u001a\u0004\u0018\u00010@H\u0016JX\u0010A\u001a\u00020'2\b\u0010>\u001a\u0004\u0018\u0001002\b\u0010B\u001a\u0004\u0018\u0001002\b\u0010C\u001a\u0004\u0018\u0001002\b\u0010D\u001a\u0004\u0018\u0001002\b\u0010E\u001a\u0004\u0018\u0001002\b\u0010F\u001a\u0004\u0018\u0001002\b\u0010G\u001a\u0004\u0018\u0001002\b\u0010H\u001a\u0004\u0018\u000100H\u0016J\u001a\u0010I\u001a\u00020'2\u0006\u0010?\u001a\u00020@2\b\u0010E\u001a\u0004\u0018\u000100H\u0016J\u0012\u0010J\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u000100H\u0016J\u0012\u0010K\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u000100H\u0016J\u001c\u0010L\u001a\u00020'2\b\u0010F\u001a\u0004\u0018\u0001002\b\u0010G\u001a\u0004\u0018\u000100H\u0016J\u0012\u0010M\u001a\u00020'2\b\u0010N\u001a\u0004\u0018\u000100H\u0016J\b\u0010O\u001a\u00020'H\u0016J\u0012\u0010P\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u000100H\u0016J\b\u0010Q\u001a\u00020'H\u0016J\b\u0010R\u001a\u00020'H\u0016J\u0012\u0010S\u001a\u00020'2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J&\u0010V\u001a\u00020'2\b\u0010W\u001a\u0004\u0018\u0001002\b\u0010F\u001a\u0004\u0018\u0001002\b\u0010G\u001a\u0004\u0018\u000100H\u0016J\u0012\u0010X\u001a\u00020'2\b\u0010W\u001a\u0004\u0018\u000100H\u0016J\u001c\u0010Y\u001a\u00020'2\b\u0010W\u001a\u0004\u0018\u0001002\b\u0010N\u001a\u0004\u0018\u000100H\u0016J\b\u0010Z\u001a\u00020'H\u0016J\u001c\u0010[\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u0001002\b\u0010\\\u001a\u0004\u0018\u000100H\u0016J\u001c\u0010]\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u0001002\b\u0010>\u001a\u0004\u0018\u000100H\u0016J$\u0010^\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u0001002\b\u0010>\u001a\u0004\u0018\u0001002\u0006\u0010_\u001a\u00020\u0011H\u0016J$\u0010`\u001a\u00020'2\b\u0010E\u001a\u0004\u0018\u0001002\b\u0010>\u001a\u0004\u0018\u0001002\u0006\u0010_\u001a\u00020\u0011H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006c"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionOverviewBaseFragment;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/views/AdmissionsOverviewView;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter$AdmissionsOverviewListener;", "<init>", "()V", "adapter", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/AdmissionsOverviewAdapter;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "listener", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment$NavigationListener;", "vistaRadialContainer", "Landroid/view/View;", "vistaRadialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "isAuthenticated", "", "fromLoginEvent", "admissionsOverviewPresenter", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter;", "getAdmissionsOverviewPresenter", "()Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter;", "setAdmissionsOverviewPresenter", "(Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter;)V", "admissionsOverviewResourceManager", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "getAdmissionsOverviewResourceManager", "()Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "setAdmissionsOverviewResourceManager", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;)V", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initRecyclerView", "", "rootView", "onAttach", "context", "Landroid/content/Context;", "onActivityCreated", "setupVistaLoader", "updateVistaLoaderLabel", "newLabel", "", "onLoginEvent", "loginDataEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "onResume", "onPause", "onDetach", "removeProductTypes", "getAnalyticsPageName", "displayDividingLine", "displayAuthenticationCTA", "authenticationCTAItem", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AuthenticationCTAItem;", "displayHeader", "title", "mediaItem", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/models/MediaItem;", "displayTitleAndSubtitleWithCaption", "subtitle", "caption", "startingFromPrice", "link", AnalyticsContextData.AFFILIATIONS, "productTypeId", "analyticsName", "displayBottomBanner", "navigateToBrowser", "navigateToDeeplink", "navigateToThemeParkTickets", "navigateToSpecialEvents", "productType", "navigateToAnnualPasses", "navigateToNBAExperience", "removeErrorLoader", "displayErrorLoader", "showErrorBanner", "throwable", "", "onThemeParkTicketsSelected", "ticketTitle", "onAnnualPassesSelected", "onSpecialEventSelected", "onAuthenticationCTASelected", "onAdmissionBottomBannerSelected", "bannerAdPromoTitle", "onNBAExperienceSelected", "onViewExternalLink", "isCTA", "onViewDeepLink", "NavigationListener", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewFragment extends AdmissionOverviewBaseFragment implements AdmissionsOverviewView, AdmissionsOverviewAdapter.AdmissionsOverviewListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = AdmissionsOverviewFragment.class.getSimpleName();

    @Nullable
    private AdmissionsOverviewAdapter adapter;

    @Inject
    public AdmissionsOverviewPresenter admissionsOverviewPresenter;

    @Inject
    public AdmissionsOverviewResourceManager admissionsOverviewResourceManager;
    private boolean fromLoginEvent;
    private boolean isAuthenticated;

    @Nullable
    private NavigationListener listener;

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    private View vistaRadialContainer;

    @Nullable
    private VistaRadialLoader vistaRadialLoader;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "newInstance", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AdmissionsOverviewFragment newInstance() {
            return new AdmissionsOverviewFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment$NavigationListener;", "", "navigateToThemeParkTickets", "", AnalyticsContextData.AFFILIATIONS, "", "productTypeId", "navigateToAnnualPasses", "navigateToSpecialEvents", "productType", "navigateToBrowser", "link", "dismiss", "", "navigateToDeeplink", "navigateToMarket", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NavigationListener {
        void navigateToAnnualPasses();

        void navigateToBrowser(@Nullable String link, boolean dismiss);

        void navigateToDeeplink(@Nullable String link);

        void navigateToMarket();

        void navigateToSpecialEvents(@Nullable String productType);

        void navigateToThemeParkTickets(@Nullable String affiliation, @Nullable String productTypeId);
    }

    private final void initRecyclerView(View rootView) {
        this.adapter = new AdmissionsOverviewAdapter(this, getAdmissionsOverviewResourceManager());
        RecyclerView recyclerViewFindViewById = rootView.findViewById(R.id.admissions_overview_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayAuthenticationCTA(@Nullable AuthenticationCTAItem authenticationCTAItem) {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.displayAuthenticationCTA(authenticationCTAItem);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayBottomBanner(@NotNull MediaItem mediaItem, @Nullable String link) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.addBottomBanner(mediaItem, link);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.vistaRadialContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayDividingLine() {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.addDividingLine();
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayErrorLoader() {
        if (!isAdded() || getContext() == null) {
            return;
        }
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        String string = getString(R.string.special_event_admission_overview_server_error_loader);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        admissionsOverviewAdapter.addErrorLoader(string);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayHeader(@Nullable String title, @Nullable MediaItem mediaItem) {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.addOverviewHeader(title, mediaItem);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.vistaRadialContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void displayTitleAndSubtitleWithCaption(@Nullable String title, @Nullable String subtitle, @Nullable String caption, @Nullable String startingFromPrice, @Nullable String link, @Nullable String affiliation, @Nullable String productTypeId, @Nullable String analyticsName) {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.addTitleAndSubtitleWithCaption(title, subtitle, caption, startingFromPrice, link, affiliation, productTypeId, analyticsName);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.vistaRadialContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @NotNull
    public final AdmissionsOverviewPresenter getAdmissionsOverviewPresenter() {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = this.admissionsOverviewPresenter;
        if (admissionsOverviewPresenter != null) {
            return admissionsOverviewPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("admissionsOverviewPresenter");
        return null;
    }

    @NotNull
    public final AdmissionsOverviewResourceManager getAdmissionsOverviewResourceManager() {
        AdmissionsOverviewResourceManager admissionsOverviewResourceManager = this.admissionsOverviewResourceManager;
        if (admissionsOverviewResourceManager != null) {
            return admissionsOverviewResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("admissionsOverviewResourceManager");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToAnnualPasses() {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToAnnualPasses();
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToBrowser(@Nullable String link) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToBrowser(link, false);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToDeeplink(@Nullable String link) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToDeeplink(link);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToNBAExperience(@Nullable String link) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToBrowser(link, false);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToSpecialEvents(@Nullable String productType) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToSpecialEvents(productType);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void navigateToThemeParkTickets(@Nullable String affiliation, @Nullable String productTypeId) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener != null) {
            navigationListener.navigateToThemeParkTickets(affiliation, productTypeId);
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionOverviewBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setupVistaLoader();
        this.isAuthenticated = ((f) this).authenticationManager.isUserAuthenticated();
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.attachView(this);
        AdmissionsOverviewPresenter admissionsOverviewPresenter2 = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter2);
        admissionsOverviewPresenter2.init();
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onAdmissionBottomBannerSelected(@Nullable String link, @Nullable String bannerAdPromoTitle) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickBottomBanner(link, bannerAdPromoTitle);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onAnnualPassesSelected(@Nullable String ticketTitle) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickAnnualPassesCTA(ticketTitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionOverviewBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponentProvider");
        ((AdmissionsOverviewComponentProvider) application).getAdmissionsOverviewComponent().inject(this);
        this.listener = (NavigationListener) context;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onAuthenticationCTASelected() {
        this.fromLoginEvent = true;
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickSeeAdditionalPricing();
        ((f) this).childNavigator.o(LightBoxNavigationEntry.Companion.getBuilderForSecondarySignIn(this).build());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_admissions_overview, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initRecyclerView(viewInflate);
        this.vistaRadialLoader = viewInflate.findViewById(R.id.admissions_overview_vista_loader);
        this.vistaRadialContainer = viewInflate.findViewById(R.id.admission_loader_container);
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        ((f) this).navigationListener = null;
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (this.isAuthenticated || !loginDataEvent.isSuccess()) {
            showErrorBanner(new Throwable(AdmissionOverviewConstants.EMPTY_LIST));
            return;
        }
        this.isAuthenticated = ((f) this).authenticationManager.isUserAuthenticated();
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.attachView(this);
        AdmissionsOverviewPresenter admissionsOverviewPresenter2 = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter2);
        admissionsOverviewPresenter2.clearData();
        AdmissionsOverviewPresenter admissionsOverviewPresenter3 = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter3);
        admissionsOverviewPresenter3.updateProductTypes(ScreenResolutionUtil.INSTANCE.getScreenResolution(getContext()));
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onNBAExperienceSelected(@Nullable String link, @Nullable String title) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickNBAExperience(link, title);
    }

    public void onPause() {
        super.onPause();
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.detachView();
    }

    public void onResume() {
        super.onResume();
        hideSnowBallHeader$admissions_overview_commerce_ui_release();
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.attachView(this);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        RecyclerView.h adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (adapter.getItemCount() == 0 || (!this.fromLoginEvent && ((f) this).authenticationManager.isUserAuthenticated() && this.isAuthenticated != ((f) this).authenticationManager.isUserAuthenticated())) {
            this.isAuthenticated = ((f) this).authenticationManager.isUserAuthenticated();
            AdmissionsOverviewPresenter admissionsOverviewPresenter2 = getAdmissionsOverviewPresenter();
            Intrinsics.checkNotNull(admissionsOverviewPresenter2);
            admissionsOverviewPresenter2.clearData();
            AdmissionsOverviewPresenter admissionsOverviewPresenter3 = getAdmissionsOverviewPresenter();
            Intrinsics.checkNotNull(admissionsOverviewPresenter3);
            admissionsOverviewPresenter3.updateProductTypes(ScreenResolutionUtil.INSTANCE.getScreenResolution(getContext()));
        }
        this.fromLoginEvent = false;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onSpecialEventSelected(@Nullable String ticketTitle, @Nullable String productType) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickSpecialEventCTA(ticketTitle, productType);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onThemeParkTicketsSelected(@Nullable String ticketTitle, @Nullable String affiliation, @Nullable String productTypeId) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onClickThemeParkTicketCTA(ticketTitle, affiliation, productTypeId);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onViewDeepLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onViewDeepLink(link, title, isCTA);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.adapters.AdmissionsOverviewAdapter.AdmissionsOverviewListener
    public void onViewExternalLink(@Nullable String link, @Nullable String title, boolean isCTA) {
        AdmissionsOverviewPresenter admissionsOverviewPresenter = getAdmissionsOverviewPresenter();
        Intrinsics.checkNotNull(admissionsOverviewPresenter);
        admissionsOverviewPresenter.onViewExternalLink(link, title, isCTA);
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void removeErrorLoader() {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.removeErrorLoader();
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void removeProductTypes() {
        AdmissionsOverviewAdapter admissionsOverviewAdapter = this.adapter;
        Intrinsics.checkNotNull(admissionsOverviewAdapter);
        admissionsOverviewAdapter.clearItemsAndNotify();
    }

    public final void setAdmissionsOverviewPresenter(@NotNull AdmissionsOverviewPresenter admissionsOverviewPresenter) {
        Intrinsics.checkNotNullParameter(admissionsOverviewPresenter, "<set-?>");
        this.admissionsOverviewPresenter = admissionsOverviewPresenter;
    }

    public final void setAdmissionsOverviewResourceManager(@NotNull AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        Intrinsics.checkNotNullParameter(admissionsOverviewResourceManager, "<set-?>");
        this.admissionsOverviewResourceManager = admissionsOverviewResourceManager;
    }

    public final void setupVistaLoader() {
        i iVar = new i(getAdmissionsOverviewResourceManager().getLoadingTitle(), (String) null, (Integer) null);
        a aVar = new a("Loader", AdmissionsOverviewFragment.class.getSimpleName(), t.c.COMMERCE, t.b.PARTIAL, MapsKt.emptyMap());
        g gVar = new g("genie_loader.json", iVar, h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(gVar, aVar);
        }
        VistaRadialLoader vistaRadialLoader2 = this.vistaRadialLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.views.AdmissionsOverviewView
    public void showErrorBanner(@Nullable Throwable throwable) {
        if (isErrorBannerDismissed$admissions_overview_commerce_ui_release()) {
            VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.stop();
            }
            View view = this.vistaRadialContainer;
            if (view != null) {
                view.setVisibility(8);
            }
            super.showErrorBanner$admissions_overview_commerce_ui_release(TAG, throwable, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment.showErrorBanner.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    AdmissionsOverviewFragment.this.removeErrorLoader();
                    VistaRadialLoader vistaRadialLoader2 = AdmissionsOverviewFragment.this.vistaRadialLoader;
                    if (vistaRadialLoader2 != null) {
                        vistaRadialLoader2.u();
                    }
                    View view2 = AdmissionsOverviewFragment.this.vistaRadialContainer;
                    Intrinsics.checkNotNull(view2);
                    view2.setVisibility(0);
                    AdmissionsOverviewPresenter admissionsOverviewPresenter = AdmissionsOverviewFragment.this.getAdmissionsOverviewPresenter();
                    if (admissionsOverviewPresenter != null) {
                        admissionsOverviewPresenter.fetchData(ScreenResolutionUtil.INSTANCE.getScreenResolution(AdmissionsOverviewFragment.this.getContext()));
                    }
                }
            });
        }
    }

    public final void updateVistaLoaderLabel(@NotNull String newLabel) {
        Intrinsics.checkNotNullParameter(newLabel, "newLabel");
        i iVar = new i(newLabel, (String) null, (Integer) null);
        View view = this.vistaRadialContainer;
        if (view != null) {
            view.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.x(iVar);
        }
    }
}
