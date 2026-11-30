package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import android.animation.Animator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDecorator;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.SelectedAddOnBottomSheetRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.di.AddOnModule;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnBottomSheetViewBinding;
import com.disney.wdpro.dine.ui.databinding.DineUiAddOnFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.AnimationKt;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0001|B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J5\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J-\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b1\u0010/J!\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u0005H\u0016¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0005H\u0016¢\u0006\u0004\b:\u0010\u0004J\u0015\u0010<\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u0016¢\u0006\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R(\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00110^8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010jR\u001b\u0010q\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0016\u0010r\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010sR\u0016\u0010t\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010sR\u001b\u0010x\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010n\u001a\u0004\bv\u0010wR\u0014\u0010{\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u0010z¨\u0006}"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler$Actions;", "<init>", "()V", "", "setupButtons", "setupBottomSheet", "mainRecyclerViewSetup", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowSelectedAddOn;", "state", "showSelectedAddOnBottomSheetState", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowSelectedAddOn;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowCollapsedBottomSheet;", "showCollapsedBottomSheetState", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState$ShowCollapsedBottomSheet;)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "selectedAddOnModels", "showEditableAddOnSelection", "(Ljava/util/List;)V", "hideBottomSheetState", "", "withAnimation", "hasUserAddOnsSelected", "Lkotlin/Function0;", "onAnimationEndBlock", "showMainAddOnListState", "(ZZLkotlin/jvm/functions/Function0;)V", "updateButtonEnabled", "", "updateButtonText", "onUpdateButtonState", "(ZLjava/lang/String;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;", "onAddOnStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnState;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onHeaderClickedToExpand", "onHeaderClickedToCollapse", "onBottomSheetExpanded", "onBottomSheetCollapsed", "onBottomSheetHidden", "isCancelled", "trackActionLeave", "(Z)V", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel;", "activityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "addOnAdapter", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "getAddOnAdapter", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;", "setAddOnAdapter", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnAdapter;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDecorator;", "addOnItemDecorator", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDecorator;", "getAddOnItemDecorator", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDecorator;", "setAddOnItemDecorator", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDecorator;)V", "Lcom/disney/wdpro/commons/adapter/e;", "bottomSheetAdapter", "Lcom/disney/wdpro/commons/adapter/e;", "getBottomSheetAdapter$dine_ui_release", "()Lcom/disney/wdpro/commons/adapter/e;", "setBottomSheetAdapter$dine_ui_release", "(Lcom/disney/wdpro/commons/adapter/e;)V", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler;", "bottomSheetHandler", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnBottomSheetHandler;", "Landroid/animation/Animator;", "bottomSheetBackgroundFadeInAnimator", "Landroid/animation/Animator;", "bottomSheetBackgroundFadeOutAnimator", "", "cancelButtonHeight$delegate", "Lkotlin/Lazy;", "getCancelButtonHeight", "()I", "cancelButtonHeight", "skipButtonText", "Ljava/lang/String;", "continueButtonText", "addOnViewModel$delegate", "getAddOnViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnViewModel;", "addOnViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiAddOnFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,273:1\n41#2,2:274\n29#2:276\n43#2:277\n13#2,3:278\n16#2:282\n13#3:281\n*S KotlinDebug\n*F\n+ 1 AddOnFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment\n*L\n78#1:274,2\n78#1:276\n78#1:277\n67#1:278,3\n67#1:282\n67#1:281\n*E\n"})
public final class AddOnFragment extends KDineBaseFragment implements AddOnBottomSheetHandler.Actions {

    @NotNull
    private static final String ARG_IS_FROM_SEATING_AREA = "ArgIsFromSeatingArea";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long FADE_ANIMATION_DURATION = 200;

    @Nullable
    private DineUiAddOnFragmentBinding _binding;

    @Inject
    public com.disney.wdpro.fnb.commons.k<AddOnViewModel> activityViewModelFactory;

    @Inject
    public AddOnAdapter addOnAdapter;

    @Inject
    public AddOnItemDecorator addOnItemDecorator;

    @Inject
    @Named(AddOnModule.BOTTOM_SHEET_ADD_ON_ADAPTER)
    public com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> bottomSheetAdapter;
    private Animator bottomSheetBackgroundFadeInAnimator;
    private Animator bottomSheetBackgroundFadeOutAnimator;
    private AddOnBottomSheetHandler bottomSheetHandler;
    private String continueButtonText;

    @Inject
    public HeaderActions headerActions;
    private String skipButtonText;
    private String updateButtonText;

