package com.disney.wdpro.ma.detail.ui.cancel;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.di.MACancelPartyModule;
import com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponentProvider;
import com.disney.wdpro.ma.detail.ui.common.ui.MADetailFragment;
import com.disney.wdpro.ma.detail.ui.databinding.FragmentMaCancelPartyBinding;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.detail.ui.errors.MADetailsErrors;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.MADefaultPartySelectionAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAGuestSelectWithOptionalMsgDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderLinearLayoutManager;
import com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002tsB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010\u0019J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u0010\u000fR(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R2\u0010C\u001a\u0012\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0?j\u0002`B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR,\u0010S\u001a\f\u0012\u0004\u0012\u00020Q0Pj\u0002`R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001b\u0010]\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020m8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q¨\u0006u"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment;", "Lcom/disney/wdpro/ma/detail/ui/common/ui/MADetailFragment;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Listener;", "<init>", "()V", "", "initDependencyInjection", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;", "state", "onUIStateChange", "(Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel$UIState;)V", "", "isEnabled", "cancelButtonEnabler", "(Z)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "updatedViewTypes", "updateViewTypesToDisplay", "(Ljava/util/List;)V", "", "message", "isTranslucent", "showLoadingScreen", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "guestId", "isSelected", "onGuestSelected", "onSelectAllGuestsSelected", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrors;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/detail/ui/errors/MADetailsErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_detail_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$ma_detail_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$ma_detail_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "getDynamicData", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "setDynamicData", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyViewModel;", "viewModel", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "stickyLayoutManager", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderLinearLayoutManager;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MADefaultPartySelectionAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/choose_party/adapter/MADefaultPartySelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/views/HyperionButton;", "cancelButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment$Listener;", "listener", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment$Listener;", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaCancelPartyBinding;", "_binding", "Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaCancelPartyBinding;", "getBinding", "()Lcom/disney/wdpro/ma/detail/ui/databinding/FragmentMaCancelPartyBinding;", "binding", "Companion", "Listener", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMACancelPartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MACancelPartyFragment.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,212:1\n1#2:213\n10#3,3:214\n13#3:218\n10#4:217\n9#5,4:219\n*S KotlinDebug\n*F\n+ 1 MACancelPartyFragment.kt\ncom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment\n*L\n62#1:214,3\n62#1:218\n62#1:217\n123#1:219,4\n*E\n"})
public final class MACancelPartyFragment extends MADetailFragment implements MASelectAllDelegateAdapter.Listener, MAGuestSelectWithOptionalMsgDelegateAdapter.Listener {

    @NotNull
    private static final String ARG_PARK_PASS_CANCEL_PARTY_CONFIG = "PARK_PASS_CANCEL_PARTY_CONFIG";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int OPACITY_100_PERCENT = 255;
    private static final int OPACITY_70_PERCENT = 179;

    @Nullable
    private FragmentMaCancelPartyBinding _binding;
    private MADefaultPartySelectionAdapter adapter;

    @Inject
    public BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory;
    private HyperionButton cancelButton;

    @Inject
    public o crashHelper;

    @Inject
    public MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @Nullable
    private Listener listener;
    private RecyclerView recyclerView;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    private MAStickyHeaderLinearLayoutManager stickyLayoutManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.detail.ui.cancel.e
        public final Object invoke() {
            return MACancelPartyFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MACancelPartyViewModel> viewModelFactory;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment$Companion;", "", "<init>", "()V", "ARG_PARK_PASS_CANCEL_PARTY_CONFIG", "", "newInstance", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment;", "config", "Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyConfig;", "OPACITY_100_PERCENT", "", "OPACITY_70_PERCENT", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MACancelPartyFragment newInstance(@NotNull MACancelPartyConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            MACancelPartyFragment mACancelPartyFragment = new MACancelPartyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MACancelPartyFragment.ARG_PARK_PASS_CANCEL_PARTY_CONFIG, config);
            mACancelPartyFragment.setArguments(bundle);
            return mACancelPartyFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/cancel/MACancelPartyFragment$Listener;", "", "onCancelSuccess", "", "entitlementIds", "", "", "isAnyPartyMemberUnselected", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public interface Listener {
        void onCancelSuccess(@NotNull List<String> entitlementIds, boolean isAnyPartyMemberUnselected);
    }

    private final void cancelButtonEnabler(boolean isEnabled) {
        if (isEnabled) {
            getBinding().maCancelMotionLayout.d0();
        } else {
            getBinding().maCancelMotionLayout.f0();
        }
    }

    private final FragmentMaCancelPartyBinding getBinding() {
        FragmentMaCancelPartyBinding fragmentMaCancelPartyBinding = this._binding;
        Intrinsics.checkNotNull(fragmentMaCancelPartyBinding);
        return fragmentMaCancelPartyBinding;
    }

