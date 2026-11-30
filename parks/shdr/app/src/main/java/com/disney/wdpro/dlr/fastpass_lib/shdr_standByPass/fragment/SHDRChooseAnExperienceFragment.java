package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.databinding.ShdrChooseAnExperienceFragmentBinding;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor.SHDRChooseAnExperienceAdaptor;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.dialog.ConflictDialogKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspBannerUtilKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRDspSharedViewModel;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010 \u001a\u00020\u0015H\u0002J\b\u0010!\u001a\u00020\u0015H\u0002J\b\u0010\"\u001a\u00020\u0015H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010$\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020\u0015H\u0002J\b\u00102\u001a\u00020\u0015H\u0002J\b\u00103\u001a\u00020\u0015H\u0002J\b\u00104\u001a\u00020\u0015H\u0002J\u0016\u00105\u001a\u00020\u00152\f\u00106\u001a\b\u0012\u0004\u0012\u00020807H\u0002J\b\u00109\u001a\u00020:H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRChooseAnExperienceFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "chooseAnExperienceViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRChooseAnExperienceViewModel;", "sharedViewModel", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRDspSharedViewModel;", "recycleViewAdaptor", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceAdaptor;", "mulanDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "binding", "Lcom/disney/wdpro/dlr/fastpass_lib/databinding/ShdrChooseAnExperienceFragmentBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initRefreshLayout", "initRecycleView", "initObservers", "observeNavigateToExperienceDetail", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "observeShowMulanDialog", "show", "", "observeNavigateToPreviewAndConfirm", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "observeShowErrorBanner", "banner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "observeShowConflictDialog", "dialogInfo", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceConflictDialog;", "observeNavigateToDpa", "observeEndPullRefresh", "observeChangeCategory", "observeEditGroup", "observeItems", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "getAnalyticsPageName", "", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRChooseAnExperienceFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ShdrChooseAnExperienceFragmentBinding binding;
    private SHDRChooseAnExperienceViewModel chooseAnExperienceViewModel;
    private MulanLoadingDialog mulanDialog;
    private SHDRChooseAnExperienceAdaptor recycleViewAdaptor;
    private SHDRDspSharedViewModel sharedViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/fragment/SHDRChooseAnExperienceFragment$Companion;", "", "<init>", "()V", "newInstance", "Landroidx/fragment/app/Fragment;", "args", "Landroid/os/Bundle;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment newInstance(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment = new SHDRChooseAnExperienceFragment();
            sHDRChooseAnExperienceFragment.setArguments(args);
            return sHDRChooseAnExperienceFragment;
        }
    }

    private final void initObservers() {
        SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = this.chooseAnExperienceViewModel;
        if (sHDRChooseAnExperienceViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseAnExperienceViewModel");
            sHDRChooseAnExperienceViewModel = null;
        }
        sHDRChooseAnExperienceViewModel.getItems().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$3(this.f$0, (List) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getEditGroup().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$4(this.f$0, (Unit) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getChangeCategory().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$5(this.f$0, (Unit) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getEndPullRefresh().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$6(this.f$0, (Unit) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getNavigateToDpa().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$7(this.f$0, (Unit) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getShowConflictDialog().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$8(this.f$0, (SHDRChooseAnExperienceConflictDialog) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getShowErrorBanner().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$9(this.f$0, (SHDRErrorBanner) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getNavigateToPreviewAndConfirm().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$10(this.f$0, (SHDRReviewAndConfirmArguments) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getShowMulanDialog().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$11(this.f$0, (Boolean) obj);
            }
        }));
        sHDRChooseAnExperienceViewModel.getNavigateToExperienceDetail().observe(getViewLifecycleOwner(), new SHDRChooseAnExperienceFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.initObservers$lambda$13$lambda$12(this.f$0, (SHDRExperienceDetailArguments) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$10(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, SHDRReviewAndConfirmArguments sHDRReviewAndConfirmArguments) {
        Intrinsics.checkNotNull(sHDRReviewAndConfirmArguments);
        sHDRChooseAnExperienceFragment.observeNavigateToPreviewAndConfirm(sHDRReviewAndConfirmArguments);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$11(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        sHDRChooseAnExperienceFragment.observeShowMulanDialog(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$12(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, SHDRExperienceDetailArguments sHDRExperienceDetailArguments) {
        Intrinsics.checkNotNull(sHDRExperienceDetailArguments);
        sHDRChooseAnExperienceFragment.observeNavigateToExperienceDetail(sHDRExperienceDetailArguments);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$3(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, List list) {
        Intrinsics.checkNotNull(list);
        sHDRChooseAnExperienceFragment.observeItems(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$4(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, Unit unit) {
        sHDRChooseAnExperienceFragment.observeEditGroup();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$5(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, Unit unit) {
        sHDRChooseAnExperienceFragment.observeChangeCategory();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$6(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, Unit unit) {
        sHDRChooseAnExperienceFragment.observeEndPullRefresh();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$7(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, Unit unit) {
        sHDRChooseAnExperienceFragment.observeNavigateToDpa();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$8(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        Intrinsics.checkNotNull(sHDRChooseAnExperienceConflictDialog);
        sHDRChooseAnExperienceFragment.observeShowConflictDialog(sHDRChooseAnExperienceConflictDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObservers$lambda$13$lambda$9(SHDRChooseAnExperienceFragment sHDRChooseAnExperienceFragment, SHDRErrorBanner sHDRErrorBanner) {
        Intrinsics.checkNotNull(sHDRErrorBanner);
        sHDRChooseAnExperienceFragment.observeShowErrorBanner(sHDRErrorBanner);
        return Unit.INSTANCE;
    }

    private final void initRecycleView() {
        this.recycleViewAdaptor = new SHDRChooseAnExperienceAdaptor();
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$initRecycleView$itemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == 0) {
                    FinderUtils finderUtils = FinderUtils.INSTANCE;
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    outRect.top = finderUtils.dipToPx(contextRequireContext, 14.0f);
                    Context contextRequireContext2 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    outRect.bottom = finderUtils.dipToPx(contextRequireContext2, 8.0f);
                    return;
                }
                SHDRChooseAnExperienceAdaptor sHDRChooseAnExperienceAdaptor = this.this$0.recycleViewAdaptor;
                if (sHDRChooseAnExperienceAdaptor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
                    sHDRChooseAnExperienceAdaptor = null;
                }
                if (childAdapterPosition == sHDRChooseAnExperienceAdaptor.getItemCount() - 1) {
                    FinderUtils finderUtils2 = FinderUtils.INSTANCE;
                    Context contextRequireContext3 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    outRect.top = finderUtils2.dipToPx(contextRequireContext3, 24.0f);
                    Context contextRequireContext4 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    outRect.bottom = finderUtils2.dipToPx(contextRequireContext4, 60.0f);
                    return;
                }
                FinderUtils finderUtils3 = FinderUtils.INSTANCE;
                Context contextRequireContext5 = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                outRect.bottom = finderUtils3.dipToPx(contextRequireContext5, 6.0f);
                Context contextRequireContext6 = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                outRect.top = finderUtils3.dipToPx(contextRequireContext6, 6.0f);
            }
        };
        ShdrChooseAnExperienceFragmentBinding shdrChooseAnExperienceFragmentBinding = this.binding;
        SHDRChooseAnExperienceAdaptor sHDRChooseAnExperienceAdaptor = null;
        if (shdrChooseAnExperienceFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceFragmentBinding = null;
        }
        RecyclerView recyclerView = shdrChooseAnExperienceFragmentBinding.scrollableChild;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        recyclerView.addItemDecoration(itemDecoration);
        SHDRChooseAnExperienceAdaptor sHDRChooseAnExperienceAdaptor2 = this.recycleViewAdaptor;
        if (sHDRChooseAnExperienceAdaptor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
        } else {
            sHDRChooseAnExperienceAdaptor = sHDRChooseAnExperienceAdaptor2;
        }
        recyclerView.setAdapter(sHDRChooseAnExperienceAdaptor);
    }

    private final void initRefreshLayout() {
        PtrHandler ptrHandler = new PtrHandler() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$initRefreshLayout$ptrHandler$1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(header, "header");
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = this.this$0.chooseAnExperienceViewModel;
                if (sHDRChooseAnExperienceViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chooseAnExperienceViewModel");
                    sHDRChooseAnExperienceViewModel = null;
                }
                sHDRChooseAnExperienceViewModel.pullRefresh();
            }
        };
        ShdrChooseAnExperienceFragmentBinding shdrChooseAnExperienceFragmentBinding = this.binding;
        if (shdrChooseAnExperienceFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceFragmentBinding = null;
        }
        PtrDisneyContainer ptrDisneyContainer = shdrChooseAnExperienceFragmentBinding.refreshLayout;
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(ptrDisneyContainer.getContext());
        ptrDisneyContainer.addPtrUIHandler(ptrMulanHeader);
        ptrDisneyContainer.setHeaderView(ptrMulanHeader);
        ptrDisneyContainer.setPtrHandler(ptrHandler);
    }

    private final void observeChangeCategory() {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.onChangeCategory();
    }

    private final void observeEditGroup() {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.onEditGroup();
    }

    private final void observeEndPullRefresh() {
        ShdrChooseAnExperienceFragmentBinding shdrChooseAnExperienceFragmentBinding = this.binding;
        if (shdrChooseAnExperienceFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceFragmentBinding = null;
        }
        shdrChooseAnExperienceFragmentBinding.refreshLayout.refreshComplete();
    }

    private final void observeItems(List<? extends SHDRChooseAnExperienceItem> items) {
        SHDRChooseAnExperienceAdaptor sHDRChooseAnExperienceAdaptor = this.recycleViewAdaptor;
        if (sHDRChooseAnExperienceAdaptor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdaptor");
            sHDRChooseAnExperienceAdaptor = null;
        }
        sHDRChooseAnExperienceAdaptor.submitList(items);
    }

    private final void observeNavigateToDpa() {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.navigateToDpa();
    }

    private final void observeNavigateToExperienceDetail(SHDRExperienceDetailArguments arguments) {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.navigateToExperienceDetail(arguments);
    }

    private final void observeNavigateToPreviewAndConfirm(SHDRReviewAndConfirmArguments arguments) {
        SHDRDspSharedViewModel sHDRDspSharedViewModel = this.sharedViewModel;
        if (sHDRDspSharedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
            sHDRDspSharedViewModel = null;
        }
        sHDRDspSharedViewModel.navigateToReviewAndConfirm(arguments);
    }

    private final void observeShowConflictDialog(final SHDRChooseAnExperienceConflictDialog dialogInfo) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ConflictDialogKt.buildConflictDialog(contextRequireContext, new Function1() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHDRChooseAnExperienceFragment.observeShowConflictDialog$lambda$17(dialogInfo, (ConflictDialog.Builder) obj);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$17(final SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog, ConflictDialog.Builder buildConflictDialog) {
        Intrinsics.checkNotNullParameter(buildConflictDialog, "$this$buildConflictDialog");
        buildConflictDialog.setNames(sHDRChooseAnExperienceConflictDialog.getNames());
        buildConflictDialog.setConflictDialogTitle(sHDRChooseAnExperienceConflictDialog.getConflictDialogTitle());
        buildConflictDialog.setConflictDialogMessage(sHDRChooseAnExperienceConflictDialog.getConflictDialogMessage());
        buildConflictDialog.setConflictDialogActiveButton(sHDRChooseAnExperienceConflictDialog.getConflictDialogActiveButton());
        buildConflictDialog.setConflictDialogInactiveButton(sHDRChooseAnExperienceConflictDialog.getConflictDialogInactiveButton());
        buildConflictDialog.setShouldShowRemoveAndProceed(sHDRChooseAnExperienceConflictDialog.getShouldShowRemoveAndProceed());
        buildConflictDialog.setOnRemoveAndProceed(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRChooseAnExperienceFragment.observeShowConflictDialog$lambda$17$lambda$15(sHDRChooseAnExperienceConflictDialog);
            }
        });
        buildConflictDialog.setOnChooseAnotherExperience(new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRChooseAnExperienceFragment.observeShowConflictDialog$lambda$17$lambda$16(sHDRChooseAnExperienceConflictDialog);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$17$lambda$15(SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        sHDRChooseAnExperienceConflictDialog.getOnRemoveAndProceed().mo3339invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeShowConflictDialog$lambda$17$lambda$16(SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog) {
        sHDRChooseAnExperienceConflictDialog.getOnChooseAnotherExperience().mo3339invoke();
        return Unit.INSTANCE;
    }

    private final void observeShowErrorBanner(final SHDRErrorBanner banner) {
        SHDRDspBannerUtilKt.showBanner(this, banner.getMessage(), (60 & 2) != 0 ? "" : banner.getTitle(), (60 & 4) != 0 ? false : false, (60 & 8) != 0, (60 & 16) != 0 ? -1 : 0, (60 & 32) != 0 ? MulanBanner.BannerType.ERROR : null, (60 & 64) != 0 ? null : new MulanBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.fragment.SHDRChooseAnExperienceFragment$$ExternalSyntheticLambda11
            @Override // com.disney.wdpro.support.dialog.MulanBannerFragment.ErrorBannerListener
            public final void onErrorBannerDismiss(String str) {
                SHDRChooseAnExperienceFragment.observeShowErrorBanner$lambda$14(banner, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeShowErrorBanner$lambda$14(SHDRErrorBanner sHDRErrorBanner, String str) {
        sHDRErrorBanner.getOnClose().mo3339invoke();
    }

    private final void observeShowMulanDialog(boolean show) {
        MulanLoadingDialog mulanLoadingDialog = null;
        if (show) {
            MulanLoadingDialog mulanLoadingDialog2 = this.mulanDialog;
            if (mulanLoadingDialog2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
            } else {
                mulanLoadingDialog = mulanLoadingDialog2;
            }
            mulanLoadingDialog.show();
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.mulanDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mulanDialog");
        } else {
            mulanLoadingDialog = mulanLoadingDialog3;
        }
        mulanLoadingDialog.dismiss();
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        String string = getResources().getString(R.string.apply_for_disney_standby_pass);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.DLRFastPassUIComponentProvider");
        ((DLRFastPassUIComponentProvider) application).getDLRFastPassUIComponent().inject(this);
        this.chooseAnExperienceViewModel = (SHDRChooseAnExperienceViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(SHDRChooseAnExperienceViewModel.class);
        this.sharedViewModel = (SHDRDspSharedViewModel) ViewModelProviders.of(requireActivity()).get(SHDRDspSharedViewModel.class);
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(requireContext(), com.disney.wdpro.support.R.style.MulanLoadingDialog);
        mulanLoadingDialog.setCancelable(false);
        this.mulanDialog = mulanLoadingDialog;
        Bundle arguments = getArguments();
        SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("args") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments");
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = (SHDRChooseAnExperienceArguments) serializable;
        SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel2 = this.chooseAnExperienceViewModel;
        if (sHDRChooseAnExperienceViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseAnExperienceViewModel");
        } else {
            sHDRChooseAnExperienceViewModel = sHDRChooseAnExperienceViewModel2;
        }
        sHDRChooseAnExperienceViewModel.init(sHDRChooseAnExperienceArguments);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ShdrChooseAnExperienceFragmentBinding shdrChooseAnExperienceFragmentBindingInflate = ShdrChooseAnExperienceFragmentBinding.inflate(getLayoutInflater(), container, false);
        this.binding = shdrChooseAnExperienceFragmentBindingInflate;
        if (shdrChooseAnExperienceFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            shdrChooseAnExperienceFragmentBindingInflate = null;
        }
        ConstraintLayout root = shdrChooseAnExperienceFragmentBindingInflate.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        initRefreshLayout();
        initRecycleView();
        initObservers();
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
