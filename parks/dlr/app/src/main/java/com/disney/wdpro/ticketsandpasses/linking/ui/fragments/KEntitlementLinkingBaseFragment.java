package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.google.common.base.s;
import java.util.Collections;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u0000 v2\u00020\u0001:\u0001vB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001c\u0010\u001bJ+\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J5\u0010(\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010+J'\u0010/\u001a\u00020\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0004¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u0010\u0003R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\b_\u0010a\"\u0004\bb\u0010cR$\u0010%\u001a\u0004\u0018\u00010d8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b%\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010j\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010p\u001a\u0004\u0018\u00010\u000e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingBaseFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onAttach", "(Landroid/app/Activity;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDetach", "", "spinnerText", "showProgress", "(Ljava/lang/String;)V", "hideProgress", "getUserSwid", "()Ljava/lang/String;", "getAnalyticsPageName", "Landroid/widget/TextView;", "textView", "content", "contentDescription", "setContent", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "", "enableRetry", "showErrorBanner", "(Ljava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;Ljava/lang/Boolean;)V", "errorTitle", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;Ljava/lang/Boolean;)V", "title", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "vistaLoader", "setupVistaRadialModel", "(Ljava/lang/String;Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "dismissErrorBanner", "Lcom/disney/wdpro/support/radial_spinner/a;", "reportModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "linkManager", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "getLinkManager", "()Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;", "setLinkManager", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/KLinkManager;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "entitlementLinkingConfiguration", "Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "getEntitlementLinkingConfiguration", "()Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;", "setEntitlementLinkingConfiguration", "(Lcom/disney/wdpro/ticketsandpasses/linking/EntitlementLinkingConfiguration;)V", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "linkResourceManager", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "getLinkResourceManager", "()Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;", "setLinkResourceManager", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/managers/LinkResourceManager;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "isFastPassEnabled", "Z", "()Z", "setFastPassEnabled", "(Z)V", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/listeners/OnTicketsAndPassesLinkingListener;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/listeners/OnTicketsAndPassesLinkingListener;", "getListener", "()Lcom/disney/wdpro/ticketsandpasses/linking/ui/listeners/OnTicketsAndPassesLinkingListener;", "setListener", "(Lcom/disney/wdpro/ticketsandpasses/linking/ui/listeners/OnTicketsAndPassesLinkingListener;)V", "vistaRadialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getVistaRadialLoader", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "setVistaRadialLoader", "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "vistaLoaderContainer", "Landroid/view/View;", "getVistaLoaderContainer", "()Landroid/view/View;", "setVistaLoaderContainer", "(Landroid/view/View;)V", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public abstract class KEntitlementLinkingBaseFragment extends com.disney.wdpro.commons.f {
    private static final boolean DISABLE_REFRESH_OPTION = false;

    @NotNull
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";

    @Inject
    public EntitlementLinkingConfiguration entitlementLinkingConfiguration;
    private boolean isFastPassEnabled;

    @Inject
    public KLinkManager linkManager;

    @Inject
    public LinkResourceManager linkResourceManager;

    @Nullable
    private OnTicketsAndPassesLinkingListener listener;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @NotNull
    private final com.disney.wdpro.support.radial_spinner.a reportModel;

    @Inject
    public u1.c viewModelFactory;

    @Nullable
    private View vistaLoaderContainer;

    @Nullable
    private VistaRadialLoader vistaRadialLoader;

    public KEntitlementLinkingBaseFragment() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        t.c cVar = t.c.COMMERCE;
        t.b bVar = t.b.FULL;
        Map map = Collections.EMPTY_MAP;
        Intrinsics.checkNotNullExpressionValue(map, "emptyMap(...)");
        this.reportModel = new com.disney.wdpro.support.radial_spinner.a("Loader", simpleName, cVar, bVar, map);
    }

    public static /* synthetic */ void setupVistaRadialModel$default(KEntitlementLinkingBaseFragment kEntitlementLinkingBaseFragment, String str, VistaRadialLoader vistaRadialLoader, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupVistaRadialModel");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            vistaRadialLoader = null;
        }
        kEntitlementLinkingBaseFragment.setupVistaRadialModel(str, vistaRadialLoader);
    }

    protected void dismissErrorBanner() {
        com.disney.wdpro.support.dialog.c.e();
    }

    @Nullable
    public abstract String getAnalyticsPageName();

    @NotNull
    public final EntitlementLinkingConfiguration getEntitlementLinkingConfiguration() {
        EntitlementLinkingConfiguration entitlementLinkingConfiguration = this.entitlementLinkingConfiguration;
        if (entitlementLinkingConfiguration != null) {
            return entitlementLinkingConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfiguration");
        return null;
    }

    @NotNull
    public final KLinkManager getLinkManager() {
        KLinkManager kLinkManager = this.linkManager;
        if (kLinkManager != null) {
            return kLinkManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkManager");
        return null;
    }

    @NotNull
    public final LinkResourceManager getLinkResourceManager() {
        LinkResourceManager linkResourceManager = this.linkResourceManager;
        if (linkResourceManager != null) {
            return linkResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkResourceManager");
        return null;
    }

    @Nullable
    protected final OnTicketsAndPassesLinkingListener getListener() {
        return this.listener;
    }

    @NotNull
    public final n getParkAppConfiguration() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @Nullable
    protected String getUserSwid() {
        return ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid();
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    protected final View getVistaLoaderContainer() {
        return this.vistaLoaderContainer;
    }

    @Nullable
    protected final VistaRadialLoader getVistaRadialLoader() {
        return this.vistaRadialLoader;
    }

    protected void hideProgress() {
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.vistaLoaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: isFastPassEnabled, reason: from getter */
    protected final boolean getIsFastPassEnabled() {
        return this.isFastPassEnabled;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        KEntitlementLinkingActivity kEntitlementLinkingActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(kEntitlementLinkingActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
        this.isFastPassEnabled = kEntitlementLinkingActivityRequireActivity.getIsFastPassEnabled();
    }

    public void onAttach(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        try {
            this.listener = (OnTicketsAndPassesLinkingListener) OnTicketsAndPassesLinkingListener.class.cast(activity);
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity + " must implement OnTicketsAndPassesViewListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponentProvider");
        ((EntitlementLinkingComponentProvider) application).getTicketsAndPassesLinkingComponent().inject(this);
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.listener = null;
    }

    public void onPause() {
        hideProgress();
        dismissErrorBanner();
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(getAnalyticsPageName(), getClass().getSimpleName(), ((com.disney.wdpro.commons.f) this).analyticsHelper.r());
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        r activity = getActivity();
        this.vistaRadialLoader = activity != null ? (VistaRadialLoader) activity.findViewById(R.id.tickets_and_passes_link_loader) : null;
        r activity2 = getActivity();
        this.vistaLoaderContainer = activity2 != null ? activity2.findViewById(R.id.tickets_and_passes_link_container) : null;
    }

    protected void setContent(@NotNull TextView textView, @Nullable String content, @Nullable String contentDescription) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText(content);
        if (contentDescription != null) {
            textView.setContentDescription(contentDescription);
        }
    }

    public final void setEntitlementLinkingConfiguration(@NotNull EntitlementLinkingConfiguration entitlementLinkingConfiguration) {
        Intrinsics.checkNotNullParameter(entitlementLinkingConfiguration, "<set-?>");
        this.entitlementLinkingConfiguration = entitlementLinkingConfiguration;
    }

    protected final void setFastPassEnabled(boolean z) {
        this.isFastPassEnabled = z;
    }

    public final void setLinkManager(@NotNull KLinkManager kLinkManager) {
        Intrinsics.checkNotNullParameter(kLinkManager, "<set-?>");
        this.linkManager = kLinkManager;
    }

    public final void setLinkResourceManager(@NotNull LinkResourceManager linkResourceManager) {
        Intrinsics.checkNotNullParameter(linkResourceManager, "<set-?>");
        this.linkResourceManager = linkResourceManager;
    }

    protected final void setListener(@Nullable OnTicketsAndPassesLinkingListener onTicketsAndPassesLinkingListener) {
        this.listener = onTicketsAndPassesLinkingListener;
    }

    public final void setParkAppConfiguration(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    protected final void setVistaLoaderContainer(@Nullable View view) {
        this.vistaLoaderContainer = view;
    }

    protected final void setVistaRadialLoader(@Nullable VistaRadialLoader vistaRadialLoader) {
        this.vistaRadialLoader = vistaRadialLoader;
    }

    protected final void setupVistaRadialModel(@Nullable String title, @Nullable VistaRadialLoader vistaLoader) {
        g gVar = new g("genie_loader.json", new i(title == null ? "" : title, title, Integer.valueOf(getResources().getColor(R.color.dark_blue, requireContext().getTheme()))), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
        if (vistaLoader != null) {
            vistaLoader.i(gVar, this.reportModel);
            vistaLoader.u();
        } else {
            VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.i(gVar, this.reportModel);
            }
        }
    }

    protected void showErrorBanner(@NotNull String errorMessage, @Nullable ErrorBannerFragment.d listener, @Nullable Boolean enableRetry) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        showErrorBanner(null, errorMessage, listener, enableRetry);
    }

    protected void showProgress(@Nullable String spinnerText) {
        setupVistaRadialModel$default(this, spinnerText, null, 2, null);
        VistaRadialLoader vistaRadialLoader = this.vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.u();
        }
        View view = this.vistaLoaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    protected void showErrorBanner(@Nullable String errorTitle, @NotNull String errorMessage, @Nullable ErrorBannerFragment.d listener, @Nullable Boolean enableRetry) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        s.u(errorMessage, "errorMessage cannot be null!", new Object[0]);
        if (enableRetry == null) {
            enableRetry = Boolean.FALSE;
        }
        dismissErrorBanner();
        com.disney.wdpro.support.dialog.c.b bVarG = new com.disney.wdpro.support.dialog.c.b(errorMessage, ERROR_BANNER_TAG, getActivity()).g();
        if (errorTitle != null) {
            bVarG.C(errorTitle);
        }
        if (listener != null) {
            bVarG.c(listener);
        }
        if (enableRetry.booleanValue()) {
            bVarG.B();
        }
        com.disney.wdpro.support.dialog.c.n(bVarG, requireActivity().getSupportFragmentManager(), ERROR_BANNER_TAG);
    }
}
