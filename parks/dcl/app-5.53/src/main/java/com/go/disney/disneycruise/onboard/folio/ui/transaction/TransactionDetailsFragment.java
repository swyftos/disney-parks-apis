package com.go.disney.disneycruise.onboard.folio.ui.transaction;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewDA;
import com.go.disney.disneycruise.common.adapter.GratuityHeaderImageViewDA;
import com.go.disney.disneycruise.common.adapter.LabelViewDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.adapter.PurchaseDetailsVendorDA;
import com.go.disney.disneycruise.common.adapter.TransactionTipViewDA;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.ConfirmTipActionModel;
import com.go.disney.disneycruise.common.model.ConfirmedCustomTipData;
import com.go.disney.disneycruise.common.model.CustomAmountIndex;
import com.go.disney.disneycruise.common.model.CustomAmountSelectionState;
import com.go.disney.disneycruise.common.model.CustomTipActionData;
import com.go.disney.disneycruise.common.model.EmptyTip;
import com.go.disney.disneycruise.common.model.FixedAmountIndex;
import com.go.disney.disneycruise.common.model.FixedAmountSelectionState;
import com.go.disney.disneycruise.common.model.FixedTipActionData;
import com.go.disney.disneycruise.common.model.GratuitySubmitActionModel;
import com.go.disney.disneycruise.common.model.NoAmountSelectionState;
import com.go.disney.disneycruise.common.model.PurchasePinModel;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.common.model.TipSelectorActionModel;
import com.go.disney.disneycruise.common.model.TipSelectorIndex;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import com.go.disney.disneycruise.common.model.TipValue;
import com.go.disney.disneycruise.common.model.ValidTip;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityConflictError;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityGeneralServiceError;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityLocked;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityNoResponseCode;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuitySuccess;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentData;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentState;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackHeaderData;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioAlertData;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.FooterInvisible;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.HalfStackFooterViewState;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitAndCloseDisabled;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitAndCloseEnabled;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitAndCloseEnabledWithActionData;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitDisabled;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TransactionDetailsFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010&\u001a\u00020\u001bH\u0002J\b\u0010'\u001a\u00020\u001bH\u0002J\b\u0010(\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0002J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u001bH\u0002J\b\u0010.\u001a\u00020\u001bH\u0002J\u0012\u0010/\u001a\u00020\u001b2\b\u00100\u001a\u0004\u0018\u000101H\u0002J\u0012\u00102\u001a\u00020\u001b2\b\u00103\u001a\u0004\u0018\u000104H\u0002J\b\u00105\u001a\u00020\u001bH\u0002J\b\u00106\u001a\u00020\u001bH\u0002J\b\u00107\u001a\u00020\u001bH\u0002J\b\u00108\u001a\u00020\u001bH\u0002J\b\u00109\u001a\u00020\u001bH\u0002J1\u0010:\u001a\u00020\u001b2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0002\u0010@J\u0010\u0010A\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020?H\u0002J4\u0010C\u001a.\u0012\u0004\u0012\u00020E\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030F0Dj\u0016\u0012\u0004\u0012\u00020E\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030F`GH\u0002J\b\u0010H\u001a\u00020\u001bH\u0002J\b\u0010I\u001a\u00020\u001bH\u0002J\b\u0010J\u001a\u00020\u001bH\u0016J\b\u0010K\u001a\u00020\u001bH\u0016J\b\u0010L\u001a\u00020?H\u0002J\b\u0010M\u001a\u00020\u001bH\u0002J\u0012\u0010N\u001a\u00020\u001b2\b\u0010O\u001a\u0004\u0018\u00010PH\u0016JB\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010<2\b\u0010U\u001a\u0004\u0018\u00010<2\u0006\u0010V\u001a\u00020?2\u0006\u0010W\u001a\u00020?2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001b0YH\u0002J\b\u0010Z\u001a\u00020\u001bH\u0016J\b\u0010[\u001a\u00020\u001bH\u0016J\b\u0010\\\u001a\u00020\u001bH\u0016J\b\u0010]\u001a\u00020\u001bH\u0016J\u0010\u0010^\u001a\u00020\u001b2\u0006\u0010V\u001a\u00020?H\u0002J\u0010\u0010_\u001a\u00020\u001b2\u0006\u0010`\u001a\u00020<H\u0016J\b\u0010a\u001a\u00020\u001bH\u0016J \u0010b\u001a\u00020\u001b2\u0006\u0010c\u001a\u00020d2\u0006\u0010`\u001a\u00020<2\u0006\u0010V\u001a\u00020?H\u0002J\b\u0010e\u001a\u00020\u001bH\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/TransactionTipViewDA$TransactionTipViewListener;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/GratuityHalfStackListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "transactionDetailsAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "viewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragmentViewModel;", "folioActivityViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "halfStackDialog", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "folioYesOrNoDialog", "Landroidx/appcompat/app/AlertDialog;", "transactionDetailsRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setUpConfirmPinErrorStatesListener", "setUpConfirmPinFooterViewStateListener", "observeGratuityHalfStackHeaderData", "observeGratuityHalfStackFooterState", "updateGratuityHalfStackFooterUI", "actionData", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "observeGratuityHafStackContentState", "observeGratuityHafStackContentData", "onGratuityHafStackContentStateChanged", "gratuityHalfStackContentState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentState;", "onGratuityHalfStackContentDataChanged", "contentData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentData;", "setUpHalfStackLoaderListener", "observeInitialLoadingStatus", "observePageTitle", "observeRecyclerviewTypes", "showGratuityHalfStack", "updateConfirmTipHalfStackContentUI", "pinText", "", "errorText", "isLocalError", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "updateConfirmTipHalfStackFooterUI", "isFooterVisible", "getAdapterData", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/collections/HashMap;", "dismissGratuityHalfStackWithAlert", "handleAlertAndDismiss", "onAddOrModifyTipClicked", "onConfirmTipClicked", "isHalfStackLoadedAlready", "showConfirmTipHalfStack", "onItemClicked", "item", "", "showFolioYesOrNoAlert", "context", "Landroid/content/Context;", "title", "message", "isAccountLocked", "isFromCloseCTA", "positiveButtonListener", "Lkotlin/Function0;", "onGratuityHalfStackBackgroundClick", "onGratuityHalfStackBackButtonClick", "onDismissHalfStack", "onSaveInstanceStateHalfStack", "handleAddGratuityLockedAlert", "onHelpClicked", "path", "onGratuityHalfStackCreated", "showGuestServiceAlert", "alertMessage", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioAlertData;", "onDestroyView", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTransactionDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionDetailsFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,706:1\n39#2,2:707\n27#2:709\n41#2:710\n39#2,2:711\n27#2:713\n41#2:714\n1#3:715\n*S KotlinDebug\n*F\n+ 1 TransactionDetailsFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment\n*L\n273#1:707,2\n273#1:709\n273#1:710\n277#1:711,2\n277#1:713\n277#1:714\n*E\n"})
public final class TransactionDetailsFragment extends DclFragment implements TransactionTipViewDA.TransactionTipViewListener, GratuityHalfStackListener {
    public static final String CONFIRM_TIP_HALF_STACK_TAG = "CONFIRM_TIP_HALF_STACK";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ORDER_ID = "ORDER_ID";
    private static final String SHOW_CLOSE_CTA = "SHOW_CLOSE_CTA";
    private static final String SHOW_TIP_SELECTOR = "SHOW_TIP_SELECTOR";
    public static final String TIP_SELECTOR_HALF_STACK_TAG = "TIP_SELECTOR_HALF_STACK_TAG";
    private FolioActivityViewModel folioActivityViewModel;
    private AlertDialog folioYesOrNoDialog;
    private HalfStackDialogFragment halfStackDialog;

