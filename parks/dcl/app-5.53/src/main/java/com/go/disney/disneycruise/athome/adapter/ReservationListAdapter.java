package com.go.disney.disneycruise.athome.adapter;

import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.adapter.delegate.DynamicSpaceDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.NoReservationsDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PastVoyageStateRoomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ReservationImageFooterDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ReservationListFooterDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ReservationStateRoomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageEmptyDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageStateRoomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.VoyageHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.VoyageTypeTitleDelegate;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.PastVoyageItem;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationListAdapter extends MultiViewTypeAdapter {
    private final Boolean isUpcomingReservationSection;
    private ReservationStateRoomDelegate reservationStateRoomDelegate;
    private UpcomingVoyageStateRoomDelegate upcomingVoyageStateRoomDelegate;

    public ReservationListAdapter(AtHomeAnalytics atHomeAnalytics) {
        Boolean bool = Boolean.TRUE;
        this.isUpcomingReservationSection = bool;
        this.reservationStateRoomDelegate = new ReservationStateRoomDelegate();
        this.upcomingVoyageStateRoomDelegate = new UpcomingVoyageStateRoomDelegate();
        putDelegate(0, this.reservationStateRoomDelegate);
        putDelegate(1, new VoyageHeaderDelegate(atHomeAnalytics));
        putDelegate(2, new ReservationListFooterDelegate());
        putDelegate(12, new DynamicSpaceDelegate());
        putDelegate(33, new NoReservationsDelegate());
        putDelegate(42, new ReservationImageFooterDelegate());
        putDelegate(43, new VoyageTypeTitleDelegate(bool.booleanValue()));
        putDelegate(45, new UpcomingVoyageHeaderDelegate(atHomeAnalytics));
        putDelegate(46, this.upcomingVoyageStateRoomDelegate);
        putDelegate(47, new VoyageTypeTitleDelegate(!bool.booleanValue()));
        putDelegate(48, new PastVoyageStateRoomDelegate());
        putDelegate(49, new PastVoyageHeaderDelegate(atHomeAnalytics));
        putDelegate(50, new UpcomingVoyageEmptyDelegate(atHomeAnalytics));
    }

    public void setGuestJourneyItems(ReservationDataClass mReservationDataClass) {
        clearItemList();
        List<Item> items = mReservationDataClass.getItems();
        List<PastVoyageItem> pastVoyageItems = mReservationDataClass.getPastVoyageItems();
        this.upcomingVoyageStateRoomDelegate.setProfiles(mReservationDataClass.getProfiles());
        addItem(43, mReservationDataClass.getLabels());
        if (!items.isEmpty()) {
            Set<Map.Entry<String, List<Item>>> setEntrySet = ReservationUtils.getSortedStaterooms(items).entrySet();
            ArrayList arrayList = new ArrayList(setEntrySet);
            int i = 0;
            while (i < arrayList.size()) {
                List list = (List) ((Map.Entry) arrayList.get(i)).getValue();
                Item item = (Item) list.get(0);
                i++;
                item.voyageHeaderValues(setEntrySet.size(), i, list.size());
                addItem(45, item);
                int i2 = 0;
                while (i2 < list.size()) {
                    Item item2 = (Item) list.get(i2);
                    i2++;
                    item2.stateRoomValues(list.size(), i2);
                    addItem(46, item2);
                }
            }
        } else if (!pastVoyageItems.isEmpty() && mReservationDataClass.getLabels() != null && mReservationDataClass.getLabels().getNoReservationCard() != null) {
            addItem(50, mReservationDataClass.getLabels().getNoReservationCard());
        }
        addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R$dimen.margin20));
        if (pastVoyageItems.isEmpty()) {
            return;
        }
        addItem(47, mReservationDataClass.getLabels());
        Set<Map.Entry<String, List<PastVoyageItem>>> setEntrySet2 = ReservationUtils.getPastCruisesSorted(pastVoyageItems).entrySet();
        ArrayList arrayList2 = new ArrayList(setEntrySet2);
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            List list2 = (List) ((Map.Entry) arrayList2.get(i3)).getValue();
            PastVoyageItem pastVoyageItem = (PastVoyageItem) list2.get(0);
            i3++;
            pastVoyageItem.setVoyageHeaderValues(setEntrySet2.size(), i3, list2.size());
            addItem(49, pastVoyageItem);
            int i4 = 0;
            while (i4 < list2.size()) {
                PastVoyageItem pastVoyageItem2 = (PastVoyageItem) list2.get(i4);
                i4++;
                pastVoyageItem2.setStateRoomValues(list2.size(), i4);
                addItem(48, pastVoyageItem2);
            }
        }
        addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R$dimen.margin20));
    }

    public void setItems(ReservationDataClass mReservationDataClass) {
        clearItemList();
        List<Item> items = mReservationDataClass.getItems();
        this.reservationStateRoomDelegate.setProfiles(mReservationDataClass.getProfiles());
        if (items != null && !items.isEmpty()) {
            Set<Map.Entry<String, List<Item>>> setEntrySet = ReservationUtils.getSortedStaterooms(items).entrySet();
            int i = 0;
            boolean z = false;
            for (Map.Entry<String, List<Item>> entry : setEntrySet) {
                i++;
                if (i == setEntrySet.size()) {
                    z = true;
                }
                List<Item> value = entry.getValue();
                Item item = value.get(0);
                item.voyageHeaderValues(setEntrySet.size(), i, value.size());
                addItem(1, item);
                for (int i2 = 0; i2 < value.size(); i2++) {
                    Item item2 = value.get(i2);
                    if (value.size() == 1) {
                        item2.stateRoomValues(value.size(), i2 + 1);
                        addItem(0, item2);
                        if (!z) {
                            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R$dimen.height16));
                        }
                    } else {
                        item2.stateRoomValues(value.size(), i2 + 1);
                        addItem(0, value.get(i2));
                        if (!z && i2 == value.size() - 1) {
                            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R$dimen.height16));
                        }
                    }
                }
            }
        } else if (mReservationDataClass.getLabels() != null && mReservationDataClass.getLabels().getNoReservationCard() != null) {
            addItem(50, mReservationDataClass.getLabels().getNoReservationCard());
        } else {
            addItem(33, null);
        }
        addItem(2, null);
    }

    public void addFooterImage() {
        addItem(42, null);
    }

    public void clearItems() {
        clearItemList();
    }
}
