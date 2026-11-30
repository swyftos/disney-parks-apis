package com.apptentive.android.sdk.storage;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class EventData implements Serializable {
    private static final long serialVersionUID = 1;
    private Map<String, EventRecord> events;
    private Map<String, EventRecord> interactions;

    public EventData() {
        this.events = new HashMap();
        this.interactions = new HashMap();
    }

    public Map<String, EventRecord> getEvents() {
        return this.events;
    }

    public Map<String, EventRecord> getInteractions() {
        return this.interactions;
    }

    public synchronized String toString() {
        StringBuilder sb2;
        try {
            sb2 = new StringBuilder();
            sb2.append("Events: ");
            for (String str : this.events.keySet()) {
                sb2.append("\n\t");
                sb2.append(str);
                sb2.append(": ");
                sb2.append(this.events.get(str).toString());
            }
            sb2.append("\nInteractions: ");
            for (String str2 : this.interactions.keySet()) {
                sb2.append("\n\t");
                sb2.append(str2);
                sb2.append(": ");
                sb2.append(this.interactions.get(str2).toString());
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb2.toString();
    }

    public EventData(Map<String, EventRecord> map, Map<String, EventRecord> map2) {
        this.events = map;
        this.interactions = map2;
    }
}
