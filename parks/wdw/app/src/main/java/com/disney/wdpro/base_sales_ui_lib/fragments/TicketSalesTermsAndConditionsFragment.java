package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.TicketSalesConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilder;
import com.disney.wdpro.base_sales_ui_lib.utils.SafeLinkMovementMethod;
import com.disney.wdpro.base_sales_ui_lib.utils.StringDisplayFormatter;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.google.common.collect.y0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes34.dex */
public class TicketSalesTermsAndConditionsFragment extends SalesBaseFragment {
    private static final String EXTRA_BUTTON = "extra_button";
    private static final String EXTRA_TERMS_ACCEPTED = "extra_terms_accepted";
    private static final String TERMS_AND_CONDITIONS_POLICIES_ARGS = "terms_and_conditions_args";
    private boolean hasReachedBottom;
    private MessageController messageController;
    private ScrollView scrollView;
    private OnTermsAndConditionsAcceptedCallback termsAndConditionsAcceptedCallback;
    private y0<Policy> termsAndConditionsPolicies;
    private WebStoreId webStoreId;
    private boolean shouldButtonBeVisible = false;
    private boolean hasTermsAndConditionsBeenAccepted = false;

    public interface OnTermsAndConditionsAcceptedCallback {
        void onTermsAndConditionsAccepted(boolean z);
    }

    private void displayTermsAndConditions(TextView textView, FrameLayout frameLayout) {
        boolean z = getArguments().getBoolean(EXTRA_BUTTON, false);
        final boolean z2 = getArguments().getBoolean(EXTRA_TERMS_ACCEPTED, false);
        if (z) {
            frameLayout.setVisibility(0);
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (z2 || TicketSalesTermsAndConditionsFragment.this.hasReachedBottom) {
                        if (TicketSalesTermsAndConditionsFragment.this.termsAndConditionsAcceptedCallback != null) {
                            TicketSalesTermsAndConditionsFragment.this.termsAndConditionsAcceptedCallback.onTermsAndConditionsAccepted(true);
                            TicketSalesTermsAndConditionsFragment.this.getActivity().getSupportFragmentManager().i1();
                            return;
                        }
                        return;
                    }
                    MessageController.MessageControllerUtil.dismissMessageController(TicketSalesTermsAndConditionsFragment.this.messageController);
                    MessageControllerBuilder messageControllerBuilder = TicketSalesTermsAndConditionsFragment.this.getMessageControllerBuilder();
                    messageControllerBuilder.setTitle(TicketSalesTermsAndConditionsFragment.this.getString(R.string.ticket_sales_tc_read_full_header)).setMessage(TicketSalesTermsAndConditionsFragment.this.getString(R.string.ticket_sales_tc_read_full_message)).setCancelable(false).setPositiveButtonName(TicketSalesTermsAndConditionsFragment.this.getString(R.string.common_ok));
                    TicketSalesTermsAndConditionsFragment.this.messageController = messageControllerBuilder.build();
                    TicketSalesTermsAndConditionsFragment.this.messageController.show();
                }
            });
        }
        CharSequence policies = parsePolicies(this.termsAndConditionsPolicies);
        textView.setText(policies);
        textView.setContentDescription(StringDisplayFormatter.buildTermsAndConditionsPolicyStringContentDescription(policies));
        textView.setMovementMethod(SafeLinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateHasReachedBottomOfScreen() {
        ScrollView scrollView = this.scrollView;
        this.hasReachedBottom = scrollView.getChildAt(scrollView.getChildCount() - 1).getBottom() - (this.scrollView.getHeight() + this.scrollView.getScrollY()) <= 0;
    }

    protected static Bundle getArguments(y0<Policy> y0Var, boolean z, boolean z2, WebStoreId webStoreId) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(TERMS_AND_CONDITIONS_POLICIES_ARGS, y0Var);
        bundle.putBoolean(EXTRA_BUTTON, z);
        bundle.putBoolean(EXTRA_TERMS_ACCEPTED, z2);
        bundle.putSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID, webStoreId);
        return bundle;
    }

    public static TicketSalesTermsAndConditionsFragment newInstance(y0<Policy> y0Var, boolean z, boolean z2, WebStoreId webStoreId) {
        TicketSalesTermsAndConditionsFragment ticketSalesTermsAndConditionsFragment = new TicketSalesTermsAndConditionsFragment();
        ticketSalesTermsAndConditionsFragment.setArguments(getArguments(y0Var, z, z2, webStoreId));
        return ticketSalesTermsAndConditionsFragment;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public String getAnalyticsPageName() {
        return TicketSalesAnalyticsConstants.TICKET_SALES_STATE_TERMS_CONDITIONS;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected CharSequence getTitle() {
        return getText(R.string.ticket_sales_terms_and_conditions_title);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.termsAndConditionsAcceptedCallback = getTargetFragment();
        this.ticketSalesAnalyticsHelper.initHelper(this.webStoreId);
        this.ticketSalesAnalyticsHelper.trackStateWithSTEM(getAnalyticsPageName(), getClass().getSimpleName(), this.ticketSalesAnalyticsHelper.getDefaultContext());
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.termsAndConditionsPolicies = (y0) bundle.getSerializable(TERMS_AND_CONDITIONS_POLICIES_ARGS);
            this.shouldButtonBeVisible = bundle.getBoolean(EXTRA_BUTTON, false);
            this.hasTermsAndConditionsBeenAccepted = bundle.getBoolean(EXTRA_TERMS_ACCEPTED, false);
        } else if (arguments != null) {
            this.termsAndConditionsPolicies = (y0) arguments.getSerializable(TERMS_AND_CONDITIONS_POLICIES_ARGS);
            this.shouldButtonBeVisible = arguments.getBoolean(EXTRA_BUTTON, false);
            this.hasTermsAndConditionsBeenAccepted = arguments.getBoolean(EXTRA_TERMS_ACCEPTED, false);
        }
        if (this.termsAndConditionsPolicies == null) {
            throw new IllegalArgumentException("TicketSalesTermsAndConditionsFragment launched without arguments. Please use TicketSalesTermsAndConditionsFragment.newInstance() method.");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.webStoreId = getArguments().getSerializable(TicketSalesConstants.KEY_ARG_WEB_STORE_ID);
        View viewInflate = layoutInflater.inflate(R.layout.ticket_sales_fragment_terms_and_conditions, viewGroup, false);
        displayTermsAndConditions((TextView) viewInflate.findViewById(R.id.terms_and_conditions_ticket_sales), (FrameLayout) viewInflate.findViewById(R.id.terms_and_conditions_check_box_internal));
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(R.id.terms_and_conditions_ticket_sales_Scroll_View);
        this.scrollView = scrollView;
        scrollView.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesTermsAndConditionsFragment.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                TicketSalesTermsAndConditionsFragment.this.evaluateHasReachedBottomOfScreen();
            }
        });
        return viewInflate;
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onPause() {
        super.onPause();
        MessageController.MessageControllerUtil.dismissMessageController(this.messageController);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(TERMS_AND_CONDITIONS_POLICIES_ARGS, this.termsAndConditionsPolicies);
        bundle.putBoolean(EXTRA_BUTTON, this.shouldButtonBeVisible);
        bundle.putBoolean(EXTRA_TERMS_ACCEPTED, this.hasTermsAndConditionsBeenAccepted);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment
    protected void onVisible() {
        evaluateHasReachedBottomOfScreen();
    }

    protected CharSequence parsePolicies(List<Policy> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<Policy> it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next().getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.GUEST_POLICY_DESCRIPTION);
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
            }
        }
        return StringDisplayFormatter.parseHtmlString(sb.toString());
    }
}
