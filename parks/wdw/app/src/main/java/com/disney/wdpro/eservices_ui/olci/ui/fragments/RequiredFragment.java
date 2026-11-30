package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentCheckinBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.RequiredPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.NavigationHandler;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.OlciOpenWebLinkListener;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.PaymentListener;
import com.disney.wdpro.eservices_ui.olci.ui.views.DividerItemDecoration;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dialog.Banner;
import com.squareup.otto.StickyEventBus;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001ZB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0005J\u0019\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u0017\u00103\u001a\u00020\b2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J#\u00108\u001a\u00020\b2\b\b\u0001\u00105\u001a\u00020\u00062\b\b\u0001\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00107J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\nJ\u0017\u0010;\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\nJ\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u0005J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\u001b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\b¢\u0006\u0004\bJ\u0010\u0005J\r\u0010K\u001a\u00020\b¢\u0006\u0004\bK\u0010\u0005J\r\u0010L\u001a\u00020\b¢\u0006\u0004\bL\u0010\u0005R\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/RequiredView;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "<init>", "()V", "", "viewId", "", "focusViewForAccessibility", "(I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "onPause", "showForm", "navigateToReviewScreen", "navigateToPinsScreen", "navigateToAddressScreen", "Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;", "mobileTextField", "removeError", "(Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;)V", CallDialogFragment.MESSAGE_ARGS, "showError", "(Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;Ljava/lang/String;)V", "clearFocusAndHideKeyboard", "closeKeyboard", "Landroid/net/Uri;", "uri", "openWebPage", "(Landroid/net/Uri;)V", "title", "showCameraErrorBanner", "(II)V", "showErrorBanner", "position", "requestFocusOnCardView", "requestFocusOnPinView", "onBackPressed", "onGlobalLayout", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "Landroidx/fragment/app/FragmentManager;", "retrieveFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "paymentSessionResponse", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;)Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "updateCreditCardNorgi", "validateForm", "loadData", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "olciOpenWebLinkListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/PaymentListener;", "paymentListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/PaymentListener;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequiredFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequiredFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntentUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/IntentUtilsKt\n*L\n1#1,285:1\n1#2:286\n19#3,3:287\n*S KotlinDebug\n*F\n+ 1 RequiredFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment\n*L\n120#1:287,3\n*E\n"})
public final class RequiredFragment extends OlciBaseFragment implements RequiredView, ViewTreeObserver.OnGlobalLayoutListener {

    @NotNull
    public static final String RESORT_ITEM_ARG = "resort_item_arg";

    @Nullable
    private OlciOpenWebLinkListener olciOpenWebLinkListener;

    @Nullable
    private PaymentListener paymentListener;

