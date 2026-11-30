package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.n;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class AgentHealthException extends HarvestableArray {
    private final AtomicLong count;
    private String exceptionClass;
    private Map<String, String> extras;
    private String message;
    private StackTraceElement[] stackTrace;
    private String threadName;

    public AgentHealthException(Exception exc) {
        this(exc, Thread.currentThread().getName());
    }

    private n extrasToJson() {
        n nVar = new n();
        Map<String, String> map = this.extras;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                nVar.q(entry.getKey(), SafeJsonPrimitive.factory(entry.getValue()));
            }
        }
        return nVar;
    }

    private h stackTraceToJson() {
        h hVar = new h();
        for (StackTraceElement stackTraceElement : this.stackTrace) {
            hVar.q(SafeJsonPrimitive.factory(stackTraceElement.toString()));
        }
        return hVar;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public h asJsonArray() {
        h hVar = new h();
        hVar.q(SafeJsonPrimitive.factory(this.exceptionClass));
        String str = this.message;
        if (str == null) {
            str = "";
        }
        hVar.q(SafeJsonPrimitive.factory(str));
        hVar.q(SafeJsonPrimitive.factory(this.threadName));
        hVar.q(stackTraceToJson());
        hVar.q(SafeJsonPrimitive.factory(Long.valueOf(this.count.get())));
        hVar.q(extrasToJson());
        return hVar;
    }

    public long getCount() {
        return this.count.get();
    }

    public String getExceptionClass() {
        return this.exceptionClass;
    }

    public Map<String, String> getExtras() {
        return this.extras;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSourceClass() {
        return this.stackTrace[0].getClassName();
    }

    public String getSourceMethod() {
        return this.stackTrace[0].getMethodName();
    }

    public StackTraceElement[] getStackTrace() {
        return this.stackTrace;
    }

    public String getThreadName() {
        return this.threadName;
    }

    public void increment() {
        this.count.getAndIncrement();
    }

    public AgentHealthException(Exception exc, String str) {
        this(exc.getClass().getName(), exc.getMessage(), str, exc.getStackTrace());
    }

    public void increment(long j) {
        this.count.getAndAdd(j);
    }

    public AgentHealthException(String str, String str2, String str3, StackTraceElement[] stackTraceElementArr) {
        this(str, str2, str3, stackTraceElementArr, null);
    }

    public AgentHealthException(String str, String str2, String str3, StackTraceElement[] stackTraceElementArr, Map<String, String> map) {
        this.count = new AtomicLong(1L);
        this.exceptionClass = str;
        this.message = str2;
        this.threadName = str3;
        this.stackTrace = stackTraceElementArr;
        this.extras = map;
    }
}
