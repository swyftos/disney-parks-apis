package com.adobe.marketing.mobile;

import android.app.Activity;
import android.app.Application;
import ed.k0;
import ed.t;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import rc.q;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class MobileCore {

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCore$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;

        AnonymousClass1(AdobeCallback adobeCallback) {
            this.a = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallback adobeCallback = this.a;
            if (adobeCallback instanceof AdobeCallbackWithError) {
                ((AdobeCallbackWithError) adobeCallback).a(AdobeError.d);
            } else {
                adobeCallback.b(null);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            this.a.b(MobilePrivacyStatus.fromString(td.b.q(event.o(), "global.privacy", null)));
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCore$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;

        AnonymousClass2(AdobeCallback adobeCallback) {
            this.a = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallback adobeCallback = this.a;
            if (adobeCallback instanceof AdobeCallbackWithError) {
                ((AdobeCallbackWithError) adobeCallback).a(AdobeError.d);
            } else {
                adobeCallback.b("{}");
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            this.a.b(td.b.q(event.o(), "config.allIdentifiers", "{}"));
        }
    }

    private MobileCore() {
    }

    static void a(Activity activity) {
        Map<String, Object> mapC = pc.b.c(activity);
        if (mapC == null || mapC.isEmpty()) {
            t.a("MobileCore", "MobileCore", "collectData: Could not dispatch generic data event, data is null or empty.", new Object[0]);
        } else {
            d(new Event.Builder("Collect Data", "com.adobe.eventType.generic.data", "com.adobe.eventSource.os").d(mapC).a());
        }
    }

    public static void b(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            t.b("MobileCore", "MobileCore", "Could not trigger PII, the data is null or empty.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("contextdata", map);
        d(new Event.Builder("Collect PII", "com.adobe.eventType.generic.pii", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void c(String str) {
        if (str == null) {
            t.b("MobileCore", "MobileCore", "configureWithAppID failed - appId is null.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("config.appId", str);
        d(new Event.Builder("Configure with App ID", "com.adobe.eventType.configuration", "com.adobe.eventSource.requestContent").d(map).a());
    }

    public static void d(Event event) {
        if (event == null) {
            t.b("MobileCore", "MobileCore", "Failed to dispatchEvent - event is null", new Object[0]);
        } else {
            q.INSTANCE.a().E(event);
        }
    }

    public static void e(Event event, long j, AdobeCallbackWithError<Event> adobeCallbackWithError) {
        if (adobeCallbackWithError == null) {
            t.b("MobileCore", "MobileCore", "Failed to dispatchEventWithResponseCallback - callback is null", new Object[0]);
            return;
        }
        if (event == null) {
            t.b("MobileCore", "MobileCore", "Failed to dispatchEventWithResponseCallback - event is null", new Object[0]);
            adobeCallbackWithError.a(AdobeError.c);
        } else {
            q.Companion aVar = q.INSTANCE;
            aVar.a().g0(event, j, adobeCallbackWithError);
            aVar.a().E(event);
        }
    }

    public static String f() {
        WrapperType wrapperTypeV = q.INSTANCE.a().V();
        if (wrapperTypeV == WrapperType.NONE) {
            return "3.5.0";
        }
        return "3.5.0-" + wrapperTypeV.getWrapperTag();
    }

    public static Application g() {
        return k0.f().a().b();
    }

    public static int h() {
        return pc.a.a.a();
    }

    public static void i() {
        HashMap map = new HashMap();
        map.put("action", "pause");
        d(new Event.Builder("Lifecycle Pause", "com.adobe.eventType.generic.lifecycle", "com.adobe.eventSource.requestContent").d(map).a());
    }

    public static void j(Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("action", "start");
        map2.put("additionalcontextdata", map);
        d(new Event.Builder("Lifecycle Resume", "com.adobe.eventType.generic.lifecycle", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void k(String str, String str2, AdobeCallback<Event> adobeCallback) {
        if (adobeCallback == null) {
            t.b("MobileCore", "MobileCore", "Failed to registerEventListener - callback is null", "Unexpected Null Value");
        } else if (str == null || str2 == null) {
            t.b("MobileCore", "MobileCore", "Failed to registerEventListener - event type/source is null", new Object[0]);
        } else {
            q.INSTANCE.a().d0(str, str2, adobeCallback);
        }
    }

    public static void l(List<Class<? extends Extension>> list, AdobeCallback<?> adobeCallback) {
        MobileCoreInitializer.m.f(list, adobeCallback);
    }

    public static void m() {
        d(new Event.Builder("Reset Identities Request", "com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestReset").a());
    }

    public static void n(Application application) {
        if (application == null) {
            t.b("MobileCore", "MobileCore", "setApplication failed - application is null", new Object[0]);
        } else {
            MobileCoreInitializer.m.g(application);
        }
    }

    public static void o(LoggingMode loggingMode) {
        if (loggingMode == null) {
            t.b("MobileCore", "MobileCore", "setLogLevel failed - mode is null", new Object[0]);
        } else {
            t.d(loggingMode);
        }
    }

    public static void p(String str) {
        HashMap map = new HashMap();
        map.put("pushidentifier", str);
        d(new Event.Builder("Set Push Identifier", "com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestContent").d(map).a());
    }

    public static void q(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "";
        }
        map2.put("action", str);
        if (map == null) {
            map = new HashMap<>();
        }
        map2.put("contextdata", map);
        d(new Event.Builder("Analytics Track", "com.adobe.eventType.generic.track", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void r(String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "";
        }
        map2.put("state", str);
        if (map == null) {
            map = new HashMap<>();
        }
        map2.put("contextdata", map);
        d(new Event.Builder("Analytics Track", "com.adobe.eventType.generic.track", "com.adobe.eventSource.requestContent").d(map2).a());
    }

    public static void s(Map<String, Object> map) {
        if (map == null) {
            t.b("MobileCore", "MobileCore", "updateConfiguration failed - configMap is null.", new Object[0]);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("config.update", map);
        d(new Event.Builder("Configuration Update", "com.adobe.eventType.configuration", "com.adobe.eventSource.requestContent").d(map2).a());
    }
}
