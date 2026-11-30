package com.baidu.platform.comapi.logstatistics;

import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.base.logstatistics.NALogStatistics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class LogStatistics {
    private NALogStatistics mAppLog;
    private ArrayList<c> printers;

    private static class b {
        private static final LogStatistics a = new LogStatistics();
    }

    public static LogStatistics getInstance() {
        return b.a;
    }

    private boolean init() {
        if (this.mAppLog != null) {
            return true;
        }
        this.mAppLog = new NALogStatistics();
        return true;
    }

    public static void onAddLog(int i, int i2, String str, String str2) {
        getInstance().print(new com.baidu.platform.comapi.logstatistics.b(i, i2, str, str2));
    }

    public boolean addLog(int i, int i2, String str, String str2) {
        if (this.mAppLog == null) {
            return false;
        }
        if (JNIInitializer.isDebug() || JNIInitializer.isBaseLineRelease()) {
            print(new com.baidu.platform.comapi.logstatistics.b(i, i2, str, str2));
        }
        return this.mAppLog.a(i, i2, SysOSUtil.getInstance().getNetType(), str, str2);
    }

    public void addLogWithMap(int i, int i2, String str, Map<String, Object> map) {
        String json;
        if (map == null || map.size() <= 0) {
            json = null;
        } else {
            JsonBuilder jsonBuilder = new JsonBuilder();
            jsonBuilder.object();
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (obj != null) {
                    jsonBuilder.key(str2).value(obj);
                }
            }
            jsonBuilder.endObject();
            json = jsonBuilder.getJson();
        }
        addLog(i, i2, str, json);
    }

    public void destroy() {
        NALogStatistics nALogStatistics = this.mAppLog;
        if (nALogStatistics != null) {
            nALogStatistics.dispose();
            this.mAppLog = null;
        }
    }

    public boolean print(com.baidu.platform.comapi.logstatistics.b bVar) {
        ArrayList<c> arrayList = this.printers;
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        Iterator<c> it = this.printers.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        return false;
    }

    public void registerPrinter(c cVar) {
        ArrayList<c> arrayList = this.printers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.printers.add(cVar);
            }
        }
    }

    public boolean save() {
        NALogStatistics nALogStatistics = this.mAppLog;
        if (nALogStatistics != null) {
            return nALogStatistics.a();
        }
        return false;
    }

    public void unregisterPrinter(c cVar) {
        ArrayList<c> arrayList = this.printers;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.printers.remove(cVar);
            }
        }
    }

    private LogStatistics() {
        this.mAppLog = null;
        this.printers = new ArrayList<>();
        init();
    }
}
