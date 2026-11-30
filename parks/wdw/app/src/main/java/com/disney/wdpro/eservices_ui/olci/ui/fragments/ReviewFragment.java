package com.disney.wdpro.eservices_ui.olci.ui.fragments;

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
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.ReviewPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.NavigationHandler;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.OlciOpenWebLinkListener;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.PaymentListener;
import com.disney.wdpro.eservices_ui.olci.ui.views.DividerItemDecoration;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dialog.Banner;
import com.squareup.otto.StickyEventBus;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 c2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0005J\u001f\u00102\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\u0005J\r\u0010<\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\u0005J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\u0005J\r\u0010>\u001a\u00020\u0006¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J\u0017\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010\u0005J\r\u0010J\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010\u0005J\u0017\u0010K\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\bK\u00109J\u000f\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u001b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u0006¢\u0006\u0004\bT\u0010\u0005J\r\u0010U\u001a\u00020\u0006¢\u0006\u0004\bU\u0010\u0005R\u0018\u0010W\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ReviewView;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "<init>", "()V", "", "onAgreeButtonPressed", "", "viewId", "focusViewForAccessibility", "(I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onPause", "navigateToEditArrivalTime", "navigateToTermsConditionsScreen", "navigateToAddressEditScreen", "navigateToEditNotificationsScreen", "navigateToEditMagicBandsScreen", "navigateToEditPetPolicyScreen", "", "agreeButtonIsEnabled", "()Z", "navigateToRoomLocationRequestScreen", "showContent", "hideContent", "title", CallDialogFragment.MESSAGE_ARGS, "showFatalErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "privacyUri", "openWebPage", "(Landroid/net/Uri;)V", "showErrorBanner", "(Ljava/lang/String;)V", "requestFocusOnCardView", "requestFocusOnPinView", "validateCreditCard", "onDismiss", "onBackPressed", "hideForm", "showForm", "checkUpdateSection", "onGlobalLayout", "navigateToEditServiceYourWay", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "navigateToPinsScreen", "clearUpdateSection", "retrieveSessionDetails", "trackOnCardsProcessedError", "Landroidx/fragment/app/FragmentManager;", "retrieveFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "paymentSessionResponse", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;)Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "updateCreditCardNorgi", "loadData", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "olciOpenWebLinkListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/PaymentListener;", "paymentListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/PaymentListener;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter;)V", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment\n+ 2 IntentUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/IntentUtilsKt\n*L\n1#1,349:1\n19#2,3:350\n*S KotlinDebug\n*F\n+ 1 ReviewFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment\n*L\n129#1:350,3\n*E\n"})
public final class ReviewFragment extends OlciBaseFragment implements ReviewView, ViewTreeObserver.OnGlobalLayoutListener {
    private static final int CREDIT_CARD_POSITION = 3;
    private static final int PINS_POSITION = 4;
    private static final int RECYCLER_POSITION_ARRIVAL_TIME = 2;

    @Nullable
    private OlciOpenWebLinkListener olciOpenWebLinkListener;

    @Nullable
    private PaymentListener paymentListener;

