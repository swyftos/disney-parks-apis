package com.disney.wdpro.dine.mvvm.specialrequests;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.specialrequests.adapter.SpecialRequestsAdapter;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiSpecialRequestsFragmentBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.anim.g;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00107\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status;", "status", "", "updateAdapter", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel$Status;)V", "", "isEnabled", "updateSaveCtaEnableStatus", "(Ljava/lang/Boolean;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDetach", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsFragmentBinding;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "specialRequestsAdapter", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "getSpecialRequestsAdapter", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;", "setSpecialRequestsAdapter", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsAdapter;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "specialRequestsViewModel$delegate", "Lkotlin/Lazy;", "getSpecialRequestsViewModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsViewModel;", "specialRequestsViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiSpecialRequestsFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsFragment.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,102:1\n41#2,2:103\n29#2:105\n43#2:106\n41#2,2:107\n29#2:109\n43#2:110\n13#2,3:111\n16#2:115\n13#3:114\n*S KotlinDebug\n*F\n+ 1 SpecialRequestsFragment.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment\n*L\n72#1:103,2\n72#1:105\n72#1:106\n73#1:107,2\n73#1:109\n73#1:110\n54#1:111,3\n54#1:115\n54#1:114\n*E\n"})
public final class SpecialRequestsFragment extends KDineBaseFragment {

    @NotNull
    private static final String ARG_SPECIAL_REQUEST_MODEL = "ArgSpecialRequestModel";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DineUiSpecialRequestsFragmentBinding _binding;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public SpecialRequestsAdapter specialRequestsAdapter;

    /* JADX INFO: renamed from: specialRequestsViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy specialRequestsViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.c
        public final Object invoke() {
            return SpecialRequestsFragment.specialRequestsViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<SpecialRequestsViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsFragment$Companion;", "", "<init>", "()V", "ARG_SPECIAL_REQUEST_MODEL", "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "specialRequestsModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/SpecialRequestsModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull SpecialRequestsModel specialRequestsModel) {
            Intrinsics.checkNotNullParameter(specialRequestsModel, "specialRequestsModel");
            Bundle bundle = new Bundle();
            bundle.putParcelable(SpecialRequestsFragment.ARG_SPECIAL_REQUEST_MODEL, specialRequestsModel);
            SpecialRequestsFragment specialRequestsFragment = new SpecialRequestsFragment();
            specialRequestsFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(specialRequestsFragment).withAnimations(new g()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final DineUiSpecialRequestsFragmentBinding getBinding() {
        DineUiSpecialRequestsFragmentBinding dineUiSpecialRequestsFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiSpecialRequestsFragmentBinding);
        return dineUiSpecialRequestsFragmentBinding;
    }

    private final SpecialRequestsViewModel getSpecialRequestsViewModel() {
        return (SpecialRequestsViewModel) this.specialRequestsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(SpecialRequestsFragment specialRequestsFragment, View view) {
        specialRequestsFragment.getSpecialRequestsViewModel().onClearSelections();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(SpecialRequestsFragment specialRequestsFragment, View view) {
        specialRequestsFragment.getSpecialRequestsViewModel().onSaveSpecialRequests();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpecialRequestsViewModel specialRequestsViewModel_delegate$lambda$0(SpecialRequestsFragment specialRequestsFragment) {
        return (SpecialRequestsViewModel) v1.d(specialRequestsFragment, specialRequestsFragment.getViewModelFactory()).a(SpecialRequestsViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAdapter(SpecialRequestsViewModel.Status status) {
        if (status instanceof SpecialRequestsViewModel.Status.UpdateModels) {
            getSpecialRequestsAdapter().updateModel(((SpecialRequestsViewModel.Status.UpdateModels) status).getModel());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSaveCtaEnableStatus(Boolean isEnabled) {
        getBinding().saveCta.setEnabled(isEnabled != null ? isEnabled.booleanValue() : false);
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
    public final SpecialRequestsAdapter getSpecialRequestsAdapter() {
        SpecialRequestsAdapter specialRequestsAdapter = this.specialRequestsAdapter;
        if (specialRequestsAdapter != null) {
            return specialRequestsAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("specialRequestsAdapter");
        return null;
    }

    @NotNull
    public final k<SpecialRequestsViewModel> getViewModelFactory() {
        k<SpecialRequestsViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getHeaderActions().updateTitle(getString(R.string.dine_ui_special_requests_header_title));
        getBinding().specialRequestsRecyclerView.setAdapter(getSpecialRequestsAdapter());
        getBinding().specialRequestsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        TextView textView = (TextView) getLayoutInflater().inflate(R.layout.view_dine_special_req_header, (ViewGroup) null).findViewById(R.id.dine_special_req_header_clear);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpecialRequestsFragment.onActivityCreated$lambda$0(this.a, view);
            }
        });
        getBinding().saveCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpecialRequestsFragment.onActivityCreated$lambda$1(this.a, view);
            }
        });
        HeaderActions headerActions = getHeaderActions();
        Intrinsics.checkNotNull(textView);
        headerActions.addRightView(textView);
        r0<SpecialRequestsViewModel.Status> recyclerModelWrapperLiveData$dine_ui_release = getSpecialRequestsViewModel().getRecyclerModelWrapperLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, recyclerModelWrapperLiveData$dine_ui_release);
        recyclerModelWrapperLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.updateAdapter((SpecialRequestsViewModel.Status) t);
            }
        });
        m0<Boolean> m0VarIsSaveCTAEnabled = getSpecialRequestsViewModel().isSaveCTAEnabled();
        ViewModelExtKt.unObserve(this, m0VarIsSaveCTAEnabled);
        m0VarIsSaveCTAEnabled.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.updateSaveCtaEnableStatus((Boolean) t);
            }
        });
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(ARG_SPECIAL_REQUEST_MODEL)) {
            return;
        }
        SpecialRequestsViewModel specialRequestsViewModel = getSpecialRequestsViewModel();
        Object obj = arguments.get(ARG_SPECIAL_REQUEST_MODEL);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsModel");
        specialRequestsViewModel.startFlow((SpecialRequestsModel) obj);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiSpecialRequestsFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        getHeaderActions().removeRightView();
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setSpecialRequestsAdapter(@NotNull SpecialRequestsAdapter specialRequestsAdapter) {
        Intrinsics.checkNotNullParameter(specialRequestsAdapter, "<set-?>");
        this.specialRequestsAdapter = specialRequestsAdapter;
    }

    public final void setViewModelFactory(@NotNull k<SpecialRequestsViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
