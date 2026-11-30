package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.ImportantDetailsAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.ImportantDetailsAdapter;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.model.StrictCheckboxItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.util.ImportantDetailsUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class StrictTermsAndConditionsFragment extends CommerceFragment implements ImportantDetailsAdapter.ImportantDetailsListener {
    private static final String ACCEPTED = "ACCEPTED";
    private static final String HEADER = "HEADER";
    private static final String STRICT_TERMS_AND_CONDITIONS_ITEMS = "STRICT_TERMS_AND_CONDITIONS_ITEMS";
    private static final String TAG = "StrictTermsAndConditionsFragment";
    private TextView acceptTermsButtonText;
    private AnalyticsConfiguration analyticsConfiguration;
    private ImportantDetailsAnalyticsManager analyticsManager;

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    protected CheckoutResourceManager checkoutResourceManager;

    @Inject
    protected com.disney.wdpro.commons.j commonsEnvironment;
    private ErrorBannerFragment errorBannerFragment;
    private boolean hasAcceptedTerms;
    private String header;
    private List<ImportantDetails> importantDetailsItems;
    private StrictTermsAndConditionsListener listener;

    @Inject
    protected RemoteConfiguration remoteConfiguration;
    private String strictButtonText;
    private String strictButtonWarning;
    private boolean strictCheckboxChecked;
    private String strictCheckboxText;

    public interface StrictTermsAndConditionsListener {
        void termsAndConditionsAccepted(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canContinue(RecyclerView recyclerView) {
        if (this.hasAcceptedTerms) {
            return true;
        }
        if (com.google.common.base.y.b(this.strictCheckboxText) && isLastItemDisplaying(recyclerView)) {
            return true;
        }
        return !com.google.common.base.y.b(this.strictCheckboxText) && this.strictCheckboxChecked;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disableCta() {
        this.acceptTermsButtonText.setBackgroundColor(getResources().getColor(R.color.green_inactive));
        com.disney.wdpro.support.util.b.g(this.acceptTermsButtonText, this.strictButtonText + " " + this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.BUTTON_DISABLED_ACCESSIBILITY));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableCta() {
        this.acceptTermsButtonText.setBackgroundColor(getResources().getColor(R.color.green));
        com.disney.wdpro.support.util.b.g(this.acceptTermsButtonText, this.strictButtonText);
    }

    private boolean isLastItemDisplaying(RecyclerView recyclerView) {
        int iFindLastCompletelyVisibleItemPosition;
        return (recyclerView.getAdapter().getItemCount() == 0 || (iFindLastCompletelyVisibleItemPosition = recyclerView.getLayoutManager().findLastCompletelyVisibleItemPosition()) == -1 || iFindLastCompletelyVisibleItemPosition != recyclerView.getAdapter().getItemCount() - 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(RecyclerView recyclerView, View view) {
        if (!canContinue(recyclerView)) {
            showErrorBanner();
        } else {
            this.listener.termsAndConditionsAccepted(true);
            getFragmentManager().h1();
        }
    }

    public static StrictTermsAndConditionsFragment newInstance(String str, List<ImportantDetails> list, boolean z, CheckoutConfig checkoutConfig) {
        StrictTermsAndConditionsFragment strictTermsAndConditionsFragment = new StrictTermsAndConditionsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(HEADER, str);
        ArrayList<? extends Parcelable> arrayListI = n1.i();
        arrayListI.addAll(list);
        bundle.putParcelableArrayList(STRICT_TERMS_AND_CONDITIONS_ITEMS, arrayListI);
        bundle.putBoolean(ACCEPTED, z);
        bundle.putSerializable(CheckoutActivity.CHECKOUT_CONFIG, checkoutConfig);
        strictTermsAndConditionsFragment.setArguments(bundle);
        return strictTermsAndConditionsFragment;
    }

    private void setDataToAdapter(ImportantDetailsAdapter importantDetailsAdapter) {
        List<ImportantDetails> list = this.importantDetailsItems;
        if (list != null) {
            Iterator<ImportantDetails> it = list.iterator();
            while (it.hasNext()) {
                importantDetailsAdapter.setImportantDetailsItem(ImportantDetailsUtils.buildImportantDetailItem(it.next(), this.commonsEnvironment.getWebBaseUrl()));
                importantDetailsAdapter.addDividingLine();
            }
        }
        if (com.google.common.base.y.b(this.strictCheckboxText) || this.hasAcceptedTerms) {
            return;
        }
        importantDetailsAdapter.addCheckbox(new StrictCheckboxItem(this.strictCheckboxText));
    }

    private void showErrorBanner() {
        String str = this.strictButtonWarning;
        String str2 = TAG;
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.i(str, str2, getActivity()).g().f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), str2);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return this.analyticsConfiguration.getLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.header;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setScreenTitle();
        this.analyticsManager.trackState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.listener = (StrictTermsAndConditionsListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + "must implement StrictTermsAndConditionsListener");
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.ImportantDetailsAdapter.ImportantDetailsListener
    public void onCheckboxClicked(boolean z) {
        this.strictCheckboxChecked = z;
        if (z) {
            enableCta();
        } else {
            disableCta();
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.header = arguments.getString(HEADER);
            ArrayList arrayListI = n1.i();
            this.importantDetailsItems = arrayListI;
            arrayListI.addAll(arguments.getParcelableArrayList(STRICT_TERMS_AND_CONDITIONS_ITEMS));
            this.hasAcceptedTerms = arguments.getBoolean(ACCEPTED);
            CheckoutConfig checkoutConfig = (CheckoutConfig) arguments.getSerializable(CheckoutActivity.CHECKOUT_CONFIG);
            this.analyticsConfiguration = checkoutConfig.getAnalyticsConfiguration();
            this.analyticsManager = new ImportantDetailsAnalyticsManager(this.analyticsHelper, this.analyticsConfiguration.getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_IMPORTANT_DETAILS_STEM, TAG, this.crashHelper, this.analyticsConfiguration);
            this.strictCheckboxText = this.checkoutResourceManager.getString(checkoutConfig.getCheckoutBody(), CheckoutCouchbaseConstants.STRICT_TERMS_AND_CONDITIONS_CHECK_BOX);
            this.strictButtonText = this.checkoutResourceManager.getString(checkoutConfig.getCheckoutBody(), CheckoutCouchbaseConstants.STRICT_TERMS_AND_CONDITIONS_BUTTON);
            this.strictButtonWarning = this.checkoutResourceManager.getString(checkoutConfig.getCheckoutBody(), CheckoutCouchbaseConstants.STRICT_TERMS_AND_CONDITIONS_WARNING);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_strict_terms_and_conditions, viewGroup, false);
        final RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.important_details_recycler_view);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        ImportantDetailsAdapter importantDetailsAdapter = new ImportantDetailsAdapter(this);
        setDataToAdapter(importantDetailsAdapter);
        recyclerViewFindViewById.setAdapter(importantDetailsAdapter);
        TextView textView = (TextView) viewInflate.findViewById(R.id.terms_and_conditions_accept_terms_button_tv);
        this.acceptTermsButtonText = textView;
        textView.setText(this.strictButtonText);
        if (this.hasAcceptedTerms) {
            enableCta();
        } else {
            disableCta();
        }
        this.acceptTermsButtonText.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(recyclerViewFindViewById, view);
            }
        });
        recyclerViewFindViewById.addOnScrollListener(new RecyclerView.v() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.StrictTermsAndConditionsFragment.1
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (StrictTermsAndConditionsFragment.this.canContinue(recyclerView)) {
                    StrictTermsAndConditionsFragment.this.enableCta();
                } else {
                    StrictTermsAndConditionsFragment.this.disableCta();
                }
            }
        });
        return viewInflate;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.ImportantDetailsAdapter.ImportantDetailsListener
    public void onLinkClicked(String str) {
        if (URLUtil.isValidUrl(str) || StringUtils.isDeepLinkValid(str)) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
    }
}
