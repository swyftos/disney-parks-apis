package com.disney.wdpro.my_plans_ui.presentation.presenter;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.TimeTracker;
import com.disney.wdpro.my_plans_ui.model.UIItineraryItem;
import com.disney.wdpro.my_plans_ui.model.UIItineraryResponse;
import com.disney.wdpro.my_plans_ui.presentation.analytics.MyPlansAnalyticsManager;
import com.disney.wdpro.my_plans_ui.presentation.view.MyPlansView;
import com.disney.wdpro.my_plans_ui.util.ItemsMapping;
import com.disney.wdpro.profile_ui.mvp.BaseErrorModel;
import com.disney.wdpro.profile_ui.mvp.BasePresenter;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.google.common.collect.g0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes10.dex */
@Singleton
public class MyPlansPresenter<V extends MyPlansView> extends BasePresenter<V> implements CBMyPlansDAO.DScribeConfigListener {
    private final MyPlansAnalyticsManager analyticsManager;
    private final AuthEnvironment authEnvironment;
    private final ItemsMapping itemMapping;
    private final MyPlansManager myPlansManager;

    @Inject
    public MyPlansPresenter(MyPlansConfiguration myPlansConfiguration, MyPlansAnalyticsManager myPlansAnalyticsManager, Bus bus, ItemsMapping itemsMapping, AuthEnvironment authEnvironment) {
        super(bus);
        this.myPlansManager = myPlansConfiguration.getMyPlansManager();
        this.analyticsManager = myPlansAnalyticsManager;
        this.itemMapping = itemsMapping;
        this.authEnvironment = authEnvironment;
    }

    protected void doInsertItems(LinkedHashMap<String, List<UIItineraryItem>> linkedHashMap) {
        if (linkedHashMap != null) {
            ((BasePresenter) this).view.insertAllItems(linkedHashMap);
        }
    }

    public void onDocumentUpdated() {
        MyPlansView myPlansView = ((BasePresenter) this).view;
        if (myPlansView != null) {
            myPlansView.onDocumentUpdated();
        }
    }

    @Subscribe
    public void onItemsMapped(ItemsMapping.ItemsEvent itemsEvent) {
        this.analyticsManager.trackLoadTime(itemsEvent.getTimeTracker(), this.authEnvironment.getAuthzClientId());
        doInsertItems(((UIItineraryResponse) itemsEvent.getPayload()).getItems());
        ((BasePresenter) this).view.updateOnBoardingPartyCTA(((UIItineraryResponse) itemsEvent.getPayload()).isOnBoardingPartyToday());
    }

    @Subscribe
    public void onMyPlansEvent(MyPlansManager.MyPlansEvent myPlansEvent) {
        if (isViewAttached()) {
            ((BasePresenter) this).view.hideLoading();
            if (myPlansEvent.isSuccess()) {
                this.analyticsManager.trackPlansReceived(g0.q(((ItineraryResponse) myPlansEvent.getPayload()).getItineraryItems()).u());
                this.itemMapping.createMapFromItems((ItineraryResponse) myPlansEvent.getPayload(), new TimeTracker(TimeTracker.Type.SERVICE, myPlansEvent.getStartTime()));
            } else {
                BaseErrorModel baseErrorModel = new BaseErrorModel(myPlansEvent.getThrowable(), ((BasePresenter) this).view.getErrorTitle(), ((BasePresenter) this).view.getErrorMessage(), true, true);
                ((BasePresenter) this).view.errorRetrievingPlans();
                MyPlansView myPlansView = ((BasePresenter) this).view;
                myPlansView.render(baseErrorModel, myPlansView.getErrorListener());
            }
        }
    }

    public void refreshItems(String str, Long l) {
        if (isViewAttached()) {
            ((BasePresenter) this).view.renderLoading();
            this.myPlansManager.retrieveMyPlans(true, str, l);
        }
    }

    public void retrieveItemsAndUpdate(boolean z, Long l) {
        if (isViewAttached()) {
            ((BasePresenter) this).view.renderLoading();
            this.myPlansManager.retrieveMyPlans(z, l);
        }
    }

    public void trackCloseCTAAction() {
        this.analyticsManager.trackCloseCTAAction();
    }

    public void trackOpenCTAAction() {
        this.analyticsManager.trackOpenCTAAction();
    }

    public void trackPlanTappedAction(UIItineraryItem uIItineraryItem) {
        this.analyticsManager.trackPlanTappedAction(uIItineraryItem);
    }
}
