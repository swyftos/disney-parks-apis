package com.disney.wdpro.dine.mvvm.modify.addon;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenAction;
import com.disney.wdpro.dine.mvvm.common.actions.ScreenActionHandler;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.modify.ModifyReservationFlowActivity;
import com.disney.wdpro.dine.mvvm.modify.addon.di.AddOnNotSoFastModule;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiModifyAddonNotSoFastFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.widget.Loader;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastState;", "state", "", "onStateChange", "(Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastState;)V", "showLoader", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "onScreenAction", "(Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyAddonNotSoFastFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyAddonNotSoFastFragmentBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dine_ui_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "addOnSummaryProductDecorator", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "getAddOnSummaryProductDecorator", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "setAddOnSummaryProductDecorator", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastViewModel;", "notSoFastViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getNotSoFastViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setNotSoFastViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "notSoFastAdapter", "Lcom/disney/wdpro/commons/adapter/e;", "getNotSoFastAdapter$dine_ui_release", "()Lcom/disney/wdpro/commons/adapter/e;", "setNotSoFastAdapter$dine_ui_release", "(Lcom/disney/wdpro/commons/adapter/e;)V", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "screenActionHandler", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenActionHandler;", "notSoFastViewModel$delegate", "Lkotlin/Lazy;", "getNotSoFastViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastViewModel;", "notSoFastViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiModifyAddonNotSoFastFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnNotSoFastFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnNotSoFastFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,122:1\n41#2,2:123\n29#2:125\n43#2:126\n41#2,2:127\n29#2:129\n43#2:130\n13#2,3:131\n16#2:135\n13#3:134\n*S KotlinDebug\n*F\n+ 1 AddOnNotSoFastFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastFragment\n*L\n75#1:123,2\n75#1:125\n75#1:126\n76#1:127,2\n76#1:129\n76#1:130\n57#1:131,3\n57#1:135\n57#1:134\n*E\n"})
public final class AddOnNotSoFastFragment extends KDineBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String MODEL_KEY = "MODEL_KEY";

    @Nullable
    private DineUiModifyAddonNotSoFastFragmentBinding _binding;

    @Inject
    public AddOnSummaryProductDecorator addOnSummaryProductDecorator;

    @Inject
    public HeaderActions headerActions;

    @Inject
    @Named(AddOnNotSoFastModule.ADAPTER)
    public com.disney.wdpro.commons.adapter.e<g> notSoFastAdapter;

    /* JADX INFO: renamed from: notSoFastViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy notSoFastViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.a
        public final Object invoke() {
            return AddOnNotSoFastFragment.notSoFastViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<AddOnNotSoFastViewModel> notSoFastViewModelFactory;
    private ScreenActionHandler screenActionHandler;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastFragment$Companion;", "", "<init>", "()V", AddOnNotSoFastFragment.MODEL_KEY, "", "createInstance", "Lcom/disney/wdpro/dine/mvvm/modify/addon/AddOnNotSoFastFragment;", "model", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AddOnNotSoFastFragment createInstance(@NotNull CreateDineOrderModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            AddOnNotSoFastFragment addOnNotSoFastFragment = new AddOnNotSoFastFragment();
            Bundle bundle = new Bundle(1);
            bundle.putParcelable(AddOnNotSoFastFragment.MODEL_KEY, model);
            addOnNotSoFastFragment.setArguments(bundle);
            return addOnNotSoFastFragment;
        }

        private Companion() {
        }
    }

    private final DineUiModifyAddonNotSoFastFragmentBinding getBinding() {
        DineUiModifyAddonNotSoFastFragmentBinding dineUiModifyAddonNotSoFastFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiModifyAddonNotSoFastFragmentBinding);
        return dineUiModifyAddonNotSoFastFragmentBinding;
    }

    private final AddOnNotSoFastViewModel getNotSoFastViewModel() {
        return (AddOnNotSoFastViewModel) this.notSoFastViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AddOnNotSoFastViewModel notSoFastViewModel_delegate$lambda$0(AddOnNotSoFastFragment addOnNotSoFastFragment) {
        return (AddOnNotSoFastViewModel) v1.d(addOnNotSoFastFragment, addOnNotSoFastFragment.getNotSoFastViewModelFactory()).a(AddOnNotSoFastViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2(AddOnNotSoFastFragment addOnNotSoFastFragment, View view) {
        addOnNotSoFastFragment.getNotSoFastViewModel().onContinueButtonClicked(addOnNotSoFastFragment.getActivity() instanceof ModifyReservationFlowActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onScreenAction(ScreenAction state) throws NoWhenBranchMatchedException {
        if (state != null) {
            ScreenActionHandler screenActionHandler = this.screenActionHandler;
            if (screenActionHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("screenActionHandler");
                screenActionHandler = null;
            }
            screenActionHandler.post(state);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChange(AddOnNotSoFastState state) {
        if (state instanceof AddOnNotSoFastState.ShowLoader) {
            showLoader();
        } else if (state instanceof AddOnNotSoFastState.HideLoader) {
            FrameLayout root = getBinding().dineNotSoFastLoader.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionsKt.setAsGone(root);
        }
    }

    private final void showLoader() {
        FrameLayout root = getBinding().dineNotSoFastLoader.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionsKt.setAsVisible(root);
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
    public final HeaderActions getHeaderActions$dine_ui_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.e<g> getNotSoFastAdapter$dine_ui_release() {
        com.disney.wdpro.commons.adapter.e<g> eVar = this.notSoFastAdapter;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notSoFastAdapter");
        return null;
    }

    @NotNull
    public final k<AddOnNotSoFastViewModel> getNotSoFastViewModelFactory() {
        k<AddOnNotSoFastViewModel> kVar = this.notSoFastViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notSoFastViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getHeaderActions$dine_ui_release().updateTitle(getString(R.string.dine_add_on_not_so_fast_title));
        RecyclerView recyclerView = getBinding().dineNotSoFastRecyclerView;
        recyclerView.setAdapter(getNotSoFastAdapter$dine_ui_release());
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getAddOnSummaryProductDecorator());
        Loader loader = getBinding().dineNotSoFastLoader.dineWhiteLoader;
        Intrinsics.checkNotNullExpressionValue(loader, "dineWhiteLoader");
        ViewExtensionsKt.setFrameLayoutGravity(loader, 17);
        this.screenActionHandler = new ScreenActionHandler(this, getBinding().dineNotSoFastRecyclerView, getNotSoFastAdapter$dine_ui_release());
        m0<ScreenAction> screenActionsLiveData = getNotSoFastViewModel().getScreenActionsLiveData();
        ViewModelExtKt.unObserve(this, screenActionsLiveData);
        screenActionsLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onScreenAction((ScreenAction) t);
            }
        });
        m0<AddOnNotSoFastState> stateLiveData = getNotSoFastViewModel().getStateLiveData();
        ViewModelExtKt.unObserve(this, stateLiveData);
        stateLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.AddOnNotSoFastFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChange((AddOnNotSoFastState) t);
            }
        });
        Bundle arguments = getArguments();
        CreateDineOrderModel createDineOrderModel = arguments != null ? (CreateDineOrderModel) arguments.getParcelable(MODEL_KEY) : null;
        CreateDineOrderModel createDineOrderModel2 = createDineOrderModel != null ? createDineOrderModel : null;
        if (createDineOrderModel2 == null) {
            throw new IllegalArgumentException("Model must be provided. Use the createInstance method.");
        }
        getNotSoFastViewModel().startFlow(createDineOrderModel2);
        getBinding().dineNotSoFastContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.addon.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddOnNotSoFastFragment.onActivityCreated$lambda$2(this.a, view);
            }
        });
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiModifyAddonNotSoFastFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setAddOnSummaryProductDecorator(@NotNull AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        Intrinsics.checkNotNullParameter(addOnSummaryProductDecorator, "<set-?>");
        this.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public final void setHeaderActions$dine_ui_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setNotSoFastAdapter$dine_ui_release(@NotNull com.disney.wdpro.commons.adapter.e<g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.notSoFastAdapter = eVar;
    }

    public final void setNotSoFastViewModelFactory(@NotNull k<AddOnNotSoFastViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.notSoFastViewModelFactory = kVar;
    }
}
