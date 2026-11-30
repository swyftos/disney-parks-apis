package com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui;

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
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.delegates.MARecyclerViewAccessibilityDelegate;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFullScreenLoaderConfig;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionModule;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.navigation.OrionPartySelectionNavData;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.viewmodel.OrionPartySelectionViewModel;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionDiffUtilAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 t2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001tB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J?\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0006J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0006J!\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010&H\u0017¢\u0006\u0004\b/\u00100J)\u00106\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000104H\u0017¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b9\u0010\u001bJ\u001f\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:2\u0006\u00108\u001a\u00020\u0011H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0014¢\u0006\u0004\b@\u0010\u0006R(\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010[\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010]\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010j\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/OrionPartySelectionFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;", "state", "", "onUIStateChange", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel$UIState;)V", "initDependencyInjection", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;", "loaderConfig", "", "goBackOnDismiss", "", "throwable", "Lkotlin/Function0;", "retryTask", "createErrorBanner", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;ZLjava/lang/Throwable;Lkotlin/jvm/functions/Function0;)V", "isEnabled", "continueButtonEnabler", "(Z)V", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "updatedItems", "updateItemsToDisplay", "(Ljava/util/List;)V", "initializeRecyclerView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "", OrionDeepLinkConstants.REQUEST_CODE_KEY, "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "isSelected", "onSelectAllGuestsSelected", "", "guestId", "onGuestSelected", "(Ljava/lang/String;Z)V", "showLoading", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFullScreenLoaderConfig;)V", "dismissLoading", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/viewmodel/OrionPartySelectionViewModel;", "viewModel", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "accessibilityOnClickHelper", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "getAccessibilityOnClickHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "setAccessibilityOnClickHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "continueButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "isInitialLoad", "Z", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartySelectionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartySelectionFragment.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/OrionPartySelectionFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n10#2,3:367\n13#2:371\n10#3:370\n1#4:372\n*S KotlinDebug\n*F\n+ 1 OrionPartySelectionFragment.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/OrionPartySelectionFragment\n*L\n71#1:367,3\n71#1:371\n71#1:370\n*E\n"})
public final class OrionPartySelectionFragment extends OrionFragment implements MAPartyMemberDelegateAdapter.Listener, MASelectAllDelegateAdapter.Listener, MAViewAccessibilityExtensions {

    @NotNull
    private static final String LOADER_TAG = "OrionPartySelectionLoader";
    private static final int OPACITY_100_PERCENT = 255;
    private static final int OPACITY_70_PERCENT = 179;

    @NotNull
    private static final String PARTY_SELECTION_NAV_DATA_KEY = "partySelectionNavData";

    @Inject
    public MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper;
    private MAPartyMemberSelectionDiffUtilAdapter adapter;
    private HyperionButton continueButton;
    private LinearLayoutManager layoutManager;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;
    private RecyclerView recyclerView;

    @Inject
    public OrionPartyScreenConfig screenConfig;

    @Inject
    public x time;

