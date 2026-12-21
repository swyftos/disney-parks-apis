package org.jivesoftware.smackx.workgroup.util;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class ListenerEventDispatcher implements Runnable {
    private static final Logger LOGGER = Logger.getLogger(ListenerEventDispatcher.class.getName());
    protected transient ArrayList<TripletContainer> triplets = new ArrayList<>();
    protected transient boolean hasFinishedDispatching = false;
    protected transient boolean isRunning = false;

    public void addListenerTriplet(Object obj, Method method, Object[] objArr) {
        if (this.isRunning) {
            return;
        }
        this.triplets.add(new TripletContainer(obj, method, objArr));
    }

    public boolean hasFinished() {
        return this.hasFinishedDispatching;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.isRunning = true;
        ListIterator<TripletContainer> listIterator = this.triplets.listIterator();
        while (listIterator.hasNext()) {
            TripletContainer next = listIterator.next();
            try {
                next.getListenerMethod().invoke(next.getListenerInstance(), next.getMethodArguments());
            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "Exception dispatching an event", (Throwable) e);
            }
        }
        this.hasFinishedDispatching = true;
    }

    protected static class TripletContainer {
        protected Object listenerInstance;
        protected Method listenerMethod;
        protected Object[] methodArguments;

        protected TripletContainer(Object obj, Method method, Object[] objArr) {
            this.listenerInstance = obj;
            this.listenerMethod = method;
            this.methodArguments = objArr;
        }

        protected Object getListenerInstance() {
            return this.listenerInstance;
        }

        protected Method getListenerMethod() {
            return this.listenerMethod;
        }

        protected Object[] getMethodArguments() {
            return this.methodArguments;
        }
    }
}
