package com.newrelic.agent.android.harvest.crash;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.h;
import com.newrelic.com.google.gson.k;
import com.newrelic.com.google.gson.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadInfo extends HarvestableObject {
    protected boolean crashed;
    protected StackTraceElement[] stackTrace;
    protected String state;
    protected long threadId;
    protected String threadName;
    protected int threadPriority;

    public ThreadInfo() {
    }

    public static List<ThreadInfo> extractThreads(Throwable th) {
        return new ThreadInfo(th).allThreads();
    }

    private h getStackAsJson() {
        h hVar = new h();
        for (StackTraceElement stackTraceElement : this.stackTrace) {
            n nVar = new n();
            if (stackTraceElement.getFileName() != null) {
                nVar.q("fileName", SafeJsonPrimitive.factory(stackTraceElement.getFileName()));
            }
            nVar.q(HexAttribute.HEX_ATTR_CLASS_NAME, SafeJsonPrimitive.factory(stackTraceElement.getClassName()));
            nVar.q(HexAttribute.HEX_ATTR_METHOD_NAME, SafeJsonPrimitive.factory(stackTraceElement.getMethodName()));
            nVar.q("lineNumber", SafeJsonPrimitive.factory(Integer.valueOf(stackTraceElement.getLineNumber())));
            hVar.q(nVar);
        }
        return hVar;
    }

    public static ThreadInfo newFromJson(n nVar) {
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.crashed = nVar.u("crashed").a();
        threadInfo.state = nVar.u("state").j();
        threadInfo.threadId = nVar.u("threadNumber").i();
        threadInfo.threadName = nVar.u("threadId").j();
        threadInfo.threadPriority = nVar.u("priority").d();
        threadInfo.stackTrace = threadInfo.stackTraceFromJson(nVar.u("stack").e());
        return threadInfo;
    }

    public List<ThreadInfo> allThreads() {
        ArrayList arrayList = new ArrayList();
        long threadId = getThreadId();
        arrayList.add(this);
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (key.getId() != threadId) {
                arrayList.add(new ThreadInfo(key, value));
            }
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public n asJsonObject() {
        n nVar = new n();
        nVar.q("crashed", SafeJsonPrimitive.factory(Boolean.valueOf(this.crashed)));
        nVar.q("state", SafeJsonPrimitive.factory(this.state));
        nVar.q("threadNumber", SafeJsonPrimitive.factory(Long.valueOf(this.threadId)));
        nVar.q("threadId", SafeJsonPrimitive.factory(this.threadName));
        nVar.q("priority", SafeJsonPrimitive.factory(Integer.valueOf(this.threadPriority)));
        nVar.q("stack", getStackAsJson());
        return nVar;
    }

    public long getThreadId() {
        return this.threadId;
    }

    public List<ThreadInfo> newListFromJson(h hVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<k> it = hVar.iterator();
        while (it.hasNext()) {
            arrayList.add(newFromJson(it.next().g()));
        }
        return arrayList;
    }

    public StackTraceElement[] stackTraceFromJson(h hVar) {
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[hVar.size()];
        int i = 0;
        for (k kVar : hVar) {
            stackTraceElementArr[i] = new StackTraceElement(kVar.g().u(HexAttribute.HEX_ATTR_CLASS_NAME).j(), kVar.g().u(HexAttribute.HEX_ATTR_METHOD_NAME).j(), kVar.g().u("fileName") != null ? kVar.g().u("fileName").j() : "unknown", kVar.g().u("lineNumber").d());
            i++;
        }
        return stackTraceElementArr;
    }

    public ThreadInfo(Throwable th) {
        this(Thread.currentThread(), th.getStackTrace());
        this.crashed = true;
    }

    public ThreadInfo(Thread thread, StackTraceElement[] stackTraceElementArr) {
        this.crashed = false;
        this.threadId = thread.getId();
        this.threadName = thread.getName();
        this.threadPriority = thread.getPriority();
        this.state = thread.getState().toString();
        this.stackTrace = stackTraceElementArr;
    }
}
