package com.go.disney.disneycruise.athome.adapter;

import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.MyPlanDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.MyPlanNoDataDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.MyPlansDayHeaderItemDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.MyPlansImageHeaderDelegate;
import com.go.disney.disneycruise.athome.data.ItineraryDetailsModel;
import com.go.disney.disneycruise.athome.manager.MyPlanItemCallbacks;
import com.go.disney.disneycruise.athome.manager.StickyHeadersManager;
import com.go.disney.disneycruise.athome.model.myplans.Day;
import com.go.disney.disneycruise.athome.model.myplans.Event;
import com.go.disney.disneycruise.athome.model.myplans.MyPlanNoData;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.model.myplans.Port;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlanAdapter extends BaseAdapter implements StickyHeadersManager {
    private static final String ARRIVAL = "arrival";
    private static final String AT_SEA = "AT SEA";
    private static final String DEPARTURE = "Departure";
    private AtHomeAnalytics atHomeAnalytics;
    private MyPlansDayHeaderItemDelegate myPlansDayHeaderItemDelegate;
    private final List<Port> sections = new ArrayList();

    public MyPlanAdapter(MyPlanItemCallbacks listener, AtHomeAnalytics atHomeAnalytics) {
        this.atHomeAnalytics = atHomeAnalytics;
        MyPlanDelegate myPlanDelegate = new MyPlanDelegate(listener);
        MyPlansImageHeaderDelegate myPlansImageHeaderDelegate = new MyPlansImageHeaderDelegate(atHomeAnalytics);
        this.myPlansDayHeaderItemDelegate = new MyPlansDayHeaderItemDelegate(listener);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(26, myPlansImageHeaderDelegate);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(24, myPlanDelegate);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(25, this.myPlansDayHeaderItemDelegate);
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(23, new MyPlanNoDataDelegate());
    }

    public void setMyPlanData(MyPlans myPlans, String reason, String shipName, boolean isAdult, boolean isClosed) {
        clearItems();
        List<Day> days = myPlans.getDays();
        boolean zIsCanViewActivities = myPlans.isCanViewActivities();
        int i = 0;
        while (i < days.size()) {
            Day day = days.get(i);
            int i2 = i + 1;
            if (day.getPorts() != null) {
                Iterator<Port> it = day.getPorts().iterator();
                while (it.hasNext()) {
                    myPlanFilterData(myPlans, day, i2, WebConstants.TIME_TO_LIVE, reason, shipName, isAdult, isClosed, it.next(), zIsCanViewActivities);
                }
            } else {
                myPlanFilterData(myPlans, day, i2, WebConstants.TIME_TO_LIVE, reason, shipName, isAdult, isClosed, null, zIsCanViewActivities);
            }
            i = i2;
        }
        notifyDataSetChanged();
    }

    private void myPlanFilterData(MyPlans myPlans, Day dayData, int dayNumber, int myPlansDateHeaderRegion, String reason, String shipName, boolean isAdult, boolean isClosed, Port ports, boolean canViewActivities) {
        ItineraryDetailsModel itineraryDetailsModel = new ItineraryDetailsModel(dayData, dayNumber, myPlansDateHeaderRegion, reason, shipName, canViewActivities, isAdult, isClosed, this.atHomeAnalytics);
        ((GenericBaseRecyclerViewAdapter) this).items.add(itineraryDetailsModel.getDay());
        Port portData = itineraryDetailsModel.getPortData(ports);
        portData.setBookingCapabilities(dayData.getBookingCapabilities());
        List<Event> eventList = itineraryDetailsModel.getEventList(ports);
        portData.setDate(dayData.getDate());
        portData.setShipCode(myPlans.getShip().getCode());
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(portData.getViewType(), this.myPlansDayHeaderItemDelegate);
        ((GenericBaseRecyclerViewAdapter) this).items.add(portData);
        this.sections.add(portData);
        int i = 0;
        if (eventList != null && eventList.size() > 0) {
            int totalCount = getTotalCount(eventList);
            int i2 = 0;
            while (i < eventList.size()) {
                Event event = eventList.get(i);
                if (!DEPARTURE.equalsIgnoreCase(event.getType()) && !ARRIVAL.equalsIgnoreCase(event.getType()) && !AT_SEA.equalsIgnoreCase(event.getType())) {
                    int i3 = i2 + 1;
                    ((GenericBaseRecyclerViewAdapter) this).items.add(new ItineraryDetailsModel(event, myPlans.getProfiles(), dayNumber, totalCount, i3, this.atHomeAnalytics));
                    i2 = i3;
                }
                i++;
            }
            i = i2;
        }
        if (i == 0) {
            ((GenericBaseRecyclerViewAdapter) this).items.add(new MyPlanNoData());
        }
    }

    private int getTotalCount(List<Event> eventList) {
        if (eventList == null || eventList.size() <= 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < eventList.size(); i2++) {
            Event event = eventList.get(i2);
            if (!DEPARTURE.equalsIgnoreCase(event.getType()) && !ARRIVAL.equalsIgnoreCase(event.getType()) && !AT_SEA.equalsIgnoreCase(event.getType())) {
                i++;
            }
        }
        return i;
    }

    @Override // com.go.disney.disneycruise.athome.manager.StickyHeadersManager
    public boolean isStickyHeader(int position) {
        return this.sections.contains(((GenericBaseRecyclerViewAdapter) this).items.get(position));
    }
}
