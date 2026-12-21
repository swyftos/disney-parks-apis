package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderMetricsAnalytics;
import com.disney.cruise.disneycruise.manager.FinderDetailsGeneralInfoDataProvider;
import com.disney.cruise.disneycruise.model.FinderDetailsInfo;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.utils.AccessibilityHelper;
import com.disney.cruise.disneycruise.views.ImageTitleBoxView;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsFragment extends RefreshableFragment {
    private static final String TAG = "FinderDetailsFragment";
    private String eventDescription;
    private FinderAnalytics finderAnalytics;
    private FinderListItemInfo finderListItemInfo;
    private FinderMetricsAnalytics finderMetricsAnalytics;
    private boolean headerVisible;
    private ImageTitleBoxView imageTitleBoxView;
    private LinearLayout layoutContainer;
    private FinderDetailListener listener;
    private ContentLoadingDialog loaderDialog;
    private String presentation;
    private FinderDetailsGeneralInfoDataProvider provider;
    private String source;

    public interface FinderDetailListener {
        void upNavigateClearStack();
    }

    protected void trackState() {
    }

    public static FinderDetailsFragment newInstance(Bundle bundle) {
        FinderDetailsFragment finderDetailsFragment = new FinderDetailsFragment();
        finderDetailsFragment.setArguments(bundle);
        return finderDetailsFragment;
    }

    public static FinderDetailsFragment newInstance(String id, String venueId, String date) {
        FinderDetailsFragment finderDetailsFragment = new FinderDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(id, venueId, date, "", ""));
        finderDetailsFragment.setArguments(bundle);
        return finderDetailsFragment;
    }

    public static NavigationEntry getNavigationEntry(String id, String venueId, String date) {
        return new FragmentNavigationEntry.Builder(newInstance(id, venueId, date)).withContainerId(R.id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        this.finderAnalytics = new FinderAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderMetricsAnalytics = new FinderMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.finderListItemInfo = (FinderListItemInfo) getArguments().getSerializable("finderListItemInfo");
        this.headerVisible = getArguments().getBoolean("headerVisible", false);
        this.provider = new FinderDetailsGeneralInfoDataProvider(this.finderListItemInfo.getActivityId(), this.finderListItemInfo.getVenueId());
        this.presentation = getArguments().getString("presentation", "stepToRight");
        this.source = getArguments().getString("source", "");
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.finder_detail_view, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        this.imageTitleBoxView = (ImageTitleBoxView) view.findViewById(R$id.image_title_box);
        this.layoutContainer = (LinearLayout) view.findViewById(R$id.layout_container);
        view.findViewById(R$id.detail_activity_title).setVisibility(this.headerVisible ? 0 : 8);
        this.imageTitleBoxView.setUpNavigationButtonAsCloseButton("stack".equals(this.presentation) ? 0 : 8);
        this.imageTitleBoxView.setUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        this.loaderDialog = contentLoadingDialog;
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.CENTER);
        this.loaderDialog.setMessage(R$string.loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        this.listener.upNavigateClearStack();
    }

    public void onStart() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStart();
        AppBarLayout.LayoutParams layoutParams = this.layoutContainer.getLayoutParams();
        if (AccessibilityHelper.isAccessibilityEnabled()) {
            layoutParams.setScrollFlags(0);
        } else {
            layoutParams.setScrollFlags(9);
        }
        fetchData();
    }

    public void onStop() {
        this.provider.cancel();
        super/*com.go.disney.disneycruise.app.DclFragment*/.onStop();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment
    protected void onDataRefresh() {
        this.loaderDialog.show();
        fetchData();
    }

    private void fetchData() {
        this.provider.executeTransaction(new DatabaseCallback<FinderDetailsInfo>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsFragment.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(FinderDetailsInfo data) {
                FinderDetailsFragment.this.eventDescription = data.getDescription();
                if (data.hasSchedules()) {
                    if (FinderDetailsFragment.this.getArguments() != null && FinderDetailsFragment.this.getArguments().getBoolean("is_deep_link_flag")) {
                        FinderDetailsFragment.this.setVenueInfo(data);
                    }
                    FinderDetailsFragment finderDetailsFragment = FinderDetailsFragment.this;
                    finderDetailsFragment.showFragment(FinderDetailsTabsFragment.newInstance(finderDetailsFragment.finderListItemInfo, FinderDetailsFragment.this.source));
                } else {
                    if (TextUtils.isEmpty(FinderDetailsFragment.this.finderListItemInfo.getActivityId())) {
                        FinderDetailsFragment.this.finderListItemInfo.setActivityName(data.getTitle());
                        if (FinderDetailsFragment.this.getArguments() != null && "qrcode".equals(FinderDetailsFragment.this.getArguments().getString("source"))) {
                            FinderDetailsFragment.this.setVenueInfo(data);
                        }
                    } else if (TextUtils.isEmpty(FinderDetailsFragment.this.finderListItemInfo.getVenueId())) {
                        FinderDetailsFragment.this.setVenueInfo(data);
                    }
                    FinderDetailsFragment.this.finderAnalytics.trackFinderDetailsState(FinderDetailsFragment.this.finderListItemInfo);
                    FinderDetailsFragment.this.finderMetricsAnalytics.trackFinderDetailsState(FinderDetailsFragment.TAG, FinderDetailsFragment.this.finderListItemInfo);
                    FinderDetailsFragment finderDetailsFragment2 = FinderDetailsFragment.this;
                    finderDetailsFragment2.showFragment(FinderDetailsOverviewFragment.newInstance(finderDetailsFragment2.finderListItemInfo, FinderDetailsFragment.this.eventDescription, FinderDetailsFragment.this.getArguments().getString("source")));
                }
                FinderDetailsFragment.this.updateUI(data);
                FinderDetailsFragment.this.loaderDialog.dismiss();
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                FinderDetailsFragment.this.loaderDialog.dismiss();
                FinderDetailsFragment finderDetailsFragment = FinderDetailsFragment.this;
                finderDetailsFragment.showFragment(FinderDetailsOverviewFragment.newInstance(finderDetailsFragment.finderListItemInfo, FinderDetailsFragment.this.eventDescription, FinderDetailsFragment.this.getArguments().getString("source")));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVenueInfo(FinderDetailsInfo data) {
        this.finderListItemInfo.setVenueName(data.getTitle());
        this.finderListItemInfo.setVenueArea(data.getVenueArea());
    }

    protected void showFragment(Fragment fragment) {
        if (getChildFragmentManager().findFragmentByTag(fragment.getClass().getName()) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R$id.finder_details_container, fragment, fragment.getClass().getName());
            fragmentTransactionBeginTransaction.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI(FinderDetailsInfo finderDetailsInfo) {
        this.imageTitleBoxView.setImageUrl(finderDetailsInfo.getImageUrl());
        this.imageTitleBoxView.setIconCode(getString(R$string.finder_details_activity_icon, new Object[]{Integer.decode(finderDetailsInfo.getIconCode())}));
        this.imageTitleBoxView.setTitle(finderDetailsInfo.getTitle());
        this.imageTitleBoxView.setLocation(finderDetailsInfo.getVenueArea());
        focusOnViewForAccessibility(this.imageTitleBoxView, 550L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        try {
            this.listener = (FinderDetailListener) context;
        } catch (ClassCastException unused) {
        }
    }

    public void setTitleSectionVisibility(Boolean visibility) {
        this.imageTitleBoxView.setTitleSectionVisibility(visibility.booleanValue());
    }

    public void onNetworkConnectivityLost() {
        if (AppStateManager.getInstance().calculateState().equals(AppVoyageState.IN_VOYAGE)) {
            super/*com.go.disney.disneycruise.app.DclFragment*/.onNetworkConnectivityLost();
        }
    }
}
