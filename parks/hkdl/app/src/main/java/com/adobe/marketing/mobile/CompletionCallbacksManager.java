package com.adobe.marketing.mobile;

import android.util.Log;
import ed.t;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class CompletionCallbacksManager {
    private final ConcurrentMap<String, EdgeCallback> a;
    private final ConcurrentMap<String, List<EdgeEventHandle>> b;

    private static class SingletonHelper {
        private static final CompletionCallbacksManager a = new CompletionCallbacksManager();

        private SingletonHelper() {
        }
    }

    static CompletionCallbacksManager b() {
        return SingletonHelper.a;
    }

    void a(String str, EdgeEventHandle edgeEventHandle) {
        if (m.a(str) || edgeEventHandle == null) {
            return;
        }
        this.b.putIfAbsent(str, new ArrayList());
        this.b.get(str).add(edgeEventHandle);
    }

    void c(String str, EdgeCallback edgeCallback) {
        if (edgeCallback == null) {
            return;
        }
        if (m.a(str)) {
            t.f("Edge", "CompletionCallbacksManager", "Failed to register response callback because of null/empty event id.", new Object[0]);
            return;
        }
        t.e("Edge", "CompletionCallbacksManager", "Registering callback for Edge response with unique id " + str, new Object[0]);
        this.a.put(str, edgeCallback);
    }

    void d(String str) {
        if (m.a(str)) {
            return;
        }
        EdgeCallback edgeCallbackRemove = this.a.remove(str);
        if (edgeCallbackRemove != null) {
            List<EdgeEventHandle> arrayList = this.b.get(str);
            if (arrayList == null) {
                try {
                    arrayList = new ArrayList<>();
                } catch (Exception e) {
                    t.f("Edge", "CompletionCallbacksManager", "Exception thrown when invoking completion callback for request event id %s: %s", str, Log.getStackTraceString(e));
                }
            }
            edgeCallbackRemove.a(arrayList);
            t.e("Edge", "CompletionCallbacksManager", "Removing callback for Edge response with request event id " + str, new Object[0]);
        }
        this.b.remove(str);
    }

    private CompletionCallbacksManager() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
    }
}
