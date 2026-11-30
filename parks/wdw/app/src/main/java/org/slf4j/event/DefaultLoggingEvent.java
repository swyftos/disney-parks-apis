package org.slf4j.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultLoggingEvent implements LoggingEvent {
    Logger a;
    Level b;
    String c;
    List<Marker> d;
    List<Object> e;
    List<KeyValuePair> f;
    Throwable g;
    String h;
    long i;
    String j;

    public DefaultLoggingEvent(Level level, Logger logger) {
        this.a = logger;
        this.b = level;
    }

    private List<Object> getNonNullArguments() {
        if (this.e == null) {
            this.e = new ArrayList(3);
        }
        return this.e;
    }

    private List<KeyValuePair> getNonnullKeyValuePairs() {
        if (this.f == null) {
            this.f = new ArrayList(4);
        }
        return this.f;
    }

    public void addArgument(Object obj) {
        getNonNullArguments().add(obj);
    }

    public void addArguments(Object... objArr) {
        getNonNullArguments().addAll(Arrays.asList(objArr));
    }

    public void addKeyValue(String str, Object obj) {
        getNonnullKeyValuePairs().add(new KeyValuePair(str, obj));
    }

    public void addMarker(Marker marker) {
        if (this.d == null) {
            this.d = new ArrayList(2);
        }
        this.d.add(marker);
    }

    @Override // org.slf4j.event.LoggingEvent
    public Object[] getArgumentArray() {
        List<Object> list = this.e;
        if (list == null) {
            return null;
        }
        return list.toArray();
    }

    @Override // org.slf4j.event.LoggingEvent
    public List<Object> getArguments() {
        return this.e;
    }

    @Override // org.slf4j.event.LoggingEvent
    public String getCallerBoundary() {
        return this.j;
    }

    @Override // org.slf4j.event.LoggingEvent
    public List<KeyValuePair> getKeyValuePairs() {
        return this.f;
    }

    @Override // org.slf4j.event.LoggingEvent
    public Level getLevel() {
        return this.b;
    }

    @Override // org.slf4j.event.LoggingEvent
    public String getLoggerName() {
        return this.a.getName();
    }

    @Override // org.slf4j.event.LoggingEvent
    public List<Marker> getMarkers() {
        return this.d;
    }

    @Override // org.slf4j.event.LoggingEvent
    public String getMessage() {
        return this.c;
    }

    @Override // org.slf4j.event.LoggingEvent
    public String getThreadName() {
        return this.h;
    }

    @Override // org.slf4j.event.LoggingEvent
    public Throwable getThrowable() {
        return this.g;
    }

    @Override // org.slf4j.event.LoggingEvent
    public long getTimeStamp() {
        return this.i;
    }

    public void setCallerBoundary(String str) {
        this.j = str;
    }

    public void setMessage(String str) {
        this.c = str;
    }

    public void setThrowable(Throwable th) {
        this.g = th;
    }

    public void setTimeStamp(long j) {
        this.i = j;
    }
}
