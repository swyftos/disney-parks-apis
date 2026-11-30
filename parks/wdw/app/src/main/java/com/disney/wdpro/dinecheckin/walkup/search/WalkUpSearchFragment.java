package com.disney.wdpro.dinecheckin.walkup.search;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cn.g;
import com.disney.wdpro.commons.monitor.ContextExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.RecyclerViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInWalkUpSearchFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LandingMessageRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.model.PreciseLocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultsAdapter;
import com.disney.wdpro.dinecheckin.walkup.search.model.WalkUpSearchState;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.support.anim.f;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.permissions.z;
import com.google.common.base.p;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 p2\u00020\u0001:\u0002qpB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010+\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0003J\u0019\u0010/\u001a\u00020.2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00042\u0006\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b7\u00106J+\u0010?\u001a\u00020>2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\u00042\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u0010\u0003J\u000f\u0010E\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\u0003J\u000f\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bF\u0010\u0003J\u000f\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\u0003J-\u0010M\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u000f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020 0I2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR(\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010o\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n¨\u0006r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment;", "Lcom/disney/wdpro/dinecheckin/walkup/BaseWalkUpFragment;", "<init>", "()V", "", "startFlow", "setUpRecyclerView", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "searchState", "onStateUpdate", "(Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;)V", "openLocationSettings", "", "isLocationPermissionGranted", "isCourseLocationPermissionGranted", "", "partySize", "navigateToLogin", "(ZZLjava/lang/Integer;)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "createLoginNavigationEntry", "(Landroid/content/Context;ZZLjava/lang/Integer;)Lcom/disney/wdpro/profile_ui/lightbox/LightBoxNavigationEntry;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;", "loaderMessageModel", "onLoadingResultsState", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/LoaderMessageDA$Model;)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;", "landingMessageRecyclerModel", "onWalkUpListUnavailableState", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LandingMessageRecyclerModel;)V", "", "titleHeader", "headerRestaurantsNearMe", "headerOtherLocations", "", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "searchResultListNearMe", "searchResultListOtherLocations", "noNearRestaurants", "noOtherRestaurants", "disclaimer", "onAvailabilitySuccessState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "setRecyclerScroll", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$ActionsListener;", "getActionsListener", "(Landroid/content/Context;)Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$ActionsListener;", "isEnableInputWidgets", "onLoadingState", "(Z)V", "item", "onResultCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "onJoinWalkUpListSelected", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "showLocationServicesRequiredScreen", "onPrecisedLocationEnabled", "onStart", "onStop", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpSearchFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInWalkUpSearchFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "walkUpSearchResultsAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "getWalkUpSearchResultsAdapter", "()Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;", "setWalkUpSearchResultsAdapter", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultsAdapter;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "locationServicesRecyclerModel", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/PreciseLocationServicesRecyclerModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel;", "viewModel", "Companion", "ActionsListener", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,323:1\n41#2,2:324\n29#2:326\n43#2:327\n13#2,3:328\n16#2:332\n13#3:331\n*S KotlinDebug\n*F\n+ 1 WalkUpSearchFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment\n*L\n82#1:324,2\n82#1:326\n82#1:327\n62#1:328,3\n62#1:332\n62#1:331\n*E\n"})
public final class WalkUpSearchFragment extends BaseWalkUpFragment {

    @NotNull
    private static final String ARG_PARTY_SIZE = "ArgPartySize";
    public static final int REQUEST_PRECISE_CODE_LOCATION_PERMISSION = 2024;
    private DineCheckInWalkUpSearchFragmentBinding binding;

    @Nullable
    private PreciseLocationServicesRecyclerModel locationServicesRecyclerModel;

    @Inject
    public ProfileConfiguration profileConfiguration;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.a
        public final Object invoke() {
            return WalkUpSearchFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<WalkUpSearchViewModel> viewModelFactory;

    @Inject
    public WalkUpSearchResultsAdapter walkUpSearchResultsAdapter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$ActionsListener;", "", "onLoadingState", "", "isEnableInputWidgets", "", "onResultCardSelected", "item", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onLoadingState(boolean isEnableInputWidgets);

        void onResultCardSelected(@NotNull WalkUpSearchResultDA.Model item);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$Companion;", "", "<init>", "()V", "ARG_PARTY_SIZE", "", "REQUEST_PRECISE_CODE_LOCATION_PERMISSION", "", "newInstance", "Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment;", "partySize", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWalkUpSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,323:1\n1#2:324\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WalkUpSearchFragment newInstance(int partySize) {
            Bundle bundle = new Bundle();
            bundle.putInt(WalkUpSearchFragment.ARG_PARTY_SIZE, partySize);
            WalkUpSearchFragment walkUpSearchFragment = new WalkUpSearchFragment();
            walkUpSearchFragment.setArguments(bundle);
            return walkUpSearchFragment;
        }

