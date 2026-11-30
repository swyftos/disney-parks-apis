package com.disney.wdpro.mmdp.manage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.MmdpChangeThemeActivity;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.ext.NavigationExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.databinding.MmdpFragmentManagePassesBinding;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.manage.adapter.ManagePassesAdapter;
import com.disney.wdpro.mmdp.manage.custom.AddPassesIconView;
import com.disney.wdpro.mmdp.manage.di.MmdpManagePassesModule;
import com.disney.wdpro.mmdp.manage.ptr.MmdpManagePullToRefresh;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialog;
import com.disney.wdpro.mmdp.stack.MmdpStackFlowActivity;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyHeader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J)\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR2\u0010N\u001a\u0012\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0Jj\u0002`M8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesFragment;", "Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener;", "<init>", "()V", "", "initPullToRefresh", "", "title", "rightViewContentDescription", "initHeader", "(Ljava/lang/String;Ljava/lang/String;)V", "initRecyclerView", "subscribeToModelChanges", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "dialogEvent", "handleNfcOffDialogEvent", "(Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;)V", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "models", "presentPasses", "(Ljava/util/List;)V", "finishRefresh", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "layoutId", "()I", "initDependencyInjection", "onDestroyView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "", "onNavigationEvent", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)Z", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesAdapter;", "managePassesAdapter", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesAdapter;", "getManagePassesAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesAdapter;", "setManagePassesAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesAdapter;)V", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel;", "managePassesViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "getManagePassesViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setManagePassesViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "getScreenNavigationHelper$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "setScreenNavigationHelper$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/mmdp/databinding/MmdpFragmentManagePassesBinding;", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpFragmentManagePassesBinding;", "managePassesViewModel$delegate", "Lkotlin/Lazy;", "getManagePassesViewModel", "()Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel;", "managePassesViewModel", "Landroidx/lifecycle/s0;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "stateLiveDataObserver", "Landroidx/lifecycle/s0;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpManagePassesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpManagePassesFragment.kt\ncom/disney/wdpro/mmdp/manage/MmdpManagePassesFragment\n+ 2 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,248:1\n13#2,3:249\n16#2:253\n13#3:252\n*S KotlinDebug\n*F\n+ 1 MmdpManagePassesFragment.kt\ncom/disney/wdpro/mmdp/manage/MmdpManagePassesFragment\n*L\n72#1:249,3\n72#1:253\n72#1:252\n*E\n"})
public final class MmdpManagePassesFragment extends MmdpBaseFragment implements MmdpNavigationEventListener {

    @NotNull
    private static final String ARG_GUEST_PASSES_DETAILS = "ARG_GUEST_PASSES_DETAILS";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "MANAGE_PASSES_FRAGMENT_TAG";

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory;

    @Nullable
    private MmdpFragmentManagePassesBinding binding;

    @Inject
    public ManagePassesAdapter managePassesAdapter;

    @Inject
    public ViewModelFactory<MmdpManagePassesViewModel> managePassesViewModelFactory;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    /* JADX INFO: renamed from: managePassesViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy managePassesViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.manage.a
        public final Object invoke() {
            return MmdpManagePassesFragment.managePassesViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final s0<MmdpManagePassesViewModel.ManagePassesState> stateLiveDataObserver = new s0() { // from class: com.disney.wdpro.mmdp.manage.b
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
            MmdpManagePassesFragment.stateLiveDataObserver$lambda$0(this.a, (MmdpManagePassesViewModel.ManagePassesState) obj);
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesFragment$Companion;", "", "<init>", "()V", "TAG", "", MmdpManagePassesFragment.ARG_GUEST_PASSES_DETAILS, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "guestPassesDetail", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull MmdpGuestPassesDetail guestPassesDetail) {
            Intrinsics.checkNotNullParameter(guestPassesDetail, "guestPassesDetail");
            MmdpManagePassesFragment mmdpManagePassesFragment = new MmdpManagePassesFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MmdpManagePassesFragment.ARG_GUEST_PASSES_DETAILS, guestPassesDetail);
            mmdpManagePassesFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mmdpManagePassesFragment).p(MmdpManagePassesFragment.TAG).m().l().withAnimations(new NavigationEntry.b(R.anim.mmdp_fade_in_anim, R.anim.mmdp_fade_out_anim)).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    private final void finishRefresh() {
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
        if (mmdpFragmentManagePassesBinding != null) {
            mmdpFragmentManagePassesBinding.pullToRefreshContainer.refreshComplete();
            mmdpFragmentManagePassesBinding.pullToRefreshContainer.setEnablePtr(true);
        }
    }

    private final MmdpManagePassesViewModel getManagePassesViewModel() {
        return (MmdpManagePassesViewModel) this.managePassesViewModel.getValue();
    }

    private final void handleNfcOffDialogEvent(MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig> dialogEvent) {
        MmdpNfcDisabledDialogConfig mmdpNfcDisabledDialogConfig = (MmdpNfcDisabledDialogConfig) dialogEvent.getPayloadIfNotHandled();
        if (mmdpNfcDisabledDialogConfig != null) {
            r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            new MmdpNfcDisabledDialog(rVarRequireActivity).showDialog(mmdpNfcDisabledDialogConfig);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, com.disney.wdpro.mmdp.manage.custom.AddPassesIconView] */
    private final void initHeader(String title, String rightViewContentDescription) {
        Context context = getContext();
        if (context != null) {
            getBaseHeaderActions$mmdp_lib_release().showTitle(true);
            getBaseHeaderActions$mmdp_lib_release().updateTitle(title);
            HeaderActions baseHeaderActions$mmdp_lib_release = getBaseHeaderActions$mmdp_lib_release();
            final ?? addPassesIconView = new AddPassesIconView(context, null, 0, 6, null);
            String string = addPassesIconView.getResources().getString(R.string.role_description_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AccessibilityExtensionsKt.setRoleDescription(addPassesIconView, string);
            addPassesIconView.setContentDescription(rightViewContentDescription);
            ViewExtensionsKt.setOnDebouncedClickListener$default(addPassesIconView, 0, new Function0() { // from class: com.disney.wdpro.mmdp.manage.d
                public final Object invoke() {
                    return MmdpManagePassesFragment.initHeader$lambda$0$0$0(this.a, addPassesIconView);
                }
            }, 1, null);
            baseHeaderActions$mmdp_lib_release.addRightView(addPassesIconView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit initHeader$lambda$0$0$0(MmdpManagePassesFragment mmdpManagePassesFragment, AddPassesIconView addPassesIconView) {
        IntentNavigationEntry.b bVarWithAnimations;
        IntentNavigationEntry.b bVarV;
        IntentNavigationEntry.b bVarR;
        mmdpManagePassesFragment.getManagePassesViewModel().onAddPassesIconClicked();
        com.disney.wdpro.aligator.c navigator = mmdpManagePassesFragment.getScreenNavigationHelper$mmdp_lib_release().getNavigator();
        if (navigator != null) {
            MmdpStackFlowActivity.Companion companion = MmdpStackFlowActivity.INSTANCE;
            Context context = addPassesIconView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IntentNavigationEntry.b bVarW = navigator.w(companion.createIntent(context, true, FlowType.MANAGE));
            if (bVarW != null && (bVarWithAnimations = bVarW.withAnimations(new com.disney.wdpro.support.anim.d())) != null && (bVarV = bVarWithAnimations.v(MmdpStackFlowActivity.ADD_PASSES_REQUEST_CODE)) != null && (bVarR = bVarV.r(mmdpManagePassesFragment)) != null) {
                bVarR.navigate();
            }
        }
        return Unit.INSTANCE;
    }

    private final void initPullToRefresh() {
        Context context = getContext();
        if (context != null) {
            PtrDisneyHeader mmdpManagePullToRefresh = new MmdpManagePullToRefresh(context, null, 0, 6, null);
            final MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
            if (mmdpFragmentManagePassesBinding != null) {
                mmdpFragmentManagePassesBinding.pullToRefreshContainer.setEnablePtr(true);
                mmdpFragmentManagePassesBinding.pullToRefreshContainer.setHeaderView(mmdpManagePullToRefresh);
                mmdpFragmentManagePassesBinding.pullToRefreshContainer.addPtrUIHandler(mmdpManagePullToRefresh);
                mmdpFragmentManagePassesBinding.pullToRefreshContainer.setPullToRefresh(true);
                mmdpFragmentManagePassesBinding.pullToRefreshContainer.setPtrHandler(new e80.b() { // from class: com.disney.wdpro.mmdp.manage.c
                    public final void onRefreshBegin(PtrBaseContainer ptrBaseContainer) {
                        MmdpManagePassesFragment.initPullToRefresh$lambda$0$0$0(mmdpFragmentManagePassesBinding, this, ptrBaseContainer);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPullToRefresh$lambda$0$0$0(MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding, MmdpManagePassesFragment mmdpManagePassesFragment, PtrBaseContainer ptrBaseContainer) {
        mmdpFragmentManagePassesBinding.pullToRefreshContainer.setEnablePtr(false);
        mmdpManagePassesFragment.getManagePassesViewModel().onPullToRefresh();
    }

    private final void initRecyclerView() {
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
        if (mmdpFragmentManagePassesBinding != null) {
            mmdpFragmentManagePassesBinding.passesList.setAdapter(getManagePassesAdapter$mmdp_lib_release());
            mmdpFragmentManagePassesBinding.passesList.setLayoutManager(new LinearLayoutManager(getContext()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpManagePassesViewModel managePassesViewModel_delegate$lambda$0(MmdpManagePassesFragment mmdpManagePassesFragment) {
        return (MmdpManagePassesViewModel) v1.d(mmdpManagePassesFragment, mmdpManagePassesFragment.getManagePassesViewModelFactory$mmdp_lib_release()).a(MmdpManagePassesViewModel.class);
    }

    private final void presentPasses(List<? extends MADiffUtilAdapterItem> models) {
        Loader loader;
        getManagePassesAdapter$mmdp_lib_release().submitList(models);
        finishRefresh();
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
        if (mmdpFragmentManagePassesBinding == null || (loader = mmdpFragmentManagePassesBinding.transparentLoader) == null) {
            return;
        }
        ViewExtensionsKt.setAsGone(loader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void stateLiveDataObserver$lambda$0(MmdpManagePassesFragment mmdpManagePassesFragment, MmdpManagePassesViewModel.ManagePassesState managePassesState) throws NoWhenBranchMatchedException {
        Loader loader;
        Loader loader2;
        Loader loader3;
        Intrinsics.checkNotNullParameter(managePassesState, "state");
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.ScreenContentRetrieved) {
            MmdpManagePassesViewModel.ManagePassesState.ScreenContentRetrieved screenContentRetrieved = (MmdpManagePassesViewModel.ManagePassesState.ScreenContentRetrieved) managePassesState;
            mmdpManagePassesFragment.initHeader(screenContentRetrieved.getTitle(), screenContentRetrieved.getRightViewContentDescription());
            MmdpManagePassesViewModel managePassesViewModel = mmdpManagePassesFragment.getManagePassesViewModel();
            Bundle arguments = mmdpManagePassesFragment.getArguments();
            managePassesViewModel.initializePasses(arguments != null ? (MmdpGuestPassesDetail) arguments.getParcelable(ARG_GUEST_PASSES_DETAILS) : null);
            return;
        }
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.RenderScreenViews) {
            mmdpManagePassesFragment.presentPasses(((MmdpManagePassesViewModel.ManagePassesState.RenderScreenViews) managePassesState).getModels());
            return;
        }
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.SomePassesWithErrorsState) {
            MmdpManagePassesViewModel.ManagePassesState.SomePassesWithErrorsState somePassesWithErrorsState = (MmdpManagePassesViewModel.ManagePassesState.SomePassesWithErrorsState) managePassesState;
            mmdpManagePassesFragment.presentPasses(somePassesWithErrorsState.getModels());
            mmdpManagePassesFragment.getBannerFactory$mmdp_lib_release().showBannerForMessageType(somePassesWithErrorsState.getErrorType(), (Throwable) null, (Function1) null);
            return;
        }
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.WaitForChangeThemeResultState) {
            com.disney.wdpro.aligator.c navigator = mmdpManagePassesFragment.getScreenNavigationHelper$mmdp_lib_release().getNavigator();
            if (navigator != null) {
                MmdpManagePassesViewModel.ManagePassesState.WaitForChangeThemeResultState waitForChangeThemeResultState = (MmdpManagePassesViewModel.ManagePassesState.WaitForChangeThemeResultState) managePassesState;
                NavigationExtensionsKt.navigateToChangeDesignFromFragment(navigator, mmdpManagePassesFragment.getContext(), mmdpManagePassesFragment, waitForChangeThemeResultState.getCurrentThemeId(), waitForChangeThemeResultState.getCurrentGuest(), FlowType.MANAGE, waitForChangeThemeResultState.getPassId());
                return;
            }
            return;
        }
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.ErrorState) {
            MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = mmdpManagePassesFragment.binding;
            if (mmdpFragmentManagePassesBinding != null && (loader3 = mmdpFragmentManagePassesBinding.transparentLoader) != null) {
                ViewExtensionsKt.setAsGone(loader3);
            }
            mmdpManagePassesFragment.finishRefresh();
            MmdpManagePassesViewModel.ManagePassesState.ErrorState errorState = (MmdpManagePassesViewModel.ManagePassesState.ErrorState) managePassesState;
            mmdpManagePassesFragment.getBannerFactory$mmdp_lib_release().showBannerForMessageType(errorState.getErrorType(), errorState.getBannerListener());
            return;
        }
        if (managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.LoadingState) {
            MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding2 = mmdpManagePassesFragment.binding;
            if (mmdpFragmentManagePassesBinding2 == null || (loader2 = mmdpFragmentManagePassesBinding2.transparentLoader) == null) {
                return;
            }
            ViewExtensionsKt.setAsVisible(loader2);
            return;
        }
        if (!(managePassesState instanceof MmdpManagePassesViewModel.ManagePassesState.AddPassesInvokedWhileLoadingState)) {
            throw new NoWhenBranchMatchedException();
        }
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding3 = mmdpManagePassesFragment.binding;
        if (mmdpFragmentManagePassesBinding3 == null || (loader = mmdpFragmentManagePassesBinding3.transparentLoader) == null) {
            return;
        }
        ViewExtensionsKt.setAsGone(loader);
    }

    private final void subscribeToModelChanges() {
        PtrDisneyContainer ptrDisneyContainer;
        getManagePassesViewModel().getShowNfcOffDialogLiveData().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.mmdp.manage.e
            public final void onChanged(Object obj) {
                MmdpManagePassesFragment.subscribeToModelChanges$lambda$0(this.a, (MAConsumeOnceEvent) obj);
            }
        });
        getManagePassesViewModel().getStateLiveData().observe(getViewLifecycleOwner(), this.stateLiveDataObserver);
        getManagePassesViewModel().retrieveScreenContent();
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
        if (mmdpFragmentManagePassesBinding == null || (ptrDisneyContainer = mmdpFragmentManagePassesBinding.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setEnablePtr(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToModelChanges$lambda$0(MmdpManagePassesFragment mmdpManagePassesFragment, MAConsumeOnceEvent mAConsumeOnceEvent) {
        Intrinsics.checkNotNull(mAConsumeOnceEvent);
        mmdpManagePassesFragment.handleNfcOffDialogEvent(mAConsumeOnceEvent);
    }

    @NotNull
    public final BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> getBannerFactory$mmdp_lib_release() {
        BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final ManagePassesAdapter getManagePassesAdapter$mmdp_lib_release() {
        ManagePassesAdapter managePassesAdapter = this.managePassesAdapter;
        if (managePassesAdapter != null) {
            return managePassesAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managePassesAdapter");
        return null;
    }

    @NotNull
    public final ViewModelFactory<MmdpManagePassesViewModel> getManagePassesViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpManagePassesViewModel> viewModelFactory = this.managePassesViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managePassesViewModelFactory");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper$mmdp_lib_release() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected void initDependencyInjection() {
        MmdpActivityComponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider");
        activity.getActivitySubComponent().managePassesFragmentComponent().managePassesModule(new MmdpManagePassesModule(this)).build().inject(this);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected int layoutId() {
        return R.layout.mmdp_fragment_manage_passes;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        subscribeToModelChanges();
        initPullToRefresh();
        initRecyclerView();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        Loader loader;
        Loader loader2;
        if (requestCode == 500 && resultCode == -1) {
            MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding = this.binding;
            if (mmdpFragmentManagePassesBinding != null && (loader2 = mmdpFragmentManagePassesBinding.transparentLoader) != null) {
                ViewExtensionsKt.setAsVisible(loader2);
            }
            getManagePassesViewModel().updateThemeForSelectedGuest(data != null ? data.getStringExtra(MmdpChangeThemeActivity.DESIGN_ID_SELECTED_KEY) : null);
            return;
        }
        if (requestCode == 601 && resultCode == -1) {
            MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBinding2 = this.binding;
            if (mmdpFragmentManagePassesBinding2 != null && (loader = mmdpFragmentManagePassesBinding2.transparentLoader) != null) {
                ViewExtensionsKt.setAsVisible(loader);
            }
            getManagePassesViewModel().fetchPassesData();
        }
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MmdpFragmentManagePassesBinding mmdpFragmentManagePassesBindingInflate = MmdpFragmentManagePassesBinding.inflate(inflater, container, false);
        this.binding = mmdpFragmentManagePassesBindingInflate;
        if (mmdpFragmentManagePassesBindingInflate != null) {
            return mmdpFragmentManagePassesBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        getManagePassesViewModel().getStateLiveData().removeObserver(this.stateLiveDataObserver);
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener
    public boolean onNavigationEvent(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getManagePassesViewModel().onBackPressed(event);
        return false;
    }

    public final void setBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setManagePassesAdapter$mmdp_lib_release(@NotNull ManagePassesAdapter managePassesAdapter) {
        Intrinsics.checkNotNullParameter(managePassesAdapter, "<set-?>");
        this.managePassesAdapter = managePassesAdapter;
    }

    public final void setManagePassesViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpManagePassesViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.managePassesViewModelFactory = viewModelFactory;
    }

    public final void setScreenNavigationHelper$mmdp_lib_release(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }
}
