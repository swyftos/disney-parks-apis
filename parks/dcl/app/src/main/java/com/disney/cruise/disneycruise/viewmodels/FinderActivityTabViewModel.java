package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.disney.cruise.disneycruise.analytics.FinderAnalytics;
import com.disney.cruise.disneycruise.cache.FilterSession;
import com.disney.cruise.disneycruise.manager.FavoritingHandler;
import com.disney.cruise.disneycruise.manager.FavoritingSyncedHandler;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.disney.cruise.disneycruise.manager.UnfavoritingHandler;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.support.filter.FilterItem;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.util.FavoritesUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class FinderActivityTabViewModel extends AndroidViewModel {
    private final MutableLiveData<Enum> favoriteProcessResultLiveData;
    public FavoritesRepository favoritesRepository;
    private final Filter filter;
    private final LiveData<Integer> filterCountLiveData;
    private LiveData<List<ScheduleElement>> finderActivityScheduleLiveData;
    private final FinderAnalytics finderAnalytics;
    private LiveData<List<ScheduleElement>> finderFilteredActivityScheduleLiveData;
    private final FinderRepository finderRepository;
    private final MediatorLiveData<Integer> focusPositionMediator;
    public GuestData guestData;
    private final MediatorLiveData<List<ScheduleElement>> scheduleElementMediator;
    private Observer<List<ScheduleElement>> scheduleElementsObserver;

    public enum State {
        FAVORITE_ERROR,
        FAVORITE_SUCCESS
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FinderActivityTabViewModel(Application application, Filter filter, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, final FinderRepository finderRepository) {
        super(application);
        this.filter = filter;
        this.finderAnalytics = new FinderAnalytics(dclOnBoardAnalyticsHelper);
        this.finderRepository = finderRepository;
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.focusPositionMediator = mediatorLiveData;
        MediatorLiveData<List<ScheduleElement>> mediatorLiveData2 = new MediatorLiveData<>();
        this.scheduleElementMediator = mediatorLiveData2;
        this.favoriteProcessResultLiveData = new MutableLiveData<>();
        mediatorLiveData2.addSource(finderRepository.getSelectedFilters(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0(finderRepository, (List) obj);
            }
        });
        this.filterCountLiveData = Transformations.map(mediatorLiveData2, new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$1((List) obj);
            }
        });
        this.scheduleElementsObserver = new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$2(finderRepository, (List) obj);
            }
        };
        if (!isCharactersTab()) {
            mediatorLiveData.addSource(finderRepository.getSelectedFilters(), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$new$3((List) obj);
                }
            });
        } else {
            addScheduleToFocusMediator();
        }
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardComponentProvider) application).getDclOnBoardCommonsComponent();
        this.favoritesRepository = dclOnBoardCommonsComponent.provideFavoritesRepository();
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(FinderRepository finderRepository, List list) {
        addActivitySource(finderRepository.getSelectedDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$new$1(List list) {
        return getSelectedFilterCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(FinderRepository finderRepository, List list) {
        this.focusPositionMediator.removeSource(this.scheduleElementMediator);
        addFocusSource(finderRepository.getSelectedDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(List list) {
        addScheduleToFocusMediator();
    }

    public MediatorLiveData<List<ScheduleElement>> getScheduleListLiveData() {
        return this.scheduleElementMediator;
    }

    public MutableLiveData<Enum> getFavoriteProcessResultLiveData() {
        return this.favoriteProcessResultLiveData;
    }

    public LiveData<Integer> getFilterCountLiveData() {
        return this.filterCountLiveData;
    }

    public MediatorLiveData<Integer> getFocusPositionMediator() {
        return this.focusPositionMediator;
    }

    public void refreshFocusPositionMediator() {
        LiveData<Integer> activitiesFocusPositionLiveDataBlocking;
        if (this.finderRepository.isFilterActive() && !isCharactersTab()) {
            FinderRepository finderRepository = this.finderRepository;
            activitiesFocusPositionLiveDataBlocking = finderRepository.getFilteredActivitiesFocusPositionLiveDataBlocking(finderRepository.getSelectedFilterIds(), this.filter.getRules().getTypes(), this.finderRepository.getSelectedDate());
        } else {
            activitiesFocusPositionLiveDataBlocking = this.finderRepository.getActivitiesFocusPositionLiveDataBlocking(this.filter.getRules().getTypes(), this.finderRepository.getSelectedDate());
        }
        activitiesFocusPositionLiveDataBlocking.observeForever(new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$refreshFocusPositionMediator$4((Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshFocusPositionMediator$4(Integer num) {
        this.focusPositionMediator.setValue(Integer.valueOf(num != null ? num.intValue() : 0));
    }

    private void addActivitySource(String selectedDay) {
        if (this.finderRepository.isFilterActive() && !isCharactersTab()) {
            this.scheduleElementMediator.removeSource(this.finderFilteredActivityScheduleLiveData);
            LiveData<List<ScheduleElement>> finderFilteredActivityScheduleLiveData = getFinderFilteredActivityScheduleLiveData(this.finderRepository.getSelectedFilterIds(), this.filter.getRules().getTypes(), selectedDay);
            this.finderFilteredActivityScheduleLiveData = finderFilteredActivityScheduleLiveData;
            this.scheduleElementMediator.addSource(finderFilteredActivityScheduleLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$addActivitySource$5((List) obj);
                }
            });
            return;
        }
        this.scheduleElementMediator.removeSource(this.finderActivityScheduleLiveData);
        LiveData<List<ScheduleElement>> finderActivityScheduleLiveData = getFinderActivityScheduleLiveData(this.filter.getRules().getTypes(), selectedDay);
        this.finderActivityScheduleLiveData = finderActivityScheduleLiveData;
        this.scheduleElementMediator.addSource(finderActivityScheduleLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$addActivitySource$6((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addActivitySource$5(List list) {
        setScheduleElementMediatorValue(list, this.finderRepository.isFilterActive());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addActivitySource$6(List list) {
        setScheduleElementMediatorValue(list, !this.finderRepository.isFilterActive() || isCharactersTab());
    }

    private void addScheduleToFocusMediator() {
        this.focusPositionMediator.addSource(this.scheduleElementMediator, this.scheduleElementsObserver);
    }

    private void addFocusSource(String selectedDay) {
        if (this.finderRepository.isFilterActive() && !isCharactersTab()) {
            FinderRepository finderRepository = this.finderRepository;
            final LiveData<Integer> filteredActivitiesFocusPositionLiveDataBlocking = finderRepository.getFilteredActivitiesFocusPositionLiveDataBlocking(finderRepository.getSelectedFilterIds(), this.filter.getRules().getTypes(), selectedDay);
            this.focusPositionMediator.addSource(filteredActivitiesFocusPositionLiveDataBlocking, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda5
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$addFocusSource$7(filteredActivitiesFocusPositionLiveDataBlocking, (Integer) obj);
                }
            });
        } else {
            final LiveData<Integer> activitiesFocusPositionLiveDataBlocking = this.finderRepository.getActivitiesFocusPositionLiveDataBlocking(this.filter.getRules().getTypes(), selectedDay);
            this.focusPositionMediator.addSource(activitiesFocusPositionLiveDataBlocking, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel$$ExternalSyntheticLambda6
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$addFocusSource$8(activitiesFocusPositionLiveDataBlocking, (Integer) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFocusSource$7(LiveData liveData, Integer num) {
        this.focusPositionMediator.removeSource(liveData);
        setFocusPosition(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFocusSource$8(LiveData liveData, Integer num) {
        this.focusPositionMediator.removeSource(liveData);
        setFocusPosition(num);
    }

    private LiveData<List<ScheduleElement>> getFinderActivityScheduleLiveData(List<String> activityListInput, String selectedDay) {
        return this.finderRepository.getFinderActivityScheduleListByTypesBlocking(activityListInput, selectedDay);
    }

    private LiveData<List<ScheduleElement>> getFinderFilteredActivityScheduleLiveData(List<String> filtersId, List<String> types, String selectedDay) {
        return this.finderRepository.getFinderFilteredActivityScheduleLiveDataBlocking(filtersId, types, selectedDay);
    }

    private void favoriteItem(final ScheduleElement scheduleElement) {
        new FavoritingHandler(scheduleElement).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean success) {
                if (success.booleanValue()) {
                    FinderActivityTabViewModel.this.finderAnalytics.trackFinderTapFavorite(FinderActivityTabViewModel.this.filter.getName(), scheduleElement.getTitle(), scheduleElement.getActivityId(), DateUtils.format12HourTime(scheduleElement.getStartDate()), true);
                    FinderActivityTabViewModel.this.updateRemoteFavorite(scheduleElement, true, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel.1.1
                        @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                        public void onResponseSuccess(Void aVoid, boolean fromCache) {
                            if (RefreshManager.getInstance().getExecutionInProgress()) {
                                RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), true);
                            } else {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                FinderActivityTabViewModel.this.updateSyncedLocalFavorite(scheduleElement, true);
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
                    FinderActivityTabViewModel.this.favoriteProcessResultLiveData.setValue(State.FAVORITE_SUCCESS);
                    return;
                }
                FinderActivityTabViewModel.this.favoriteProcessResultLiveData.setValue(State.FAVORITE_ERROR);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                FinderActivityTabViewModel.this.favoriteProcessResultLiveData.setValue(State.FAVORITE_ERROR);
            }
        });
    }

    private void unfavoriteItem(final ScheduleElement scheduleElement) {
        new UnfavoritingHandler(scheduleElement.getScheduleTimeId()).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel.2
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
                FinderActivityTabViewModel.this.finderAnalytics.trackFinderTapFavorite(FinderActivityTabViewModel.this.filter.getName(), scheduleElement.getTitle(), scheduleElement.getActivityId(), DateUtils.format12HourTime(scheduleElement.getStartDate()), false);
                FinderActivityTabViewModel.this.updateRemoteFavorite(scheduleElement, false, new MegalodonCallback<Void>() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel.2.1
                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseSuccess(Void aVoid, boolean fromCache) {
                        if (RefreshManager.getInstance().getExecutionInProgress()) {
                            RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                        } else {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            FinderActivityTabViewModel.this.updateSyncedLocalFavorite(scheduleElement, true);
                        }
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseError(int errorCode) {
                        RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onFailure(Exception e) {
                        RefreshManager.getInstance().addToPendingFavorites(scheduleElement.getScheduleTimeId(), false);
                    }
                });
                FinderActivityTabViewModel.this.favoriteProcessResultLiveData.setValue(State.FAVORITE_SUCCESS);
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                FinderActivityTabViewModel.this.favoriteProcessResultLiveData.setValue(State.FAVORITE_ERROR);
            }
        });
    }

    public void favoriteIfNeeded(boolean isChecked, ScheduleElement scheduleElement) {
        if (isChecked) {
            favoriteItem(scheduleElement);
        } else {
            unfavoriteItem(scheduleElement);
        }
    }

    public void onAuthenticateActivityResult(boolean isUserAuthenticated, ScheduleElement scheduleElementToFavorite) {
        if (isUserAuthenticated) {
            favoriteItem(scheduleElementToFavorite);
        } else {
            this.favoriteProcessResultLiveData.setValue(State.FAVORITE_ERROR);
        }
    }

    private Integer getSelectedFilterCount() {
        List<FilterItem> value = FilterSession.getInstance().getSelectedFilters().getValue();
        return Integer.valueOf(CollectionsUtils.isNullOrEmpty(value) ? 0 : value.size());
    }

    private boolean isCharactersTab() {
        return this.filter.isActivity() && !this.filter.getRules().getTypes().contains("activity");
    }

    private void setFocusPosition(Integer position) {
        if (this.finderRepository.getSelectedDate().equals(DateUtils.formatLocalDate(OnBoardDateUtils.getCurrentDateNoTime()))) {
            this.focusPositionMediator.setValue(position);
        } else {
            this.focusPositionMediator.setValue(0);
        }
    }

    private void setScheduleElementMediatorValue(List<ScheduleElement> scheduleElementList, boolean setValue) {
        if (setValue) {
            this.scheduleElementMediator.setValue(scheduleElementList);
        }
    }

    protected void updateRemoteFavorite(ScheduleElement scheduleElement, boolean isFavorite, MegalodonCallback callback) {
        this.favoritesRepository.updateFavorite(FavoritesUtils.INSTANCE.createFavorite(scheduleElement.getScheduleTimeId(), scheduleElement.getActivityName(), scheduleElement.getActivityId(), isFavorite), this.guestData.getToken(), String.valueOf(this.guestData.getGuestId()), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSyncedLocalFavorite(ScheduleElement scheduleElement, boolean synced) {
        new FavoritingSyncedHandler(scheduleElement, synced).executeTransaction(new DatabaseCallback<Boolean>() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderActivityTabViewModel.3
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(Boolean data) {
            }
        });
    }

    public void trackFiltersOpenedAction(String name) {
        this.finderAnalytics.trackFiltersOpenedAction(name);
    }

    public void trackScheduleElementSelectedAction(ScheduleElement scheduleElement, String name) {
        this.finderAnalytics.trackScheduleElementSelectedAction(scheduleElement, name);
    }
}
