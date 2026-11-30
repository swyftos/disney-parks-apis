package com.disney.wdpro.virtualqueue.core;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.fragments.FragmentConstants;
import com.disney.wdpro.virtualqueue.core.fragments.PeekViewModalFragment;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.s;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$J7\u0010,\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001aH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0004¢\u0006\u0004\b.\u0010\u0004J%\u00102\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0013¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00072\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0013¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0004¢\u0006\u0004\b9\u0010\u0004R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006W"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/FragmentActions;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "errorMessage", "errorTitle", "Lcom/disney/wdpro/support/dialog/p$d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "enableRetry", "isTransactional", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/p$d;ZZ)V", "shouldGoBack", "showDefaultGenericErrorMessage", "(Z)V", ImagesContract.URL, "showHyperlink", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;", "screenName", "view", "isInitialLoad", "isSummoned", "pageLoadTimeTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;Landroid/view/View;ZZ)V", "dismissErrorBanner", "primaryGuest", FragmentConstants.SWID_COPY, "instructions", "showPeekView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;", "pullToRefreshContainer", "loaderTag", "setupCommonPullToRefresh", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrDisneyContainer;Ljava/lang/String;)V", "showNoNetworkMessage", "Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "virtualQueueRepository", "Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "getVirtualQueueRepository", "()Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;", "setVirtualQueueRepository", "(Lcom/disney/wdpro/virtualqueue/couchbase/VirtualQueueRepository;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "vqAuthenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getVqAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setVqAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "activityActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "getActivityActions", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;", "setActivityActions", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/ActivityActions;)V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class VirtualQueueBaseFragment extends f implements FragmentActions {

    @NotNull
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";
    public ActivityActions activityActions;

    @Inject
    public VirtualQueueRepository virtualQueueRepository;

    @Inject
    public AuthenticationManager vqAuthenticationManager;

    @Inject
    public VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    public static /* synthetic */ void showDefaultGenericErrorMessage$default(VirtualQueueBaseFragment virtualQueueBaseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDefaultGenericErrorMessage");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        virtualQueueBaseFragment.showDefaultGenericErrorMessage(z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void dismissErrorBanner() {
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.p0(ERROR_BANNER_TAG) != null) {
            Banner.dismissCurrentBanner();
        }
    }

    @NotNull
    public final ActivityActions getActivityActions() {
        ActivityActions activityActions = this.activityActions;
        if (activityActions != null) {
            return activityActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityActions");
        return null;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final VirtualQueueRepository getVirtualQueueRepository() {
        VirtualQueueRepository virtualQueueRepository = this.virtualQueueRepository;
        if (virtualQueueRepository != null) {
            return virtualQueueRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueRepository");
        return null;
    }

    @NotNull
    public final AuthenticationManager getVqAuthenticationManager() {
        AuthenticationManager authenticationManager = this.vqAuthenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqAuthenticationManager");
        return null;
    }

    @NotNull
    public final VirtualQueueThemer getVqThemer() {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if (virtualQueueThemer != null) {
            return virtualQueueThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqThemer");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions");
        setActivityActions((ActivityActions) activity);
        super.onAttach(context);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_base, container, false);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions
    public void pageLoadTimeTracking(@NotNull PerformanceTracking performanceTracking, @NotNull PerformanceTrackingScreenName screenName, @NotNull View view, boolean isInitialLoad, boolean isSummoned) {
        Intrinsics.checkNotNullParameter(performanceTracking, "performanceTracking");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(view, "view");
        performanceTracking.logLoadTime(screenName, view, "", isInitialLoad, isSummoned);
    }

    public final void setActivityActions(@NotNull ActivityActions activityActions) {
        Intrinsics.checkNotNullParameter(activityActions, "<set-?>");
        this.activityActions = activityActions;
    }

    public final void setVirtualQueueRepository(@NotNull VirtualQueueRepository virtualQueueRepository) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "<set-?>");
        this.virtualQueueRepository = virtualQueueRepository;
    }

    public final void setVqAuthenticationManager(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.vqAuthenticationManager = authenticationManager;
    }

    public final void setVqThemer(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }

    public final void setupCommonPullToRefresh(@NotNull PtrDisneyContainer pullToRefreshContainer, @NotNull String loaderTag) {
        Intrinsics.checkNotNullParameter(pullToRefreshContainer, "pullToRefreshContainer");
        Intrinsics.checkNotNullParameter(loaderTag, "loaderTag");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PtrMyQueuesHeader ptrMyQueuesHeader = new PtrMyQueuesHeader(contextRequireContext);
        ptrMyQueuesHeader.setVqThemer(getVqThemer());
        ptrMyQueuesHeader.setLoadingStringType(VQStringType.SelectQueueLoading);
        ptrMyQueuesHeader.configureLoader(loaderTag, Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        pullToRefreshContainer.addPtrUIHandler(ptrMyQueuesHeader);
        pullToRefreshContainer.setHeaderView(ptrMyQueuesHeader);
        pullToRefreshContainer.setEnablePtr(true);
    }

    public final void showDefaultGenericErrorMessage(final boolean shouldGoBack) {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, null, false, 6, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, null, false, 6, null), new p.d() { // from class: com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment.showDefaultGenericErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                r activity;
                if ((shouldGoBack ? this : null) == null || (activity = this.getActivity()) == null) {
                    return;
                }
                activity.onBackPressed();
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    protected final void showErrorBanner(@NotNull String errorMessage, @NotNull String errorTitle, @Nullable p.d listener, boolean enableRetry, boolean isTransactional) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        s.u(errorMessage, "Error: banner message must not be null.", new Object[0]);
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.p0(ERROR_BANNER_TAG) == null) {
            Banner.dismissCurrentBanner();
            Banner.b bVar = new Banner.b(errorMessage, ERROR_BANNER_TAG, getActivity());
            if (listener != null) {
                bVar.c(listener);
            }
            if (!TextUtils.isEmpty(errorTitle)) {
                bVar.C(errorTitle);
            }
            if (enableRetry) {
                bVar.B();
            } else if (isTransactional) {
                bVar.z();
            }
            bVar.y();
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions
    public void showHyperlink(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void showNoNetworkMessage() {
        showErrorBanner("", VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannerNetworkOffline, null, false, 6, null), new p.d() { // from class: com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment.showNoNetworkMessage.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    public final void showPeekView(@NotNull String primaryGuest, @NotNull String swid, @NotNull String instructions) {
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(swid, FragmentConstants.SWID_COPY);
        Intrinsics.checkNotNullParameter(instructions, "instructions");
        requireFragmentManager();
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            PeekViewModalFragment peekViewModalFragmentNewInstance = PeekViewModalFragment.INSTANCE.newInstance(primaryGuest, swid, instructions);
            peekViewModalFragmentNewInstance.show(fragmentManager, peekViewModalFragmentNewInstance.getTag());
        }
    }
}
