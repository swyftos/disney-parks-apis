package com.disney.wdpro.dine.mvvm.modify.party;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.ParticipantDA;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyAdapter;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyRecyclerModelWrapper;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.ui.databinding.FragmentDineSelectPartyBinding;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.sticky_header.m;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\b*\u0002kn\u0018\u0000 t2\u00020\u0001:\u0001tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u001d\u0010\u001c\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&J-\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b/\u00100J)\u00105\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010e\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010b\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010s\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyState;", "state", "", "onStateChanged", "(Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyState;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "model", "onDisplayParty", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "", "insertionIndex", "onUpdatePartySelection", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;I)V", "onDisplayLoader", "onHideLoader", "onDisplaySavePartyLoader", "onHideSavePartyLoader", "onDisplayLoadFriendsErrorBanner", "onDisplayUpdatePartyErrorBanner", "onHideSaveButton", "onShowSaveButton", "", "exceptions", "onFadeFriends", "(Ljava/util/List;)V", "onEnableFriends", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "displayBanner", "(Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;)V", "Landroid/os/Bundle;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningItem", "(Landroid/os/Bundle;)Lcom/disney/wdpro/service/model/dining/DiningItem;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineSelectPartyBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineSelectPartyBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions$dine_ui_release", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions$dine_ui_release", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "updatePartyAdapter", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "getUpdatePartyAdapter$dine_ui_release", "()Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;", "setUpdatePartyAdapter$dine_ui_release", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel;", "updatePartyViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getUpdatePartyViewModelFactory$dine_ui_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setUpdatePartyViewModelFactory$dine_ui_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "cbCommerceDineDetailManager", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "getCbCommerceDineDetailManager$dine_ui_release", "()Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "setCbCommerceDineDetailManager$dine_ui_release", "(Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;)V", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "", "fadeDelay", "J", "Landroidx/recyclerview/widget/g;", "itemAnimator", "Landroidx/recyclerview/widget/g;", "updatePartyViewModel$delegate", "Lkotlin/Lazy;", "getUpdatePartyViewModel", "()Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyViewModel;", "updatePartyViewModel", "Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeadersItemDecoration$delegate", "getStickyHeadersItemDecoration", "()Landroidx/recyclerview/widget/RecyclerView$p;", "stickyHeadersItemDecoration", "com/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment$fetchFriendsFailureErrorBannerListener$1", "fetchFriendsFailureErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment$fetchFriendsFailureErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment$savePartyFailureErrorBannerListener$1", "savePartyFailureErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment$savePartyFailureErrorBannerListener$1;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentDineSelectPartyBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdatePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatePartyFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,229:1\n41#2,2:230\n29#2:232\n43#2:233\n13#2,3:234\n16#2:238\n13#3:237\n*S KotlinDebug\n*F\n+ 1 UpdatePartyFragment.kt\ncom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment\n*L\n98#1:230,2\n98#1:232\n98#1:233\n66#1:234,3\n66#1:238\n66#1:237\n*E\n"})
public final class UpdatePartyFragment extends KDineBaseFragment {

    @NotNull
    private static final String ARG_DINING_ITEM = "ARG_DINING_ITEM";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "TAG_UPDATE_PARTY";

    @Nullable
    private FragmentDineSelectPartyBinding _binding;

    @Inject
    public CBCommerceDineDetailManager cbCommerceDineDetailManager;
    private final long fadeDelay = 1000;
    private com.disney.wdpro.support.recyclerview.fade.c fadeRecyclerViewItems;

    @NotNull
    private final UpdatePartyFragment$fetchFriendsFailureErrorBannerListener$1 fetchFriendsFailureErrorBannerListener;

    @Inject
    public HeaderActions headerActions;

    @NotNull
    private final androidx.recyclerview.widget.g itemAnimator;

    @NotNull
    private final UpdatePartyFragment$savePartyFailureErrorBannerListener$1 savePartyFailureErrorBannerListener;