    @Inject
    @JvmField
    public OnBoardDclRouter onBoardDclRouter;
    private DclBaseAdapter transactionDetailsAdapter;
    private RecyclerView transactionDetailsRecyclerView;
    private TransactionDetailsFragmentViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @JvmStatic
    public static final TransactionDetailsFragment newInstance(boolean z, boolean z2, String str) {
        return INSTANCE.newInstance(z, z2, str);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onSaveInstanceStateHalfStack() {
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider");
        ((DclOnBoardFolioComponentProvider) application).getDclOnBoardFolioComponent().inject(this);
        this.viewModel = (TransactionDetailsFragmentViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TransactionDetailsFragmentViewModel.class);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.folioActivityViewModel = (FolioActivityViewModel) new ViewModelProvider(activity2, getViewModelFactory()).get(FolioActivityViewModel.class);
        }
        HashMap<Integer, DelegateAdapter<?, ?>> adapterData = getAdapterData();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.transactionDetailsAdapter = new DclBaseAdapter(adapterData, contextRequireContext);
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_folio_transaction_details, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rvTransactionDetails);
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
            RecyclerView.Adapter adapter = this.transactionDetailsAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transactionDetailsAdapter");
                adapter = null;
            }
            recyclerViewFindViewById.setAdapter(adapter);
        } else {
            recyclerViewFindViewById = null;
        }
        this.transactionDetailsRecyclerView = recyclerViewFindViewById;
        Bundle arguments = getArguments();
        if (arguments != null) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            transactionDetailsFragmentViewModel2.setShowGratuityHalfStackImplicitly(arguments.getBoolean(SHOW_TIP_SELECTOR));
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel3 = null;
            }
            transactionDetailsFragmentViewModel3.setShowCloseCta(arguments.getBoolean(SHOW_CLOSE_CTA));
            String string = arguments.getString(ORDER_ID);
            if (string != null) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = this.viewModel;
                if (transactionDetailsFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
                }
                transactionDetailsFragmentViewModel.setOrderId(string);
            }
        }
        setUpHalfStackLoaderListener();
        setUpConfirmPinFooterViewStateListener();
        setUpConfirmPinErrorStatesListener();
        observeInitialLoadingStatus();
        observeGratuityHafStackContentState();
        observeGratuityHafStackContentData();
        observeGratuityHalfStackFooterState();
        observeGratuityHalfStackHeaderData();
    }

    private final void setUpConfirmPinErrorStatesListener() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getConfirmPinErrorStates().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.setUpConfirmPinErrorStatesListener$lambda$5(this.f$0, (AddGratuityResponseState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpConfirmPinErrorStatesListener$lambda$5(TransactionDetailsFragment transactionDetailsFragment, AddGratuityResponseState addGratuityResponseState) {
        int bottom;
        RecyclerView recyclerView;
        HalfStackDialogFragment halfStackDialogFragment = transactionDetailsFragment.halfStackDialog;
        if (halfStackDialogFragment == null || !halfStackDialogFragment.isVisible()) {
            return;
        }
        if (Intrinsics.areEqual(addGratuityResponseState, AddGratuitySuccess.INSTANCE)) {
            HalfStackDialogFragment halfStackDialogFragment2 = transactionDetailsFragment.halfStackDialog;
            if (halfStackDialogFragment2 != null) {
                halfStackDialogFragment2.dismiss();
            }
            RecyclerView recyclerView2 = transactionDetailsFragment.transactionDetailsRecyclerView;
            if (recyclerView2 == null || (bottom = recyclerView2.getBottom()) <= 0 || (recyclerView = transactionDetailsFragment.transactionDetailsRecyclerView) == null) {
                return;
            }
            recyclerView.smoothScrollBy(0, -bottom, new AccelerateInterpolator(2.0f));
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (addGratuityResponseState instanceof AddGratuityLocked) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
            }
            transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_ACCOUNT_LOCKED);
            updateConfirmTipHalfStackContentUI$default(transactionDetailsFragment, null, transactionDetailsFragment.getString(R$string.error_too_many_attempts), Boolean.FALSE, 1, null);
            transactionDetailsFragment.handleAddGratuityLockedAlert(true);
            return;
        }
        if (addGratuityResponseState instanceof AddGratuityGeneralServiceError) {
            HalfStackDialogFragment halfStackDialogFragment3 = transactionDetailsFragment.halfStackDialog;
            if (halfStackDialogFragment3 != null) {
                halfStackDialogFragment3.showServiceErrorBanner(null, transactionDetailsFragment.getString(R.string.general_service_message_error));
            }
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.SUBMIT_TIP_ERROR);
            return;
        }
        if (addGratuityResponseState instanceof AddGratuityConflictError) {
            HalfStackDialogFragment halfStackDialogFragment4 = transactionDetailsFragment.halfStackDialog;
            if (halfStackDialogFragment4 != null) {
                halfStackDialogFragment4.showServiceErrorBanner(null, transactionDetailsFragment.getString(R.string.transaction_conflict_error));
            }
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
            }
            transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.SUBMIT_TIP_ERROR);
            return;
        }
        boolean z = addGratuityResponseState instanceof AddGratuityNoResponseCode;
        if (z) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel5 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel5;
            }
            transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.SUBMIT_TIP_ERROR);
            return;
        }
        if (z) {
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel6 = transactionDetailsFragment.viewModel;
        if (transactionDetailsFragmentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel6;
        }
        transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_INVALID_PIN);
        updateConfirmTipHalfStackContentUI$default(transactionDetailsFragment, null, transactionDetailsFragment.getString(R$string.error_enter_valid_pin_number), Boolean.FALSE, 1, null);
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        Context contextRequireContext = transactionDetailsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String string = transactionDetailsFragment.getString(R$string.error_enter_valid_pin_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        accessibilityUtils.sendAnnouncementEvent(contextRequireContext, string);
    }

    private final void setUpConfirmPinFooterViewStateListener() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getConfirmPinFooterViewState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.setUpConfirmPinFooterViewStateListener$lambda$6(this.f$0, (HalfStackFooterViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpConfirmPinFooterViewStateListener$lambda$6(TransactionDetailsFragment transactionDetailsFragment, HalfStackFooterViewState halfStackFooterViewState) {
        HalfStackDialogFragment halfStackDialogFragment;
        DclBaseAdapter adapterFooter;
        List<RecyclerViewType> listEmptyList;
        HalfStackDialogFragment halfStackDialogFragment2 = transactionDetailsFragment.halfStackDialog;
        if (halfStackDialogFragment2 == null || !halfStackDialogFragment2.isVisible() || (halfStackDialogFragment = transactionDetailsFragment.halfStackDialog) == null || (adapterFooter = halfStackDialogFragment.getAdapterFooter()) == null) {
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (Intrinsics.areEqual(halfStackFooterViewState, SubmitAndCloseEnabled.INSTANCE)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
            }
            listEmptyList = transactionDetailsFragmentViewModel.getConfirmTipHalfStackFooterRMs(true, true);
        } else if (Intrinsics.areEqual(halfStackFooterViewState, SubmitAndCloseDisabled.INSTANCE)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            listEmptyList = transactionDetailsFragmentViewModel.getConfirmTipHalfStackFooterRMs(false, false);
        } else if (Intrinsics.areEqual(halfStackFooterViewState, SubmitDisabled.INSTANCE)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
            }
            listEmptyList = transactionDetailsFragmentViewModel.getConfirmTipHalfStackFooterRMs(true, false);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        adapterFooter.setItems(listEmptyList);
    }

    private final void observeGratuityHalfStackHeaderData() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.m1570getGratuityHalfStackHeaderData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.observeGratuityHalfStackHeaderData$lambda$7(this.f$0, (GratuityHalfStackHeaderData) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeGratuityHalfStackHeaderData$lambda$7(TransactionDetailsFragment transactionDetailsFragment, GratuityHalfStackHeaderData gratuityHalfStackHeaderData) {
        HalfStackDialogFragment halfStackDialogFragment;
        DclBaseAdapter adapterHeader;
        if (!transactionDetailsFragment.isHalfStackLoadedAlready() || (halfStackDialogFragment = transactionDetailsFragment.halfStackDialog) == null || (adapterHeader = halfStackDialogFragment.getAdapterHeader()) == null) {
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = transactionDetailsFragment.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        Intrinsics.checkNotNull(gratuityHalfStackHeaderData);
        adapterHeader.setItems(transactionDetailsFragmentViewModel.getGratuityHalfStackHeaderRMs(gratuityHalfStackHeaderData));
    }

    private final void observeGratuityHalfStackFooterState() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getGratuityHalfSTackFooterViewState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.observeGratuityHalfStackFooterState$lambda$8(this.f$0, (HalfStackFooterViewState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeGratuityHalfStackFooterState$lambda$8(TransactionDetailsFragment transactionDetailsFragment, HalfStackFooterViewState halfStackFooterViewState) {
        HalfStackDialogFragment halfStackDialogFragment;
        DclBaseAdapter adapterFooter;
        List<RecyclerViewType> listEmptyList;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel;
        if (!transactionDetailsFragment.isHalfStackLoadedAlready() || (halfStackDialogFragment = transactionDetailsFragment.halfStackDialog) == null || (adapterFooter = halfStackDialogFragment.getAdapterFooter()) == null) {
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = null;
        if (Intrinsics.areEqual(halfStackFooterViewState, SubmitDisabled.INSTANCE)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel = null;
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            listEmptyList = TransactionDetailsFragmentViewModel.getGratuityHalfStackFooterRMs$default(transactionDetailsFragmentViewModel, true, false, null, 4, null);
        } else if (halfStackFooterViewState instanceof SubmitAndCloseEnabledWithActionData) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel2 = transactionDetailsFragmentViewModel4;
            }
            listEmptyList = transactionDetailsFragmentViewModel2.getGratuityHalfStackFooterRMs(true, true, ((SubmitAndCloseEnabledWithActionData) halfStackFooterViewState).getPrimaryButtonActionData());
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        adapterFooter.setItems(listEmptyList);
    }

    private final void updateGratuityHalfStackFooterUI(TipSelectorActionModel actionData) {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if ((actionData instanceof CustomTipActionData) && ((CustomTipActionData) actionData).getIsOtherAmountFocused()) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
            }
            transactionDetailsFragmentViewModel.updateConfirmPinFooterViewState(FooterInvisible.INSTANCE);
            return;
        }
        if (actionData.getIsUserInteracted()) {
            GratuitySubmitActionModel gratuitySubmitActionModel = new GratuitySubmitActionModel(actionData);
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            transactionDetailsFragmentViewModel.updateGratuityHalfStackFooterState(new SubmitAndCloseEnabledWithActionData(gratuitySubmitActionModel));
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = this.viewModel;
        if (transactionDetailsFragmentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
        }
        transactionDetailsFragmentViewModel.updateGratuityHalfStackFooterState(SubmitDisabled.INSTANCE);
    }

    private final void observeGratuityHafStackContentState() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        LiveData<GratuityHalfStackContentState> gratuityContentState = transactionDetailsFragmentViewModel.getGratuityContentState();
        ViewModelExtensionsKt.unObserve(this, gratuityContentState);
        gratuityContentState.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$observeGratuityHafStackContentState$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onGratuityHafStackContentStateChanged((GratuityHalfStackContentState) t);
            }
        });
    }

    private final void observeGratuityHafStackContentData() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        LiveData<GratuityHalfStackContentData> liveDataM1569getGratuityHalfStackContentData = transactionDetailsFragmentViewModel.m1569getGratuityHalfStackContentData();
        ViewModelExtensionsKt.unObserve(this, liveDataM1569getGratuityHalfStackContentData);
        liveDataM1569getGratuityHalfStackContentData.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$observeGratuityHafStackContentData$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onGratuityHalfStackContentDataChanged((GratuityHalfStackContentData) t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGratuityHafStackContentStateChanged(GratuityHalfStackContentState gratuityHalfStackContentState) {
        HalfStackDialogFragment halfStackDialogFragment;
        DclBaseAdapter adapterContent;
        if (gratuityHalfStackContentState == null || (halfStackDialogFragment = this.halfStackDialog) == null || (adapterContent = halfStackDialogFragment.getAdapterContent()) == null) {
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        adapterContent.setItems(transactionDetailsFragmentViewModel.getGratuityHalfStackContentRMs(gratuityHalfStackContentState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    public final void onGratuityHalfStackContentDataChanged(GratuityHalfStackContentData contentData) {
        TipSelectorViewState customAmountSelectionState;
        Integer numValueOf;
        Integer num;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2;
        Order orderM1568getFolioOrder;
        List<GratuityOption> gratuityOptions;
        List<GratuityOption> selectionUpdatedGratuityOptions;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel5;
        FinancialInfo financialInfo;
        if (contentData != null) {
            TipSelectorIndex selectedTipIndex = contentData.getSelectedTipIndex();
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel6 = null;
            if (selectedTipIndex instanceof CustomAmountIndex) {
                customAmountSelectionState = new CustomAmountSelectionState(contentData.getOtherAmountText(), contentData.isOtherAmountFocused(), contentData.isOtherAmountConfirmed());
            } else {
                if (selectedTipIndex instanceof FixedAmountIndex) {
                    TipSelectorIndex selectedTipIndex2 = contentData.getSelectedTipIndex();
                    if (selectedTipIndex2 != null) {
                        Intrinsics.checkNotNull(selectedTipIndex2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.FixedAmountIndex");
                        numValueOf = Integer.valueOf(((FixedAmountIndex) selectedTipIndex2).getValue());
                    } else {
                        numValueOf = null;
                    }
                    num = numValueOf;
                    customAmountSelectionState = FixedAmountSelectionState.INSTANCE;
                } else {
                    customAmountSelectionState = NoAmountSelectionState.INSTANCE;
                }
                transactionDetailsFragmentViewModel = this.viewModel;
                if (transactionDetailsFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel = null;
                }
                transactionDetailsFragmentViewModel2 = this.viewModel;
                if (transactionDetailsFragmentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel2 = null;
                }
                orderM1568getFolioOrder = transactionDetailsFragmentViewModel2.m1568getFolioOrder();
                if (orderM1568getFolioOrder != null || (financialInfo = orderM1568getFolioOrder.getFinancialInfo()) == null) {
                    gratuityOptions = null;
                } else {
                    gratuityOptions = financialInfo.getGratuityOptions();
                }
                selectionUpdatedGratuityOptions = transactionDetailsFragmentViewModel.getSelectionUpdatedGratuityOptions(num, gratuityOptions);
                transactionDetailsFragmentViewModel3 = this.viewModel;
                if (transactionDetailsFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel3 = null;
                }
                if (selectionUpdatedGratuityOptions == null) {
                    selectionUpdatedGratuityOptions = CollectionsKt.emptyList();
                }
                customAmountSelectionState.setFixedTipAreaRMs(transactionDetailsFragmentViewModel3.getFixedTipRMs(selectionUpdatedGratuityOptions, true));
                transactionDetailsFragmentViewModel4 = this.viewModel;
                if (transactionDetailsFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel4 = null;
                }
                GratuityHalfStackContentState gratuityContentState = transactionDetailsFragmentViewModel4.getGratuityContentState(contentData, customAmountSelectionState);
                transactionDetailsFragmentViewModel5 = this.viewModel;
                if (transactionDetailsFragmentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel6 = transactionDetailsFragmentViewModel5;
                }
                transactionDetailsFragmentViewModel6.updateGratuityHafStackContentState(gratuityContentState);
            }
            num = null;
            transactionDetailsFragmentViewModel = this.viewModel;
            if (transactionDetailsFragmentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel = null;
            }
            transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            orderM1568getFolioOrder = transactionDetailsFragmentViewModel2.m1568getFolioOrder();
            if (orderM1568getFolioOrder != null) {
                gratuityOptions = null;
            } else {
                gratuityOptions = null;
            }
            selectionUpdatedGratuityOptions = transactionDetailsFragmentViewModel.getSelectionUpdatedGratuityOptions(num, gratuityOptions);
            transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel3 = null;
            }
            if (selectionUpdatedGratuityOptions == null) {
                selectionUpdatedGratuityOptions = CollectionsKt.emptyList();
            }
            customAmountSelectionState.setFixedTipAreaRMs(transactionDetailsFragmentViewModel3.getFixedTipRMs(selectionUpdatedGratuityOptions, true));
            transactionDetailsFragmentViewModel4 = this.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel4 = null;
            }
            GratuityHalfStackContentState gratuityContentState2 = transactionDetailsFragmentViewModel4.getGratuityContentState(contentData, customAmountSelectionState);
            transactionDetailsFragmentViewModel5 = this.viewModel;
            if (transactionDetailsFragmentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel6 = transactionDetailsFragmentViewModel5;
            }
            transactionDetailsFragmentViewModel6.updateGratuityHafStackContentState(gratuityContentState2);
        }
    }

    private final void setUpHalfStackLoaderListener() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getShowHalfStackLoader().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.setUpHalfStackLoaderListener$lambda$14(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpHalfStackLoaderListener$lambda$14(TransactionDetailsFragment transactionDetailsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            HalfStackDialogFragment halfStackDialogFragment = transactionDetailsFragment.halfStackDialog;
            if (halfStackDialogFragment != null) {
                HalfStackDialogFragment.showLoader$default(halfStackDialogFragment, false, 1, null);
                return;
            }
            return;
        }
        HalfStackDialogFragment halfStackDialogFragment2 = transactionDetailsFragment.halfStackDialog;
        if (halfStackDialogFragment2 != null) {
            halfStackDialogFragment2.hideLoader();
        }
    }

    private final void observeInitialLoadingStatus() {
        FolioActivityViewModel folioActivityViewModel = this.folioActivityViewModel;
        if (folioActivityViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("folioActivityViewModel");
            folioActivityViewModel = null;
        }
        folioActivityViewModel.isInitialSyncCompleted().observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.observeInitialLoadingStatus$lambda$15(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeInitialLoadingStatus$lambda$15(TransactionDetailsFragment transactionDetailsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            transactionDetailsFragment.observePageTitle();
            transactionDetailsFragment.observeRecyclerviewTypes();
        }
    }

    private final void observePageTitle() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getPageTitle().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.observePageTitle$lambda$17(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observePageTitle$lambda$17(TransactionDetailsFragment transactionDetailsFragment, String str) {
        if (str != null) {
            FolioActivity activity = transactionDetailsFragment.getActivity();
            if (activity instanceof FolioActivity) {
                FolioActivity folioActivity = activity;
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = transactionDetailsFragment.viewModel;
                if (transactionDetailsFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel = null;
                }
                folioActivity.setFolioTitle(str, transactionDetailsFragmentViewModel.getShowCloseCta());
            }
        }
    }

    private final void observeRecyclerviewTypes() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.getRecyclerViewTypes().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                TransactionDetailsFragment.observeRecyclerviewTypes$lambda$20(this.f$0, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeRecyclerviewTypes$lambda$20(final TransactionDetailsFragment transactionDetailsFragment, List list) {
        if (list != null) {
            DclBaseAdapter dclBaseAdapter = transactionDetailsFragment.transactionDetailsAdapter;
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
            if (dclBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transactionDetailsAdapter");
                dclBaseAdapter = null;
            }
            dclBaseAdapter.setItemsAndNotify(list);
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            if (!transactionDetailsFragmentViewModel2.getShowGratuityHalfStackImplicitly() || transactionDetailsFragment.isHalfStackLoadedAlready()) {
                return;
            }
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel3 = null;
            }
            new Handler().postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TransactionDetailsFragment.observeRecyclerviewTypes$lambda$20$lambda$19$lambda$18(this.f$0);
                }
            }, transactionDetailsFragmentViewModel3.getShowGratuityHalfStackImplicitly() ? 1000L : 0L);
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
            }
            transactionDetailsFragmentViewModel.setShowGratuityHalfStackImplicitly(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeRecyclerviewTypes$lambda$20$lambda$19$lambda$18(TransactionDetailsFragment transactionDetailsFragment) {
        if (transactionDetailsFragment.isHalfStackLoadedAlready()) {
            return;
        }
        transactionDetailsFragment.showGratuityHalfStack();
    }

    private final void showGratuityHalfStack() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        try {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            transactionDetailsFragmentViewModel2.setTipButtonFocusedForAccessibility();
            GratuityHalfStackDialogFragment gratuityHalfStackDialogFragmentNewInstance = GratuityHalfStackDialogFragment.INSTANCE.newInstance(new HalfStackDto(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList()), R.style.GratuityHalfStackStyle, true, false, Integer.valueOf(com.disney.wdpro.R.dimen.zero_dimen));
            this.halfStackDialog = gratuityHalfStackDialogFragmentNewInstance;
            if (gratuityHalfStackDialogFragmentNewInstance != null) {
                gratuityHalfStackDialogFragmentNewInstance.show(getChildFragmentManager(), TIP_SELECTOR_HALF_STACK_TAG);
            }
            HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
            Intrinsics.checkNotNull(halfStackDialogFragment, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment");
            ((GratuityHalfStackDialogFragment) halfStackDialogFragment).setInteractionListener(this);
        } catch (IllegalStateException e) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            transactionDetailsFragmentViewModel.sendErrorLogToNewRelic(e);
            DLog.e(e.getMessage(), new Object[0]);
        }
    }

    static /* synthetic */ void updateConfirmTipHalfStackContentUI$default(TransactionDetailsFragment transactionDetailsFragment, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        transactionDetailsFragment.updateConfirmTipHalfStackContentUI(str, str2, bool);
    }

    private final void updateConfirmTipHalfStackContentUI(String pinText, String errorText, Boolean isLocalError) {
        HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
        if (halfStackDialogFragment != null) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
            if (!halfStackDialogFragment.isVisible()) {
                halfStackDialogFragment = null;
            }
            if (halfStackDialogFragment != null) {
                DclBaseAdapter adapterContent = halfStackDialogFragment.getAdapterContent();
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
                if (transactionDetailsFragmentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
                }
                adapterContent.setItems(transactionDetailsFragmentViewModel.getConfirmTipHalfStackContentRMs(pinText, errorText, isLocalError));
            }
        }
    }

    private final void updateConfirmTipHalfStackFooterUI(boolean isFooterVisible) {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (isFooterVisible) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
            }
            transactionDetailsFragmentViewModel.setConfirmPinFooterViewStateDefault();
            return;
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
        if (transactionDetailsFragmentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
        }
        transactionDetailsFragmentViewModel.updateConfirmPinFooterViewState(FooterInvisible.INSTANCE);
    }

    private final HashMap<Integer, DelegateAdapter<?, ?>> getAdapterData() {
        HashMap<Integer, DelegateAdapter<?, ?>> map = new HashMap<>();
        map.put(148, new GratuityHeaderImageViewDA());
        map.put(108, new CommonTitleViewDA());
        map.put(137, new LabelViewDA());
        map.put(103, new ListItemDividerDA());
        map.put(138, new TransactionTipViewDA(this));
        map.put(140, new PurchaseDetailsVendorDA());
        map.put(118, new BlankSpaceDelegate());
        return map;
    }

    private final void dismissGratuityHalfStackWithAlert() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = null;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        if (!transactionDetailsFragmentViewModel.getIsUserInteractedWithGratuityHalfStack()) {
            HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
            if (!Intrinsics.areEqual(halfStackDialogFragment != null ? halfStackDialogFragment.getTag() : null, CONFIRM_TIP_HALF_STACK_TAG)) {
                HalfStackDialogFragment halfStackDialogFragment2 = this.halfStackDialog;
                if (halfStackDialogFragment2 != null) {
                    halfStackDialogFragment2.dismiss();
                }
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
                if (transactionDetailsFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel3 = null;
                }
                transactionDetailsFragmentViewModel3.trackActionCTA(AnalyticsConstants.TIP_HALF_STACK_CANCEL);
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = this.viewModel;
                if (transactionDetailsFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel2 = transactionDetailsFragmentViewModel4;
                }
                transactionDetailsFragmentViewModel2.refreshTipAreaButtonsAccessibilityFocus();
                return;
            }
        }
        handleAlertAndDismiss();
    }

    private final void handleAlertAndDismiss() {
        String string = getString(R.string.confirm_tip_half_stack_dismissal_warning_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.confirm_tip_half_stack_dismissal_warning_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (Intrinsics.areEqual(halfStackDialogFragment != null ? halfStackDialogFragment.getTag() : null, TIP_SELECTOR_HALF_STACK_TAG)) {
            string = getString(R.string.gratuity_half_stack_dismissal_warning_title);
            string2 = getString(R.string.gratuity_half_stack_dismissal_warning_message);
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            transactionDetailsFragmentViewModel2.trackActionCTA(AnalyticsConstants.TIP_HALF_STACK_CANCEL_TIP);
        }
        String str = string;
        String str2 = string2;
        HalfStackDialogFragment halfStackDialogFragment2 = this.halfStackDialog;
        if (Intrinsics.areEqual(halfStackDialogFragment2 != null ? halfStackDialogFragment2.getTag() : null, CONFIRM_TIP_HALF_STACK_TAG)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
            }
            transactionDetailsFragmentViewModel.trackActionCTAClose();
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        showFolioYesOrNoAlert(contextRequireContext, str, str2, false, true, new Function0() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda10
            public final Object invoke() {
                return TransactionDetailsFragment.handleAlertAndDismiss$lambda$24(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleAlertAndDismiss$lambda$24(TransactionDetailsFragment transactionDetailsFragment) {
        HalfStackDialogFragment halfStackDialogFragment = transactionDetailsFragment.halfStackDialog;
        if (halfStackDialogFragment != null) {
            halfStackDialogFragment.dismiss();
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = transactionDetailsFragment.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.refreshTipAreaButtonsAccessibilityFocus();
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.common.adapter.TransactionTipViewDA.TransactionTipViewListener
    public void onAddOrModifyTipClicked() {
        if (!isHalfStackLoadedAlready()) {
            showGratuityHalfStack();
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.trackAddTipCtaAnalytics();
    }

    @Override // com.go.disney.disneycruise.common.adapter.TransactionTipViewDA.TransactionTipViewListener
    public void onConfirmTipClicked() {
        if (!isHalfStackLoadedAlready()) {
            showConfirmTipHalfStack();
        }
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.trackConfirmTipCtaAnalytics();
    }

    private final boolean isHalfStackLoadedAlready() {
        return (getChildFragmentManager().findFragmentByTag(TIP_SELECTOR_HALF_STACK_TAG) == null && getChildFragmentManager().findFragmentByTag(CONFIRM_TIP_HALF_STACK_TAG) == null) ? false : true;
    }

    private final void showConfirmTipHalfStack() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = null;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.setConfirmButtonFocusedForAccessibility();
        GratuityHalfStackDialogFragment.Companion companion = GratuityHalfStackDialogFragment.INSTANCE;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
        if (transactionDetailsFragmentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            transactionDetailsFragmentViewModel2 = transactionDetailsFragmentViewModel3;
        }
        GratuityHalfStackDialogFragment gratuityHalfStackDialogFragmentNewInstance = companion.newInstance(transactionDetailsFragmentViewModel2.getConfirmPinHalfStackDto(), R.style.GratuityHalfStackStyle, true, false, Integer.valueOf(R$dimen.padding0));
        this.halfStackDialog = gratuityHalfStackDialogFragmentNewInstance;
        if (gratuityHalfStackDialogFragmentNewInstance != null) {
            gratuityHalfStackDialogFragmentNewInstance.show(getChildFragmentManager(), CONFIRM_TIP_HALF_STACK_TAG);
        }
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onItemClicked(Object item) {
        TransactionDetailsFragment transactionDetailsFragment;
        String string;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (item instanceof RoundedButtonActionModel) {
            RoundedButtonActionModel roundedButtonActionModel = (RoundedButtonActionModel) item;
            Object actionData = roundedButtonActionModel.getActionData();
            if (roundedButtonActionModel.getActionButtonPosition() == 0) {
                dismissGratuityHalfStackWithAlert();
                return;
            }
            if (actionData instanceof GratuitySubmitActionModel) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
                if (transactionDetailsFragmentViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel2 = null;
                }
                transactionDetailsFragmentViewModel2.saveGratuityHalfStackConfirmedData();
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
                if (transactionDetailsFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel3 = null;
                }
                GratuitySubmitActionModel gratuitySubmitActionModel = (GratuitySubmitActionModel) actionData;
                transactionDetailsFragmentViewModel3.updateAdditionalGratuityInDetails(gratuitySubmitActionModel);
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = this.viewModel;
                if (transactionDetailsFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel4 = null;
                }
                TipValue tip = gratuitySubmitActionModel.getTipSelectorAction().getTip();
                Intrinsics.checkNotNull(tip, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ValidTip");
                transactionDetailsFragmentViewModel4.trackActionDoneCTA(Double.valueOf(((ValidTip) tip).getAmount()));
                HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
                if (halfStackDialogFragment != null) {
                    halfStackDialogFragment.dismiss();
                }
            } else if ((actionData instanceof ConfirmTipActionModel) && roundedButtonActionModel.getActionButtonPosition() == 1) {
                if (isConnectedToShipNetwork()) {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel5 = this.viewModel;
                    if (transactionDetailsFragmentViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        transactionDetailsFragmentViewModel5 = null;
                    }
                    transactionDetailsFragmentViewModel5.trackActionCTASubmit(AnalyticsConstants.CONFIRM_TIP_HALF_STACK_SUBMIT);
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel6 = this.viewModel;
                    if (transactionDetailsFragmentViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        transactionDetailsFragmentViewModel6 = null;
                    }
                    transactionDetailsFragmentViewModel6.addGratuity();
                } else {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel7 = this.viewModel;
                    if (transactionDetailsFragmentViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        transactionDetailsFragmentViewModel7 = null;
                    }
                    transactionDetailsFragmentViewModel7.trackActionCTACommon(AnalyticsConstants.SUBMIT_TIP_CONNECTION_ERROR);
                    HalfStackDialogFragment halfStackDialogFragment2 = this.halfStackDialog;
                    if (halfStackDialogFragment2 != null) {
                        halfStackDialogFragment2.showNetworkErrorBanner();
                    }
                }
            }
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel8 = this.viewModel;
            if (transactionDetailsFragmentViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel8;
            }
            transactionDetailsFragmentViewModel.refreshTipAreaButtonsAccessibilityFocus();
            return;
        }
        if (item instanceof TipSelectorActionModel) {
            TipSelectorActionModel tipSelectorActionModel = (TipSelectorActionModel) item;
            if (tipSelectorActionModel instanceof ConfirmedCustomTipData) {
                if (((ConfirmedCustomTipData) item).getTip() instanceof EmptyTip) {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel9 = this.viewModel;
                    if (transactionDetailsFragmentViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        transactionDetailsFragmentViewModel9 = null;
                    }
                    TipSelectorActionModel lastValidTipSelectorActionData = transactionDetailsFragmentViewModel9.getLastValidTipSelectorActionData();
                    if (lastValidTipSelectorActionData != null) {
                        item = lastValidTipSelectorActionData;
                    }
                } else {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel10 = this.viewModel;
                    if (transactionDetailsFragmentViewModel10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        transactionDetailsFragmentViewModel10 = null;
                    }
                    transactionDetailsFragmentViewModel10.saveValidTipSelectorActionData(tipSelectorActionModel);
                }
            } else if (tipSelectorActionModel instanceof FixedTipActionData) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel11 = this.viewModel;
                if (transactionDetailsFragmentViewModel11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel11 = null;
                }
                transactionDetailsFragmentViewModel11.saveValidTipSelectorActionData(tipSelectorActionModel);
                TipValue tip2 = tipSelectorActionModel.getTip();
                Intrinsics.checkNotNull(tip2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ValidTip");
                if (((ValidTip) tip2).getAmount() == FolioConstants.AMOUNT_ZERO) {
                    string = "";
                } else {
                    int i = R$string.accessibility_description_button_selected_additional_gratuity;
                    AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                    TipValue tip3 = tipSelectorActionModel.getTip();
                    Intrinsics.checkNotNull(tip3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ValidTip");
                    string = getString(i, new Object[]{accessibilityUtils.getAccessibilityCompatibleCurrencyText(new BigDecimal(((ValidTip) tip3).getAmount()))});
                    Intrinsics.checkNotNull(string);
                }
                AccessibilityUtils accessibilityUtils2 = AccessibilityUtils.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                int i2 = R$string.accessibility_description_button_selected;
                String fixedTipText = tipSelectorActionModel.getFixedTipText();
                String string2 = getString(i2, new Object[]{fixedTipText != null ? fixedTipText : "", string});
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                accessibilityUtils2.sendAnnouncementEvent(contextRequireContext, string2);
            }
            TipSelectorActionModel tipSelectorActionModel2 = (TipSelectorActionModel) item;
            if (tipSelectorActionModel2.getIsUserInteracted()) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel12 = this.viewModel;
                if (transactionDetailsFragmentViewModel12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel12 = null;
                }
                transactionDetailsFragmentViewModel12.confirmGratuityHalfStackUserInteraction();
            }
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel13 = this.viewModel;
            if (transactionDetailsFragmentViewModel13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel13 = null;
            }
            transactionDetailsFragmentViewModel13.updateSelectedTipAnalyticsData(tipSelectorActionModel2);
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel14 = this.viewModel;
            if (transactionDetailsFragmentViewModel14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel14;
            }
            transactionDetailsFragmentViewModel.updateGratuityHalfStackContentData(tipSelectorActionModel2);
            updateGratuityHalfStackFooterUI(tipSelectorActionModel2);
            return;
        }
        if (item instanceof PurchasePinModel) {
            PurchasePinModel purchasePinModel = (PurchasePinModel) item;
            String pinText = purchasePinModel.getPinText();
            if (pinText != null) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel15 = this.viewModel;
                if (transactionDetailsFragmentViewModel15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel15 = null;
                }
                transactionDetailsFragmentViewModel15.updatePinEntered(pinText);
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel16 = this.viewModel;
                if (transactionDetailsFragmentViewModel16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel16;
                }
                if (transactionDetailsFragmentViewModel.isInvalidPinEntered()) {
                    transactionDetailsFragment = this;
                    updateConfirmTipHalfStackContentUI$default(transactionDetailsFragment, null, getString(R$string.error_enter_valid_pin_number), Boolean.TRUE, 1, null);
                } else {
                    transactionDetailsFragment = this;
                    updateConfirmTipHalfStackContentUI$default(transactionDetailsFragment, null, null, null, 7, null);
                }
            } else {
                transactionDetailsFragment = this;
            }
            Boolean isFooterVisible = purchasePinModel.getIsFooterVisible();
            transactionDetailsFragment.updateConfirmTipHalfStackFooterUI(isFooterVisible != null ? isFooterVisible.booleanValue() : false);
        }
    }

    private final void showFolioYesOrNoAlert(Context context, String title, String message, final boolean isAccountLocked, final boolean isFromCloseCTA, final Function0<Unit> positiveButtonListener) {
        AlertDialog alertDialog = this.folioYesOrNoDialog;
        if (alertDialog == null || !(alertDialog == null || alertDialog.isShowing())) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(title);
            builder.setMessage(message);
            builder.setNegativeButton(R$string.no, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TransactionDetailsFragment.showFolioYesOrNoAlert$lambda$29$lambda$27(isAccountLocked, this, isFromCloseCTA, dialogInterface, i);
                }
            });
            builder.setPositiveButton(R$string.yes, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TransactionDetailsFragment.showFolioYesOrNoAlert$lambda$29$lambda$28(this.f$0, isFromCloseCTA, positiveButtonListener, dialogInterface, i);
                }
            });
            AlertDialog alertDialogCreate = builder.create();
            this.folioYesOrNoDialog = alertDialogCreate;
            if (alertDialogCreate != null) {
                alertDialogCreate.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFolioYesOrNoAlert$lambda$29$lambda$27(boolean z, TransactionDetailsFragment transactionDetailsFragment, boolean z2, DialogInterface dialogInterface, int i) {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (z) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel2;
            }
            transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_SCHEDULE_NO);
        } else {
            HalfStackDialogFragment halfStackDialogFragment = transactionDetailsFragment.halfStackDialog;
            if (Intrinsics.areEqual(halfStackDialogFragment != null ? halfStackDialogFragment.getTag() : null, TIP_SELECTOR_HALF_STACK_TAG)) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
                if (transactionDetailsFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel3 = null;
                }
                transactionDetailsFragmentViewModel3.trackActionCTACommon(AnalyticsConstants.TIP_HALF_STACK_CANCEL_NO);
            }
            HalfStackDialogFragment halfStackDialogFragment2 = transactionDetailsFragment.halfStackDialog;
            if (Intrinsics.areEqual(halfStackDialogFragment2 != null ? halfStackDialogFragment2.getTag() : null, CONFIRM_TIP_HALF_STACK_TAG)) {
                if (z2) {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
                    if (transactionDetailsFragmentViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
                    }
                    transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.CLOSE_PIN_HALF_STACK_NO);
                } else {
                    TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel5 = transactionDetailsFragment.viewModel;
                    if (transactionDetailsFragmentViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel5;
                    }
                    transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_SCHEDULE_NO);
                }
            }
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFolioYesOrNoAlert$lambda$29$lambda$28(TransactionDetailsFragment transactionDetailsFragment, boolean z, Function0 function0, DialogInterface dialogInterface, int i) {
        HalfStackDialogFragment halfStackDialogFragment = transactionDetailsFragment.halfStackDialog;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (Intrinsics.areEqual(halfStackDialogFragment != null ? halfStackDialogFragment.getTag() : null, TIP_SELECTOR_HALF_STACK_TAG)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = transactionDetailsFragment.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            transactionDetailsFragmentViewModel2.trackActionCTACommon(AnalyticsConstants.TIP_HALF_STACK_CANCEL_YES);
        }
        HalfStackDialogFragment halfStackDialogFragment2 = transactionDetailsFragment.halfStackDialog;
        if (Intrinsics.areEqual(halfStackDialogFragment2 != null ? halfStackDialogFragment2.getTag() : null, CONFIRM_TIP_HALF_STACK_TAG)) {
            if (z) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = transactionDetailsFragment.viewModel;
                if (transactionDetailsFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel3;
                }
                transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.CLOSE_PIN_HALF_STACK_YES);
            } else {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = transactionDetailsFragment.viewModel;
                if (transactionDetailsFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel4;
                }
                transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_SCHEDULE_YES);
            }
        }
        function0.invoke();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener
    public void onGratuityHalfStackBackgroundClick() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        if (Intrinsics.areEqual(transactionDetailsFragmentViewModel.getShowHalfStackLoader().getValue(), Boolean.TRUE)) {
            return;
        }
        dismissGratuityHalfStackWithAlert();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener
    public void onGratuityHalfStackBackButtonClick() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        if (Intrinsics.areEqual(transactionDetailsFragmentViewModel.getShowHalfStackLoader().getValue(), Boolean.TRUE)) {
            return;
        }
        dismissGratuityHalfStackWithAlert();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onDismissHalfStack() {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.updatePinEntered(null);
    }

    private final void handleAddGratuityLockedAlert(boolean isAccountLocked) {
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = null;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        String confirmTipGuestServiceAction = transactionDetailsFragmentViewModel.getConfirmTipGuestServiceAction();
        if (confirmTipGuestServiceAction != null) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel2 = transactionDetailsFragmentViewModel3;
            }
            showGuestServiceAlert(transactionDetailsFragmentViewModel2.getAddGratuityLockedAlertMessage(), confirmTipGuestServiceAction, isAccountLocked);
        }
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener
    public void onHelpClicked(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        showGuestServiceAlert(transactionDetailsFragmentViewModel.getConfirmTipHelpAlertMessage(), path, false);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener
    public void onGratuityHalfStackCreated() {
        HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialog;
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = null;
        if (Intrinsics.areEqual(halfStackDialogFragment != null ? halfStackDialogFragment.getTag() : null, TIP_SELECTOR_HALF_STACK_TAG)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel2 = this.viewModel;
            if (transactionDetailsFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel2 = null;
            }
            transactionDetailsFragmentViewModel2.resetGratuityHalfStackUserInteraction();
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel3 = this.viewModel;
            if (transactionDetailsFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel3 = null;
            }
            transactionDetailsFragmentViewModel3.initGratuityHalfStackHeaderData();
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel4 = this.viewModel;
            if (transactionDetailsFragmentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                transactionDetailsFragmentViewModel4 = null;
            }
            transactionDetailsFragmentViewModel4.initGratuityHalfStackContentData();
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel5 = this.viewModel;
            if (transactionDetailsFragmentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel5;
            }
            transactionDetailsFragmentViewModel.updateGratuityHalfStackFooterState(SubmitDisabled.INSTANCE);
        }
    }

    private final void showGuestServiceAlert(FolioAlertData alertMessage, final String path, final boolean isAccountLocked) {
        Context context = getContext();
        if (context != null) {
            showFolioYesOrNoAlert(context, alertMessage.getTitle(), alertMessage.getMessage(), isAccountLocked, false, new Function0() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment$$ExternalSyntheticLambda12
                public final Object invoke() {
                    return TransactionDetailsFragment.showGuestServiceAlert$lambda$33$lambda$32(this.f$0, isAccountLocked, path);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showGuestServiceAlert$lambda$33$lambda$32(TransactionDetailsFragment transactionDetailsFragment, boolean z, String str) {
        OnBoardDclRouter onBoardDclRouter = transactionDetailsFragment.onBoardDclRouter;
        if (onBoardDclRouter != null) {
            if (z) {
                TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = transactionDetailsFragment.viewModel;
                if (transactionDetailsFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    transactionDetailsFragmentViewModel = null;
                }
                transactionDetailsFragmentViewModel.trackActionCTACommon(AnalyticsConstants.PIN_HALF_STACK_SCHEDULE_YES);
            }
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            transactionDetailsFragment.navigate(null, onBoardDclRouter.getNavigationEntry(uri));
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroyView() {
        super.onDestroyView();
        TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = this.viewModel;
        if (transactionDetailsFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            transactionDetailsFragmentViewModel = null;
        }
        transactionDetailsFragmentViewModel.trackBackActionAnalytics();
    }

    /* JADX INFO: compiled from: TransactionDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment$Companion;", "", "<init>", "()V", TransactionDetailsFragment.ORDER_ID, "", TransactionDetailsFragment.SHOW_TIP_SELECTOR, TransactionDetailsFragment.SHOW_CLOSE_CTA, TransactionDetailsFragment.TIP_SELECTOR_HALF_STACK_TAG, "CONFIRM_TIP_HALF_STACK_TAG", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragment;", "showCloseCta", "", "showTipSelector", "orderId", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TransactionDetailsFragment newInstance(boolean showCloseCta, boolean showTipSelector, String orderId) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            TransactionDetailsFragment transactionDetailsFragment = new TransactionDetailsFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(TransactionDetailsFragment.SHOW_CLOSE_CTA, showCloseCta);
            bundle.putBoolean(TransactionDetailsFragment.SHOW_TIP_SELECTOR, showTipSelector);
            bundle.putString(TransactionDetailsFragment.ORDER_ID, orderId);
            transactionDetailsFragment.setArguments(bundle);
            return transactionDetailsFragment;
        }
    }
}
