package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroup;
import com.disney.wdpro.ticketcommerce.mvp.presenters.KPricingModalPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView;
import com.disney.wdpro.ticketcommerce.ui.adapters.KPricingModalAdapter;
import com.disney.wdpro.ticketcommerce.ui.decorators.ChangeNumberOfDaysMarginDecorator;
import com.disney.wdpro.ticketcommerce.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketModsUpgradesDataManager;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalInfo;
import com.disney.wdpro.ticketcommerce.ui.model.KPricingModalListItem;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TextItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 I2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002HIB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u0018H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020%H\u0002J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010+\u001a\u00020%H\u0002J\b\u0010-\u001a\u00020\u0018H\u0016J\n\u0010.\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010/\u001a\u00020\u0018H\u0016J\u0012\u00100\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u0010\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u000205H\u0016J\u0012\u00106\u001a\u00020\u00182\b\u00107\u001a\u0004\u0018\u000102H\u0016J\u001c\u0010,\u001a\u00020\u00182\b\u00108\u001a\u0004\u0018\u00010\"2\b\u00109\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010:\u001a\u00020\u0018H\u0016J\b\u0010;\u001a\u00020\u0018H\u0016J\u001a\u0010<\u001a\u00020\u00182\b\u0010=\u001a\u0004\u0018\u00010\"2\u0006\u0010>\u001a\u00020?H\u0016J\u0012\u0010@\u001a\u0004\u0018\u00010\"2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\"H\u0016J\b\u0010E\u001a\u00020\"H\u0016J\b\u0010F\u001a\u00020\"H\u0016J\b\u0010G\u001a\u00020?H\u0016R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment;", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/ModificationsBaseFragment;", "Lcom/disney/wdpro/ticketcommerce/mvp/views/KPricingModalView;", "Lcom/disney/wdpro/ticketcommerce/ui/handlers/CustomBackPressHandler;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/ticketcommerce/mvp/presenters/KPricingModalPresenter;", "adapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricingModalAdapter;", "priceChangeNavigationListener", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment$NavigationListener;", "acceptNewPriceButton", "Landroid/widget/TextView;", "removeItemsButton", "buttonLayout", "Landroid/widget/LinearLayout;", "pricingModalInfo", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "ticketModsUpgradesDataManager", "Lcom/disney/wdpro/ticketcommerce/ui/managers/TicketModsUpgradesDataManager;", "ticketCommerceResourceProvider", "Lcom/disney/wdpro/ticketcommerce/ui/util/provider/TicketCommerceResourceProvider;", "onAttach", "", "context", "Landroid/content/Context;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onDetach", "getAnalyticsPageName", "", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initRecyclerView", "rootView", "initButtonLayout", "onResume", "getScreenTitle", "onPause", "addPricingModalDescription", "pricingModalDescriptionItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TextItem;", "addPricingModalListItem", "pricingModalItemList", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "addPricingModalInformation", "pricingModalInformationItem", "acceptNewPriceText", "removeItemsText", "showLoader", "hideLoader", "navigateBack", "navigationLaunchedFrom", "priceChangeRejected", "", "getAgeGroupText", TicketCommerceConstants.AGE_GROUP_OPTION_TYPE, "Lcom/disney/wdpro/ticketcommerce/mvp/models/AgeGroup;", "showToast", CouchbaseResourceConstants.MESSAGE, "getLinkCategory", "getAnalyticsLinkCategory", "customBackHandling", "NavigationListener", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKPricingModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPricingModalFragment.kt\ncom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
public final class KPricingModalFragment extends ModificationsBaseFragment implements KPricingModalView, CustomBackPressHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private TextView acceptNewPriceButton;

    @Nullable
    private KPricingModalAdapter adapter;

    @Nullable
    private LinearLayout buttonLayout;

    @Inject
    @JvmField
    @Nullable
    public KPricingModalPresenter presenter;

    @Nullable
    private NavigationListener priceChangeNavigationListener;

    @Nullable
    private KPricingModalInfo pricingModalInfo;

    @Nullable
    private TextView removeItemsButton;

    @Inject
    @JvmField
    @Nullable
    public TicketCommerceResourceProvider ticketCommerceResourceProvider;

    @Inject
    @JvmField
    @Nullable
    public TicketModsUpgradesDataManager ticketModsUpgradesDataManager;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment;", "pricingModalInfo", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalInfo;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KPricingModalFragment newInstance(@Nullable KPricingModalInfo pricingModalInfo) {
            KPricingModalFragment kPricingModalFragment = new KPricingModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(ModificationsBaseFragment.PRICING_MODAL_INFO, pricingModalInfo);
            kPricingModalFragment.setArguments(bundle);
            return kPricingModalFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/fragments/KPricingModalFragment$NavigationListener;", "", "navigateToReviewAndPurchaseFragment", "", "body", "navigateBackToHubFromParkFlow", "navigateBack", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NavigationListener {
        void navigateBack();

        void navigateBackToHubFromParkFlow();

        void navigateToReviewAndPurchaseFragment(@Nullable Object body);
    }

    private final void initButtonLayout(View rootView) {
        this.buttonLayout = (LinearLayout) rootView.findViewById(R.id.button_layout);
        this.acceptNewPriceButton = (TextView) rootView.findViewById(R.id.btn_checkout);
        this.removeItemsButton = (TextView) rootView.findViewById(R.id.btn_make_more_changes);
        TextView textView = this.acceptNewPriceButton;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KPricingModalFragment.initButtonLayout$lambda$0(this.a, view);
                }
            });
        }
        TextView textView2 = this.removeItemsButton;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KPricingModalFragment.initButtonLayout$lambda$1(this.a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonLayout$lambda$0(KPricingModalFragment kPricingModalFragment, View view) {
        KPricingModalPresenter kPricingModalPresenter = kPricingModalFragment.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.onAcceptNewPriceButtonSelected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonLayout$lambda$1(KPricingModalFragment kPricingModalFragment, View view) {
        KPricingModalPresenter kPricingModalPresenter = kPricingModalFragment.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.onRemoveItemsButtonSelected();
        }
    }

    private final void initRecyclerView(View rootView) {
        this.adapter = new KPricingModalAdapter();
        RecyclerView recyclerViewFindViewById = rootView.findViewById(R.id.pricing_modal_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(this.adapter);
        Context context = getContext();
        int i = R.dimen.margin_large;
        recyclerViewFindViewById.addItemDecoration(new ChangeNumberOfDaysMarginDecorator(context, i, R.dimen.margin_normal, i, i, R.dimen.zero_dimen));
    }

    @JvmStatic
    @NotNull
    public static final KPricingModalFragment newInstance(@Nullable KPricingModalInfo kPricingModalInfo) {
        return INSTANCE.newInstance(kPricingModalInfo);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void addPricingModalDescription(@Nullable TextItem pricingModalDescriptionItem) {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalDescription(pricingModalDescriptionItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void addPricingModalInformation(@Nullable TextItem pricingModalInformationItem) {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalInformation(pricingModalInformationItem);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void addPricingModalListItem(@NotNull KPricingModalListItem pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.addPricingModalItemList(pricingModalItemList);
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.handlers.CustomBackPressHandler
    public boolean customBackHandling() {
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter == null) {
            return true;
        }
        kPricingModalPresenter.showBackButtonMessage();
        return true;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    @Nullable
    public String getAgeGroupText(@NotNull AgeGroup ageGroup) {
        Intrinsics.checkNotNullParameter(ageGroup, TicketCommerceConstants.AGE_GROUP_OPTION_TYPE);
        TicketCommerceResourceProvider ticketCommerceResourceProvider = this.ticketCommerceResourceProvider;
        if (ticketCommerceResourceProvider != null) {
            return ticketCommerceResourceProvider.provideAgeGroupText(ageGroup);
        }
        return null;
    }

    @NotNull
    public String getAnalyticsLinkCategory() {
        TicketModsUpgradesDataManager ticketModsUpgradesDataManager = this.ticketModsUpgradesDataManager;
        Intrinsics.checkNotNull(ticketModsUpgradesDataManager);
        return ticketModsUpgradesDataManager.isUpgradable() ? AnalyticsContextData.NUM_DAYS_CATEGORY_UPGRADE : AnalyticsContextData.NUM_DAYS_CATEGORY_MOD;
    }

    @Nullable
    public String getAnalyticsPageName() {
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    @NotNull
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    @Nullable
    public String getScreenTitle() {
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            return kPricingModalPresenter.getScreenTitle();
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void hideLoader() {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.hideLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void navigateBack(@Nullable String navigationLaunchedFrom, boolean priceChangeRejected) {
        NavigationListener navigationListener;
        NavigationListener navigationListener2;
        r activity;
        FragmentManager supportFragmentManager;
        if (priceChangeRejected && (activity = getActivity()) != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            supportFragmentManager.K1(TicketCommerceConstants.CHANGES_REJECTED_IN_MODAL, new Bundle());
        }
        if (priceChangeRejected) {
            if (Intrinsics.areEqual(navigationLaunchedFrom, TicketCommerceConstants.LAUNCHED_FROM_HUB)) {
                NavigationListener navigationListener3 = this.priceChangeNavigationListener;
                if (navigationListener3 != null) {
                    navigationListener3.navigateBack();
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(navigationLaunchedFrom, TicketCommerceConstants.LAUNCHED_FROM_SPOKE) || (navigationListener2 = this.priceChangeNavigationListener) == null) {
                return;
            }
            navigationListener2.navigateBackToHubFromParkFlow();
            return;
        }
        if (Intrinsics.areEqual(navigationLaunchedFrom, TicketCommerceConstants.LAUNCHED_FROM_HUB)) {
            NavigationListener navigationListener4 = this.priceChangeNavigationListener;
            if (navigationListener4 != null) {
                navigationListener4.navigateBack();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(navigationLaunchedFrom, TicketCommerceConstants.LAUNCHED_FROM_SPOKE) || (navigationListener = this.priceChangeNavigationListener) == null) {
            return;
        }
        navigationListener.navigateBack();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        KPricingModalPresenter kPricingModalPresenter;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        KPricingModalPresenter kPricingModalPresenter2 = this.presenter;
        if (kPricingModalPresenter2 != null) {
            kPricingModalPresenter2.attachView(this);
        }
        KPricingModalInfo kPricingModalInfo = this.pricingModalInfo;
        if (kPricingModalInfo != null && (kPricingModalPresenter = this.presenter) != null) {
            kPricingModalPresenter.init(kPricingModalInfo);
        }
        setScreenTitle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider");
        ((TicketCommerceComponentProvider) application).getTicketCommerceComponent().inject(this);
        if (!(context instanceof NavigationListener)) {
            throw new ClassCastException("The Activity has to implement NavigationListener interface");
        }
        this.priceChangeNavigationListener = (NavigationListener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            this.pricingModalInfo = arguments != null ? (KPricingModalInfo) arguments.getParcelable(ModificationsBaseFragment.PRICING_MODAL_INFO, KPricingModalInfo.class) : null;
        } else {
            Bundle arguments2 = getArguments();
            this.pricingModalInfo = arguments2 != null ? (KPricingModalInfo) arguments2.getParcelable(ModificationsBaseFragment.PRICING_MODAL_INFO) : null;
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_pricing_modal, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initRecyclerView(viewInflate);
        initButtonLayout(viewInflate);
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    public void onPause() {
        super.onPause();
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.detachView();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        KPricingModalPresenter kPricingModalPresenter = this.presenter;
        if (kPricingModalPresenter != null) {
            kPricingModalPresenter.attachView(this);
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void showLoader() {
        KPricingModalAdapter kPricingModalAdapter = this.adapter;
        if (kPricingModalAdapter != null) {
            kPricingModalAdapter.showLoader();
        }
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void showToast(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, CouchbaseResourceConstants.MESSAGE);
        Toast.makeText(getContext(), message, 0).show();
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.KPricingModalView
    public void initButtonLayout(@Nullable String acceptNewPriceText, @Nullable String removeItemsText) {
        TextView textView = this.acceptNewPriceButton;
        if (textView != null) {
            textView.setText(acceptNewPriceText);
        }
        TextView textView2 = this.removeItemsButton;
        if (textView2 != null) {
            textView2.setText(removeItemsText);
        }
        TextView textView3 = this.acceptNewPriceButton;
        if (textView3 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(R.string.pcm_selected_button);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{acceptNewPriceText}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView3.setContentDescription(str);
        }
        TextView textView4 = this.removeItemsButton;
        if (textView4 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(R.string.pcm_selected_button);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{removeItemsText}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setContentDescription(str2);
        }
    }
}