    /* JADX INFO: renamed from: stickyHeadersItemDecoration$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy stickyHeadersItemDecoration;

    @Inject
    public UpdatePartyAdapter updatePartyAdapter;

    /* JADX INFO: renamed from: updatePartyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy updatePartyViewModel;

    @Inject
    public k<UpdatePartyViewModel> updatePartyViewModelFactory;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/UpdatePartyFragment$Companion;", "", "<init>", "()V", UpdatePartyFragment.ARG_DINING_ITEM, "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "TAG", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull DiningItem diningItem) {
            Intrinsics.checkNotNullParameter(diningItem, "diningItem");
            UpdatePartyFragment updatePartyFragment = new UpdatePartyFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(UpdatePartyFragment.ARG_DINING_ITEM, diningItem);
            updatePartyFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(updatePartyFragment).p(UpdatePartyFragment.TAG).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment$fetchFriendsFailureErrorBannerListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment$savePartyFailureErrorBannerListener$1] */
    public UpdatePartyFragment() {
        androidx.recyclerview.widget.g gVar = new androidx.recyclerview.widget.g();
        gVar.setAddDuration(500L);
        gVar.setRemoveDuration(500L);
        gVar.setChangeDuration(0L);
        gVar.setMoveDuration(500L);
        this.itemAnimator = gVar;
        this.updatePartyViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.party.c
            public final Object invoke() {
                return UpdatePartyFragment.updatePartyViewModel_delegate$lambda$0(this.a);
            }
        });
        this.stickyHeadersItemDecoration = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.modify.party.d
            public final Object invoke() {
                return UpdatePartyFragment.stickyHeadersItemDecoration_delegate$lambda$0(this.a);
            }
        });
        this.fetchFriendsFailureErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment$fetchFriendsFailureErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                UpdatePartyViewModel.fetchFamilyAndFriends$default(this.this$0.getUpdatePartyViewModel(), null, 1, null);
            }
        };
        this.savePartyFailureErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment$savePartyFailureErrorBannerListener$1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                this.this$0.getUpdatePartyViewModel().saveParty$dine_ui_release();
            }
        };
    }

    private final void displayBanner(ErrorBannerFragment.d listener) {
        FragmentExtensionsKt.showBanner(this, getCbCommerceDineDetailManager$dine_ui_release().getErrorString("description"), listener, true, getCbCommerceDineDetailManager$dine_ui_release().getErrorString("title"));
    }

    private final FragmentDineSelectPartyBinding getBinding() {
        FragmentDineSelectPartyBinding fragmentDineSelectPartyBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDineSelectPartyBinding);
        return fragmentDineSelectPartyBinding;
    }

    private final DiningItem getDiningItem(Bundle bundle) {
        DiningItem serializable = bundle.getSerializable(ARG_DINING_ITEM);
        if (serializable instanceof DiningItem) {
            return serializable;
        }
        return null;
    }

    private final RecyclerView.p getStickyHeadersItemDecoration() {
        return (RecyclerView.p) this.stickyHeadersItemDecoration.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UpdatePartyViewModel getUpdatePartyViewModel() {
        return (UpdatePartyViewModel) this.updatePartyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$1(UpdatePartyFragment updatePartyFragment, View view) {
        updatePartyFragment.getUpdatePartyViewModel().saveParty$dine_ui_release();
    }

    private final void onDisplayLoadFriendsErrorBanner() {
        displayBanner(this.fetchFriendsFailureErrorBannerListener);
    }

    private final void onDisplayLoader() {
        getUpdatePartyAdapter$dine_ui_release().clearModel();
        RelativeLayout relativeLayout = getBinding().dineContainerSelectPartyLoading;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "dineContainerSelectPartyLoading");
        ViewExtensionsKt.setAsVisible(relativeLayout);
    }

    private final void onDisplayParty(UpdatePartyRecyclerModelWrapper model) {
        getUpdatePartyAdapter$dine_ui_release().setModels(model);
    }

    private final void onDisplaySavePartyLoader() {
        RelativeLayout relativeLayout = getBinding().dineContainerSelectPartySavingParty;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "dineContainerSelectPartySavingParty");
        ViewExtensionsKt.setAsVisible(relativeLayout);
    }

    private final void onDisplayUpdatePartyErrorBanner() {
        displayBanner(this.savePartyFailureErrorBannerListener);
    }

    private final void onEnableFriends() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
    }

    private final void onFadeFriends(final List<Integer> exceptions) {
        getBinding().dineRvSelectParty.postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.modify.party.b
            @Override // java.lang.Runnable
            public final void run() {
                UpdatePartyFragment.onFadeFriends$lambda$0(this.a, exceptions);
            }
        }, this.fadeDelay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFadeFriends$lambda$0(UpdatePartyFragment updatePartyFragment, List list) {
        com.disney.wdpro.support.recyclerview.fade.c cVar = updatePartyFragment.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(list, false, false);
    }

    private final void onHideLoader() {
        RelativeLayout relativeLayout = getBinding().dineContainerSelectPartyLoading;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "dineContainerSelectPartyLoading");
        ViewExtensionsKt.setAsGone(relativeLayout);
    }

    private final void onHideSaveButton() {
        HyperionButton hyperionButton = getBinding().btnDinePartyMemberConfirm;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnDinePartyMemberConfirm");
        ViewExtensionsKt.setAsGone(hyperionButton);
    }

    private final void onHideSavePartyLoader() {
        RelativeLayout relativeLayout = getBinding().dineContainerSelectPartySavingParty;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "dineContainerSelectPartySavingParty");
        ViewExtensionsKt.setAsGone(relativeLayout);
    }

    private final void onShowSaveButton() {
        HyperionButton hyperionButton = getBinding().btnDinePartyMemberConfirm;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnDinePartyMemberConfirm");
        ViewExtensionsKt.setAsVisible(hyperionButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStateChanged(UpdatePartyState state) {
        if (state instanceof UpdatePartyState.DisplayLoader) {
            onDisplayLoader();
            return;
        }
        if (state instanceof UpdatePartyState.HideLoader) {
            onHideLoader();
            return;
        }
        if (state instanceof UpdatePartyState.DisplayParty) {
            onDisplayParty(((UpdatePartyState.DisplayParty) state).getModel());
            return;
        }
        if (state instanceof UpdatePartyState.UpdateParty) {
            UpdatePartyState.UpdateParty updateParty = (UpdatePartyState.UpdateParty) state;
            onUpdatePartySelection(updateParty.getModel(), updateParty.getInsertionIndex());
            return;
        }
        if (state instanceof UpdatePartyState.DisplayUpdatePartyLoader) {
            onDisplaySavePartyLoader();
            return;
        }
        if (state instanceof UpdatePartyState.HideUpdatePartyLoader) {
            onHideSavePartyLoader();
            return;
        }
        if (state instanceof UpdatePartyState.DisplayLoadFriendsErrorBanner) {
            onDisplayLoadFriendsErrorBanner();
            return;
        }
        if (state instanceof UpdatePartyState.DisplayUpdatePartyErrorBanner) {
            onDisplayUpdatePartyErrorBanner();
            return;
        }
        if (state instanceof UpdatePartyState.HideSaveButton) {
            onHideSaveButton();
            return;
        }
        if (state instanceof UpdatePartyState.ShowSaveButton) {
            onShowSaveButton();
        } else if (state instanceof UpdatePartyState.FadeFriends) {
            onFadeFriends(((UpdatePartyState.FadeFriends) state).getFadeExceptions());
        } else if (state instanceof UpdatePartyState.EnableFriends) {
            onEnableFriends();
        }
    }

    private final void onUpdatePartySelection(ParticipantDA.Model model, int insertionIndex) {
        getUpdatePartyAdapter$dine_ui_release().moveModel(model, insertionIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m stickyHeadersItemDecoration_delegate$lambda$0(UpdatePartyFragment updatePartyFragment) {
        return new m(updatePartyFragment.getUpdatePartyAdapter$dine_ui_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdatePartyViewModel updatePartyViewModel_delegate$lambda$0(UpdatePartyFragment updatePartyFragment) {
        return (UpdatePartyViewModel) v1.d(updatePartyFragment, updatePartyFragment.getUpdatePartyViewModelFactory$dine_ui_release()).a(UpdatePartyViewModel.class);
    }

    @NotNull
    public final CBCommerceDineDetailManager getCbCommerceDineDetailManager$dine_ui_release() {
        CBCommerceDineDetailManager cBCommerceDineDetailManager = this.cbCommerceDineDetailManager;
        if (cBCommerceDineDetailManager != null) {
            return cBCommerceDineDetailManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cbCommerceDineDetailManager");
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
    public final UpdatePartyAdapter getUpdatePartyAdapter$dine_ui_release() {
        UpdatePartyAdapter updatePartyAdapter = this.updatePartyAdapter;
        if (updatePartyAdapter != null) {
            return updatePartyAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updatePartyAdapter");
        return null;
    }

    @NotNull
    public final k<UpdatePartyViewModel> getUpdatePartyViewModelFactory$dine_ui_release() {
        k<UpdatePartyViewModel> kVar = this.updatePartyViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("updatePartyViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        DiningItem diningItem;
        super.onActivityCreated(savedInstanceState);
        m0<UpdatePartyState> screenStateLiveData$dine_ui_release = getUpdatePartyViewModel().getScreenStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, screenStateLiveData$dine_ui_release);
        screenStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.modify.party.UpdatePartyFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onStateChanged((UpdatePartyState) t);
            }
        });
        getHeaderActions$dine_ui_release().updateTitle(getCbCommerceDineDetailManager$dine_ui_release().getUpdatePartyString(CBDineDetailConstants.NAVIGATION_TITLE));
        getBinding().tvDineSelectPartyLoaderMsg.setText(getCbCommerceDineDetailManager$dine_ui_release().getUpdatePartyString(CBDineDetailConstants.LOADING));
        getBinding().btnDinePartyMemberConfirm.setText(getCbCommerceDineDetailManager$dine_ui_release().getUpdatePartyString(CBDineDetailConstants.SAVE_PARTY));
        RecyclerView recyclerView = getBinding().dineRvSelectParty;
        if (recyclerView != null) {
            recyclerView.setAdapter(getUpdatePartyAdapter$dine_ui_release());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, getStickyHeadersItemDecoration());
            this.fadeRecyclerViewItems = new com.disney.wdpro.support.recyclerview.fade.c(recyclerView, getUpdatePartyAdapter$dine_ui_release());
            recyclerView.setItemAnimator(this.itemAnimator);
        }
        getBinding().btnDinePartyMemberConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.modify.party.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdatePartyFragment.onActivityCreated$lambda$1(this.a, view);
            }
        });
        Bundle arguments = getArguments();
        if (arguments == null || (diningItem = getDiningItem(arguments)) == null) {
            throw new IllegalStateException("DiningItem can't be null. Make sure you call createNavigationEntry(DiningItem)");
        }
        getUpdatePartyViewModel().fetchFamilyAndFriends(diningItem);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getUpdatePartyViewModel().onActivityResult(requestCode, resultCode);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDineSelectPartyBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setCbCommerceDineDetailManager$dine_ui_release(@NotNull CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        Intrinsics.checkNotNullParameter(cBCommerceDineDetailManager, "<set-?>");
        this.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
    }

    public final void setHeaderActions$dine_ui_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setUpdatePartyAdapter$dine_ui_release(@NotNull UpdatePartyAdapter updatePartyAdapter) {
        Intrinsics.checkNotNullParameter(updatePartyAdapter, "<set-?>");
        this.updatePartyAdapter = updatePartyAdapter;
    }

    public final void setUpdatePartyViewModelFactory$dine_ui_release(@NotNull k<UpdatePartyViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.updatePartyViewModelFactory = kVar;
    }
}