    @Inject
    public MAViewModelFactory<OrionPartySelectionViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.a
        public final Object invoke() {
            return OrionPartySelectionFragment.viewModel_delegate$lambda$0(this.a);
        }
    });
    private boolean isInitialLoad = true;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/OrionPartySelectionFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/ui/OrionPartySelectionFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/navigation/OrionPartySelectionNavData;", "PARTY_SELECTION_NAV_DATA_KEY", "OPACITY_100_PERCENT", "", "OPACITY_70_PERCENT", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionPartySelectionFragment createNewInstance(@NotNull OrionPartySelectionNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionPartySelectionFragment orionPartySelectionFragment = new OrionPartySelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionPartySelectionFragment.PARTY_SELECTION_NAV_DATA_KEY, config);
            orionPartySelectionFragment.setArguments(bundle);
            return orionPartySelectionFragment;
        }

        private Companion() {
        }
    }

    private final void continueButtonEnabler(boolean isEnabled) {
        View view = this.continueButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view = null;
        }
        view.setEnabled(isEnabled);
    }

    private final void createErrorBanner(OrionErrors errorType, final OrionFullScreenLoaderConfig loaderConfig, final boolean goBackOnDismiss, Throwable throwable, final Function0<Unit> retryTask) {
        getBannerFactory$orion_ui_release().showBannerForMessageType(errorType, throwable, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.b
            public final Object invoke(Object obj) {
                return OrionPartySelectionFragment.createErrorBanner$lambda$0(loaderConfig, retryTask, goBackOnDismiss, this, (BannerAction) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit createErrorBanner$lambda$0(OrionFullScreenLoaderConfig orionFullScreenLoaderConfig, Function0 function0, boolean z, OrionPartySelectionFragment orionPartySelectionFragment, BannerAction bannerAction) throws NoWhenBranchMatchedException {
        r activity;
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (bannerAction instanceof BannerAction.Retry) {
            if (orionFullScreenLoaderConfig != null) {
                orionPartySelectionFragment.showLoading(orionFullScreenLoaderConfig);
            }
            function0.invoke();
        } else {
            if (!(bannerAction instanceof BannerAction.Dismiss)) {
                throw new NoWhenBranchMatchedException();
            }
            if (z && (activity = orionPartySelectionFragment.getActivity()) != null) {
                activity.onBackPressed();
            }
        }
        return Unit.INSTANCE;
    }

    private final OrionPartySelectionViewModel getViewModel() {
        return (OrionPartySelectionViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        OrionPartySelectionSubcomponentBuilderProvider orionPartySelectionSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionPartySelectionSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.party.confirm.v1.di.OrionPartySelectionSubcomponentBuilderProvider");
        orionPartySelectionSubcomponentBuilderProviderRequireActivity.getPartySelectionSubcomponentBuilder().partyModule(new OrionPartySelectionModule(this)).build().inject(this);
    }

    private final void initializeRecyclerView() {
        MAStickyHeaderLinearLayoutManager linearLayoutManager;
        RecyclerView.h hVar = null;
        this.adapter = new MAPartyMemberSelectionDiffUtilAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MASelectAllDelegateAdapter.Companion.getVIEW_TYPE()), new MASelectAllDelegateAdapter(this)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAStickyHeaderDelegateAdapter.Companion.getVIEW_TYPE()), new MAStickyHeaderDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter(this, getRendererFactory())), TuplesKt.to(Integer.valueOf(MAAddAGuestDelegateAdapter.Companion.getVIEW_TYPE()), new MAAddAGuestDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MANoGuestsMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MANoGuestsMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MAImageWithMessageDelegateAdapter(getRendererFactory())), TuplesKt.to(Integer.valueOf(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MATitleWithMessageDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}));
        View view = this.recyclerView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            linearLayoutManager = new LinearLayoutManager(requireContext(), 1, false);
        } else {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            linearLayoutManager = new MAStickyHeaderLinearLayoutManager(contextRequireContext, 1, false);
        }
        this.layoutManager = linearLayoutManager;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.q qVar = this.layoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            qVar = null;
        }
        recyclerView.setLayoutManager(qVar);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.h hVar2 = this.adapter;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            hVar = hVar2;
        }
        recyclerView2.setAdapter(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(OrionPartySelectionFragment orionPartySelectionFragment, OrionPartySelectionNavData orionPartySelectionNavData) {
        if (!orionPartySelectionFragment.isInitialLoad) {
            orionPartySelectionFragment.getViewModel().resumeFlow();
        } else {
            orionPartySelectionFragment.getViewModel().initFlow(orionPartySelectionNavData);
            orionPartySelectionFragment.isInitialLoad = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$2(OrionPartySelectionFragment orionPartySelectionFragment) {
        View view = orionPartySelectionFragment.recyclerView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view = null;
        }
        view.setFocusable(true);
        View view3 = orionPartySelectionFragment.continueButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
        } else {
            view2 = view3;
        }
        view2.setFocusable(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onUIStateChange(OrionPartySelectionViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (state instanceof OrionPartySelectionViewModel.UIState.Loading) {
            showLoading(((OrionPartySelectionViewModel.UIState.Loading) state).getLoaderConfig());
        } else if (state instanceof OrionPartySelectionViewModel.UIState.ScreenContentObtained) {
            OrionPartySelectionViewModel.UIState.ScreenContentObtained screenContentObtained = (OrionPartySelectionViewModel.UIState.ScreenContentObtained) state;
            getNavHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
            showLoading(screenContentObtained.getLoaderConfig());
        } else {
            View view = null;
            if (state instanceof OrionPartySelectionViewModel.UIState.AllGuestsRetrieved) {
                View view2 = this.continueButton;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                } else {
                    view = view2;
                }
                view.setVisibility(0);
                updateItemsToDisplay(((OrionPartySelectionViewModel.UIState.AllGuestsRetrieved) state).getViewTypes());
                dismissLoading();
            } else if (state instanceof OrionPartySelectionViewModel.UIState.GuestSelected) {
                OrionPartySelectionViewModel.UIState.GuestSelected guestSelected = (OrionPartySelectionViewModel.UIState.GuestSelected) state;
                updateItemsToDisplay(guestSelected.getViewTypes());
                MAPartyAccessibilityGuestOnClickHelper accessibilityOnClickHelper$orion_ui_release = getAccessibilityOnClickHelper$orion_ui_release();
                List<MADiffUtilAdapterItem> viewTypes = guestSelected.getViewTypes();
                View view3 = this.recyclerView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    view = view3;
                }
                accessibilityOnClickHelper$orion_ui_release.focusAndAnnounceMessage(viewTypes, view, guestSelected.getAccessibilityMessage(), guestSelected.getAccessibilityFocusId());
                if (guestSelected.isUnderMaxPartySize()) {
                    Banner.dismissCurrentBanner();
                }
            } else if (state instanceof OrionPartySelectionViewModel.UIState.SelectAllSelected) {
                OrionPartySelectionViewModel.UIState.SelectAllSelected selectAllSelected = (OrionPartySelectionViewModel.UIState.SelectAllSelected) state;
                updateItemsToDisplay(selectAllSelected.getViewTypes());
                if (!selectAllSelected.isAllSelected()) {
                    Banner.dismissCurrentBanner();
                }
                View view4 = getView();
                if (view4 != null) {
                    announceForAccessibilityIfScreenReaderOn(view4, selectAllSelected.getAccessibilityText());
                }
            } else if (state instanceof OrionPartySelectionViewModel.UIState.AddAGuestResult) {
                OrionPartySelectionViewModel.UIState.AddAGuestResult addAGuestResult = (OrionPartySelectionViewModel.UIState.AddAGuestResult) state;
                getNavHeaderHelper().setTitle(addAGuestResult.getScreenTitle());
                showLoading(addAGuestResult.getLoaderConfig());
            } else if (state instanceof OrionPartySelectionViewModel.UIState.ResumeScreenState) {
                OrionPartySelectionViewModel.UIState.ResumeScreenState resumeScreenState = (OrionPartySelectionViewModel.UIState.ResumeScreenState) state;
                getNavHeaderHelper().setTitle(resumeScreenState.getScreenTitle());
                View view5 = this.continueButton;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                } else {
                    view = view5;
                }
                view.setVisibility(0);
                updateItemsToDisplay(resumeScreenState.getViewTypes());
                dismissLoading();
            } else if (state instanceof OrionPartySelectionViewModel.UIState.GuestRetrievalError) {
                View view6 = this.continueButton;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                    view6 = null;
                }
                view6.setVisibility(8);
                OrionPartySelectionViewModel.UIState.GuestRetrievalError guestRetrievalError = (OrionPartySelectionViewModel.UIState.GuestRetrievalError) state;
                getNavHeaderHelper().setTitle(guestRetrievalError.getSnowballHeaderText());
                View view7 = this.adapter;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    view = view7;
                }
                view.submitList(guestRetrievalError.getViewTypes());
                dismissLoading();
                createErrorBanner(guestRetrievalError.getError(), guestRetrievalError.getLoaderConfig(), guestRetrievalError.getGoBackOnDismiss(), guestRetrievalError.getThrowable(), guestRetrievalError.getRetryTask());
            } else if (state instanceof OrionPartySelectionViewModel.UIState.GuestEligibilityReceived) {
                dismissLoading();
            } else if (state instanceof OrionPartySelectionViewModel.UIState.Error) {
                dismissLoading();
                OrionPartySelectionViewModel.UIState.Error error = (OrionPartySelectionViewModel.UIState.Error) state;
                createErrorBanner(error.getError(), error.getLoaderConfig(), error.getGoBackOnDismiss(), error.getThrowable(), error.getRetryTask());
            } else {
                if (state != null) {
                    throw new NoWhenBranchMatchedException();
                }
                getCrashHelper$orion_ui_release().recordHandledException(new IllegalStateException("onUIStateChange processed a null state"));
            }
        }
        continueButtonEnabler(state != null ? state.getIsContinueEnabled() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(OrionPartySelectionFragment orionPartySelectionFragment) {
        orionPartySelectionFragment.getViewModel().onContinuePressed();
        return Unit.INSTANCE;
    }

    private final void updateItemsToDisplay(List<? extends MADiffUtilAdapterItem> updatedItems) {
        androidx.recyclerview.widget.r rVar = this.adapter;
        if (rVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            rVar = null;
        }
        rVar.submitList(updatedItems);
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = linearLayoutManager instanceof MAStickyHeaderLinearLayoutManager ? (MAStickyHeaderLinearLayoutManager) linearLayoutManager : null;
        if (mAStickyHeaderLinearLayoutManager != null) {
            mAStickyHeaderLinearLayoutManager.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPartySelectionViewModel viewModel_delegate$lambda$0(OrionPartySelectionFragment orionPartySelectionFragment) {
        return (OrionPartySelectionViewModel) v1.d(orionPartySelectionFragment, orionPartySelectionFragment.getViewModelFactory$orion_ui_release()).a(OrionPartySelectionViewModel.class);
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    protected void dismissLoading() {
        getNavHeaderHelper().setVisibility(0);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    @NotNull
    public final MAPartyAccessibilityGuestOnClickHelper getAccessibilityOnClickHelper$orion_ui_release() {
        MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper = this.accessibilityOnClickHelper;
        if (mAPartyAccessibilityGuestOnClickHelper != null) {
            return mAPartyAccessibilityGuestOnClickHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityOnClickHelper");
        return null;
    }

    @NotNull
    public final OrionPartyScreenConfig getScreenConfig() {
        OrionPartyScreenConfig orionPartyScreenConfig = this.screenConfig;
        if (orionPartyScreenConfig != null) {
            return orionPartyScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPartySelectionViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionPartySelectionViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initDependencyInjection();
        Bundle arguments = getArguments();
        View view = null;
        final OrionPartySelectionNavData orionPartySelectionNavData = arguments != null ? (OrionPartySelectionNavData) arguments.getParcelable(PARTY_SELECTION_NAV_DATA_KEY) : null;
        if (orionPartySelectionNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        getNavHeaderHelper().setVisibility(4);
        initializeRecyclerView();
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view2 = null;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view2))) {
            View view3 = this.continueButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("continueButton");
                view3 = null;
            }
            view3.setFocusable(false);
            View view4 = this.recyclerView;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                view4 = null;
            }
            view4.setFocusable(false);
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setItemAnimator((RecyclerView.n) null);
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            MARecyclerViewAccessibilityDelegate.Config config = new MARecyclerViewAccessibilityDelegate.Config(true, true);
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            recyclerView2.setAccessibilityDelegateCompat(new MARecyclerViewAccessibilityDelegate(config, recyclerView3));
        } else {
            RecyclerView recyclerView4 = this.recyclerView;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView4 = null;
            }
            recyclerView4.setItemAnimator(new MAViewHolderReUserItemAnimator());
        }
        getLifecycle().a(getViewModel());
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                this.a.onUIStateChange((OrionPartySelectionViewModel.UIState) obj);
            }
        });
        View view5 = this.recyclerView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            view5 = null;
        }
        view5.post(new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.d
            @Override // java.lang.Runnable
            public final void run() {
                OrionPartySelectionFragment.onActivityCreated$lambda$1(this.a, orionPartySelectionNavData);
            }
        });
        View view6 = this.recyclerView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            view = view6;
        }
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(view))) {
            getNavHeaderHelper().requestFocusOnHeader(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.e
                public final Object invoke() {
                    return OrionPartySelectionFragment.onActivityCreated$lambda$2(this.a);
                }
            });
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode == -1) {
            getViewModel().onLinkAGuestResult(data != null ? data.getBooleanExtra(getScreenConfig().getLinkingGuestSuccessKey(), false) : false);
        } else if (resultCode == 100300 && requestCode == 100301) {
            getViewModel().onLinkAGuestResult(true);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_choose_party, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = (OrionVistaLoaderOverlay) viewInflate.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionPartySelectionFragment.class).getSimpleName(), null, null, 12, null);
        } else {
            orionVistaLoaderOverlay = null;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        return viewInflate;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    public void onGuestSelected(@NotNull String guestId, boolean isSelected) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        getViewModel().selectGuest(guestId, isSelected);
    }

    public void onSelectAllGuestsSelected(boolean isSelected) {
        getViewModel().selectAll(isSelected);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.ma_recycler_container);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.recyclerView = recyclerViewFindViewById;
        View viewFindViewById = view.findViewById(R.id.ma_btn_choose_party_continue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.continueButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("continueButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.party.confirm.v1.ui.f
            public final Object invoke() {
                return OrionPartySelectionFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setAccessibilityOnClickHelper$orion_ui_release(@NotNull MAPartyAccessibilityGuestOnClickHelper mAPartyAccessibilityGuestOnClickHelper) {
        Intrinsics.checkNotNullParameter(mAPartyAccessibilityGuestOnClickHelper, "<set-?>");
        this.accessibilityOnClickHelper = mAPartyAccessibilityGuestOnClickHelper;
    }

    public final void setScreenConfig(@NotNull OrionPartyScreenConfig orionPartyScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "<set-?>");
        this.screenConfig = orionPartyScreenConfig;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionPartySelectionViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    protected void showLoading(@NotNull OrionFullScreenLoaderConfig loaderConfig) {
        Intrinsics.checkNotNullParameter(loaderConfig, "loaderConfig");
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            orionVistaLoaderOverlay.show(loaderConfig);
        }
    }
}
