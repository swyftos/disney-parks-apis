package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsExtension;
import ed.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Analytics {
    public static final Class<? extends Extension> a = AnalyticsExtension.class;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Analytics$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;
        final /* synthetic */ AdobeCallbackWithError b;

        AnonymousClass1(AdobeCallback adobeCallback, AdobeCallbackWithError adobeCallbackWithError) {
            this.a = adobeCallback;
            this.b = adobeCallbackWithError;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.b;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            this.a.b(mapO != null ? td.b.q(mapO, "aid", null) : null);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Analytics$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;
        final /* synthetic */ AdobeCallbackWithError b;

        AnonymousClass3(AdobeCallback adobeCallback, AdobeCallbackWithError adobeCallbackWithError) {
            this.a = adobeCallback;
            this.b = adobeCallbackWithError;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.b;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            this.a.b(mapO != null ? td.b.q(mapO, "vid", null) : null);
        }
    }

    private Analytics() {
    }

    public static String a() {
        return "3.0.2";
    }

    public static void b(final AdobeCallback<Long> adobeCallback) {
        if (adobeCallback == null) {
            return;
        }
        final AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        HashMap map = new HashMap();
        map.put("getqueuesize", Boolean.TRUE);
        MobileCore.e(new Event.Builder("GetQueueSize", "com.adobe.eventType.analytics", "com.adobe.eventSource.requestContent").d(map).a(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Analytics.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void a(AdobeError adobeError) {
                AdobeCallbackWithError adobeCallbackWithError2 = adobeCallbackWithError;
                if (adobeCallbackWithError2 != null) {
                    adobeCallbackWithError2.a(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(Event event) {
                Map<String, Object> mapO = event.o();
                adobeCallback.b(Long.valueOf(mapO != null ? td.b.p(mapO, "queuesize", 0L) : 0L));
            }
        });
        t.a("Analytics", "Analytics", "getQueueSize - Get hits queue size request event was sent", new Object[0]);
    }

    public static void c() {
        HashMap map = new HashMap();
        map.put("forcekick", Boolean.TRUE);
        MobileCore.d(new Event.Builder("ForceKickHits", "com.adobe.eventType.analytics", "com.adobe.eventSource.requestContent").d(map).a());
        t.a("Analytics", "Analytics", "sendQueuedHits - Kick all hits event was sent", new Object[0]);
    }
}
