package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.apcommerce.databinding.FragmentReservationTransferScreenBinding;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.activities.APUpgradesActivity;
import com.disney.wdpro.apcommerce.ui.managers.GlobalResourceManager;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0012\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006&"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment;", "Lcom/disney/wdpro/apcommerce/ui/fragments/APCommerceBaseFragment;", "<init>", "()V", "globalResourceManager", "Lcom/disney/wdpro/apcommerce/ui/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/apcommerce/ui/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/apcommerce/ui/managers/GlobalResourceManager;)V", "navigationListener", "Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment$ReservationTransferScreenNavigationListener;", "_binding", "Lcom/disney/wdpro/apcommerce/databinding/FragmentReservationTransferScreenBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/apcommerce/databinding/FragmentReservationTransferScreenBinding;", "helpNumberClickableSpan", "com/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment$helpNumberClickableSpan$1", "Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment$helpNumberClickableSpan$1;", "getAnalyticsPageName", "", "onAttach", "", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "ReservationTransferScreenNavigationListener", "Companion", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ReservationTransferScreenFragment extends APCommerceBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String NUMBER_KEY = "[number]";

    @Nullable
    private FragmentReservationTransferScreenBinding _binding;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @NotNull
    private final ReservationTransferScreenFragment$helpNumberClickableSpan$1 helpNumberClickableSpan = new ClickableSpan() { // from class: com.disney.wdpro.apcommerce.ui.fragments.ReservationTransferScreenFragment$helpNumberClickableSpan$1
        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            String helpPhoneNumberLink = this.this$0.getGlobalResourceManager().getReservationScreen().getHelpPhoneNumberLink();
            Intrinsics.checkNotNullExpressionValue(helpPhoneNumberLink, "getHelpPhoneNumberLink(...)");
            this.this$0.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(helpPhoneNumberLink)));
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setFakeBoldText(true);
            textPaint.setColor(androidx.core.content.a.getColor(this.this$0.requireContext(), R.color.hyperion_blue_700));
        }
    };

    @Nullable
    private ReservationTransferScreenNavigationListener navigationListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment$Companion;", "", "<init>", "()V", "NUMBER_KEY", "", "newInstance", "Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment;", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ReservationTransferScreenFragment newInstance() {
            return new ReservationTransferScreenFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/apcommerce/ui/fragments/ReservationTransferScreenFragment$ReservationTransferScreenNavigationListener;", "", "onTapContinue", "", "ap-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface ReservationTransferScreenNavigationListener {
        void onTapContinue();
    }

    private final FragmentReservationTransferScreenBinding getBinding() {
        FragmentReservationTransferScreenBinding fragmentReservationTransferScreenBinding = this._binding;
        Intrinsics.checkNotNull(fragmentReservationTransferScreenBinding);
        return fragmentReservationTransferScreenBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$0$0(ReservationTransferScreenFragment reservationTransferScreenFragment, View view) {
        ReservationTransferScreenNavigationListener reservationTransferScreenNavigationListener = reservationTransferScreenFragment.navigationListener;
        if (reservationTransferScreenNavigationListener != null) {
            reservationTransferScreenNavigationListener.onTapContinue();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final GlobalResourceManager getGlobalResourceManager() {
        GlobalResourceManager globalResourceManager = this.globalResourceManager;
        if (globalResourceManager != null) {
            return globalResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider");
        ((APCommerceUIComponentProvider) application).getAPCommerceComponent().inject(this);
        try {
            this.navigationListener = (ReservationTransferScreenNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement ReservationTransferScreenNavigationListener");
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentReservationTransferScreenBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        APUpgradesActivity activity = getActivity();
        APUpgradesActivity aPUpgradesActivity = activity instanceof APUpgradesActivity ? activity : null;
        String helpDeskNumber = getGlobalResourceManager().getReservationScreen().getHelpDeskNumber();
        String description = getGlobalResourceManager().getReservationScreen().getDescription();
        Intrinsics.checkNotNull(description);
        Intrinsics.checkNotNull(helpDeskNumber);
        SpannableString spannableString = new SpannableString(StringsKt.replace$default(description, NUMBER_KEY, helpDeskNumber, false, 4, (Object) null));
        int iIndexOf$default = StringsKt.indexOf$default(spannableString, helpDeskNumber, 0, false, 6, (Object) null);
        spannableString.setSpan(this.helpNumberClickableSpan, iIndexOf$default, helpDeskNumber.length() + iIndexOf$default, 34);
        if (aPUpgradesActivity != null) {
            aPUpgradesActivity.showHeaderTitle();
            aPUpgradesActivity.setScreenTitleContentDescription(getGlobalResourceManager().getReservationScreen().getNavigationTitle());
        }
        FragmentReservationTransferScreenBinding binding = getBinding();
        binding.reservationDescription.setText(spannableString);
        binding.reservationDescription.setMovementMethod(LinkMovementMethod.getInstance());
        Button button = binding.reservationContainerContinueButton;
        button.setText(getGlobalResourceManager().getReservationScreen().getButton());
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ReservationTransferScreenFragment.onViewCreated$lambda$3$0$0(this.a, view2);
            }
        });
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }
}
