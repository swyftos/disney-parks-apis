package com.disney.wdpro.my_plans_ui.presentation.view;

import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.profile_ui.mvp.LoadingIndicatorWithErrorState;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public interface MyPlansView extends LoadingIndicatorWithErrorState {
    void errorRetrievingPlans();

    void insertAllItems(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap);

    void onDocumentUpdated();

    void updateOnBoardingPartyCTA(boolean z);
}
