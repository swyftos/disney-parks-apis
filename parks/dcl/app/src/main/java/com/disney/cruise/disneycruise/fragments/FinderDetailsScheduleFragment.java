package com.disney.cruise.disneycruise.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.UserDataSession;
import com.disney.cruise.disneycruise.adapters.FinderDetailsScheduleAdapter;
import com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate;
import com.disney.cruise.disneycruise.analytics.FinderDetailAnalytics;
import com.disney.cruise.disneycruise.analytics.FinderDetailMetricsAnalytics;
import com.disney.cruise.disneycruise.manager.FavoritingHandler;
import com.disney.cruise.disneycruise.manager.FavoritingSyncedHandler;
import com.disney.cruise.disneycruise.manager.FinderDetailsScheduleDataProvider;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.manager.UnfavoritingHandler;
import com.disney.cruise.disneycruise.model.FinderListItemInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.util.FavoritesUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeadersLinearLayoutManager;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class FinderDetailsScheduleFragment extends RefreshableFragment {
    private static final String TAG = "FinderDetailsScheduleFragment";
    private FinderDetailsScheduleAdapter adapter;
    private AuthenticationStatusViewModel authenticationStatusViewModel;

    @Inject
    AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory;
    private CompoundButton checkBox;
    public FavoritesRepository favoritesRepository;
    private FavoritingHandler favoritingHandler;
    private FinderDetailAnalytics finderDetailAnalytics;
    private FinderDetailMetricsAnalytics finderDetailMetricsAnalytics;
    private int focusPosition;

    @Inject
    GuestData guestData;
    private LinearLayoutManager layoutManager;
    private FinderDetailsScheduleDataProvider provider;
    private RecyclerView recyclerView;
    private ScheduleElement scheduleElementToFavorite;
    private ScheduleElement selectedScheduleElement;
    private ShipNetworkViewModel shipNetworkViewModel;
    private UnfavoritingHandler unfavoriteHandler;

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
    }

    public static FinderDetailsScheduleFragment newInstance(FinderListItemInfo finderListItemInfo) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", finderListItemInfo);
        FinderDetailsScheduleFragment finderDetailsScheduleFragment = new FinderDetailsScheduleFragment();
        finderDetailsScheduleFragment.setArguments(bundle);
        return finderDetailsScheduleFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclApplication) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        ((DclApplication) getActivity().getApplication()).getDclOnBoardAuthenticationComponent().inject(this);
        this.finderDetailAnalytics = new FinderDetailAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.finderDetailMetricsAnalytics = new FinderDetailMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        AuthenticationStatusViewModel authenticationStatusViewModel = (AuthenticationStatusViewModel) ViewModelProviders.of(this, this.authenticationStatusViewModelFactory).get(AuthenticationStatusViewModel.class);
        this.authenticationStatusViewModel = authenticationStatusViewModel;
        authenticationStatusViewModel.getGuestStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.onGuestStateChanged((AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        });
        final FinderListItemInfo finderListItemInfo = (FinderListItemInfo) getArguments().getSerializable("finderListItemInfo");
        FinderDetailsScheduleAdapter finderDetailsScheduleAdapter = new FinderDetailsScheduleAdapter(this.guestData.isDeactivated());
        this.adapter = finderDetailsScheduleAdapter;
        finderDetailsScheduleAdapter.setOnFavoriteCheckedChangeListener(new ScheduleElementDelegate.OnFavoriteCheckedChangeListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment$$ExternalSyntheticLambda1
            @Override // com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate.OnFavoriteCheckedChangeListener
            public final void onFavoriteCheckedChange(CompoundButton compoundButton, ScheduleElement scheduleElement) {
                this.f$0.lambda$onCreate$0(compoundButton, scheduleElement);
            }
        });
        this.adapter.setOnInfoElementClickListener(new ScheduleElementDelegate.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment$$ExternalSyntheticLambda2
            @Override // com.disney.cruise.disneycruise.adapters.delegates.ScheduleElementDelegate.OnClickListener
            public final void onClick(ScheduleElement scheduleElement) {
                this.f$0.lambda$onCreate$1(finderListItemInfo, scheduleElement);
            }
        });
        this.guestData.isDeactivatedLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$2((Boolean) obj);
            }
        });
        ShipNetworkViewModel companion = ShipNetworkViewModel.INSTANCE.getInstance(requireActivity());
        this.shipNetworkViewModel = companion;
        companion.getShipNetworkObserver().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$3((Boolean) obj);
            }
        });
        this.provider = new FinderDetailsScheduleDataProvider(finderListItemInfo.getActivityId(), finderListItemInfo.getVenueId());
        this.favoritesRepository = ((DclOnBoardComponentProvider) getActivity().getApplication()).getDclOnBoardCommonsComponent().provideFavoritesRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(CompoundButton compoundButton, ScheduleElement scheduleElement) {
        this.checkBox = compoundButton;
        this.selectedScheduleElement = scheduleElement;
        compoundButton.setClickable(false);
        this.authenticationStatusViewModel.refreshGuestState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(FinderListItemInfo finderListItemInfo, ScheduleElement scheduleElement) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("finderListItemInfo", new FinderListItemInfo(scheduleElement, scheduleElement.getVenueName()));
        if (TextUtils.isEmpty(finderListItemInfo.getActivityId())) {
            bundle.putBoolean("headerVisible", false);
            DclFoundationActivityType dclFoundationActivityType = this.foundationListener;
            if (dclFoundationActivityType != null) {
                dclFoundationActivityType.stepToTheRight(FinderDetailsFragment.newInstance(bundle));
            } else {
                DclStackActivityType dclStackActivityType = this.stackListener;
                if (dclStackActivityType != null) {
                    dclStackActivityType.stepToTheRight(FinderDetailsFragment.newInstance(bundle));
                }
            }
            this.finderDetailAnalytics.trackFinderDetailSeeMoreDetailAction(new FinderListItemInfo(scheduleElement, AnalyticsConstants.FINDER_DETAIL_SCHEDULE), AnalyticsConstants.FINDER_DETAIL_SCHEDULE, UserDataSession.getInstance().getDaySelectDay());
            this.finderDetailMetricsAnalytics.trackFinderDetailSeeMoreDetailAction(TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        clearAllCheckBoxes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(Boolean bool) {
        if (this.wasPaused.booleanValue()) {
            resetWasPaused();
            if (bool.booleanValue()) {
                fetchSchedules();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_finder_detail_schedule, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.finder_detail_schedule_rv);
        this.recyclerView = recyclerView;
        recyclerView.setAdapter(this.adapter);
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            this.layoutManager = new LinearLayoutManager(getContext());
        } else {
            this.layoutManager = new StickyHeadersLinearLayoutManager(getContext());
        }
        this.recyclerView.setLayoutManager(this.layoutManager);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.scheduleElementToFavorite != null) {
            return;
        }
        fetchSchedules();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.provider.cancel();
        FavoritingHandler favoritingHandler = this.favoritingHandler;
        if (favoritingHandler != null) {
            favoritingHandler.cancel();
        }
        UnfavoritingHandler unfavoritingHandler = this.unfavoriteHandler;
        if (unfavoritingHandler != null) {
            unfavoritingHandler.cancel();
        }
        super.onStop();
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefresh() {
        fetchSchedules();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchSchedules() {
        this.provider.executeTransaction(new DatabaseCallback<List<ScheduleElement>>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(List<ScheduleElement> data) {
                FinderDetailsScheduleFragment finderDetailsScheduleFragment = FinderDetailsScheduleFragment.this;
                finderDetailsScheduleFragment.focusPosition = finderDetailsScheduleFragment.findFocusPosition(data);
                FinderDetailsScheduleFragment.this.adapter.setSchedule(data);
                FinderDetailsScheduleFragment.this.focusNextActivity();
            }
        });
    }

    private void favoriteItem(final ScheduleElement scheduleElement) {
        scheduleElement.setFavorite(true);
        FavoritingHandler favoritingHandler = new FavoritingHandler(scheduleElement);
        this.favoritingHandler = favoritingHandler;
        favoritingHandler.executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.2
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean success) {
                if (FinderDetailsScheduleFragment.this.scheduleElementToFavorite != null) {
                    FinderDetailsScheduleFragment.this.fetchSchedules();
                }
                if (!success.booleanValue()) {
                    scheduleElement.setFavorite(false);
                    FinderDetailsScheduleFragment.this.scheduleElementToFavorite = null;
                    FinderDetailsScheduleFragment.this.checkBox.setChecked(false);
                    return;
                }
                FinderDetailsScheduleFragment.this.updateRemoteFavorite(scheduleElement, true, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.2.1
                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseSuccess(Void aVoid, boolean fromCache) {
                        if (RefreshManager.getInstance().getExecutionInProgress()) {
                            RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), true);
                        } else {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            FinderDetailsScheduleFragment.this.updateSyncedLocalFavorite(scheduleElement, true);
                        }
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseError(int errorCode) {
                        RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), true);
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onFailure(Exception e) {
                        RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), true);
                    }
                });
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                scheduleElement.setFavorite(false);
                FinderDetailsScheduleFragment.this.checkBox.setChecked(false);
                if (FinderDetailsScheduleFragment.this.scheduleElementToFavorite != null) {
                    FinderDetailsScheduleFragment.this.fetchSchedules();
                }
                if (e.getMessage().equals("activityLapsed")) {
                    FinderDetailsScheduleFragment.this.adapter.notifyDataSetChanged();
                    FinderDetailsScheduleFragment.this.showServiceErrorBanner(R$string.finder_activity_lapsed_toast_message);
                }
            }
        });
    }

    private void authenticateAndFavorite(ScheduleElement scheduleElement) {
        this.scheduleElementToFavorite = scheduleElement;
        startSecondLevelActivityForResult(new Intent(getActivity(), (Class<?>) AuthenticationActivity.class), 100);
    }

    private void unfavoriteItem(final ScheduleElement scheduleElement) {
        scheduleElement.setFavorite(false);
        UnfavoritingHandler unfavoritingHandler = new UnfavoritingHandler(scheduleElement.getScheduleTimeId());
        this.unfavoriteHandler = unfavoritingHandler;
        unfavoritingHandler.executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.3
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
                FinderDetailsScheduleFragment.this.updateRemoteFavorite(scheduleElement, false, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.3.1
                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseSuccess(Void aVoid, boolean fromCache) {
                        if (RefreshManager.getInstance().getExecutionInProgress()) {
                            RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                        } else {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            FinderDetailsScheduleFragment.this.updateSyncedLocalFavorite(scheduleElement, true);
                        }
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseError(int errorCode) {
                        RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), false);
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onFailure(Exception e) {
                        RefreshManager.getInstance().addToPendingFavoritesWithExecutionInProgressValidation(scheduleElement.getScheduleTimeId(), false);
                    }
                });
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                scheduleElement.setFavorite(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findFocusPosition(List<ScheduleElement> data) {
        Date currentDate = OnBoardDateUtils.getCurrentDate();
        int i = -1;
        String date = "";
        for (ScheduleElement scheduleElement : data) {
            int i2 = i + 1;
            if (scheduleElement.getDate().equals(date)) {
                i = i2;
            } else {
                i += 2;
                date = scheduleElement.getDate();
            }
            if (!scheduleElement.getStartDate().after(currentDate) || this.scheduleElementToFavorite != null) {
                if (this.scheduleElementToFavorite != null && scheduleElement.getScheduleTimeId().equals(this.scheduleElementToFavorite.getScheduleTimeId())) {
                    this.scheduleElementToFavorite = null;
                    break;
                }
            } else {
                return i;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void focusNextActivity() {
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(this.focusPosition, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGuestStateChanged(Enum state) {
        this.checkBox.setClickable(true);
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.MINOR_DEACTIVATED) {
            DeactivatedMinorDialog.show(getContext());
            this.checkBox.toggle();
            return;
        }
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_NOT_AUTHENTICATED) {
            if (this.selectedScheduleElement.isPastActivity()) {
                this.adapter.notifyDataSetChanged();
                showServiceErrorBanner(R$string.finder_activity_lapsed_toast_message);
                return;
            } else {
                authenticateAndFavorite(this.selectedScheduleElement);
                return;
            }
        }
        if (state == AuthenticationStatusViewModel.UserAuthenticationState.USER_AUTHENTICATED) {
            boolean zIsChecked = this.checkBox.isChecked();
            if (zIsChecked) {
                favoriteItem(this.selectedScheduleElement);
            } else {
                unfavoriteItem(this.selectedScheduleElement);
            }
            this.finderDetailAnalytics.trackFinderDetailPlanFavoriteAction(new FinderListItemInfo(this.selectedScheduleElement, AnalyticsConstants.FINDER_DETAIL_SCHEDULE), zIsChecked, AnalyticsConstants.FINDER_DETAIL_SCHEDULE, UserDataSession.getInstance().getDaySelectDay());
            this.finderDetailMetricsAnalytics.trackFinderDetailPlanFavoriteAction(TAG, zIsChecked);
        }
    }

    private void clearAllCheckBoxes() {
        this.adapter.clearAllCheckBoxes();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        FinderDetailsScheduleAdapter finderDetailsScheduleAdapter;
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser || (finderDetailsScheduleAdapter = this.adapter) == null || finderDetailsScheduleAdapter.getItemCount() <= 0) {
            return;
        }
        focusNextActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            if (resultCode == -1) {
                favoriteItem(this.scheduleElementToFavorite);
            } else {
                this.scheduleElementToFavorite = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRemoteFavorite(ScheduleElement scheduleElement, boolean isFavorite, MegalodonCallback callback) {
        this.favoritesRepository.updateFavorite(FavoritesUtils.INSTANCE.createFavorite(scheduleElement.getScheduleTimeId(), scheduleElement.getActivityName(), scheduleElement.getActivityId(), isFavorite), this.guestData.getToken(), String.valueOf(this.guestData.getGuestId()), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSyncedLocalFavorite(ScheduleElement scheduleElement, boolean synced) {
        new FavoritingSyncedHandler(scheduleElement, synced).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.fragments.FinderDetailsScheduleFragment.4
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
            }
        });
    }
}
