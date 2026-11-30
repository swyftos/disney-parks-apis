package com.disney.wdpro.itinerary_cache.domain.notification;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.collect.g0;
import com.google.common.collect.t1;
import com.google.common.collect.y0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ItineraryCacheChangesNotifier {
    private List<ItineraryItem> addedItems;
    private Map<Class, ChangeListener> listeners;
    private List<ItineraryItem> updatedItems;

    public static class Builder {
        private Map<Class, ChangeListener> listeners = t1.t();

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
        private final y0 filteredItems;
        private ChangeListener listener;

        SubscriberThread(ChangeListener changeListener, y0 y0Var, String str) {
            this.listener = changeListener;
            this.filteredItems = y0Var;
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
            y0 y0VarFilterItemsByClass = filterItemsByClass(list, entry.getKey());
            if (!y0VarFilterItemsByClass.isEmpty()) {
                new SubscriberThread(entry.getValue(), y0VarFilterItemsByClass, "ACTION_ADDED").start();
            }
        }
        List<ItineraryItem> list2 = this.updatedItems;
        if (list2 != null) {
            y0 y0VarFilterItemsByClass2 = filterItemsByClass(list2, entry.getKey());
            if (y0VarFilterItemsByClass2.isEmpty()) {
                return;
            }
            new SubscriberThread(entry.getValue(), y0VarFilterItemsByClass2, "ACTION_UPDATED").start();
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

    y0 filterItemsByClass(List<ItineraryItem> list, Class cls) {
        return g0.q(list).l(cls).u();
    }

    private ItineraryCacheChangesNotifier(Builder builder) {
        this.listeners = builder.listeners;
    }
}
