package com.disney.wdpro.dine.mvvm.conflict;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.view.BackKeyListener;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionAdapter;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dine.service.manager.error.BookingApiErrorType;
import com.disney.wdpro.dine.service.manager.error.BookingErrorMessageHandler;
import com.disney.wdpro.dine.service.manager.error.ErrorMessage;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiConflictResolutionFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0003\n\u0002\b\b*\u0002mp\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0001vB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00072\u0006\u00100\u001a\u00020&H\u0016¢\u0006\u0004\b1\u0010/J\u000f\u00102\u001a\u00020\u0007H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u00104J)\u00109\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0004\b9\u0010:R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR(\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010_\u001a\b\u0012\u0004\u0012\u00020^0V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010Y\u001a\u0004\b`\u0010[\"\u0004\ba\u0010]R\u0016\u0010b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010l\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010e\u001a\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bs\u0010t¨\u0006w"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/BackKeyListener;", "<init>", "()V", "", "resultCode", "", "onLoginResult", "(Ljava/lang/Integer;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;", "state", "onConflictStateChanged", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$StartConflictFlow;", "startConflictFlow", "onStartConflictFlowState", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$StartConflictFlow;)V", "onDoubleConflictWarningState", "showLoadingState", "hideLoadingState", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderError;", "onCreateDineOrderErrorState", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionState$CreateDineOrderError;)V", "", "isFromSeatingArea", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "getGenericErrorMessage", "(Z)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "trackConflictChooseReservation", "", "assistanceNumber", "onPhoneClicked", "(Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "isBackPressHandled", "()Z", "transit", "enter", "nextAnim", "Landroid/view/animation/Animation;", "onCreateAnimation", "(IZI)Landroid/view/animation/Animation;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConflictResolutionFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiConflictResolutionFragmentBinding;", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "bookingErrorMessageHandler", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "getBookingErrorMessageHandler", "()Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "setBookingErrorMessageHandler", "(Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;)V", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "conflictAdapter", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "getConflictAdapter", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;", "setConflictAdapter", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionAdapter;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel;", "conflictResolutionViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getConflictResolutionViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setConflictResolutionViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModelFactory", "getDineActivityViewModelFactory", "setDineActivityViewModelFactory", "disableExitAnimation", "Z", "conflictResolutionViewModel$delegate", "Lkotlin/Lazy;", "getConflictResolutionViewModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionViewModel;", "conflictResolutionViewModel", "dineActivityViewModel$delegate", "getDineActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModel", "com/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment$dinnerShowErrorListener$1", "dinnerShowErrorListener", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment$dinnerShowErrorListener$1;", "com/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment$createDineOrderErrorListener$1", "createDineOrderErrorListener", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment$createDineOrderErrorListener$1;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiConflictResolutionFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictResolutionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictResolutionFragment.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,218:1\n41#2,2:219\n29#2:221\n43#2:222\n41#2,2:223\n29#2:225\n43#2:226\n13#2,3:228\n16#2:232\n19#2,3:233\n22#2:237\n1#3:227\n13#4:231\n19#5:236\n*S KotlinDebug\n*F\n+ 1 ConflictResolutionFragment.kt\ncom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment\n*L\n83#1:219,2\n83#1:221\n83#1:222\n84#1:223,2\n84#1:225\n84#1:226\n56#1:228,3\n56#1:232\n60#1:233,3\n60#1:237\n56#1:231\n60#1:236\n*E\n"})
public final class ConflictResolutionFragment extends KDineBaseFragment implements BackKeyListener {

    @NotNull
    private static final String ARG_IS_FROM_SEATING_AREA = "ArgIsFromSeatingArea";

    @NotNull
    private static final String CONFLICT_RESERVATION_ITEM = "conflict_reservation_item";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DineUiConflictResolutionFragmentBinding _binding;

    @Inject
    public BookingErrorMessageHandler bookingErrorMessageHandler;

    @Inject
    public ConflictResolutionAdapter conflictAdapter;

    @Inject
    public k<ConflictResolutionViewModel> conflictResolutionViewModelFactory;

    @Inject
    public k<CommonActivityViewModel> dineActivityViewModelFactory;
    private boolean disableExitAnimation;
    private com.disney.wdpro.support.recyclerview.fade.c fadeRecyclerViewItems;

    @Inject
    public HeaderActions headerActions;

    /* JADX INFO: renamed from: conflictResolutionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy conflictResolutionViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.conflict.a
        public final Object invoke() {
            return ConflictResolutionFragment.conflictResolutionViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: dineActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.conflict.b
        public final Object invoke() {
            return ConflictResolutionFragment.dineActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final ConflictResolutionFragment$dinnerShowErrorListener$1 dinnerShowErrorListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment$dinnerShowErrorListener$1
        public void onErrorBannerDismiss(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.this$0.getConflictResolutionViewModel().exitFlow();
        }

        public void onErrorBannerRetry(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
    };

    @NotNull
    private final ConflictResolutionFragment$createDineOrderErrorListener$1 createDineOrderErrorListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment$createDineOrderErrorListener$1
        public void onErrorBannerDismiss(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        public void onErrorBannerRetry(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
    };

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment$Companion;", "", "<init>", "()V", "CONFLICT_RESERVATION_ITEM", "", "ARG_IS_FROM_SEATING_AREA", "newInstance", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionFragment;", "conflictResolutionReservationItem", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "isFromSeatingArea", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ConflictResolutionFragment newInstance$default(Companion companion, ConflictResolutionModel conflictResolutionModel, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.newInstance(conflictResolutionModel, z);
        }

        @NotNull
        public final ConflictResolutionFragment newInstance(@NotNull ConflictResolutionModel conflictResolutionReservationItem, boolean isFromSeatingArea) {
            Intrinsics.checkNotNullParameter(conflictResolutionReservationItem, "conflictResolutionReservationItem");
            ConflictResolutionFragment conflictResolutionFragment = new ConflictResolutionFragment();
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(ConflictResolutionFragment.CONFLICT_RESERVATION_ITEM, conflictResolutionReservationItem);
            bundle.putBoolean(ConflictResolutionFragment.ARG_IS_FROM_SEATING_AREA, isFromSeatingArea);
            conflictResolutionFragment.setArguments(bundle);
            return conflictResolutionFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConflictResolutionViewModel conflictResolutionViewModel_delegate$lambda$0(ConflictResolutionFragment conflictResolutionFragment) {
        return (ConflictResolutionViewModel) v1.d(conflictResolutionFragment, conflictResolutionFragment.getConflictResolutionViewModelFactory()).a(ConflictResolutionViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel dineActivityViewModel_delegate$lambda$0(ConflictResolutionFragment conflictResolutionFragment) {
        r rVarRequireActivity = conflictResolutionFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, conflictResolutionFragment.getDineActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    private final DineUiConflictResolutionFragmentBinding getBinding() {
        DineUiConflictResolutionFragmentBinding dineUiConflictResolutionFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiConflictResolutionFragmentBinding);
        return dineUiConflictResolutionFragmentBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ConflictResolutionViewModel getConflictResolutionViewModel() {
        return (ConflictResolutionViewModel) this.conflictResolutionViewModel.getValue();
    }

    private final CommonActivityViewModel getDineActivityViewModel() {
        return (CommonActivityViewModel) this.dineActivityViewModel.getValue();
    }

    private final ErrorMessage getGenericErrorMessage(boolean isFromSeatingArea) {
        return isFromSeatingArea ? BookingErrorMessageHandler.getMessage$default(getBookingErrorMessageHandler(), BookingApiErrorType.UNKNOWN_DINNER_SHOW_CREATE_ORDER_ERROR, null, null, 6, null) : BookingErrorMessageHandler.getMessage$default(getBookingErrorMessageHandler(), BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR, null, null, 6, null);
    }

    private final void hideLoadingState() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
        getBinding().conflictLoader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConflictStateChanged(ConflictResolutionState state) {
        if (state instanceof ConflictResolutionState.StartConflictFlow) {
            onStartConflictFlowState((ConflictResolutionState.StartConflictFlow) state);
            return;
        }
        if (state instanceof ConflictResolutionState.DoubleConflictWarning) {
            onDoubleConflictWarningState();
            return;
        }
        if (state instanceof ConflictResolutionState.DoubleConflictPhoneClicked) {
            onPhoneClicked(((ConflictResolutionState.DoubleConflictPhoneClicked) state).getAssistanceNumber());
            return;
        }
        if (state instanceof ConflictResolutionState.Loading) {
            showLoadingState();
            return;
        }
        if (state instanceof ConflictResolutionState.CreateDineOrderError) {
            onCreateDineOrderErrorState((ConflictResolutionState.CreateDineOrderError) state);
        } else if (state instanceof ConflictResolutionState.TrackConflictChooseReservation) {
            trackConflictChooseReservation();
        } else if (state instanceof ConflictResolutionState.CreateDineOrderSuccess) {
            this.disableExitAnimation = ((ConflictResolutionState.CreateDineOrderSuccess) state).getDisableExitAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    private final void onCreateDineOrderErrorState(ConflictResolutionState.CreateDineOrderError state) {
        ErrorMessage genericErrorMessage;
        SearchResultTimeModel resultTimeModel;
        hideLoadingState();
        Bundle arguments = getArguments();
        boolean zAreEqual = arguments != null ? Intrinsics.areEqual(arguments.get(ARG_IS_FROM_SEATING_AREA), Boolean.TRUE) : false;
        Bundle arguments2 = getArguments();
        ConflictResolutionModel conflictResolutionModel = arguments2 != null ? (ConflictResolutionModel) arguments2.getParcelable(CONFLICT_RESERVATION_ITEM) : null;
        BookingErrorMessageHandler.BookingFlow bookingFlow = zAreEqual ? BookingErrorMessageHandler.BookingFlow.DINNER_SHOW_CREATE_ORDER : BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_CREATE_ORDER;
        Throwable throwable = state.getThrowable();
        if (throwable != null) {
            genericErrorMessage = BookingErrorMessageHandler.processError$default(getBookingErrorMessageHandler(), throwable, bookingFlow, (conflictResolutionModel == null || (resultTimeModel = conflictResolutionModel.getResultTimeModel()) == null) ? null : resultTimeModel.getFormattedTime(), null, 8, null);
            if (genericErrorMessage == null) {
                genericErrorMessage = getGenericErrorMessage(zAreEqual);
            }
        } else {
            genericErrorMessage = getGenericErrorMessage(zAreEqual);
        }
        FragmentExtensionsKt.showBanner(this, genericErrorMessage.getBody(), zAreEqual ? this.dinnerShowErrorListener : this.createDineOrderErrorListener, false, genericErrorMessage.getTitle());
        getConflictResolutionViewModel().trackActionUserAlertForError(genericErrorMessage.getTitle(), genericErrorMessage.getBody(), conflictResolutionModel != null ? conflictResolutionModel.getSelectedDateCalendar() : null, conflictResolutionModel != null ? conflictResolutionModel.getPartySize() : 0);
    }

    private final void onDoubleConflictWarningState() {
        getConflictAdapter().updateCurrentConflictItem();
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(CollectionsKt.listOf(new Integer[]{Integer.valueOf(getConflictAdapter().getHeaderItemPosition()), Integer.valueOf(getConflictAdapter().getCurrentConflictItemPosition())}), false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getConflictResolutionViewModel().onLoginResult(resultCode);
    }

    private final void onPhoneClicked(String assistanceNumber) {
        Context context = getContext();
        if (context != null) {
            ContextUtils.callPhoneNumber(context, assistanceNumber);
        }
    }

    private final void onStartConflictFlowState(ConflictResolutionState.StartConflictFlow startConflictFlow) {
        getConflictAdapter().setModelWrapper(startConflictFlow.getConflictResolutionModelWrapper());
        getConflictResolutionViewModel().onConflictFlowInitialized();
    }

    private final void showLoadingState() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(CollectionsKt.emptyList(), true, true);
        getBinding().conflictLoader.setVisibility(0);
    }

    private final void trackConflictChooseReservation() {
        getConflictResolutionViewModel().trackConflictChooseReservation(getActivity() instanceof ModifyReservationFlowActivity);
    }

    @NotNull
    public final BookingErrorMessageHandler getBookingErrorMessageHandler() {
        BookingErrorMessageHandler bookingErrorMessageHandler = this.bookingErrorMessageHandler;
        if (bookingErrorMessageHandler != null) {
            return bookingErrorMessageHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bookingErrorMessageHandler");
        return null;
    }

    @NotNull
    public final ConflictResolutionAdapter getConflictAdapter() {
        ConflictResolutionAdapter conflictResolutionAdapter = this.conflictAdapter;
        if (conflictResolutionAdapter != null) {
            return conflictResolutionAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conflictAdapter");
        return null;
    }

    @NotNull
    public final k<ConflictResolutionViewModel> getConflictResolutionViewModelFactory() {
        k<ConflictResolutionViewModel> kVar = this.conflictResolutionViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conflictResolutionViewModelFactory");
        return null;
    }

    @NotNull
    public final k<CommonActivityViewModel> getDineActivityViewModelFactory() {
        k<CommonActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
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

    @Override // com.disney.wdpro.dine.mvvm.common.view.BackKeyListener
    public boolean isBackPressHandled() {
        return getConflictResolutionViewModel().isBackPressedHandled();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        p0<ConflictResolutionState> conflictResolutionStateLiveData$dine_ui_release = getConflictResolutionViewModel().getConflictResolutionStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, conflictResolutionStateLiveData$dine_ui_release);
        conflictResolutionStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onConflictStateChanged((ConflictResolutionState) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getDineActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        if (savedInstanceState != null) {
            getConflictResolutionViewModel().onRestore(savedInstanceState);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(CONFLICT_RESERVATION_ITEM)) {
            return;
        }
        ConflictResolutionViewModel conflictResolutionViewModel = getConflictResolutionViewModel();
        Object obj = arguments.get(CONFLICT_RESERVATION_ITEM);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel");
        conflictResolutionViewModel.initConflictFlow((ConflictResolutionModel) obj, Intrinsics.areEqual(arguments.get(ARG_IS_FROM_SEATING_AREA), Boolean.TRUE));
    }

    @Nullable
    public Animation onCreateAnimation(int transit, boolean enter, int nextAnim) {
        if (!this.disableExitAnimation) {
            return super.onCreateAnimation(transit, enter, nextAnim);
        }
        Animation animation = new Animation() { // from class: com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionFragment$onCreateAnimation$a$1
        };
        animation.setDuration(0L);
        return animation;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiConflictResolutionFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getConflictResolutionViewModel().onSaveInstance(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = getBinding().conflictRecyclerView;
        recyclerView.setAdapter(getConflictAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        this.fadeRecyclerViewItems = new com.disney.wdpro.support.recyclerview.fade.c(getBinding().conflictRecyclerView, getConflictAdapter());
        HeaderActions headerActions = getHeaderActions();
        headerActions.updateTitle(getString(R.string.dine_conflict_just_a_moment));
        headerActions.showTitle(true);
    }

    public final void setBookingErrorMessageHandler(@NotNull BookingErrorMessageHandler bookingErrorMessageHandler) {
        Intrinsics.checkNotNullParameter(bookingErrorMessageHandler, "<set-?>");
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
    }

    public final void setConflictAdapter(@NotNull ConflictResolutionAdapter conflictResolutionAdapter) {
        Intrinsics.checkNotNullParameter(conflictResolutionAdapter, "<set-?>");
        this.conflictAdapter = conflictResolutionAdapter;
    }

    public final void setConflictResolutionViewModelFactory(@NotNull k<ConflictResolutionViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.conflictResolutionViewModelFactory = kVar;
    }

    public final void setDineActivityViewModelFactory(@NotNull k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