    @Inject
    public ReviewPresenter presenter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment$Companion;", "", "<init>", "()V", "CREDIT_CARD_POSITION", "", "PINS_POSITION", "RECYCLER_POSITION_ARRIVAL_TIME", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ReviewFragment;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "updateCheckInScreen", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ReviewFragment newInstance$default(Companion companion, ResortItem resortItem, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.newInstance(resortItem, str);
        }

        @JvmStatic
        @NotNull
        public final ReviewFragment newInstance(@Nullable ResortItem resortItem, @Nullable String updateCheckInScreen) {
            ReviewFragment reviewFragment = new ReviewFragment();
            Bundle bundle = new Bundle();
            if (updateCheckInScreen != null && updateCheckInScreen.length() != 0) {
                bundle.putString(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION, updateCheckInScreen);
            }
            if (resortItem != null) {
                bundle.putSerializable("resort_item_arg", resortItem);
                reviewFragment.setArguments(bundle);
            }
            return reviewFragment;
        }

        private Companion() {
        }
    }

    private final void focusViewForAccessibility(int viewId) {
        focusViewForAccessibility(this.recycler.findViewById(viewId));
    }

    @JvmStatic
    @NotNull
    public static final ReviewFragment newInstance(@Nullable ResortItem resortItem, @Nullable String str) {
        return INSTANCE.newInstance(resortItem, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAgreeButtonPressed() {
        getPresenter().onAgreeButtonPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocusOnCardView$lambda$0(ReviewFragment reviewFragment) {
        reviewFragment.recycler.scrollToPosition(3);
        reviewFragment.getPresenter().requestFocusOnCardView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocusOnPinView$lambda$0(ReviewFragment reviewFragment) {
        reviewFragment.recycler.scrollToPosition(4);
        reviewFragment.getPresenter().requestFocusOnPinView();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public boolean agreeButtonIsEnabled() {
        return this.btnCta.isEnabled();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void checkUpdateSection() {
        Bundle arguments;
        Bundle arguments2;
        if (getArguments() == null || (arguments = getArguments()) == null || arguments.isEmpty() || (arguments2 = getArguments()) == null || !arguments2.containsKey(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION)) {
            return;
        }
        ReviewPresenter presenter = getPresenter();
        Bundle arguments3 = getArguments();
        presenter.onUpdateSection(arguments3 != null ? arguments3.getString(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION) : null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void clearUpdateSection() {
        Bundle arguments;
        Bundle arguments2;
        Bundle arguments3;
        if (getArguments() == null || (arguments = getArguments()) == null || arguments.isEmpty() || (arguments2 = getArguments()) == null || !arguments2.containsKey(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION) || (arguments3 = getArguments()) == null) {
            return;
        }
        arguments3.remove(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    @Nullable
    public PaymentFragment getPaymentFragment(@Nullable PaymentSessionResponse paymentSessionResponse) {
        PaymentListener paymentListener = this.paymentListener;
        if (paymentListener != null) {
            return paymentListener.getPaymentFragment(paymentSessionResponse);
        }
        return null;
    }

    @NotNull
    public final ReviewPresenter getPresenter() {
        ReviewPresenter reviewPresenter = this.presenter;
        if (reviewPresenter != null) {
            return reviewPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void hideContent() {
        this.recycler.setVisibility(8);
        this.btnCta.setVisibility(8);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void hideForm() {
        super.hideForm();
    }

    public final void loadData() {
        getPresenter().setPaymentFragmentNull();
        getPresenter().loadData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToAddressEditScreen() {
        this.accessibilityAction = 1;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToEditArrivalTime() {
        this.accessibilityAction = 5;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToEditMagicBandsScreen() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToEditNotificationsScreen() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToEditPetPolicyScreen() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToEditServiceYourWay() {
        this.accessibilityAction = 4;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToFinderDetailWithFacility(@NotNull gp.x facility) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        this.navigationHandler.navigateToFacility(facility);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToPinsScreen() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToRoomLocationRequestScreen() {
        this.accessibilityAction = 2;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void navigateToTermsConditionsScreen() {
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
        getPresenter().trackReviewBackButton();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
        getPresenter().setListenerId(getStickyListenerId());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentCheckinBinding fragmentCheckinBinding = this.checkinBinding;
        Button button = fragmentCheckinBinding.btnCta;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onAgreeButtonPressed();
            }
        });
        this.btnCta = button;
        RecyclerView recyclerView = fragmentCheckinBinding.recyclerCheckIn;
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new DividerItemDecoration(container != null ? container.getContext() : null, R.drawable.divider, recyclerView.getResources().getDimensionPixelSize(R.dimen.margin_normal)));
        recyclerView.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.ReviewFragment$onCreateView$1$2$1
            public void onScrolled(RecyclerView recyclerView2, int dx2, int dy2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                RecyclerView.h adapter = recyclerView2.getAdapter();
                if (iFindLastCompletelyVisibleItemPosition == (adapter != null ? adapter.getItemCount() - 1 : -1)) {
                    this.getPresenter().bottomScreenReached();
                }
            }
        });
        this.recycler = recyclerView;
        ConstraintLayout root = this.checkinBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView((OlciView) null);
    }

    public final void onDismiss() {
        getPresenter().trackReviewDismissButton();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i = this.accessibilityAction;
        if (i == 1) {
            focusViewForAccessibility(R.id.btn_edit_address);
        } else if (i == 2) {
            focusViewForAccessibility(R.id.btn_edit_room_location);
        } else if (i == 3) {
            focusViewForAccessibility(R.id.add_cc_header_text);
        } else if (i == 4) {
            focusViewForAccessibility(R.id.btn_edit_service_your_way);
        } else if (i == 5) {
            this.recycler.scrollToPosition(2);
            focusViewForAccessibility(R.id.txt_arrival_time_section_title);
        }
        this.recycler.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onPause() {
        super.onPause();
        ReviewPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.unregister(stickyEventBus);
        getPresenter().stopNetworkMonitoring();
        saveRecyclerViewState(ResortCheckInActivity.REVIEW_LIST_STATE_KEY);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        Window window;
        super.onResume();
        androidx.fragment.app.r activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        ReviewPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.register(stickyEventBus);
        getPresenter().loadData();
        getPresenter().trackState();
        getPresenter().startNetworkMonitoring();
        setRecyclerViewState(getRecyclerViewSavedState(ResortCheckInActivity.REVIEW_LIST_STATE_KEY));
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
        ReviewPresenter presenter = getPresenter();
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

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void openWebPage(@NotNull Uri privacyUri) {
        Intrinsics.checkNotNullParameter(privacyUri, "privacyUri");
        OlciOpenWebLinkListener olciOpenWebLinkListener = this.olciOpenWebLinkListener;
        if (olciOpenWebLinkListener != null) {
            olciOpenWebLinkListener.openWebPage(privacyUri);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void requestFocusOnCardView() {
        this.recycler.getHandler().postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.f0
            @Override // java.lang.Runnable
            public final void run() {
                ReviewFragment.requestFocusOnCardView$lambda$0(this.a);
            }
        }, 1000L);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void requestFocusOnPinView() {
        this.recycler.getHandler().postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.e0
            @Override // java.lang.Runnable
            public final void run() {
                ReviewFragment.requestFocusOnPinView$lambda$0(this.a);
            }
        }, 1000L);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    @NotNull
    public FragmentManager retrieveFragmentManager() {
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    public final void retrieveSessionDetails() {
        getPresenter().retrievePaymentSessionDetails();
    }

    public final void setPresenter(@NotNull ReviewPresenter reviewPresenter) {
        Intrinsics.checkNotNullParameter(reviewPresenter, "<set-?>");
        this.presenter = reviewPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void showContent() {
        this.recycler.setVisibility(0);
        this.btnCta.setVisibility(0);
        this.recycler.setAccessibilityTraversalBefore(R.id.btn_cta);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showErrorBanner(@Nullable String message) {
        new Banner.b(message, ReviewFragment.class.getSimpleName(), getActivity()).g().w(Banner.a.ERROR).x(Banner.c.TRANSACTIONAL).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView
    public void showFatalErrorBanner(@NotNull String title, @NotNull String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
        new Banner.b(message, ReviewFragment.class.getSimpleName(), getActivity()).g().C(title).w(Banner.a.ERROR).x(Banner.c.TRANSACTIONAL).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView
    public void showForm() {
        super.showForm();
    }

    public final void trackOnCardsProcessedError(@Nullable String message) {
        getPresenter().trackOnCardsProcessedError(message);
    }

    public final void updateCreditCardNorgi() {
        getPresenter().updateCreditCardNorgi();
    }

    public final void validateCreditCard() {
        getPresenter().validateCreditCard();
    }
}
