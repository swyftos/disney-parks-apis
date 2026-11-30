package com.disney.wdpro.dinecheckin.walkup.list;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.FragmentExtKt;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.RecyclerViewExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.checkin.adapter.decorators.DineCheckInLineDividerItemDecoration;
import com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInFragmentWalkUpListLayoutBinding;
import com.disney.wdpro.dinecheckin.dine.adapter.da.CacheViewHolder;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListAdapter;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListStickyHeaderDA;
import com.disney.wdpro.dinecheckin.walkup.list.model.WalkUpListState;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.support.sticky_header.m;
import com.disney.wdpro.support.widget.ProgressWheel;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.k1;
import u8.n0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0097\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004*\u0001]\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J+\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0003R\"\u0010.\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010J\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010G\u001a\u0004\bU\u0010VR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010GR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010GR\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment;", "Lcom/disney/wdpro/dinecheckin/common/BaseDineCheckInFragment;", "<init>", "()V", "", "currentNavDestinationId", "()Ljava/lang/Integer;", "", "isLocationPermissionGranted", "", "startFlow", "(Z)V", "setUpRecyclerView", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "state", "onStateChanged", "(Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;)V", "displayLoadingState", "hideLoadingState", "", "errorMessage", "errorTitle", "displayErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "showLocationServicesRequiredScreen", "onPrecisedLocationEnabled", "onGeolocationValidatorDismissed", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onStop", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dinecheckin_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dinecheckin_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "walkUpListAdapter", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "getWalkUpListAdapter", "()Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;", "setWalkUpListAdapter", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/commons/adapter/g;", "locationServicesDisabledSection", "Lcom/disney/wdpro/commons/adapter/g;", "walkUpListViewModel$delegate", "Lkotlin/Lazy;", "getWalkUpListViewModel", "()Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel;", "walkUpListViewModel", "selectedPartySize", "Ljava/lang/Integer;", "hasStartedInitialFlow", "Z", "shouldRefreshOnResume", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWalkUpListLayoutBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInFragmentWalkUpListLayoutBinding;", "Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeaderItemDecoration$delegate", "getStickyHeaderItemDecoration", "()Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeaderItemDecoration", "Lkotlin/Lazy;", "Landroid/graphics/drawable/Drawable;", "dividerDrawable", "Lcom/disney/wdpro/dinecheckin/checkin/adapter/decorators/DineCheckInLineDividerItemDecoration;", "lineDividerDecorator", "com/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment$errorBannerListener$1;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n41#2,2:224\n29#2:226\n43#2:227\n13#2,3:228\n16#2:232\n13#3:231\n1#4:233\n*S KotlinDebug\n*F\n+ 1 WalkUpListFragment.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragment\n*L\n129#1:224,2\n129#1:226\n129#1:227\n57#1:228,3\n57#1:232\n57#1:231\n*E\n"})
public final class WalkUpListFragment extends BaseDineCheckInFragment {
    public static final int $stable = 8;
    private DineCheckInFragmentWalkUpListLayoutBinding binding;
    private boolean hasStartedInitialFlow;

    @Inject
    public HeaderActions headerActions;

    @Nullable
    private com.disney.wdpro.commons.adapter.g locationServicesDisabledSection;

    @Nullable
    private Integer selectedPartySize;
    private boolean shouldRefreshOnResume;

    @Inject
    public com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel> viewModelFactory;

    @Inject
    public WalkUpListAdapter walkUpListAdapter;