    @Inject
    public RequiredPresenter presenter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment$Companion;", "", "<init>", "()V", "RESORT_ITEM_ARG", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/RequiredFragment;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RequiredFragment newInstance(@Nullable ResortItem resortItem) {
            RequiredFragment requiredFragment = new RequiredFragment();
            Bundle bundle = new Bundle();
            if (resortItem != null) {
                bundle.putSerializable("resort_item_arg", resortItem);
                requiredFragment.setArguments(bundle);
            }
            return requiredFragment;
        }

        private Companion() {
        }
    }

    private final void focusViewForAccessibility(int viewId) {
        focusViewForAccessibility(this.recycler.findViewById(viewId));
    }

    @JvmStatic
    @NotNull
    public static final RequiredFragment newInstance(@Nullable ResortItem resortItem) {
        return INSTANCE.newInstance(resortItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0$0(RequiredFragment requiredFragment, View view) {
        requiredFragment.getPresenter().trackContinueAction();
        requiredFragment.navigateToReviewScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocusOnCardView$lambda$0(RequiredFragment requiredFragment, int i) {
        requiredFragment.recycler.scrollToPosition(i);
        requiredFragment.getPresenter().requestFocusOnCardView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocusOnPinView$lambda$0(RequiredFragment requiredFragment, int i) {
        requiredFragment.recycler.scrollToPosition(i);
        requiredFragment.getPresenter().requestFocusOnPinView();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void clearFocusAndHideKeyboard() {
        UIUtils.clearFocusAndHideKeyboard(getActivity());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void closeKeyboard() {
        com.disney.wdpro.support.util.v.c(this.recycler);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    @Nullable
    public PaymentFragment getPaymentFragment(@Nullable PaymentSessionResponse paymentSessionResponse) {
        PaymentListener paymentListener = this.paymentListener;
        if (paymentListener != null) {
            return paymentListener.getPaymentFragment(paymentSessionResponse);
        }
        return null;
    }

    @NotNull
    public final RequiredPresenter getPresenter() {
        RequiredPresenter requiredPresenter = this.presenter;
        if (requiredPresenter != null) {
            return requiredPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final void loadData() {
        getPresenter().setPaymentFragmentNull();
        getPresenter().loadData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void navigateToAddressScreen() {
        this.accessibilityAction = 1;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void navigateToFinderDetailWithFacility(@NotNull gp.x facility) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        this.navigationHandler.navigateToFacility(facility);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void navigateToPinsScreen() {
        this.accessibilityAction = 0;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void navigateToReviewScreen() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getPresenter().trackLocation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.navigationHandler = (NavigationHandler) context;
            try {
                this.olciOpenWebLinkListener = (OlciOpenWebLinkListener) context;
                try {
                    this.paymentListener = (PaymentListener) context;
                } catch (ClassCastException unused) {
                    throw new ClassCastException("Activity must implement PaymentListener interface");
                }
            } catch (ClassCastException unused2) {
                throw new ClassCastException("Activity must implement OlciOpenWebLinkListener interface");
            }
        } catch (ClassCastException unused3) {
            throw new ClassCastException("Activity must implement NavigationHandler interface");
        }
    }

    public final void onBackPressed() {
        getPresenter().trackRequiredBackButton();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentCheckinBinding fragmentCheckinBinding = this.checkinBinding;
        Button button = fragmentCheckinBinding.btnCta;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequiredFragment.onCreateView$lambda$0$0$0(this.a, view);
            }
        });
        this.btnCta = button;
        RecyclerView recyclerView = fragmentCheckinBinding.recyclerCheckIn;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.addItemDecoration(new DividerItemDecoration(container != null ? container.getContext() : null, R.drawable.divider, recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_normal)));
        this.recycler = recyclerView;
        ConstraintLayout root = this.checkinBinding.getRoot();
        UIUtils.hideKeyboardOnViewsTap(getActivity(), root);
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView((OlciView) null);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i = this.accessibilityAction;
        if (i == 0) {
            focusViewForAccessibility(R.id.txt_hotel_account_pin_title);
        } else if (i == 1) {
            focusViewForAccessibility(R.id.required_address_title);
        } else if (i == 3) {
            focusViewForAccessibility(R.id.add_cc_header_text);
        }
        this.recycler.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onPause() {
        super.onPause();
        RequiredPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.unregister(stickyEventBus);
        getPresenter().stopNetworkMonitoring();
        getPresenter().saveNotification();
        saveRecyclerViewState(ResortCheckInActivity.REQUIRED_LIST_STATE_KEY);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        Window window;
        super.onResume();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        RequiredPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.register(stickyEventBus);
        getPresenter().loadData();
        getPresenter().startNetworkMonitoring();
        setRecyclerViewState(getRecyclerViewSavedState(ResortCheckInActivity.REQUIRED_LIST_STATE_KEY));
        if (this.accessibilityAction != -1) {
            this.recycler.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Bundle arguments;
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView((OlciView) this);
        if (getArguments() == null || (arguments = getArguments()) == null || arguments.isEmpty()) {
            return;
        }
        RequiredPresenter presenter = getPresenter();
        Bundle arguments2 = getArguments();
        Serializable serializable2 = null;
        if (arguments2 != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments2.getSerializable("resort_item_arg", ResortItem.class);
            } else {
                Serializable serializable3 = arguments2.getSerializable("resort_item_arg");
                serializable = (ResortItem) (serializable3 instanceof ResortItem ? serializable3 : null);
            }
            serializable2 = (ResortItem) serializable;
        }
        presenter.setResortItem(serializable2);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void openWebPage(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        OlciOpenWebLinkListener olciOpenWebLinkListener = this.olciOpenWebLinkListener;
        if (olciOpenWebLinkListener != null) {
            olciOpenWebLinkListener.openWebPage(uri);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void removeError(@Nullable LabelTextFieldWithCheckbox mobileTextField) {
        if (mobileTextField != null) {
            mobileTextField.displayValidationLabel();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void requestFocusOnCardView(final int position) {
        this.recycler.getHandler().postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.x
            @Override // java.lang.Runnable
            public final void run() {
                RequiredFragment.requestFocusOnCardView$lambda$0(this.a, position);
            }
        }, 1000L);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void requestFocusOnPinView(final int position) {
        this.recycler.getHandler().postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.w
            @Override // java.lang.Runnable
            public final void run() {
                RequiredFragment.requestFocusOnPinView$lambda$0(this.a, position);
            }
        }, 1000L);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    @NotNull
    public FragmentManager retrieveFragmentManager() {
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    public final void setPresenter(@NotNull RequiredPresenter requiredPresenter) {
        Intrinsics.checkNotNullParameter(requiredPresenter, "<set-?>");
        this.presenter = requiredPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void showCameraErrorBanner(int title, int message) {
        new Banner.b(getString(message), RequiredFragment.class.getSimpleName(), getActivity()).g().C(getString(title)).w(Banner.a.ERROR).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView
    public void showError(@Nullable LabelTextFieldWithCheckbox mobileTextField, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
        if (mobileTextField != null) {
            mobileTextField.showOneTimeError(message);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorBanner(int title, int message) {
        new Banner.b(getString(message), RequiredFragment.class.getSimpleName(), getActivity()).g().C(getString(title)).B().w(Banner.a.ERROR).c(new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.RequiredFragment.showErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                RequiredFragment.this.getPresenter().loadData();
            }
        }).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showForm() {
        super.showForm();
        this.recycler.setAccessibilityTraversalBefore(R.id.btn_cta);
    }

    public final void updateCreditCardNorgi() {
        getPresenter().updateCreditCardNorgi();
    }

    public final void validateForm() {
        getPresenter().validateForm(getActivity());
    }
}
