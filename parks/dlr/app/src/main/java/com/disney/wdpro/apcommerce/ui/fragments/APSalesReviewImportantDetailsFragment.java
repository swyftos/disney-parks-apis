package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ReviewImportantDetailsDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.ReviewImportantDetailsPolicyItem;
import com.disney.wdpro.support.util.e0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesReviewImportantDetailsFragment extends APCommerceBaseFragment implements View.OnClickListener {
    private CheckBox checkBox;
    private View checkboxContainer;
    private Button continueButton;
    private LinearLayout policiesContainer;
    private ReviewImportantDetailsDataAccessor reviewImportantDetailsDataAccessor;
    private ReviewImportantDetailsNavigationListener reviewImportantDetailsNavigationListener;

    public interface ReviewImportantDetailsNavigationListener {
        void onReviewImportantDetailsAccepted();
    }

    private void bindPolicies() {
        this.policiesContainer.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (ReviewImportantDetailsPolicyItem reviewImportantDetailsPolicyItem : this.reviewImportantDetailsDataAccessor.getReviewImportantDetailsPolicies()) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.item_review_important_details_policy, (ViewGroup) this.policiesContainer, false);
            ((TextView) viewInflate.findViewById(R.id.textview_description)).setText(e0.j(reviewImportantDetailsPolicyItem.getDescription()));
            this.policiesContainer.addView(viewInflate);
        }
    }

    private void loadData() {
        bindPolicies();
        boolean zHasReviewedImportantDetails = this.reviewImportantDetailsDataAccessor.hasReviewedImportantDetails();
        this.checkboxContainer.setVisibility(zHasReviewedImportantDetails ? 8 : 0);
        if (zHasReviewedImportantDetails) {
            this.continueButton.setEnabled(true);
            return;
        }
        this.reviewImportantDetailsDataAccessor.setReviewImportantDetailsAccepted(false);
        this.checkBox.setOnCheckedChangeListener(null);
        this.checkBox.setChecked(false);
        this.continueButton.setEnabled(false);
        this.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.APSalesReviewImportantDetailsFragment.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                APSalesReviewImportantDetailsFragment.this.reviewImportantDetailsDataAccessor.setReviewImportantDetailsAccepted(z);
                APSalesReviewImportantDetailsFragment.this.continueButton.setEnabled(z);
            }
        });
    }

    public static APSalesReviewImportantDetailsFragment newInstance() {
        return new APSalesReviewImportantDetailsFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageDetailName() {
        return null;
    }

    public String getHeaderTitle() {
        return this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.REVIEW_IMPORTANT_DETAILS_TITLE);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitle();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getHeaderTitle());
        }
        if (this.reviewImportantDetailsDataAccessor == null) {
            try {
                this.reviewImportantDetailsDataAccessor = (ReviewImportantDetailsDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
            } catch (ClassCastException e) {
                e.getMessage();
                throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
            }
        }
        loadData();
        getActivity().announceScreenName(getScreenContentDescription());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.reviewImportantDetailsNavigationListener = (ReviewImportantDetailsNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement ReviewImportantDetailsNavigationListener");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.reviewImportantDetailsDataAccessor.setImportantDetailsReviewed(true);
        this.reviewImportantDetailsNavigationListener.onReviewImportantDetailsAccepted();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_sales_review_important_details, viewGroup, false);
        this.policiesContainer = (LinearLayout) viewInflate.findViewById(R.id.review_important_details_policies_container);
        this.checkboxContainer = viewInflate.findViewById(R.id.review_important_details_checkbox_container);
        this.checkBox = (CheckBox) viewInflate.findViewById(R.id.checkbox_review_important_details);
        Button button = (Button) viewInflate.findViewById(R.id.review_important_details_continue_btn);
        this.continueButton = button;
        button.setOnClickListener(this);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textview_review_important_details_description);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.textview_review_important_details);
        textView.setText(this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.REVIEW_IMPORTANT_DETAILS_DESCRIPTION));
        textView2.setText(this.passesResourceManager.getSalesPassDetails(PassesResourceConstants.SalesPassDetailsConstants.REVIEW_IMPORTANT_DETAILS_CHECKBOX));
        this.continueButton.setText(this.passesResourceManager.getSalesPassDetails("continueButton"));
        return viewInflate;
    }
}