    /* JADX INFO: renamed from: walkUpListViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy walkUpListViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.a
        public final Object invoke() {
            return WalkUpListFragment.walkUpListViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: stickyHeaderItemDecoration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stickyHeaderItemDecoration = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.b
        public final Object invoke() {
            return WalkUpListFragment.stickyHeaderItemDecoration_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<Drawable> dividerDrawable = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.c
        public final Object invoke() {
            return WalkUpListFragment.dividerDrawable$lambda$0(this.a);
        }
    });

    @NotNull
    private final Lazy<DineCheckInLineDividerItemDecoration> lineDividerDecorator = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.d
        public final Object invoke() {
            return WalkUpListFragment.lineDividerDecorator$lambda$0(this.a);
        }
    });

    @NotNull
    private final WalkUpListFragment$errorBannerListener$1 errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment$errorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            Context context = this.this$0.getContext();
            if (context != null) {
                WalkUpListFragment walkUpListFragment = this.this$0;
                walkUpListFragment.getWalkUpListViewModel().startFlow(jm.g.e(context, jm.f.LOCATION), walkUpListFragment.selectedPartySize);
            }
        }
    };

    private final Integer currentNavDestinationId() {
        n0 n0VarA;
        k1 k1VarT;
        r activity = getActivity();
        if (activity == null || (n0VarA = u8.b.a(activity, R.id.walk_up_activity_nav_host_fragment)) == null || (k1VarT = n0VarA.t()) == null) {
            return null;
        }
        return Integer.valueOf(k1VarT.o());
    }

    private final void displayErrorBanner(String errorMessage, String errorTitle) {
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding = this.binding;
        if (dineCheckInFragmentWalkUpListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWalkUpListLayoutBinding.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        ViewExtKt.setAsGone(recyclerView);
        hideLoadingState();
        getWalkUpListViewModel().trackUserAlertAction(errorTitle, errorMessage);
        FragmentExtKt.showBanner(this, errorMessage, this.errorBannerListener, true, errorTitle);
    }

    private final void displayLoadingState() {
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding = this.binding;
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding2 = null;
        if (dineCheckInFragmentWalkUpListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWalkUpListLayoutBinding.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        ViewExtKt.setAsGone(recyclerView);
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding3 = this.binding;
        if (dineCheckInFragmentWalkUpListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInFragmentWalkUpListLayoutBinding2 = dineCheckInFragmentWalkUpListLayoutBinding3;
        }
        ProgressWheel progressWheel = dineCheckInFragmentWalkUpListLayoutBinding2.walkUpListProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "walkUpListProgressWheel");
        ViewExtKt.setAsVisible(progressWheel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable dividerDrawable$lambda$0(WalkUpListFragment walkUpListFragment) {
        Context context = walkUpListFragment.getContext();
        if (context != null) {
            return androidx.core.content.a.getDrawable(context, R.drawable.dine_check_in_line_divider_walk_up);
        }
        return null;
    }

    private final RecyclerView.p getStickyHeaderItemDecoration() {
        return (RecyclerView.p) this.stickyHeaderItemDecoration.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WalkUpListFragmentViewModel getWalkUpListViewModel() {
        return (WalkUpListFragmentViewModel) this.walkUpListViewModel.getValue();
    }

    private final void hideLoadingState() {
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding = this.binding;
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding2 = null;
        if (dineCheckInFragmentWalkUpListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBinding = null;
        }
        ProgressWheel progressWheel = dineCheckInFragmentWalkUpListLayoutBinding.walkUpListProgressWheel;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "walkUpListProgressWheel");
        ViewExtKt.setAsGone(progressWheel);
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding3 = this.binding;
        if (dineCheckInFragmentWalkUpListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dineCheckInFragmentWalkUpListLayoutBinding2 = dineCheckInFragmentWalkUpListLayoutBinding3;
        }
        RecyclerView recyclerView = dineCheckInFragmentWalkUpListLayoutBinding2.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        ViewExtKt.setAsVisible(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineCheckInLineDividerItemDecoration lineDividerDecorator$lambda$0(WalkUpListFragment walkUpListFragment) {
        Drawable drawable = (Drawable) walkUpListFragment.dividerDrawable.getValue();
        if (drawable != null) {
            return new DineCheckInLineDividerItemDecoration(drawable, 0, 0, SetsKt.setOf(new Class[]{WalkUpListStickyHeaderDA.ViewHolder.class, CacheViewHolder.class}));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChanged(WalkUpListState state) {
        if (state instanceof WalkUpListState.DisplayProgressWheel) {
            displayLoadingState();
            return;
        }
        if (state instanceof WalkUpListState.HideProgressWheel) {
            hideLoadingState();
            return;
        }
        if (state instanceof WalkUpListState.DisplayWalkUpList) {
            getWalkUpListAdapter().displayRestaurants(((WalkUpListState.DisplayWalkUpList) state).getModelWrapper().toRecyclerViewTypeList());
            return;
        }
        if (state instanceof WalkUpListState.DisplayErrorBanner) {
            WalkUpListState.DisplayErrorBanner displayErrorBanner = (WalkUpListState.DisplayErrorBanner) state;
            displayErrorBanner(displayErrorBanner.getErrorMessage(), displayErrorBanner.getErrorTitle());
        } else if (state instanceof WalkUpListState.DisplayLocationPermission) {
            this.locationServicesDisabledSection = ((WalkUpListState.DisplayLocationPermission) state).getModelWrapper().getLocationServicesDisabledSection();
            handleLocationServicesRequired();
        } else if (state instanceof WalkUpListState.RequestLocationPermission) {
            z.i(this, BaseDineCheckInFragment.REQUEST_CODE_LOCATION_PERMISSION, this, new jm.f[]{jm.f.LOCATION});
        }
    }

    private final void setUpRecyclerView() {
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding = this.binding;
        if (dineCheckInFragmentWalkUpListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWalkUpListLayoutBinding.walkUpListRecyclerView;
        recyclerView.setAdapter(getWalkUpListAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        DineCheckInLineDividerItemDecoration dineCheckInLineDividerItemDecoration = (DineCheckInLineDividerItemDecoration) this.lineDividerDecorator.getValue();
        if (dineCheckInLineDividerItemDecoration != null) {
            Intrinsics.checkNotNull(recyclerView);
            RecyclerViewExtKt.reAddItemDecoration(recyclerView, dineCheckInLineDividerItemDecoration);
        }
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtKt.reAddItemDecoration(recyclerView, getStickyHeaderItemDecoration());
    }

    private final void startFlow(boolean isLocationPermissionGranted) {
        getWalkUpListViewModel().startFlow(isLocationPermissionGranted, this.selectedPartySize);
        HeaderActions headerActions$dinecheckin_release = getHeaderActions$dinecheckin_release();
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        headerActions$dinecheckin_release.updateTitle(dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getWalkUpListScreenTitle() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m stickyHeaderItemDecoration_delegate$lambda$0(WalkUpListFragment walkUpListFragment) {
        return new m(walkUpListFragment.getWalkUpListAdapter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpListFragmentViewModel walkUpListViewModel_delegate$lambda$0(WalkUpListFragment walkUpListFragment) {
        return (WalkUpListFragmentViewModel) v1.d(walkUpListFragment, walkUpListFragment.getViewModelFactory()).a(WalkUpListFragmentViewModel.class);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull jm.f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull jm.f fVar) {
        super.deniedPermanently(fVar);
    }

    @NotNull
    public final HeaderActions getHeaderActions$dinecheckin_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final WalkUpListAdapter getWalkUpListAdapter() {
        WalkUpListAdapter walkUpListAdapter = this.walkUpListAdapter;
        if (walkUpListAdapter != null) {
            return walkUpListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walkUpListAdapter");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        m0<WalkUpListState> stateLiveData$dinecheckin_release = getWalkUpListViewModel().getStateLiveData$dinecheckin_release();
        ViewModelExtKt.unObserve(this, stateLiveData$dinecheckin_release);
        stateLiveData$dinecheckin_release.observe(this, new s0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChanged((WalkUpListState) t);
            }
        });
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBindingInflate = DineCheckInFragmentWalkUpListLayoutBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInFragmentWalkUpListLayoutBindingInflate, "inflate(...)");
        this.binding = dineCheckInFragmentWalkUpListLayoutBindingInflate;
        if (dineCheckInFragmentWalkUpListLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBindingInflate = null;
        }
        FrameLayout root = dineCheckInFragmentWalkUpListLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onGeolocationValidatorDismissed() {
        getWalkUpListViewModel().recordPermissionDeniedEvent();
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public void onPause() {
        super.onPause();
        Integer numCurrentNavDestinationId = currentNavDestinationId();
        int i = R.id.waitTimeFragment;
        if (numCurrentNavDestinationId != null && numCurrentNavDestinationId.intValue() == i) {
            this.shouldRefreshOnResume = true;
        }
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void onPrecisedLocationEnabled() {
        getWalkUpListViewModel().recordPermissionEnabledEvent();
        startFlow(true);
    }

    public void onResume() {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            boolean zE = jm.g.e(context, jm.f.LOCATION);
            if (!this.hasStartedInitialFlow) {
                this.hasStartedInitialFlow = true;
                startFlow(zE);
            } else if (this.shouldRefreshOnResume) {
                this.shouldRefreshOnResume = false;
                startFlow(zE);
            }
        }
    }

    public void onStart() {
        super.onStart();
        setUpRecyclerView();
    }

    public void onStop() {
        DineCheckInFragmentWalkUpListLayoutBinding dineCheckInFragmentWalkUpListLayoutBinding = this.binding;
        if (dineCheckInFragmentWalkUpListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInFragmentWalkUpListLayoutBinding = null;
        }
        RecyclerView recyclerView = dineCheckInFragmentWalkUpListLayoutBinding.walkUpListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "walkUpListRecyclerView");
        RecyclerViewExtKt.clear(recyclerView);
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.selectedPartySize = Integer.valueOf(WalkUpListFragmentArgs.fromBundle(arguments).getPartySize());
        }
    }

    public final void setHeaderActions$dinecheckin_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<WalkUpListFragmentViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void setWalkUpListAdapter(@NotNull WalkUpListAdapter walkUpListAdapter) {
        Intrinsics.checkNotNullParameter(walkUpListAdapter, "<set-?>");
        this.walkUpListAdapter = walkUpListAdapter;
    }

    @Override // com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public void showLocationServicesRequiredScreen() {
        getWalkUpListViewModel().recordPermissionDisabledEvent();
        HeaderActions headerActions$dinecheckin_release = getHeaderActions$dinecheckin_release();
        DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
        headerActions$dinecheckin_release.updateTitle(dineCheckInCopyProvider != null ? dineCheckInCopyProvider.getLocationServicesDisabledScreenTitle() : null);
        com.disney.wdpro.commons.adapter.g gVar = this.locationServicesDisabledSection;
        if (gVar != null) {
            getWalkUpListAdapter().displayLocationServicesDisabled(gVar);
        }
    }
}
