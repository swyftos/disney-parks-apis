package com.go.disney.disneycruise.onboard.folio.ui.recent;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewDA;
import com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewRM;
import com.go.disney.disneycruise.common.adapter.TextButtonDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.folio.ui.foliotab.FolioTabViewModel;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragment;
import com.go.disney.disneycruise.onboard.folio.ui.viewmodels.FolioActivityViewModel;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecentPurchasesFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u0003:\u00015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J&\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J4\u0010(\u001a.\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+0)j\u0016\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+`,H\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u0014\u0010/\u001a\u00020\u001d2\n\u00100\u001a\u0006\u0012\u0002\b\u000301H\u0016J\u0012\u00102\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u000104H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewDA$PurchaseEntryListener;", "Lcom/go/disney/disneycruise/common/adapter/TextButtonDA$TextButtonListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "onBoardDclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "getOnBoardDclRouter", "()Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "setOnBoardDclRouter", "(Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "recentPurchaseAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "recentPurchasesFragmentViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragmentViewModel;", "folioActivityViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/viewmodels/FolioActivityViewModel;", "folioTabViewModel", "Lcom/go/disney/disneycruise/onboard/folio/ui/foliotab/FolioTabViewModel;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAdapterData", "Ljava/util/HashMap;", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/collections/HashMap;", "initRecentPurchasesAdapter", "observeRecyclerviewTypes", "onPurchaseItemClicked", "item", "Lcom/go/disney/disneycruise/common/adapter/RecentPurchaseEntryViewRM;", "onButtonClicked", "url", "", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RecentPurchasesFragment extends DclFragment implements RecentPurchaseEntryViewDA.PurchaseEntryListener, TextButtonDA.TextButtonListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AlertDialog alertDialog;
    private FolioActivityViewModel folioActivityViewModel;
    private FolioTabViewModel folioTabViewModel;

    @Inject
    public OnBoardDclRouter onBoardDclRouter;
    private DclBaseAdapter recentPurchaseAdapter;
    private RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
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

    public final OnBoardDclRouter getOnBoardDclRouter() {
        OnBoardDclRouter onBoardDclRouter = this.onBoardDclRouter;
        if (onBoardDclRouter != null) {
            return onBoardDclRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onBoardDclRouter");
        return null;
    }

    public final void setOnBoardDclRouter(OnBoardDclRouter onBoardDclRouter) {
        Intrinsics.checkNotNullParameter(onBoardDclRouter, "<set-?>");
        this.onBoardDclRouter = onBoardDclRouter;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider");
        ((DclOnBoardFolioComponentProvider) application).getDclOnBoardFolioComponent().inject(this);
        super.onCreate(savedInstanceState);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            this.folioTabViewModel = (FolioTabViewModel) new ViewModelProvider(parentFragment, getViewModelFactory()).get(FolioTabViewModel.class);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_folio_recent_purchases, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initRecentPurchasesAdapter();
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.rv_resents);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        RecyclerView.Adapter adapter = this.recentPurchaseAdapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentPurchaseAdapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
    }

    private final HashMap<Integer, DelegateAdapter<?, ?>> getAdapterData() {
        HashMap<Integer, DelegateAdapter<?, ?>> map = new HashMap<>();
        map.put(117, new CardTitleSubtitleViewDA());
        map.put(133, new TextButtonDA(0, this, 1, null));
        map.put(108, new CommonTitleViewDA());
        map.put(134, new RecentPurchaseEntryViewDA(this));
        map.put(131, new MessageWithIconViewDA());
        return map;
    }

    private final void initRecentPurchasesAdapter() {
        this.recentPurchasesFragmentViewModel = (RecentPurchasesFragmentViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(RecentPurchasesFragmentViewModel.class);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.folioActivityViewModel = (FolioActivityViewModel) ViewModelProviders.of(activity, getViewModelFactory()).get(FolioActivityViewModel.class);
        }
        HashMap<Integer, DelegateAdapter<?, ?>> adapterData = getAdapterData();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.recentPurchaseAdapter = new DclBaseAdapter(adapterData, contextRequireContext);
        observeRecyclerviewTypes();
    }

    private final void observeRecyclerviewTypes() {
        RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel = this.recentPurchasesFragmentViewModel;
        if (recentPurchasesFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
            recentPurchasesFragmentViewModel = null;
        }
        recentPurchasesFragmentViewModel.getRecyclerViewTypes().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                RecentPurchasesFragment.observeRecyclerviewTypes$lambda$5(this.f$0, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeRecyclerviewTypes$lambda$5(RecentPurchasesFragment recentPurchasesFragment, List list) {
        if (list != null) {
            DclBaseAdapter dclBaseAdapter = recentPurchasesFragment.recentPurchaseAdapter;
            if (dclBaseAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentPurchaseAdapter");
                dclBaseAdapter = null;
            }
            dclBaseAdapter.setItemsAndNotify(list);
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.RecentPurchaseEntryViewDA.PurchaseEntryListener
    public void onPurchaseItemClicked(RecentPurchaseEntryViewRM<?> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FolioActivity activity = getActivity();
        Object data = item.getData();
        if ((activity instanceof FolioActivity) && (data instanceof Order)) {
            Order order = (Order) data;
            if (order.getOrderId() != null) {
                FolioTabViewModel folioTabViewModel = this.folioTabViewModel;
                if (folioTabViewModel != null) {
                    folioTabViewModel.setUserInteractedWithOpenTransaction(true);
                }
                TransactionDetailsFragment.Companion companion = TransactionDetailsFragment.INSTANCE;
                String orderId = order.getOrderId();
                Intrinsics.checkNotNull(orderId);
                activity.replaceFragment(companion.newInstance(false, true, orderId), true);
                RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel = this.recentPurchasesFragmentViewModel;
                if (recentPurchasesFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
                    recentPurchasesFragmentViewModel = null;
                }
                PurchaseDetails purchaseDetails = order.getPurchaseDetails();
                recentPurchasesFragmentViewModel.trackTapAddGratuityItemAction(purchaseDetails != null ? purchaseDetails.getDescription() : null);
            }
        }
    }

    @Override // com.go.disney.disneycruise.common.adapter.TextButtonDA.TextButtonListener
    public void onButtonClicked(final String url) {
        RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel = this.recentPurchasesFragmentViewModel;
        RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel2 = null;
        if (recentPurchasesFragmentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
            recentPurchasesFragmentViewModel = null;
        }
        recentPurchasesFragmentViewModel.trackTapScheduleAppointmentAction();
        AlertDialog alertDialog = this.alertDialog;
        if (alertDialog != null) {
            if (alertDialog.isShowing()) {
                return;
            }
            alertDialog.show();
            return;
        }
        RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel3 = this.recentPurchasesFragmentViewModel;
        if (recentPurchasesFragmentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
        } else {
            recentPurchasesFragmentViewModel2 = recentPurchasesFragmentViewModel3;
        }
        ContentAlert makeAnAppointmentContentAlert = recentPurchasesFragmentViewModel2.getMakeAnAppointmentContentAlert();
        if (makeAnAppointmentContentAlert != null) {
            this.alertDialog = KotlinExtensionsKt.showAlert(this, makeAnAppointmentContentAlert, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.recent.RecentPurchasesFragment$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return RecentPurchasesFragment.onButtonClicked$lambda$9$lambda$8$lambda$7(this.f$0, url, ((Integer) obj).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onButtonClicked$lambda$9$lambda$8$lambda$7(RecentPurchasesFragment recentPurchasesFragment, String str, int i) {
        RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel = null;
        if (i == -2) {
            AlertDialog alertDialog = recentPurchasesFragment.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel2 = recentPurchasesFragment.recentPurchasesFragmentViewModel;
            if (recentPurchasesFragmentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
            } else {
                recentPurchasesFragmentViewModel = recentPurchasesFragmentViewModel2;
            }
            recentPurchasesFragmentViewModel.trackScheduleAppointmentNoAction();
        } else if (i == -1) {
            OnBoardDclRouter onBoardDclRouter = recentPurchasesFragment.getOnBoardDclRouter();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            recentPurchasesFragment.navigate(null, onBoardDclRouter.getNavigationEntry(uri));
            RecentPurchasesFragmentViewModel recentPurchasesFragmentViewModel3 = recentPurchasesFragment.recentPurchasesFragmentViewModel;
            if (recentPurchasesFragmentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentPurchasesFragmentViewModel");
            } else {
                recentPurchasesFragmentViewModel = recentPurchasesFragmentViewModel3;
            }
            recentPurchasesFragmentViewModel.trackScheduleAppointmentYesAction();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: RecentPurchasesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragment;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRecentPurchasesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentPurchasesFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/recent/RecentPurchasesFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RecentPurchasesFragment newInstance() {
            RecentPurchasesFragment recentPurchasesFragment = new RecentPurchasesFragment();
            recentPurchasesFragment.setArguments(new Bundle());
            return recentPurchasesFragment;
        }
    }
}
