package com.squareup.otto;

import com.google.common.base.p;
import com.google.common.collect.k;
import com.google.common.collect.w0;
import i70.a;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class StickyEventBus extends Bus {
    private final w0<String, Object> lostEvents;

    public StickyEventBus() {
        this.lostEvents = k.L();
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

    public Set<String> getInstanceEventListerIds(Class<?> cls) {
        p.t(cls, "the event class cannot be null");
        HashSet hashSet = new HashSet();
        Iterator<Class<?>> it = flattenHierarchy(cls).iterator();
        while (it.hasNext()) {
            Set<EventHandler> handlersForEventType = getHandlersForEventType(it.next());
            if (handlersForEventType != null && !handlersForEventType.isEmpty()) {
                Iterator<EventHandler> it2 = handlersForEventType.iterator();
                while (it2.hasNext()) {
                    Object objHackEventHandler = hackEventHandler(it2.next());
                    if (objHackEventHandler instanceof a) {
                        hashSet.add(((a) objHackEventHandler).getStickyListenerId());
                    }
                }
            }
        }
        return hashSet;
    }

    public void postSticky(Object obj, Set<String> set) {
        p.t(obj, "the event cannot be null");
        Set<String> instanceEventListerIds = getInstanceEventListerIds(obj.getClass());
        for (String str : set) {
            if (!instanceEventListerIds.contains(str)) {
                this.lostEvents.put(str, obj);
            }
        }
        super.post(obj);
    }

    @Override // com.squareup.otto.Bus
    public void register(Object obj) {
        p.t(obj, "the Listener cannot be null");
        super.register(obj);
        if (obj instanceof a) {
            Iterator it = this.lostEvents.d(((a) obj).getStickyListenerId()).iterator();
            while (it.hasNext()) {
                super.post(it.next());
            }
        }
    }

    @Override // com.squareup.otto.Bus
    public void unregister(Object obj) {
        try {
            super.unregister(obj);
        } catch (IllegalArgumentException unused) {
            obj.getClass();
        }
    }

    StickyEventBus(ThreadEnforcer threadEnforcer) {
        super(threadEnforcer);
        this.lostEvents = k.L();
    }
}
