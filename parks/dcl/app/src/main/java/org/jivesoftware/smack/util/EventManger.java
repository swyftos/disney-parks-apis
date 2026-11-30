package org.jivesoftware.smack.util;

import java.lang.Exception;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class EventManger<K, R, E extends Exception> {
    private final Map<K, Reference<R>> events = new ConcurrentHashMap();

    public interface Callback<E extends Exception> {
        void action() throws Exception;
    }

    public R performActionAndWaitForEvent(K k, long j, Callback<E> callback) throws Exception {
        Reference<R> reference = new Reference<>();
        this.events.put(k, reference);
        try {
            synchronized (reference) {
                callback.action();
                reference.wait(j);
            }
            R r = reference.eventResult;
            this.events.remove(k);
            return r;
        } catch (Throwable th) {
            this.events.remove(k);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean signalEvent(K k, R r) {
        Reference<R> reference = this.events.get(k);
        if (reference == null) {
            return false;
        }
        reference.eventResult = r;
        synchronized (reference) {
            reference.notifyAll();
        }
        return true;
    }

    private static class Reference<V> {
        volatile V eventResult;

        private Reference() {
        }
    }
}