    private final MACancelPartyViewModel getViewModel() {
        return (MACancelPartyViewModel) this.viewModel.getValue();
    }

    private final void initDependencyInjection() {
        CancelActivitySubComponentProvider cancelActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(cancelActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.cancel.di.CancelActivitySubComponentProvider");
        cancelActivitySubComponentProviderRequireActivity.getCancelActivitySubComponent().getCancelPartyFragmentSubComponentBuilder().cancelPartyModule(new MACancelPartyModule(this)).build().inject(this);
    }

    @JvmStatic
    @NotNull
    public static final MACancelPartyFragment newInstance(@NotNull MACancelPartyConfig mACancelPartyConfig) {
        return INSTANCE.newInstance(mACancelPartyConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onActivityCreated$lambda$1(MACancelPartyFragment mACancelPartyFragment, MACancelPartyViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        mACancelPartyFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$2(MACancelPartyFragment mACancelPartyFragment) {
        Parcelable parcelable;
        Bundle arguments = mACancelPartyFragment.getArguments();
        MACancelPartyConfig mACancelPartyConfig = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_PARK_PASS_CANCEL_PARTY_CONFIG, MACancelPartyConfig.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_PARK_PASS_CANCEL_PARTY_CONFIG);
                parcelable = (MACancelPartyConfig) (parcelable2 instanceof MACancelPartyConfig ? parcelable2 : null);
            }
            mACancelPartyConfig = (MACancelPartyConfig) parcelable;
        }
        if (mACancelPartyConfig == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        mACancelPartyFragment.getViewModel().initFlow(mACancelPartyConfig);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(MACancelPartyViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (state instanceof MACancelPartyViewModel.UIState.Loading) {
            MACancelPartyViewModel.UIState.Loading loading = (MACancelPartyViewModel.UIState.Loading) state;
            showLoadingScreen(loading.getMessage(), loading.isTranslucent());
            return;
        }
        MADefaultPartySelectionAdapter mADefaultPartySelectionAdapter = null;
        if (state instanceof MACancelPartyViewModel.UIState.AllGuestsRetrieved) {
            MADefaultPartySelectionAdapter mADefaultPartySelectionAdapter2 = this.adapter;
            if (mADefaultPartySelectionAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                mADefaultPartySelectionAdapter = mADefaultPartySelectionAdapter2;
            }
            mADefaultPartySelectionAdapter.addViewTypesToDisplay(((MACancelPartyViewModel.UIState.AllGuestsRetrieved) state).getViewTypes());
            return;
        }
        if (state instanceof MACancelPartyViewModel.UIState.GuestSelected) {
            MACancelPartyViewModel.UIState.GuestSelected guestSelected = (MACancelPartyViewModel.UIState.GuestSelected) state;
            updateViewTypesToDisplay(guestSelected.getViewTypes());
            cancelButtonEnabler(guestSelected.getIsCancelEnabled());
            return;
        }
        if (state instanceof MACancelPartyViewModel.UIState.SelectAllSelected) {
            MACancelPartyViewModel.UIState.SelectAllSelected selectAllSelected = (MACancelPartyViewModel.UIState.SelectAllSelected) state;
            updateViewTypesToDisplay(selectAllSelected.getViewTypes());
            cancelButtonEnabler(selectAllSelected.getIsCancelEnabled());
        } else {
            if (!(state instanceof MACancelPartyViewModel.UIState.CancelEntitlementsResult)) {
                if (state != null) {
                    throw new NoWhenBranchMatchedException();
                }
                getCrashHelper$ma_detail_ui_release().recordHandledException(new IllegalStateException("onUIStateChange processed a null state"));
                return;
            }
            dismissFullScreenLoader(this);
            MACancelPartyViewModel.UIState.CancelEntitlementsResult cancelEntitlementsResult = (MACancelPartyViewModel.UIState.CancelEntitlementsResult) state;
            if (!cancelEntitlementsResult.isSuccess()) {
                BannerFactory.showBannerForMessageType$default(getBannerFactory$ma_detail_ui_release(), MADetailsErrors.CancelEntitlementsFailure.INSTANCE, (Function1) null, 2, (Object) null);
                return;
            }
            Listener listener = this.listener;
            if (listener != null) {
                listener.onCancelSuccess(cancelEntitlementsResult.getEntitlementIds(), cancelEntitlementsResult.isAnyPartyMemberUnselected());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(MACancelPartyFragment mACancelPartyFragment) {
        mACancelPartyFragment.getViewModel().cancelSelectedGuests();
        return Unit.INSTANCE;
    }

    private final void showLoadingScreen(String message, boolean isTranslucent) {
        showFullScreenLoader(this, new FullScreenLoaderDialogFragment.Config(message, 0, 0, 0, isTranslucent ? OPACITY_70_PERCENT : OPACITY_100_PERCENT, 0, 0, (MAAssetType) null, 238, (DefaultConstructorMarker) null));
    }

    static /* synthetic */ void showLoadingScreen$default(MACancelPartyFragment mACancelPartyFragment, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mACancelPartyFragment.showLoadingScreen(str, z);
    }

    private final void updateViewTypesToDisplay(List<? extends g> updatedViewTypes) {
        MADefaultPartySelectionAdapter mADefaultPartySelectionAdapter = this.adapter;
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager = null;
        if (mADefaultPartySelectionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            mADefaultPartySelectionAdapter = null;
        }
        mADefaultPartySelectionAdapter.updateViewTypesToDisplay(updatedViewTypes);
        MAStickyHeaderLinearLayoutManager mAStickyHeaderLinearLayoutManager2 = this.stickyLayoutManager;
        if (mAStickyHeaderLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyLayoutManager");
        } else {
            mAStickyHeaderLinearLayoutManager = mAStickyHeaderLinearLayoutManager2;
        }
        mAStickyHeaderLinearLayoutManager.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MACancelPartyViewModel viewModel_delegate$lambda$0(MACancelPartyFragment mACancelPartyFragment) {
        return (MACancelPartyViewModel) v1.d(mACancelPartyFragment, mACancelPartyFragment.getViewModelFactory()).a(MACancelPartyViewModel.class);
    }

    @NotNull
    public final BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> getBannerFactory$ma_detail_ui_release() {
        BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final o getCrashHelper$ma_detail_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MagicAccessDynamicData<MADetailCMSDocument> getDynamicData() {
        MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData = this.dynamicData;
        if (magicAccessDynamicData != null) {
            return magicAccessDynamicData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dynamicData");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<MACancelPartyViewModel> getViewModelFactory() {
        MAViewModelFactory<MACancelPartyViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String cancelPartyContinueButton;
        String string;
        super.onActivityCreated(savedInstanceState);
        initDependencyInjection();
        SnowballHeader snowballHeaderFindViewById = requireActivity().findViewById(R.id.toolbar);
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) getDynamicData().getDocument();
        View view = null;
        MADetailCMSCommon common = mADetailCMSDocument != null ? mADetailCMSDocument.getCommon() : null;
        if (snowballHeaderFindViewById != null) {
            if (common == null || (string = common.getCancelPartyHeader()) == null) {
                string = getString(R.string.ma_cancel_party_header);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            snowballHeaderFindViewById.setHeaderTitle(string);
        }
        if (common != null && (cancelPartyContinueButton = common.getCancelPartyContinueButton()) != null) {
            TextView textView = this.cancelButton;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
                textView = null;
            }
            textView.setText(cancelPartyContinueButton);
        }
        this.adapter = new MADefaultPartySelectionAdapter(getRendererFactory(), this, this);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.stickyLayoutManager = new MAStickyHeaderLinearLayoutManager(contextRequireContext, 1, false);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.q qVar = this.stickyLayoutManager;
        if (qVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickyLayoutManager");
            qVar = null;
        }
        recyclerView.setLayoutManager(qVar);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView2.setAdapter(hVar);
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new MACancelPartyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.detail.ui.cancel.c
            public final Object invoke(Object obj) {
                return MACancelPartyFragment.onActivityCreated$lambda$1(this.a, (MACancelPartyViewModel.UIState) obj);
            }
        }));
        View view2 = this.recyclerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            view = view2;
        }
        view.post(new Runnable() { // from class: com.disney.wdpro.ma.detail.ui.cancel.d
            @Override // java.lang.Runnable
            public final void run() {
                MACancelPartyFragment.onActivityCreated$lambda$2(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof Listener) {
            this.listener = (Listener) context;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentMaCancelPartyBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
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
        View viewFindViewById = view.findViewById(R.id.ma_btn_choose_party_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View view2 = (HyperionButton) viewFindViewById;
        this.cancelButton = view2;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view2 = null;
        }
        ViewExtensionsKt.setOnDebouncedClickListener$default(view2, 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.cancel.b
            public final Object invoke() {
                return MACancelPartyFragment.onViewCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
    }

    public final void setBannerFactory$ma_detail_ui_release(@NotNull BannerFactory<MADetailsErrors, MADetailsErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setCrashHelper$ma_detail_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setDynamicData(@NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "<set-?>");
        this.dynamicData = magicAccessDynamicData;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<MACancelPartyViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
