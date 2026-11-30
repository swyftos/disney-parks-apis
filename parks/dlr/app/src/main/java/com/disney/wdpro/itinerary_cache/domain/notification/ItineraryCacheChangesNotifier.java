package com.disney.wdpro.itinerary_cache.domain.notification;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.e0;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class ItineraryCacheChangesNotifier {
    private List<ItineraryItem> addedItems;
    private Map<Class, ChangeListener> listeners;
    private List<ItineraryItem> updatedItems;

    public static class Builder {
        private Map<Class, ChangeListener> listeners = q1.t();

        public Builder addChangeListener(Class cls, ChangeListener changeListener) {
            this.listeners.put(cls, changeListener);
            return this;
        }

        public ItineraryCacheChangesNotifier build() {
            return new ItineraryCacheChangesNotifier(this);
        }
    }

    static class SubscriberThread extends Thread {
        static final String ACTION_ADDED = "ACTION_ADDED";
        static final String ACTION_UPDATED = "ACTION_UPDATED";
        private final String action;
        private final v0 filteredItems;
        private ChangeListener listener;

        SubscriberThread(ChangeListener changeListener, v0 v0Var, String str) {
            this.listener = changeListener;
            this.filteredItems = v0Var;
            this.action = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (ACTION_ADDED.equals(this.action)) {
                this.listener.onItemsAdded(this.filteredItems);
            } else if (ACTION_UPDATED.equals(this.action)) {
                this.listener.onItemsUpdated(this.filteredItems);
            }
        }
    }

    private void notifyListenersByClass(Map.Entry<Class, ChangeListener> entry) {
        List<ItineraryItem> list = this.addedItems;
        if (list != null) {
            v0 v0VarFilterItemsByClass = filterItemsByClass(list, entry.getKey());
            if (!v0VarFilterItemsByClass.isEmpty()) {
                new SubscriberThread(entry.getValue(), v0VarFilterItemsByClass, "ACTION_ADDED").start();
            }
        }
        List<ItineraryItem> list2 = this.updatedItems;
        if (list2 != null) {
            v0 v0VarFilterItemsByClass2 = filterItemsByClass(list2, entry.getKey());
            if (v0VarFilterItemsByClass2.isEmpty()) {
                return;
            }
            new SubscriberThread(entry.getValue(), v0VarFilterItemsByClass2, "ACTION_UPDATED").start();
        }
    }

    public void checkForChangeListenerSubscribers(List<ItineraryItem> list, List<ItineraryItem> list2) {
        this.addedItems = list;
        this.updatedItems = list2;
        Iterator<Map.Entry<Class, ChangeListener>> it = this.listeners.entrySet().iterator();
        while (it.hasNext()) {
            notifyListenersByClass(it.next());
        }
    }

    v0 filterItemsByClass(List<ItineraryItem> list, Class cls) {
        return e0.p(list).l(cls).t();
    }

    private ItineraryCacheChangesNotifier(Builder builder) {
        this.listeners = builder.listeners;
    }
}