    /* JADX INFO: renamed from: cancelButtonHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cancelButtonHeight = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.g
        public final Object invoke() {
            return Integer.valueOf(AddOnFragment.cancelButtonHeight_delegate$lambda$0(this.a));
        }
    });

    /* JADX INFO: renamed from: addOnViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy addOnViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.h
        public final Object invoke() {
            return AddOnFragment.addOnViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment$Companion;", "", "<init>", "()V", "FADE_ANIMATION_DURATION", "", "ARG_IS_FROM_SEATING_AREA", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "withAnimation", "", "noPush", "isFromSeatingArea", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAddOnFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/AddOnFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            return companion.createNavigationEntry(z, z2, z3);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean withAnimation, boolean noPush, boolean isFromSeatingArea) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(AddOnFragment.ARG_IS_FROM_SEATING_AREA, isFromSeatingArea);
            AddOnFragment addOnFragment = new AddOnFragment();
            addOnFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVar = new FragmentNavigationEntry.b(addOnFragment);
            if (noPush) {
                bVar.m();
            }
            if (withAnimation) {
                bVar.withAnimations(new com.disney.wdpro.support.anim.g());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVar.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddOnViewModel addOnViewModel_delegate$lambda$0(AddOnFragment addOnFragment) {
        return (AddOnViewModel) v1.d(addOnFragment, addOnFragment.getActivityViewModelFactory()).a(AddOnViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int cancelButtonHeight_delegate$lambda$0(AddOnFragment addOnFragment) {
        return addOnFragment.getResources().getDimensionPixelSize(R.dimen.hyperion_button_large_min_height);
    }

    private final AddOnViewModel getAddOnViewModel() {
        return (AddOnViewModel) this.addOnViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DineUiAddOnFragmentBinding getBinding() {
        DineUiAddOnFragmentBinding dineUiAddOnFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiAddOnFragmentBinding);
        return dineUiAddOnFragmentBinding;
    }

    private final int getCancelButtonHeight() {
        return ((Number) this.cancelButtonHeight.getValue()).intValue();
    }

    private final void hideBottomSheetState() {
        getAddOnAdapter().removeEmptySpaceAtBottom();
        showMainAddOnListState$default(this, false, false, new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.k
            public final Object invoke() {
                return AddOnFragment.hideBottomSheetState$lambda$0(this.a);
            }
        }, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hideBottomSheetState$lambda$0(AddOnFragment addOnFragment) {
        AddOnBottomSheetHandler addOnBottomSheetHandler = addOnFragment.bottomSheetHandler;
        if (addOnBottomSheetHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            addOnBottomSheetHandler = null;
        }
        addOnBottomSheetHandler.hide();
        return Unit.INSTANCE;
    }

    private final void mainRecyclerViewSetup() {
        RecyclerView recyclerView = getBinding().addOnRecyclerView;
        recyclerView.setAdapter(getAddOnAdapter());
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getAddOnItemDecorator());
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment$mainRecyclerViewSetup$1$1
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                this.this$0.getBinding().addOnStars.animate(dy);
                this.this$0.getBinding().addOnGradient.scroll(dy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAddOnStateChanged(AddOnState state) {
        if (state instanceof AddOnState.InitializeAdapter) {
            getAddOnAdapter().setInitialModelWrapper(((AddOnState.InitializeAdapter) state).getModelWrapper());
            return;
        }
        if (state instanceof AddOnState.UpdateButtonState) {
            AddOnState.UpdateButtonState updateButtonState = (AddOnState.UpdateButtonState) state;
            onUpdateButtonState(updateButtonState.getUpdateButtonEnabled(), updateButtonState.getUpdateButtonText());
            return;
        }
        if (state instanceof AddOnState.ShowSelectedAddOn) {
            showSelectedAddOnBottomSheetState((AddOnState.ShowSelectedAddOn) state);
            return;
        }
        if (state instanceof AddOnState.ShowCollapsedBottomSheet) {
            showCollapsedBottomSheetState((AddOnState.ShowCollapsedBottomSheet) state);
        } else if (state instanceof AddOnState.HideBottomSheet) {
            hideBottomSheetState();
        } else if (state instanceof AddOnState.ShowEditableAddOnSelection) {
            showEditableAddOnSelection(((AddOnState.ShowEditableAddOnSelection) state).getSelectedAddOnModels());
        }
    }

    private final void onUpdateButtonState(boolean updateButtonEnabled, String updateButtonText) {
        HyperionButton hyperionButton = getBinding().mainButton;
        hyperionButton.setEnabled(updateButtonEnabled);
        hyperionButton.setText(updateButtonText);
    }

    private final void setupBottomSheet() {
        com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> bottomSheetAdapter$dine_ui_release = getBottomSheetAdapter$dine_ui_release();
        DineUiAddOnBottomSheetViewBinding dineUiAddOnBottomSheetViewBinding = getBinding().dineAddOnBottomSheet;
        Intrinsics.checkNotNullExpressionValue(dineUiAddOnBottomSheetViewBinding, "dineAddOnBottomSheet");
        this.bottomSheetHandler = new AddOnBottomSheetHandler(bottomSheetAdapter$dine_ui_release, dineUiAddOnBottomSheetViewBinding, this);
        getBinding().addOnBottomSheetBackground.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddOnFragment.setupBottomSheet$lambda$0(this.a, view);
            }
        });
        View view = getBinding().addOnBottomSheetBackground;
        Intrinsics.checkNotNullExpressionValue(view, "addOnBottomSheetBackground");
        this.bottomSheetBackgroundFadeInAnimator = AnimationKt.animatorFadeIn$default(view, FADE_ANIMATION_DURATION, 0.0f, 0.0f, 6, null);
        View view2 = getBinding().addOnBottomSheetBackground;
        Intrinsics.checkNotNullExpressionValue(view2, "addOnBottomSheetBackground");
        this.bottomSheetBackgroundFadeOutAnimator = AnimationKt.animatorFadeOut$default(view2, FADE_ANIMATION_DURATION, 0.0f, 0.0f, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBottomSheet$lambda$0(AddOnFragment addOnFragment, View view) {
        AddOnViewModel addOnViewModel = addOnFragment.getAddOnViewModel();
        AddOnBottomSheetHandler addOnBottomSheetHandler = addOnFragment.bottomSheetHandler;
        if (addOnBottomSheetHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            addOnBottomSheetHandler = null;
        }
        AddOnViewModel.onDismissAddOnSelection$default(addOnViewModel, null, null, addOnBottomSheetHandler.isCartOpen(), 3, null);
    }

    private final void setupButtons() {
        HyperionButton hyperionButton = getBinding().mainButton;
        hyperionButton.setTypeface(com.disney.wdpro.support.font.a.d(hyperionButton.getContext()));
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddOnFragment.setupButtons$lambda$0$0(this.a, view);
            }
        });
        getBinding().cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddOnFragment.setupButtons$lambda$1(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$0$0(AddOnFragment addOnFragment, View view) {
        TextView textView = addOnFragment.getBinding().mainButton;
        AddOnBottomSheetHandler addOnBottomSheetHandler = null;
        if (textView == null) {
            textView = null;
        }
        CharSequence text = textView != null ? textView.getText() : null;
        String str = addOnFragment.continueButtonText;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButtonText");
            str = null;
        }
        if (Intrinsics.areEqual(text, str)) {
            AddOnViewModel addOnViewModel = addOnFragment.getAddOnViewModel();
            AddOnBottomSheetHandler addOnBottomSheetHandler2 = addOnFragment.bottomSheetHandler;
            if (addOnBottomSheetHandler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            } else {
                addOnBottomSheetHandler = addOnBottomSheetHandler2;
            }
            addOnViewModel.trackActionContinue(addOnBottomSheetHandler.isCartOpen());
            addOnFragment.getAddOnViewModel().toConfirmOrPartyMix();
            return;
        }
        String str2 = addOnFragment.skipButtonText;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skipButtonText");
            str2 = null;
        }
        if (Intrinsics.areEqual(text, str2)) {
            addOnFragment.getAddOnViewModel().trackActionSkip();
            addOnFragment.getAddOnViewModel().toConfirmOrPartyMix();
            return;
        }
        AddOnViewModel addOnViewModel2 = addOnFragment.getAddOnViewModel();
        TextView textView2 = addOnFragment.getBinding().mainButton;
        if (textView2 == null) {
            textView2 = null;
        }
        addOnViewModel2.onUpdateButtonClicked(String.valueOf(textView2 != null ? textView2.getText() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$1(AddOnFragment addOnFragment, View view) {
        AddOnViewModel addOnViewModel = addOnFragment.getAddOnViewModel();
        AddOnViewModel.onDismissAddOnSelection$default(addOnViewModel, null, null, false, 7, null);
        addOnViewModel.trackActionCancelAddOnSelection();
    }

    private final void showCollapsedBottomSheetState(final AddOnState.ShowCollapsedBottomSheet state) {
        getAddOnAdapter().showEmptySpaceAtBottom();
        showMainAddOnListState$default(this, false, true, new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.i
            public final Object invoke() {
                return AddOnFragment.showCollapsedBottomSheetState$lambda$0(this.a, state);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCollapsedBottomSheetState$lambda$0(AddOnFragment addOnFragment, AddOnState.ShowCollapsedBottomSheet showCollapsedBottomSheet) {
        AddOnBottomSheetHandler addOnBottomSheetHandler = addOnFragment.bottomSheetHandler;
        if (addOnBottomSheetHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            addOnBottomSheetHandler = null;
        }
        addOnBottomSheetHandler.collapseWithOptions(showCollapsedBottomSheet.getAddOnsSummary());
        return Unit.INSTANCE;
    }

    private final void showEditableAddOnSelection(List<? extends com.disney.wdpro.commons.adapter.g> selectedAddOnModels) {
        AddOnBottomSheetHandler addOnBottomSheetHandler = this.bottomSheetHandler;
        if (addOnBottomSheetHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            addOnBottomSheetHandler = null;
        }
        addOnBottomSheetHandler.showEditableAddOnSelection(selectedAddOnModels);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[PHI: r3
  0x0058: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:17:0x005c, B:12:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    private final void showMainAddOnListState(boolean withAnimation, boolean hasUserAddOnsSelected, final Function0<Unit> onAnimationEndBlock) {
        String str;
        String str2;
        String str3 = null;
        if (withAnimation) {
            HyperionButton hyperionButton = getBinding().cancelButton;
            Intrinsics.checkNotNullExpressionValue(hyperionButton, "cancelButton");
            AddOnFragmentExtKt.hideCancelButtonAnimation(hyperionButton, getCancelButtonHeight(), new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.j
                public final Object invoke() {
                    return AddOnFragment.showMainAddOnListState$lambda$0(onAnimationEndBlock);
                }
            });
            Animator animator = this.bottomSheetBackgroundFadeOutAnimator;
            if (animator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeOutAnimator");
                animator = null;
            }
            animator.start();
        } else {
            View view = getBinding().addOnBottomSheetBackground;
            Intrinsics.checkNotNullExpressionValue(view, "addOnBottomSheetBackground");
            ViewExtensionsKt.setAsGone(view);
            HyperionButton hyperionButton2 = getBinding().cancelButton;
            Intrinsics.checkNotNullExpressionValue(hyperionButton2, "cancelButton");
            ViewExtensionsKt.setAsGone(hyperionButton2);
        }
        HyperionButton hyperionButton3 = getBinding().mainButton;
        hyperionButton3.setEnabled(true);
        if (hasUserAddOnsSelected) {
            str = this.continueButtonText;
            if (str == null) {
                str2 = "continueButtonText";
                Intrinsics.throwUninitializedPropertyAccessException(str2);
            } else {
                str3 = str;
            }
        } else {
            str = this.skipButtonText;
            if (str == null) {
                str2 = "skipButtonText";
                Intrinsics.throwUninitializedPropertyAccessException(str2);
            } else {
                str3 = str;
            }
        }
        hyperionButton3.setText(str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showMainAddOnListState$default(AddOnFragment addOnFragment, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        addOnFragment.showMainAddOnListState(z, z2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMainAddOnListState$lambda$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private final void showSelectedAddOnBottomSheetState(AddOnState.ShowSelectedAddOn state) {
        HyperionButton hyperionButton = getBinding().cancelButton;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "cancelButton");
        SelectedAddOnBottomSheetRecyclerModel addOnInfo = state.getAddOnInfo();
        int cancelButtonHeight = getCancelButtonHeight();
        AddOnBottomSheetHandler addOnBottomSheetHandler = this.bottomSheetHandler;
        Animator animator = null;
        if (addOnBottomSheetHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetHandler");
            addOnBottomSheetHandler = null;
        }
        AddOnFragmentExtKt.showCancelButtonAnimation(hyperionButton, addOnInfo, cancelButtonHeight, addOnBottomSheetHandler);
        View view = getBinding().addOnBottomSheetBackground;
        Intrinsics.checkNotNullExpressionValue(view, "addOnBottomSheetBackground");
        if (!ViewExtensionsKt.isVisible(view)) {
            Animator animator2 = this.bottomSheetBackgroundFadeInAnimator;
            if (animator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeInAnimator");
            } else {
                animator = animator2;
            }
            animator.start();
        }
        onUpdateButtonState(state.getShouldUpdateBeEnabled(), state.getButtonText());
        getAddOnViewModel().trackStateAddOnDetailsExpanded();
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<AddOnViewModel> getActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<AddOnViewModel> kVar = this.activityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    @NotNull
    public final AddOnAdapter getAddOnAdapter() {
        AddOnAdapter addOnAdapter = this.addOnAdapter;
        if (addOnAdapter != null) {
            return addOnAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addOnAdapter");
        return null;
    }

    @NotNull
    public final AddOnItemDecorator getAddOnItemDecorator() {
        AddOnItemDecorator addOnItemDecorator = this.addOnItemDecorator;
        if (addOnItemDecorator != null) {
            return addOnItemDecorator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addOnItemDecorator");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> getBottomSheetAdapter$dine_ui_release() {
        com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar = this.bottomSheetAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomSheetAdapter");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        mainRecyclerViewSetup();
        m0<AddOnState> addOnStateLiveData$dine_ui_release = getAddOnViewModel().getAddOnStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, addOnStateLiveData$dine_ui_release);
        addOnStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onAddOnStateChanged((AddOnState) t);
            }
        });
        AddOnViewModel addOnViewModel = getAddOnViewModel();
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean(ARG_IS_FROM_SEATING_AREA)) {
            z = true;
        }
        addOnViewModel.startFlow(savedInstanceState, z);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler.Actions
    public void onBottomSheetCollapsed() {
        RecyclerView recyclerView = getBinding().addOnRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "addOnRecyclerView");
        ViewExtensionsKt.setImportantForAccessibilityYes(recyclerView);
        getAddOnViewModel().trackAddOnStateLanding();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler.Actions
    public void onBottomSheetExpanded() {
        RecyclerView recyclerView = getBinding().addOnRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "addOnRecyclerView");
        ViewExtensionsKt.setImportantForAccessibilityNoHideDesc(recyclerView);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler.Actions
    public void onBottomSheetHidden() {
        RecyclerView recyclerView = getBinding().addOnRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "addOnRecyclerView");
        ViewExtensionsKt.setImportantForAccessibilityYes(recyclerView);
        getAddOnViewModel().trackAddOnStateLanding();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiAddOnFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler.Actions
    public void onHeaderClickedToCollapse() {
        Animator animator = this.bottomSheetBackgroundFadeInAnimator;
        Animator animator2 = null;
        if (animator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeInAnimator");
            animator = null;
        }
        animator.cancel();
        Animator animator3 = this.bottomSheetBackgroundFadeOutAnimator;
        if (animator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeOutAnimator");
        } else {
            animator2 = animator3;
        }
        animator2.start();
        getAddOnViewModel().trackActionCloseCart();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnBottomSheetHandler.Actions
    public void onHeaderClickedToExpand() {
        Animator animator = this.bottomSheetBackgroundFadeOutAnimator;
        Animator animator2 = null;
        if (animator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeOutAnimator");
            animator = null;
        }
        animator.cancel();
        Animator animator3 = this.bottomSheetBackgroundFadeInAnimator;
        if (animator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBackgroundFadeInAnimator");
        } else {
            animator2 = animator3;
        }
        animator2.start();
        getAddOnViewModel().onEditAddOnsClicked();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getAddOnViewModel().onSaveInstanceState(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getHeaderActions().updateTitle(getString(R.string.dine_enhance_your_reservation));
        String string = getString(R.string.dine_add_on_update);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.updateButtonText = string;
        String string2 = getString(R.string.dine_skip);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.skipButtonText = string2;
        String string3 = getString(R.string.dine_add_on_continue);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.continueButtonText = string3;
        setupButtons();
        setupBottomSheet();
        showMainAddOnListState$default(this, false, false, null, 6, null);
    }

    public final void setActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<AddOnViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.activityViewModelFactory = kVar;
    }

    public final void setAddOnAdapter(@NotNull AddOnAdapter addOnAdapter) {
        Intrinsics.checkNotNullParameter(addOnAdapter, "<set-?>");
        this.addOnAdapter = addOnAdapter;
    }

    public final void setAddOnItemDecorator(@NotNull AddOnItemDecorator addOnItemDecorator) {
        Intrinsics.checkNotNullParameter(addOnItemDecorator, "<set-?>");
        this.addOnItemDecorator = addOnItemDecorator;
    }

    public final void setBottomSheetAdapter$dine_ui_release(@NotNull com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.bottomSheetAdapter = eVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void trackActionLeave(boolean isCancelled) {
        getAddOnViewModel().trackActionLeave(isCancelled);
    }
}
