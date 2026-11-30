package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleTime;
import com.disney.cruise.disneycruise.repositories.FinderRepository;
import com.disney.cruise.disneycruise.utils.VoyageDateSelectedLiveData;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FinderVenueTabViewModel extends AndroidViewModel {
    private final FinderRepository finderRepository;
    private final MediatorLiveData<List<FinderVenueInfo>> finderVenueInfoLiveData;
    private final MediatorLiveData<Integer> focusPositionMediator;

    public FinderVenueTabViewModel(Application application, final Filter filter, FinderRepository finderRepository) {
        super(application);
        this.finderRepository = finderRepository;
        VoyageDateSelectedLiveData voyageDateSelectedLiveData = new VoyageDateSelectedLiveData();
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>();
        this.focusPositionMediator = mediatorLiveData;
        MediatorLiveData<List<FinderVenueInfo>> mediatorLiveData2 = new MediatorLiveData<>();
        this.finderVenueInfoLiveData = mediatorLiveData2;
        mediatorLiveData2.addSource(voyageDateSelectedLiveData, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderVenueTabViewModel$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0(filter, (String) obj);
            }
        });
        mediatorLiveData.addSource(mediatorLiveData2, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderVenueTabViewModel$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(List list) {
        this.focusPositionMediator.setValue(0);
    }

    public LiveData<List<FinderVenueInfo>> getFinderVenueInfoLiveDataObservable() {
        return this.finderVenueInfoLiveData;
    }

    public MediatorLiveData<Integer> getFocusPositionMediator() {
        return this.focusPositionMediator;
    }

    public void refreshFocusPositionMediator() {
        this.focusPositionMediator.setValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addVenueSource, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(final Filter filter, final String selectedDay) {
        if (!CollectionsUtils.isNullOrEmpty(filter.getSubfilters())) {
            this.finderVenueInfoLiveData.addSource(this.finderRepository.getFinderVenueCategoriesBlocking(filter.getSubfilters()), new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderVenueTabViewModel$$ExternalSyntheticLambda2
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$addVenueSource$2(selectedDay, filter, (List) obj);
                }
            });
        } else {
            lambda$addVenueSource$2(filter.getRules().getCategories(), selectedDay, filter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: generateShowtimes, reason: merged with bridge method [inline-methods] */
    public void lambda$addVenueSource$2(final List<String> categories, String selectedDay, Filter filter) {
        final LiveData<List<FinderVenueInfo>> finderVenueListBlocking;
        if (filter.getId().equals("dining;type=filter")) {
            finderVenueListBlocking = this.finderRepository.getFinderDiningVenueListBlocking(categories, selectedDay);
        } else {
            finderVenueListBlocking = this.finderRepository.getFinderVenueListBlocking(categories, selectedDay);
        }
        this.finderVenueInfoLiveData.addSource(finderVenueListBlocking, new Observer() { // from class: com.disney.cruise.disneycruise.viewmodels.FinderVenueTabViewModel$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$generateShowtimes$3(finderVenueListBlocking, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$generateShowtimes$3(LiveData liveData, List list) {
        this.finderVenueInfoLiveData.removeSource(liveData);
        if (CollectionsUtils.isNullOrEmpty(list)) {
            this.finderVenueInfoLiveData.setValue(list);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FinderVenueInfo finderVenueInfo = (FinderVenueInfo) it.next();
            finderVenueInfo.setShowtimesText(joinSchedulesList(finderVenueInfo));
        }
        this.finderVenueInfoLiveData.setValue(list);
    }

    protected String joinSchedulesList(final FinderVenueInfo finderVenueInfo) {
        ArrayList arrayList = new ArrayList();
        if (finderVenueInfo.isTheatre()) {
            return formatAvailableShowtimes(getAvailableShowtimes(finderVenueInfo));
        }
        List<ScheduleTime> scheduleTimeList = finderVenueInfo.getScheduleTimeList();
        for (ScheduleTime scheduleTime : scheduleTimeList) {
            if ((finderVenueInfo.getCategory().equals("Breakfast") || finderVenueInfo.getCategory().equals("Dinner") || finderVenueInfo.getCategory().equals("Lunch") || finderVenueInfo.getCategory().equals("Snacks") || finderVenueInfo.getCategory().equals("Lounges & Bars")) && finderVenueInfo.getFilterCategories() != null && finderVenueInfo.getFilterCategories().size() > 0) {
                Iterator<String> it = finderVenueInfo.getFilterCategories().iterator();
                while (it.hasNext()) {
                    if (scheduleTime.getCategories().contains(it.next())) {
                        if (scheduleTime.getPreAssignedSeating().booleanValue()) {
                            if (!arrayList.contains("Reserved Dining Time")) {
                                arrayList.add("Reserved Dining Time");
                            }
                        } else {
                            arrayList.add(scheduleTime.getDisplayHours());
                        }
                    }
                }
            } else if (!scheduleTime.isPastDisplayHour()) {
                arrayList.add(scheduleTime.getDisplayHours());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(scheduleTimeList.get(scheduleTimeList.size() - 1).getDisplayHours());
        }
        return TextUtils.join("\n", arrayList);
    }

    private List<String> getAvailableShowtimes(final FinderVenueInfo finderVenueInfo) {
        ArrayList arrayList = new ArrayList();
        List<Date> showtimeList = finderVenueInfo.getShowtimeList();
        if (CollectionsUtils.isNullOrEmpty(showtimeList)) {
            arrayList.add(getApplication().getResources().getString(R$string.finder_details_theater_showtimes_empty_label));
            return arrayList;
        }
        Date time = OnBoardDateUtils.getCurrentCalendar().getTime();
        for (Date date : showtimeList) {
            if (date.after(time)) {
                arrayList.add(DateUtils.format12HourTime(date));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(DateUtils.format12HourTime(showtimeList.get(showtimeList.size() - 1)));
        }
        return arrayList;
    }

    private String formatAvailableShowtimes(final List<String> availableShowtimes) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (availableShowtimes.size() >= 3) {
            arrayList.add(availableShowtimes.get(0));
            if (availableShowtimes.size() <= 3) {
                str = "%s%s%s";
            } else {
                str = "%s%s%s...";
            }
            arrayList.add(String.format(str, availableShowtimes.get(1), ", ", availableShowtimes.get(2)));
            availableShowtimes = arrayList;
        }
        return String.format("%s %s", getApplication().getResources().getString(R$string.finder_details_theater_showtimes_label), TextUtils.join(",\n", availableShowtimes));
    }
}
