package com.go.disney.disneycruise.athome.adapter;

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

/* JADX INFO: loaded from: classes5.dex */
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
        this.delegateAdapters.put(26, myPlansImageHeaderDelegate);
        this.delegateAdapters.put(24, myPlanDelegate);
        this.delegateAdapters.put(25, this.myPlansDayHeaderItemDelegate);
        this.delegateAdapters.put(23, new MyPlanNoDataDelegate());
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

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void myPlanFilterData(MyPlans myPlans, Day day, int i, int i2, String str, String str2, boolean z, boolean z2, Port port, boolean z3) {
        ItineraryDetailsModel itineraryDetailsModel = new ItineraryDetailsModel(day, i, i2, str, str2, z3, z, z2, this.atHomeAnalytics);
        this.items.add(itineraryDetailsModel.getDay());
        Port portData = itineraryDetailsModel.getPortData(port);
        portData.setBookingCapabilities(day.getBookingCapabilities());
        List<Event> eventList = itineraryDetailsModel.getEventList(port);
        portData.setDate(day.getDate());
        portData.setShipCode(myPlans.getShip().getCode());
        this.delegateAdapters.put(portData.getViewType(), this.myPlansDayHeaderItemDelegate);
        this.items.add(portData);
        this.sections.add(portData);
        int i3 = 0;
        if (eventList != null && eventList.size() > 0) {
            int totalCount = getTotalCount(eventList);
            int i4 = 0;
            while (i3 < eventList.size()) {
                Event event = eventList.get(i3);
                if (!DEPARTURE.equalsIgnoreCase(event.getType()) && !ARRIVAL.equalsIgnoreCase(event.getType()) && !AT_SEA.equalsIgnoreCase(event.getType())) {
                    int i5 = i4 + 1;
                    this.items.add(new ItineraryDetailsModel(event, myPlans.getProfiles(), i, totalCount, i5, this.atHomeAnalytics));
                    i4 = i5;
                }
                i3++;
            }
            i3 = i4;
        }
        if (i3 == 0) {
            this.items.add(new MyPlanNoData());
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
        return this.sections.contains(this.items.get(position));
    }
}
