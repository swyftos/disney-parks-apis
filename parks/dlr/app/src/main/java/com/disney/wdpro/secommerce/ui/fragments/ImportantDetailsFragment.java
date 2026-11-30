package com.disney.wdpro.secommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.decorators.ImportantDetailsMarginDecorator;
import com.disney.wdpro.secommerce.R;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponentProvider;
import com.disney.wdpro.secommerce.mvp.presenters.ImportantDetailsPresenter;
import com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView;
import com.disney.wdpro.secommerce.ui.adapters.ImportantDetailsAdapter;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.model.ImportantDetailsItem;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.Loader;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class ImportantDetailsFragment extends SpecialEventCommerceBaseFragment implements ImportantDetailsView {
    private static final String SELECTED_DATE_ARG = "currentSelectedDate";
    private static final String TAG = "ImportantDetailsFragment";
    private ImportantDetailsAdapter adapter;

    @Inject
    protected CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private String currentSelectedDate;

    @Inject
    protected ImportantDetailsPresenter importantDetailsPresenter;
    private Loader loader;
    private RecyclerView recyclerView;

    public static ImportantDetailsFragment newInstance(String str) {
        ImportantDetailsFragment importantDetailsFragment = new ImportantDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(SELECTED_DATE_ARG, str);
        importantDetailsFragment.setArguments(bundle);
        return importantDetailsFragment;
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void addDividingLine() {
        this.adapter.addDividingLine();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void addImportantDetails(ImportantDetailsItem importantDetailsItem) {
        this.loader.setVisibility(8);
        this.adapter.displayImportantDetails(importantDetailsItem);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void clearViews() {
        this.adapter.clearItemsAndNotify();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void displayErrorLoader() {
        this.adapter.addErrorLoader(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.IMPORTANT_DETAILS_ERROR));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.secommerce.ui.fragments.SpecialEventCommerceBaseFragment
    public String getScreenContentDescription() {
        return this.cbCommerceSpecialEventsManager.getConfigString(CBSpecialEventsConstants.IMPORTANT_DETAILS_LABEL);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (getArguments() != null) {
            this.currentSelectedDate = getArguments().getString(SELECTED_DATE_ARG);
        }
        this.importantDetailsPresenter.attachView(this);
        this.importantDetailsPresenter.init(this.currentSelectedDate);
        this.importantDetailsPresenter.fetchData();
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() != null) {
            ((SpecialEventCommerceComponentProvider) getActivity().getApplication()).getSpecialEventCommerceComponent().inject(this);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_special_events_important_details, viewGroup, false);
        this.adapter = new ImportantDetailsAdapter();
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.important_details_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.adapter);
        RecyclerView recyclerView = this.recyclerView;
        Context context = viewInflate.getContext();
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.zero_dimen;
        recyclerView.addItemDecoration(new ImportantDetailsMarginDecorator(context, i, i, i2, i, i2));
        Loader loader = (Loader) viewInflate.findViewById(R.id.important_details_loader);
        this.loader = loader;
        loader.setMessage(this.cbCommerceSpecialEventsManager.getLoadingString(CBSpecialEventsConstants.LOADING_IMPORTANT_DETAILS));
        return viewInflate;
    }

    public void onPause() {
        super.onPause();
        this.importantDetailsPresenter.detachView();
    }

    public void onResume() {
        super.onResume();
        this.importantDetailsPresenter.attachView(this);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void removeErrorLoader() {
        this.adapter.removeErrorLoader();
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void setImportantDetailsScreenTitle(String str) {
        setScreenTitle(str);
    }

    @Override // com.disney.wdpro.secommerce.mvp.views.ImportantDetailsView
    public void showErrorBanner(Throwable th) {
        if (isErrorBannerDismissed()) {
            this.loader.setVisibility(8);
            super.showErrorBanner(TAG, th, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.secommerce.ui.fragments.ImportantDetailsFragment.1
                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerDismiss(String str) {
                }

                @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
                public void onErrorBannerRetry(String str) {
                    ImportantDetailsFragment.this.removeErrorLoader();
                    ImportantDetailsFragment.this.loader.setVisibility(0);
                    ImportantDetailsFragment.this.importantDetailsPresenter.fetchData();
                }
            });
        }
    }
}
