package com.disney.wdpro.dine.mvvm.modify.confirm;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.ReviewConflictItemDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.flow.confirm.DineConfirmModel;
import com.disney.wdpro.dine.mvvm.common.model.AnimationKt;
import com.disney.wdpro.dine.mvvm.common.view.BackKeyListener;
import com.disney.wdpro.dine.mvvm.common.view.HorizontalMarginItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmAdapter;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmRecyclerModelWrapper;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiModifyConfirmFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.views.HyperionButton;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001UB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001b\u0010I\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/BackKeyListener;", "<init>", "()V", "", "enabled", "", "onBookActionEnabledChanged", "(Ljava/lang/Boolean;)V", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;", "state", "onModifyConfirmStateChanged", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState;)V", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$Error;", "error", "onConfirmError", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmState$Error;)V", "onHideConfirmLoader", "onDisplayConfirmLoader", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "isBackPressHandled", "()Z", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyConfirmFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyConfirmFragmentBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "modifyConfirmAdapter", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "getModifyConfirmAdapter", "()Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "setModifyConfirmAdapter", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel;", "modifyConfirmViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getModifyConfirmViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setModifyConfirmViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "addOnSummaryProductDecorator", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "getAddOnSummaryProductDecorator", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "setAddOnSummaryProductDecorator", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;)V", "modifyConfirmViewModel$delegate", "Lkotlin/Lazy;", "getModifyConfirmViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmViewModel;", "modifyConfirmViewModel", "Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration;", "horizontalMarginItemDecoration$delegate", "getHorizontalMarginItemDecoration", "()Lcom/disney/wdpro/dine/mvvm/common/view/HorizontalMarginItemDecoration;", "horizontalMarginItemDecoration", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "errorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyConfirmFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifyConfirmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyConfirmFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,151:1\n41#2,2:152\n29#2:154\n43#2:155\n41#2,2:156\n29#2:158\n43#2:159\n41#2,2:160\n29#2:162\n43#2:163\n13#2,3:164\n16#2:168\n13#3:167\n*S KotlinDebug\n*F\n+ 1 ModifyConfirmFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment\n*L\n74#1:152,2\n74#1:154\n74#1:155\n79#1:156,2\n79#1:158\n79#1:159\n80#1:160,2\n80#1:162\n80#1:163\n47#1:164,3\n47#1:168\n47#1:167\n*E\n"})
public final class ModifyConfirmFragment extends KDineBaseFragment implements BackKeyListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DINE_CONFIRM_MODEL_KEY = "DINE_CONFIRM_MODEL_KEY";

    @Nullable
    private DineUiModifyConfirmFragmentBinding _binding;

    @Inject
    public AddOnSummaryProductDecorator addOnSummaryProductDecorator;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public ModifyConfirmAdapter modifyConfirmAdapter;

    @Inject
    public k<ModifyConfirmViewModel> modifyConfirmViewModelFactory;

    /* JADX INFO: renamed from: modifyConfirmViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy modifyConfirmViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.a
        public final Object invoke() {
            return ModifyConfirmFragment.modifyConfirmViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: horizontalMarginItemDecoration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy horizontalMarginItemDecoration = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.b
        public final Object invoke() {
            return ModifyConfirmFragment.horizontalMarginItemDecoration_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final ErrorBannerFragment.d errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment$errorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            this.this$0.getModifyConfirmViewModel().isBackPressHandled();
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getModifyConfirmViewModel().onRetryModify();
        }
    };

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment$Companion;", "", "<init>", "()V", ModifyConfirmFragment.DINE_CONFIRM_MODEL_KEY, "", "createInstance", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/ModifyConfirmFragment;", "dineConfirmModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/confirm/DineConfirmModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ModifyConfirmFragment createInstance(@NotNull DineConfirmModel dineConfirmModel) {
            Intrinsics.checkNotNullParameter(dineConfirmModel, "dineConfirmModel");
            ModifyConfirmFragment modifyConfirmFragment = new ModifyConfirmFragment();
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(ModifyConfirmFragment.DINE_CONFIRM_MODEL_KEY, dineConfirmModel);
            modifyConfirmFragment.setArguments(bundle);
            return modifyConfirmFragment;
        }

        private Companion() {
        }
    }

    private final DineUiModifyConfirmFragmentBinding getBinding() {
        DineUiModifyConfirmFragmentBinding dineUiModifyConfirmFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiModifyConfirmFragmentBinding);
        return dineUiModifyConfirmFragmentBinding;
    }

    private final HorizontalMarginItemDecoration getHorizontalMarginItemDecoration() {
        return (HorizontalMarginItemDecoration) this.horizontalMarginItemDecoration.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModifyConfirmViewModel getModifyConfirmViewModel() {
        return (ModifyConfirmViewModel) this.modifyConfirmViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HorizontalMarginItemDecoration horizontalMarginItemDecoration_delegate$lambda$0(ModifyConfirmFragment modifyConfirmFragment) {
        return new HorizontalMarginItemDecoration(modifyConfirmFragment.getResources().getDimensionPixelOffset(R.dimen.margin_normal), HorizontalMarginItemDecoration.FilterType.EXCLUDE, SetsKt.setOf(ReviewConflictItemDA.ViewHolder.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModifyConfirmViewModel modifyConfirmViewModel_delegate$lambda$0(ModifyConfirmFragment modifyConfirmFragment) {
        return (ModifyConfirmViewModel) v1.d(modifyConfirmFragment, modifyConfirmFragment.getModifyConfirmViewModelFactory()).a(ModifyConfirmViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBookActionEnabledChanged(Boolean enabled) {
        getBinding().btnSaveChanges.setEnabled(enabled != null ? enabled.booleanValue() : false);
    }

    private final void onConfirmError(ModifyConfirmState.Error error) {
        FragmentExtensionsKt.showBanner(this, error.getMessage(), this.errorBannerListener, error.getEnableRetry(), error.getTitle());
    }

    private final void onDisplayConfirmLoader() {
        HyperionButton hyperionButton = getBinding().btnSaveChanges;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnSaveChanges");
        FrameLayout root = getBinding().flBlockerView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AnimationKt.crossFade$default(hyperionButton, root, 0L, 0.8f, 2, null);
        getBinding().flBlockerView.getRoot().announceForAccessibility(getString(R.string.loading));
    }

    private final void onHideConfirmLoader() {
        FrameLayout root = getBinding().flBlockerView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        HyperionButton hyperionButton = getBinding().btnSaveChanges;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnSaveChanges");
        AnimationKt.crossFade$default(root, hyperionButton, 0L, 0.0f, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onModifyConfirmStateChanged(ModifyConfirmState state) {
        if (state instanceof ModifyConfirmState.InitialLoader) {
            getBinding().progressLoader.setVisibility(0);
            return;
        }
        if (state instanceof ModifyConfirmState.HideInitialLoader) {
            getBinding().progressLoader.setVisibility(8);
            return;
        }
        if (state instanceof ModifyConfirmState.DisplayConfirmLoader) {
            onDisplayConfirmLoader();
        } else if (state instanceof ModifyConfirmState.HideConfirmLoader) {
            onHideConfirmLoader();
        } else if (state instanceof ModifyConfirmState.Error) {
            onConfirmError((ModifyConfirmState.Error) state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ModifyConfirmFragment modifyConfirmFragment, View view) {
        modifyConfirmFragment.getModifyConfirmViewModel().onConfirmModify();
    }

    @NotNull
    public final AddOnSummaryProductDecorator getAddOnSummaryProductDecorator() {
        AddOnSummaryProductDecorator addOnSummaryProductDecorator = this.addOnSummaryProductDecorator;
        if (addOnSummaryProductDecorator != null) {
            return addOnSummaryProductDecorator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addOnSummaryProductDecorator");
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

    @NotNull
    public final ModifyConfirmAdapter getModifyConfirmAdapter() {
        ModifyConfirmAdapter modifyConfirmAdapter = this.modifyConfirmAdapter;
        if (modifyConfirmAdapter != null) {
            return modifyConfirmAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifyConfirmAdapter");
        return null;
    }

    @NotNull
    public final k<ModifyConfirmViewModel> getModifyConfirmViewModelFactory() {
        k<ModifyConfirmViewModel> kVar = this.modifyConfirmViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modifyConfirmViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.BackKeyListener
    public boolean isBackPressHandled() {
        return getModifyConfirmViewModel().isBackPressHandled();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m0<ModifyConfirmRecyclerModelWrapper> recyclerModelWrapperLiveData$dine_ui_release = getModifyConfirmViewModel().getRecyclerModelWrapperLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, recyclerModelWrapperLiveData$dine_ui_release);
        recyclerModelWrapperLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                ModifyConfirmRecyclerModelWrapper modifyConfirmRecyclerModelWrapper = (ModifyConfirmRecyclerModelWrapper) t;
                if (modifyConfirmRecyclerModelWrapper != null) {
                    this.this$0.getModifyConfirmAdapter().updateModel(modifyConfirmRecyclerModelWrapper);
                }
            }
        });
        r0<Boolean> confirmButtonEnabledLiveData$dine_ui_release = getModifyConfirmViewModel().getConfirmButtonEnabledLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, confirmButtonEnabledLiveData$dine_ui_release);
        confirmButtonEnabledLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onBookActionEnabledChanged((Boolean) t);
            }
        });
        m0<ModifyConfirmState> modifyConfirmStateLiveData$dine_ui_release = getModifyConfirmViewModel().getModifyConfirmStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, modifyConfirmStateLiveData$dine_ui_release);
        modifyConfirmStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.ModifyConfirmFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onModifyConfirmStateChanged((ModifyConfirmState) t);
            }
        });
        getHeaderActions().updateTitle(getString(R.string.dine_modify_review_and_confirm_title));
        RecyclerView recyclerView = getBinding().dineModifyConfirmRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getModifyConfirmAdapter());
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getHorizontalMarginItemDecoration());
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getAddOnSummaryProductDecorator());
        Bundle arguments = getArguments();
        DineConfirmModel dineConfirmModel = arguments != null ? (DineConfirmModel) arguments.getParcelable(DINE_CONFIRM_MODEL_KEY) : null;
        DineConfirmModel dineConfirmModel2 = dineConfirmModel != null ? dineConfirmModel : null;
        if (dineConfirmModel2 == null) {
            throw new IllegalArgumentException("Confirm model must be provided. Use the createInstance(dineConfirmModel)");
        }
        getModifyConfirmViewModel().startFlow(dineConfirmModel2);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiModifyConfirmFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBinding().btnSaveChanges.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.confirm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ModifyConfirmFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
    }

    public final void setAddOnSummaryProductDecorator(@NotNull AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDecorator, "<set-?>");
        this.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setModifyConfirmAdapter(@NotNull ModifyConfirmAdapter modifyConfirmAdapter) {
        Intrinsics.checkNotNullParameter(modifyConfirmAdapter, "<set-?>");
        this.modifyConfirmAdapter = modifyConfirmAdapter;
    }

    public final void setModifyConfirmViewModelFactory(@NotNull k<ModifyConfirmViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.modifyConfirmViewModelFactory = kVar;
    }
}
