package com.disney.cruise.disneycruise.db.dao;

import com.disney.cruise.disneycruise.model.FinderVenueInfo;
import com.disney.cruise.disneycruise.model.ScheduleElement;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface FinderDao {
    Flow<Integer> getActivityScheduleListCount(List<String> filterIds, List<String> types, String dayDate, String nextDayDate);

    Flow<Integer> getActivityScheduleListCountWithFavorites(List<String> filterIds, List<String> types, String dayDate, String nextDayDate);

    Flow<Integer> getFilterFocusPosition(List<String> filterIds, List<String> types, String dayDate, String currentDateTime);

    Flow<Integer> getFilterWithFavoriteFocusPosition(List<String> filterIds, List<String> types, String dayDate, String currentDateTime);

    Flow<List<ScheduleElement>> getFinderActivityScheduleList(List<String> filterIds, List<String> types, String dayDate, String nextDayDate);

    Flow<List<ScheduleElement>> getFinderActivityScheduleListByTypes(List<String> types, String dayDate, String nextDayDate);

    Flow<List<ScheduleElement>> getFinderActivityScheduleListWithFavorites(List<String> filterIds, List<String> types, String dayDate, String nextDayDate);

    Flow<List<FinderVenueInfo>> getFinderDiningVenueList(List<String> categories, String dayDate);

    Flow<List<FinderVenueInfo>> getFinderVenueList(List<String> categories, String dayDate);

    Flow<Integer> getFocusPosition(List<String> types, String dayDate, String currentDateTime);
}