        private Companion() {
        }
    }

    private final LightBoxNavigationEntry createLoginNavigationEntry(Context context, boolean isLocationPermissionGranted, boolean isCourseLocationPermissionGranted, Integer partySize) {
        return getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(context).withAnimations(new f()).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment.createLoginNavigationEntry.1
            public boolean onCancel() {
                r activity = WalkUpSearchFragment.this.getActivity();
                if (activity == null) {
                    return true;
                }
                activity.finish();
                return true;
            }

            public boolean onError() {
                r activity = WalkUpSearchFragment.this.getActivity();
                if (activity == null) {
                    return true;
                }
                activity.finish();
                return true;
            }

            public boolean onSuccess() {
                WalkUpSearchFragment.this.getViewModel().loadResults();
                return true;
            }
        }).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ActionsListener getActionsListener(Context context) {
        if (context instanceof ActionsListener) {
            return (ActionsListener) context;
        }
        throw new IllegalStateException("Context must implement ActionsListener.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WalkUpSearchViewModel getViewModel() {
        return (WalkUpSearchViewModel) this.viewModel.getValue();
    }

    private final void navigateToLogin(boolean isLocationPermissionGranted, boolean isCourseLocationPermissionGranted, Integer partySize) {
        com.disney.wdpro.aligator.c navigator;
        Context context = getContext();
        if (context == null || (navigator = getNavigator()) == null) {
            return;
        }
        navigator.o(createLoginNavigationEntry(context, isLocationPermissionGranted, isCourseLocationPermissionGranted, partySize));
    }

    private final void onAvailabilitySuccessState(String titleHeader, String headerRestaurantsNearMe, String headerOtherLocations, List<WalkUpSearchResultDA.Model> searchResultListNearMe, List<WalkUpSearchResultDA.Model> searchResultListOtherLocations, String noNearRestaurants, String noOtherRestaurants, String disclaimer) {
        onLoadingState(true);
        getWalkUpSearchResultsAdapter().resultsWalkUpList(titleHeader, headerRestaurantsNearMe, headerOtherLocations, searchResultListNearMe, searchResultListOtherLocations, noNearRestaurants, noOtherRestaurants, disclaimer);
        setRecyclerScroll();
        getViewModel().trackActionSelectTime(getWalkUpSearchResultsAdapter().getWalkUpSearchResultDAModels());
    }

    private final void onJoinWalkUpListSelected(WalkUpSearchResultDA.Model item) {
        p partySize;
        com.disney.wdpro.aligator.c navigator = getNavigator();
        if (navigator != null) {
            WalkUpListActivity.Companion companion = WalkUpListActivity.INSTANCE;
            Activity activityH = navigator.h();
            Intrinsics.checkNotNullExpressionValue(activityH, "getActivity(...)");
            String id = item.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            navigator.o(WalkUpListActivity.Companion.newNavigationEntry$default(companion, activityH, id, (waitTimeStatus == null || (partySize = waitTimeStatus.getPartySize()) == null) ? null : (Integer) partySize.c(), null, null, WalkUpListActivity.WaitTimeEntryPoint.SEARCH, 24, null));
        }
    }

    private final void onLoadingResultsState(LoaderMessageDA.Model loaderMessageModel) {
        Banner.dismissCurrentBanner();
        onLoadingState(false);
        getWalkUpSearchResultsAdapter().loadingResults(loaderMessageModel);
    }

    private final void onLoadingState(boolean isEnableInputWidgets) {
        ActionsListener actionsListener = getActionsListener(getActivity());
        if (actionsListener == null) {
            actionsListener = null;
        }
        if (actionsListener != null) {
            actionsListener.onLoadingState(isEnableInputWidgets);
        }
    }

    private final void onResultCardSelected(WalkUpSearchResultDA.Model item) {
        ActionsListener actionsListener = getActionsListener(getActivity());
        if (actionsListener == null) {
            actionsListener = null;
        }
        if (actionsListener != null) {
            actionsListener.onResultCardSelected(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateUpdate(WalkUpSearchState searchState) {
        if (searchState instanceof WalkUpSearchState.RequestLocationPermission) {
            z.i(this, REQUEST_PRECISE_CODE_LOCATION_PERMISSION, this, new cn.f[]{cn.f.LOCATION});
            return;
        }
        if (searchState instanceof WalkUpSearchState.LoadingResults) {
            onLoadingResultsState(((WalkUpSearchState.LoadingResults) searchState).getLoaderMessageModel());
            return;
        }
        if (searchState instanceof WalkUpSearchState.PreciseLocationServices) {
            this.locationServicesRecyclerModel = ((WalkUpSearchState.PreciseLocationServices) searchState).getPreciseLocationServicesRecyclerModel();
            showLocationServicesRequiredScreen();
            return;
        }
        if (searchState instanceof WalkUpSearchState.WalkUpListUnavailable) {
            onWalkUpListUnavailableState(((WalkUpSearchState.WalkUpListUnavailable) searchState).getLandingMessageRecyclerModel());
            return;
        }
        if (searchState instanceof WalkUpSearchState.AvailabilitySuccess) {
            WalkUpSearchState.AvailabilitySuccess availabilitySuccess = (WalkUpSearchState.AvailabilitySuccess) searchState;
            onAvailabilitySuccessState(availabilitySuccess.getTitleHeader(), availabilitySuccess.getHeaderRestaurantsNearMe(), availabilitySuccess.getHeaderOtherLocations(), availabilitySuccess.getResultsNearMe(), availabilitySuccess.getResultsOtherLocations(), availabilitySuccess.getNoNearRestaurants(), availabilitySuccess.getNoOtherRestaurants(), availabilitySuccess.getDisclaimer());
            return;
        }
        if (searchState instanceof WalkUpSearchState.ResultCardSelected) {
            onResultCardSelected(((WalkUpSearchState.ResultCardSelected) searchState).getItem());
            return;
        }
        if (searchState instanceof WalkUpSearchState.JoinWalkUpListSelected) {
            onJoinWalkUpListSelected(((WalkUpSearchState.JoinWalkUpListSelected) searchState).getItem());
            return;
        }
        if (searchState instanceof WalkUpSearchState.NavigateToLogin) {
            WalkUpSearchState.NavigateToLogin navigateToLogin = (WalkUpSearchState.NavigateToLogin) searchState;
            navigateToLogin(navigateToLogin.getIsLocationPermissionGranted(), navigateToLogin.getIsCourseLocationPermissionGranted(), navigateToLogin.getPartySize());
        } else if (searchState instanceof WalkUpSearchState.OpenAppSettings) {
            openLocationSettings();
        }
    }

    private final void onWalkUpListUnavailableState(LandingMessageRecyclerModel landingMessageRecyclerModel) {
        onLoadingState(true);
        getWalkUpSearchResultsAdapter().walkUpListUnavailable(landingMessageRecyclerModel);
        setRecyclerScroll();
    }

    private final void openLocationSettings() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r activity = getActivity();
        intent.setData(Uri.fromParts("package", activity != null ? activity.getPackageName() : null, null));
        intent.setFlags(268435456);
        startActivity(intent);
    }

    private final void setRecyclerScroll() {
        DineCheckInWalkUpSearchFragmentBinding dineCheckInWalkUpSearchFragmentBinding = this.binding;
        if (dineCheckInWalkUpSearchFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpSearchFragmentBinding = null;
        }
        dineCheckInWalkUpSearchFragmentBinding.walkUpSearchResultsRecyclerView.scrollToPosition(0);
    }

    private final void setUpRecyclerView() {
        DineCheckInWalkUpSearchFragmentBinding dineCheckInWalkUpSearchFragmentBinding = this.binding;
        if (dineCheckInWalkUpSearchFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpSearchFragmentBinding = null;
        }
        RecyclerView recyclerView = dineCheckInWalkUpSearchFragmentBinding.walkUpSearchResultsRecyclerView;
        recyclerView.setAdapter(getWalkUpSearchResultsAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
    }

    private final void startFlow() {
        Context context = getContext();
        if (context != null) {
            WalkUpSearchViewModel viewModel = getViewModel();
            boolean zE = g.e(context, cn.f.LOCATION);
            boolean zE2 = g.e(context, cn.f.LOCATION_COURSE);
            Bundle arguments = getArguments();
            viewModel.startFlow(zE, zE2, arguments != null ? Integer.valueOf(arguments.getInt(ARG_PARTY_SIZE)) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpSearchViewModel viewModel_delegate$lambda$0(WalkUpSearchFragment walkUpSearchFragment) {
        return (WalkUpSearchViewModel) v1.d(walkUpSearchFragment, walkUpSearchFragment.getViewModelFactory()).a(WalkUpSearchViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull cn.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull cn.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final k<WalkUpSearchViewModel> getViewModelFactory() {
        k<WalkUpSearchViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final WalkUpSearchResultsAdapter getWalkUpSearchResultsAdapter() {
        WalkUpSearchResultsAdapter walkUpSearchResultsAdapter = this.walkUpSearchResultsAdapter;
        if (walkUpSearchResultsAdapter != null) {
            return walkUpSearchResultsAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walkUpSearchResultsAdapter");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        m0<WalkUpSearchState> stateLiveData$dinecheckin_release = getViewModel().getStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, stateLiveData$dinecheckin_release);
        stateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateUpdate((WalkUpSearchState) t);
            }
        });
        startFlow();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.BaseWalkUpFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getViewModel());
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInWalkUpSearchFragmentBinding dineCheckInWalkUpSearchFragmentBindingInflate = DineCheckInWalkUpSearchFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInWalkUpSearchFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInWalkUpSearchFragmentBindingInflate;
        if (dineCheckInWalkUpSearchFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpSearchFragmentBindingInflate = null;
        }
        RecyclerView root = dineCheckInWalkUpSearchFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onPrecisedLocationEnabled() {
        Context context = getContext();
        if (context != null) {
            getViewModel().onPermissionGranted(g.e(context, cn.f.LOCATION), g.e(context, cn.f.LOCATION_COURSE));
        }
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 2024) {
            if (Build.VERSION.SDK_INT < 31) {
                showPermissionsDialog$dinecheckin_release(permissions, grantResults);
                return;
            }
            if (ContextExtKt.isLocationPermissionTotallyDisabled(getContext())) {
                showDialogSettingsWhenLocationPermissionsAreDenied$dinecheckin_release();
            } else if (GeneralExtKt.isPreciseLocationEnabled(grantResults)) {
                onPrecisedLocationEnabled();
            } else {
                getViewModel().locationServicesState$dinecheckin_release();
            }
        }
    }

    public void onStart() {
        super.onStart();
        setUpRecyclerView();
    }

    public void onStop() {
        DineCheckInWalkUpSearchFragmentBinding dineCheckInWalkUpSearchFragmentBinding = this.binding;
        if (dineCheckInWalkUpSearchFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInWalkUpSearchFragmentBinding = null;
        }
        RecyclerView recyclerView = dineCheckInWalkUpSearchFragmentBinding.walkUpSearchResultsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpSearchResultsRecyclerView");
        RecyclerViewExtKt.clear(recyclerView);
        super.onStop();
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setViewModelFactory(@NotNull k<WalkUpSearchViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void setWalkUpSearchResultsAdapter(@NotNull WalkUpSearchResultsAdapter walkUpSearchResultsAdapter) {
        Intrinsics.checkNotNullParameter(walkUpSearchResultsAdapter, "<set-?>");
        this.walkUpSearchResultsAdapter = walkUpSearchResultsAdapter;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void showLocationServicesRequiredScreen() {
        getViewModel().recordPermissionDisabledEvent();
        onLoadingState(true);
        PreciseLocationServicesRecyclerModel preciseLocationServicesRecyclerModel = this.locationServicesRecyclerModel;
        if (preciseLocationServicesRecyclerModel != null) {
            getWalkUpSearchResultsAdapter().locationServices(preciseLocationServicesRecyclerModel);
        }
        setRecyclerScroll();
    }
}
