package com.go.disney.disneycruise.onboard.folio.ui.overview;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.ext.ViewModelExtensionsKt;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioDownloadState;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioOverviewData;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioTransactionViewState;
import com.go.disney.disneycruise.onboard.folio.data.model.GuestOrderData;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponent;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.FolioAdapter;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioSummaryView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTotalBalanceView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioOverviewTransactionState;
import com.go.disney.disneycruise.onboard.folio.ui.model.NoTransactions;
import com.go.disney.disneycruise.onboard.folio.ui.model.TransactionsAvailable;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioPayment;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager;
import java.io.File;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioOverviewFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001=B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0003J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0012\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0012\u0010$\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010%H\u0002J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020'2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010.\u001a\u00020\u001aH\u0016J\b\u0010/\u001a\u00020\u001aH\u0016J\b\u00100\u001a\u00020\u001aH\u0002J\b\u00101\u001a\u00020\u001aH\u0002J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u000204H\u0016J\u0012\u00105\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0012\u00108\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0018\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020<H\u0002R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "folioTotalBalanceView", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTotalBalanceView;", "folioRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "folioOverviewViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewViewModel;", "isDownloadFolio", "", "folioAdapter", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initializeObservers", "onFolioOverviewDataChanged", "folioOverviewData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioOverviewData;", "onFolioOverviewTransactionStateChanged", "state", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioOverviewTransactionState;", "onFolioDownloadStateChanged", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioDownloadState;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "onDownLoadFolioButtonClick", "downloadFolio", "openPdf", "onHyperlinkClicked", "url", "", "onAddTipButtonClick", "actionData", "", "onViewDetailsClick", "navigateToTransactionDetails", "showTipSelector", "order", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioOverviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioOverviewFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,315:1\n39#2,2:316\n27#2:318\n41#2:319\n39#2,2:320\n27#2:322\n41#2:323\n39#2,2:324\n27#2:326\n41#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 FolioOverviewFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment\n*L\n87#1:316,2\n87#1:318\n87#1:319\n88#1:320,2\n88#1:322\n88#1:323\n89#1:324,2\n89#1:326\n89#1:327\n*E\n"})
public final class FolioOverviewFragment extends DclFragment implements FolioSummaryView.DownloadFolioButtonClickListener, OnHyperlinkClickListener, FolioTransactionView.OnInteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DOWNLOAD_FOLIO_PDF_NAME = "GuestFolio.pdf";
    private AlertDialog alertDialog;
    private FolioAdapter folioAdapter;
    private FolioOverviewViewModel folioOverviewViewModel;
    private RecyclerView folioRecyclerView;
    private FolioTotalBalanceView folioTotalBalanceView;
    private boolean isDownloadFolio;

    @Inject
    @JvmField
    public OnBoardDclRouter onBoardDclRouter;
    private RemoteConfig remoteConfig;

    @Inject
    @JvmField
    public ViewModelProvider.Factory viewModelFactory;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ComponentCallbacks2 application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider");
        DclOnBoardFolioComponent dclOnBoardFolioComponent = ((DclOnBoardFolioComponentProvider) application).getDclOnBoardFolioComponent();
        dclOnBoardFolioComponent.inject(this);
        this.remoteConfig = dclOnBoardFolioComponent.provideRemoteConfig();
        this.folioOverviewViewModel = (FolioOverviewViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(FolioOverviewViewModel.class);
        RemoteConfig remoteConfig = this.remoteConfig;
        this.folioAdapter = new FolioAdapter(this, this, remoteConfig != null ? remoteConfig.isDownloadFolioToggleEnabled() : false);
    }

    private final void initializeObservers() {
        FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
        if (folioOverviewViewModel != null) {
            LiveData<FolioOverviewTransactionState> folioOverviewTransactionState = folioOverviewViewModel.getFolioOverviewTransactionState();
            ViewModelExtensionsKt.unObserve(this, folioOverviewTransactionState);
            folioOverviewTransactionState.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$initializeObservers$lambda$2$$inlined$reObserve$1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) throws NoWhenBranchMatchedException {
                    this.$receiver$inlined.onFolioOverviewTransactionStateChanged((FolioOverviewTransactionState) t);
                }
            });
            LiveData<FolioOverviewData> folioOverviewData = folioOverviewViewModel.getFolioOverviewData();
            ViewModelExtensionsKt.unObserve(this, folioOverviewData);
            folioOverviewData.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$initializeObservers$lambda$2$$inlined$reObserve$2
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    this.$receiver$inlined.onFolioOverviewDataChanged((FolioOverviewData) t);
                }
            });
            LiveData<FolioDownloadState> guestFolioDownloadLiveData = folioOverviewViewModel.getGuestFolioDownloadLiveData();
            ViewModelExtensionsKt.unObserve(this, guestFolioDownloadLiveData);
            guestFolioDownloadLiveData.observe(this, new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$initializeObservers$lambda$2$$inlined$reObserve$3
                /* JADX WARN: Multi-variable type inference failed */
                public final void onChanged(T t) {
                    this.$receiver$inlined.onFolioDownloadStateChanged((FolioDownloadState) t);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFolioOverviewDataChanged(FolioOverviewData folioOverviewData) {
        List<FolioPayment> paymentList;
        FolioTotalBalanceView folioTotalBalanceView;
        if (folioOverviewData != null) {
            Folio folio = folioOverviewData.getFolio();
            if (folio != null && (folioTotalBalanceView = this.folioTotalBalanceView) != null) {
                folioTotalBalanceView.bind(folio);
            }
            FolioAdapter folioAdapter = this.folioAdapter;
            if (folioAdapter != null) {
                folioAdapter.clear();
            }
            FolioAdapter folioAdapter2 = this.folioAdapter;
            if (folioAdapter2 != null) {
                folioAdapter2.addSummary(folioOverviewData.getFolio(), folioOverviewData.getFolioContent());
            }
            List<PersonDetail> personalDetails = folioOverviewData.getPersonalDetails();
            if ((personalDetails == null || personalDetails.isEmpty()) && ((paymentList = folioOverviewData.getPaymentList()) == null || paymentList.isEmpty())) {
                FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
                if (folioOverviewViewModel != null) {
                    folioOverviewViewModel.setFolioTransactionState(NoTransactions.INSTANCE);
                }
            } else {
                FolioOverviewViewModel folioOverviewViewModel2 = this.folioOverviewViewModel;
                if (folioOverviewViewModel2 != null) {
                    folioOverviewViewModel2.setFolioTransactionState(new TransactionsAvailable(folioOverviewData));
                }
            }
            FolioAdapter folioAdapter3 = this.folioAdapter;
            if (folioAdapter3 != null) {
                folioAdapter3.setSavePdfClickListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onFolioOverviewTransactionStateChanged(FolioOverviewTransactionState state) throws NoWhenBranchMatchedException {
        List<GuestOrderData> guestOrderData;
        if (state != null) {
            if (state instanceof NoTransactions) {
                RecyclerView recyclerView = this.folioRecyclerView;
                if (recyclerView != null) {
                    recyclerView.setBackgroundColor(-1);
                }
                FolioAdapter folioAdapter = this.folioAdapter;
                if (folioAdapter != null) {
                    folioAdapter.addNoTransactionMessage();
                    return;
                }
                return;
            }
            if (!(state instanceof TransactionsAvailable)) {
                throw new NoWhenBranchMatchedException();
            }
            RecyclerView recyclerView2 = this.folioRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setBackgroundColor(getResources().getColor(R$color.polaris_background_grey, null));
            }
            FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
            if (folioOverviewViewModel != null) {
                TransactionsAvailable transactionsAvailable = (TransactionsAvailable) state;
                guestOrderData = folioOverviewViewModel.getGuestOrderData(transactionsAvailable.getFolioOverviewData().getPersonalDetails(), transactionsAvailable.getFolioOverviewData().getFolioContent());
            } else {
                guestOrderData = null;
            }
            FolioOverviewViewModel folioOverviewViewModel2 = this.folioOverviewViewModel;
            List<FolioTransactionViewState> paymentTransactions = folioOverviewViewModel2 != null ? folioOverviewViewModel2.getPaymentTransactions(((TransactionsAvailable) state).getFolioOverviewData().getPaymentList()) : null;
            FolioAdapter folioAdapter2 = this.folioAdapter;
            if (folioAdapter2 != null) {
                folioAdapter2.addTransactions(guestOrderData, paymentTransactions);
            }
            FolioAdapter folioAdapter3 = this.folioAdapter;
            if (folioAdapter3 != null) {
                folioAdapter3.addDisclaimer(((TransactionsAvailable) state).getFolioOverviewData().getFolioContent());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFolioDownloadStateChanged(FolioDownloadState state) {
        this.isDownloadFolio = false;
        hideContentLoadingDialog();
        if (state instanceof FolioDownloadState.GuestFolioDownloadSuccess) {
            openPdf();
            return;
        }
        if (state instanceof FolioDownloadState.GuestFolioDownloadError) {
            FolioDownloadState.GuestFolioDownloadError guestFolioDownloadError = (FolioDownloadState.GuestFolioDownloadError) state;
            showGeneralServiceErrorBanner(new Exception(guestFolioDownloadError.getError()), false, guestFolioDownloadError.isServiceError());
        } else if (!(state instanceof FolioDownloadState.GuestFolioDownloadHasCache) && (state instanceof FolioDownloadState.GuestFolioDownloadLoading)) {
            showContentLoadingDialog(R.string.pdf_loader_message);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_folio, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.folioTotalBalanceView = (FolioTotalBalanceView) view.findViewById(R.id.total_balance_view);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.recyclerView);
        this.folioRecyclerView = recyclerViewFindViewById;
        if (recyclerViewFindViewById != null) {
            recyclerViewFindViewById.setAdapter(this.folioAdapter);
        }
        initializeObservers();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        RecyclerView.LayoutManager stickyHeadersLinearLayoutManager;
        super.onResume();
        if (this.isDownloadFolio) {
            return;
        }
        if (AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            stickyHeadersLinearLayoutManager = new LinearLayoutManager(getContext());
        } else {
            stickyHeadersLinearLayoutManager = new StickyHeadersLinearLayoutManager(getContext());
        }
        RecyclerView recyclerView = this.folioRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(stickyHeadersLinearLayoutManager);
        }
    }

    @Override // com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioSummaryView.DownloadFolioButtonClickListener
    public void onDownLoadFolioButtonClick() {
        FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
        if (folioOverviewViewModel == null || !folioOverviewViewModel.isViewPDFEnabled()) {
            return;
        }
        FolioOverviewViewModel folioOverviewViewModel2 = this.folioOverviewViewModel;
        if (folioOverviewViewModel2 != null) {
            folioOverviewViewModel2.onDownLoadFolioButtonClick();
        }
        downloadFolio();
        FolioOverviewViewModel folioOverviewViewModel3 = this.folioOverviewViewModel;
        if (folioOverviewViewModel3 != null) {
            folioOverviewViewModel3.trackTapViewPDFButtonAction();
        }
    }

    private final void downloadFolio() {
        this.isDownloadFolio = true;
        File file = new File(requireContext().getExternalFilesDir(null), "GuestFolio.pdf");
        FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
        Intrinsics.checkNotNull(folioOverviewViewModel);
        folioOverviewViewModel.callGetGuestFolioDownload(file);
    }

    private final void openPdf() {
        File externalFilesDir = requireContext().getExternalFilesDir(null);
        if (externalFilesDir == null || !externalFilesDir.exists()) {
            return;
        }
        File file = new File(requireContext().getExternalFilesDir(null), "GuestFolio.pdf");
        if (file.exists()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(67108864);
            intent.setFlags(268435456);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            Uri uriForFile = FileProvider.getUriForFile(context, context2.getApplicationContext().getPackageName() + AtHomeFolioViewModel.PDF_AUTHORITY, file);
            FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
            if (folioOverviewViewModel != null) {
                folioOverviewViewModel.setPdfCached();
            }
            intent.setDataAndType(uriForFile, "application/pdf");
            intent.addFlags(1);
            intent.addFlags(1073741824);
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            context3.startActivity(Intent.createChooser(intent, "Open Download Folder"));
        }
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(final String url) {
        ContentAlert makeAnAppointmentContentAlert;
        Intrinsics.checkNotNullParameter(url, "url");
        FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
        if (folioOverviewViewModel != null) {
            folioOverviewViewModel.trackTapGuestServicesAction();
        }
        if (getContext() != null) {
            AlertDialog alertDialog = this.alertDialog;
            if (alertDialog != null) {
                if (alertDialog.isShowing()) {
                    return;
                }
                alertDialog.show();
            } else {
                FolioOverviewViewModel folioOverviewViewModel2 = this.folioOverviewViewModel;
                if (folioOverviewViewModel2 == null || (makeAnAppointmentContentAlert = folioOverviewViewModel2.getMakeAnAppointmentContentAlert()) == null) {
                    return;
                }
                this.alertDialog = KotlinExtensionsKt.showAlert(this, makeAnAppointmentContentAlert, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return FolioOverviewFragment.onHyperlinkClicked$lambda$9$lambda$8$lambda$7(this.f$0, url, ((Integer) obj).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onHyperlinkClicked$lambda$9$lambda$8$lambda$7(FolioOverviewFragment folioOverviewFragment, String str, int i) {
        NavigationEntry<?> navigationEntry;
        if (i == -2) {
            AlertDialog alertDialog = folioOverviewFragment.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            FolioOverviewViewModel folioOverviewViewModel = folioOverviewFragment.folioOverviewViewModel;
            if (folioOverviewViewModel != null) {
                folioOverviewViewModel.trackGuestServiceNoAction();
            }
        } else if (i == -1) {
            OnBoardDclRouter onBoardDclRouter = folioOverviewFragment.onBoardDclRouter;
            if (onBoardDclRouter != null) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                navigationEntry = onBoardDclRouter.getNavigationEntry(uri);
            } else {
                navigationEntry = null;
            }
            folioOverviewFragment.navigate(null, navigationEntry);
            FolioOverviewViewModel folioOverviewViewModel2 = folioOverviewFragment.folioOverviewViewModel;
            if (folioOverviewViewModel2 != null) {
                folioOverviewViewModel2.trackGuestServiceYesAction();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView.OnInteractionListener
    public void onAddTipButtonClick(Object actionData) {
        if (actionData instanceof Order) {
            Order order = (Order) actionData;
            navigateToTransactionDetails(true, order);
            FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
            if (folioOverviewViewModel != null) {
                folioOverviewViewModel.trackTapAddTipAction(order);
            }
        }
    }

    @Override // com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView.OnInteractionListener
    public void onViewDetailsClick(Object actionData) {
        if (actionData instanceof Order) {
            Order order = (Order) actionData;
            navigateToTransactionDetails(false, order);
            FolioOverviewViewModel folioOverviewViewModel = this.folioOverviewViewModel;
            if (folioOverviewViewModel != null) {
                PurchaseDetails purchaseDetails = order.getPurchaseDetails();
                folioOverviewViewModel.trackTapViewDetailsAction(purchaseDetails != null ? purchaseDetails.getDescription() : null);
            }
        }
    }

    private final void navigateToTransactionDetails(boolean showTipSelector, Order order) {
        if (getActivity() instanceof FolioActivity) {
            FolioActivity activity = getActivity();
            if (order.getOrderId() != null) {
                Intrinsics.checkNotNull(activity);
                TransactionDetailsFragment.Companion companion = TransactionDetailsFragment.INSTANCE;
                String orderId = order.getOrderId();
                Intrinsics.checkNotNull(orderId);
                activity.replaceFragment(companion.newInstance(false, showTipSelector, orderId), true);
            }
        }
    }

    /* JADX INFO: compiled from: FolioOverviewFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment$Companion;", "", "<init>", "()V", "DOWNLOAD_FOLIO_PDF_NAME", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/overview/FolioOverviewFragment;", "getAlertDialog", "Landroidx/appcompat/app/AlertDialog;", "context", "Landroid/content/Context;", "message", "", "actions", "", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void getAlertDialog$lambda$0(DialogInterface dialogInterface, int i) {
        }

        private Companion() {
        }

        public final FolioOverviewFragment newInstance() {
            Bundle bundle = new Bundle();
            FolioOverviewFragment folioOverviewFragment = new FolioOverviewFragment();
            folioOverviewFragment.setArguments(bundle);
            return folioOverviewFragment;
        }

        public final AlertDialog getAlertDialog(Context context, int message, int[] actions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(actions, "actions");
            AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setMessage(message).setPositiveButton(actions[0], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$Companion$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    FolioOverviewFragment.Companion.getAlertDialog$lambda$0(dialogInterface, i);
                }
            }).setNegativeButton(actions[1], new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.overview.FolioOverviewFragment$Companion$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }).create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            return alertDialogCreate;
        }
    }
}
