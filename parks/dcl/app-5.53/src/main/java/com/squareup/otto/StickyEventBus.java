package com.squareup.otto;

import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.sticky.StickyEventListener;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class StickyEventBus extends Bus {
    private final Multimap<String, Object> lostEvents;

    public StickyEventBus() {
        this.lostEvents = ArrayListMultimap.create();
    }

    StickyEventBus(ThreadEnforcer threadEnforcer) {
        super(threadEnforcer);
        this.lostEvents = ArrayListMultimap.create();
    }

    @Override // com.squareup.otto.Bus
    public void register(Object obj) {
        Preconditions.checkNotNull(obj, "the Listener cannot be null");
        super.register(obj);
        if (obj instanceof StickyEventListener) {
            Iterator<Object> it = this.lostEvents.removeAll(((StickyEventListener) obj).getStickyListenerId()).iterator();
            while (it.hasNext()) {
                super.post(it.next());
            }
        }
    }

    @Override // com.squareup.otto.Bus
    public void unregister(Object obj) {
        try {
            super.unregister(obj);
        } catch (IllegalArgumentException e) {
            DLog.e(e, "Couldn't unregister " + obj.getClass().getName(), new Object[0]);
        }
    }

    public void postSticky(Object obj, Set<String> set) {
        Preconditions.checkNotNull(obj, "the event cannot be null");
        Set<String> instanceEventListerIds = getInstanceEventListerIds(obj.getClass());
        for (String str : set) {
            if (!instanceEventListerIds.contains(str)) {
                this.lostEvents.put(str, obj);
            }
        }
        super.post(obj);
    }

    public Set<String> getInstanceEventListerIds(Class<?> cls) {
        Preconditions.checkNotNull(cls, "the event class cannot be null");
        HashSet hashSet = new HashSet();
        Iterator<Class<?>> it = flattenHierarchy(cls).iterator();
        while (it.hasNext()) {
            Set<EventHandler> handlersForEventType = getHandlersForEventType(it.next());
            if (handlersForEventType != null && !handlersForEventType.isEmpty()) {
                Iterator<EventHandler> it2 = handlersForEventType.iterator();
                while (it2.hasNext()) {
                    Object objHackEventHandler = hackEventHandler(it2.next());
                    if (objHackEventHandler instanceof StickyEventListener) {
                        hashSet.add(((StickyEventListener) objHackEventHandler).getStickyListenerId());
                    }
                }
            }
        }
        return hashSet;
    }

    private Object hackEventHandler(EventHandler eventHandler) {
        try {
            Field declaredField = eventHandler.getClass().getDeclaredField("target");
            declaredField.setAccessible(true);
            return declaredField.get(eventHandler);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
