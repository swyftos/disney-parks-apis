package com.disney.wdpro.dine.mvvm.dfm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.service.manager.cms.CMSResponse;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiDownForMaintenanceFragmentBinding;
import com.disney.wdpro.dine.util.DownForMaintenanceContentHelper;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.util.s;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001b\u00107\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "", "onSetupContent", "initializeObservers", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/DineUiDownForMaintenanceFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiDownForMaintenanceFragmentBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenViewModel;", "dineDownScreenViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineDownScreenViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineDownScreenViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "dineCmsManager", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "getDineCmsManager", "()Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "setDineCmsManager", "(Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;)V", "Lcom/disney/wdpro/dine/util/DownForMaintenanceContentHelper;", "downForMaintenanceContentHelper", "Lcom/disney/wdpro/dine/util/DownForMaintenanceContentHelper;", "getDownForMaintenanceContentHelper", "()Lcom/disney/wdpro/dine/util/DownForMaintenanceContentHelper;", "setDownForMaintenanceContentHelper", "(Lcom/disney/wdpro/dine/util/DownForMaintenanceContentHelper;)V", "dineDownScreenViewModel$delegate", "Lkotlin/Lazy;", "getDineDownScreenViewModel", "()Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenViewModel;", "dineDownScreenViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiDownForMaintenanceFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineDownScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineDownScreenFragment.kt\ncom/disney/wdpro/dine/mvvm/dfm/DineDownScreenFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n19#2,3:112\n22#2:116\n19#3:115\n1#4:117\n*S KotlinDebug\n*F\n+ 1 DineDownScreenFragment.kt\ncom/disney/wdpro/dine/mvvm/dfm/DineDownScreenFragment\n*L\n41#1:112,3\n41#1:116\n41#1:115\n*E\n"})
public final class DineDownScreenFragment extends KDineBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DineUiDownForMaintenanceFragmentBinding _binding;

    @Inject
    public DineCMSManager dineCmsManager;

    /* JADX INFO: renamed from: dineDownScreenViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineDownScreenViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.dfm.c
        public final Object invoke() {
            return DineDownScreenFragment.dineDownScreenViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<DineDownScreenViewModel> dineDownScreenViewModelFactory;

    @Inject
    public DownForMaintenanceContentHelper downForMaintenanceContentHelper;

    @Inject
    public HeaderActions headerActions;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenFragment;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DineDownScreenFragment newInstance() {
            return new DineDownScreenFragment();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DFMLoadingState.values().length];
            try {
                iArr[DFMLoadingState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DFMLoadingState.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DFMLoadingState.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineDownScreenViewModel dineDownScreenViewModel_delegate$lambda$0(DineDownScreenFragment dineDownScreenFragment) {
        r rVarRequireActivity = dineDownScreenFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (DineDownScreenViewModel) v1.f(rVarRequireActivity, dineDownScreenFragment.getDineDownScreenViewModelFactory()).a(DineDownScreenViewModel.class);
    }

    private final DineUiDownForMaintenanceFragmentBinding getBinding() {
        DineUiDownForMaintenanceFragmentBinding dineUiDownForMaintenanceFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiDownForMaintenanceFragmentBinding);
        return dineUiDownForMaintenanceFragmentBinding;
    }

    private final DineDownScreenViewModel getDineDownScreenViewModel() {
        return (DineDownScreenViewModel) this.dineDownScreenViewModel.getValue();
    }

    private final void initializeObservers() {
        getDineDownScreenViewModel().getDfmLoadingStateLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.dine.mvvm.dfm.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                DineDownScreenFragment.initializeObservers$lambda$0(this.a, (DFMLoadingState) obj);
            }
        });
        getDineDownScreenViewModel().getCmsRequestLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.dine.mvvm.dfm.b
            public final void onChanged(Object obj) {
                DineDownScreenFragment.initializeObservers$lambda$1(this.a, (DineCMSManager.CMSDataEvent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void initializeObservers$lambda$0(DineDownScreenFragment dineDownScreenFragment, DFMLoadingState dFMLoadingState) throws NoWhenBranchMatchedException {
        int i = dFMLoadingState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dFMLoadingState.ordinal()];
        if (i == 1) {
            dineDownScreenFragment.getBinding().flBlockerView.getRoot().setVisibility(0);
        } else if (i == 2) {
            dineDownScreenFragment.getBinding().flBlockerView.getRoot().setVisibility(8);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            dineDownScreenFragment.getBinding().flBlockerView.getRoot().setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeObservers$lambda$1(DineDownScreenFragment dineDownScreenFragment, DineCMSManager.CMSDataEvent cMSDataEvent) {
        CMSResponse payload = cMSDataEvent.getPayload();
        TextView textView = dineDownScreenFragment.getBinding().dineDownScreenTitle;
        Context context = dineDownScreenFragment.getContext();
        textView.setText(context != null ? dineDownScreenFragment.getDownForMaintenanceContentHelper().getErrorTitle(context, payload) : null);
        TextView textView2 = dineDownScreenFragment.getBinding().dineDownScreenMessage;
        Context context2 = dineDownScreenFragment.getContext();
        textView2.setText(context2 != null ? dineDownScreenFragment.getDownForMaintenanceContentHelper().getErrorMessage(context2, payload) : null);
    }

    @JvmStatic
    @NotNull
    public static final DineDownScreenFragment newInstance() {
        return INSTANCE.newInstance();
    }

    private final void onSetupContent() {
        getDineDownScreenViewModel().fetchCmsData();
        Context context = getContext();
        if (context != null) {
            ImageView imageView = getBinding().dineDownScreenIcon;
            Intrinsics.checkNotNullExpressionValue(imageView, "dineDownScreenIcon");
            s.k(context, "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/loading/Dante_DFM.png", imageView, Integer.valueOf(R.drawable.ic_error_server_maintenance), (Drawable) null, false, (Bitmap) null, DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, (Object) null);
        }
    }

    @NotNull
    public final DineCMSManager getDineCmsManager() {
        DineCMSManager dineCMSManager = this.dineCmsManager;
        if (dineCMSManager != null) {
            return dineCMSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineCmsManager");
        return null;
    }

    @NotNull
    public final k<DineDownScreenViewModel> getDineDownScreenViewModelFactory() {
        k<DineDownScreenViewModel> kVar = this.dineDownScreenViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineDownScreenViewModelFactory");
        return null;
    }

    @NotNull
    public final DownForMaintenanceContentHelper getDownForMaintenanceContentHelper() {
        DownForMaintenanceContentHelper downForMaintenanceContentHelper = this.downForMaintenanceContentHelper;
        if (downForMaintenanceContentHelper != null) {
            return downForMaintenanceContentHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("downForMaintenanceContentHelper");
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
        getHeaderActions().updateTitle(getString(R.string.dine_reservation_details));
        initializeObservers();
        onSetupContent();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiDownForMaintenanceFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setDineCmsManager(@NotNull DineCMSManager dineCMSManager) {
        Intrinsics.checkNotNullParameter(dineCMSManager, "<set-?>");
        this.dineCmsManager = dineCMSManager;
    }

    public final void setDineDownScreenViewModelFactory(@NotNull k<DineDownScreenViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineDownScreenViewModelFactory = kVar;
    }

    public final void setDownForMaintenanceContentHelper(@NotNull DownForMaintenanceContentHelper downForMaintenanceContentHelper) {
        Intrinsics.checkNotNullParameter(downForMaintenanceContentHelper, "<set-?>");
        this.downForMaintenanceContentHelper = downForMaintenanceContentHelper;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }
}
