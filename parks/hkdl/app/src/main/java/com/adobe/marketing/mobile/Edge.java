package com.adobe.marketing.mobile;

import ed.t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Edge {
    public static final Class<? extends Extension> a = EdgeExtension.class;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Edge$1, reason: invalid class name */
    class AnonymousClass1 extends HashMap<String, Object> {
        AnonymousClass1() {
            put("locationHint", Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Edge$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;

        AnonymousClass2(AdobeCallback adobeCallback) {
            this.a = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            if (adobeError == null) {
                adobeError = AdobeError.c;
            }
            Edge.b(this.a, adobeError);
            t.a("Edge", "Edge", "Failed to dispatch %s event: %s.", "Edge Request Location Hint", adobeError.a());
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            if (event == null) {
                Edge.b(this.a, AdobeError.d);
                return;
            }
            Map<String, Object> mapO = event.o();
            if (mapO == null || !mapO.containsKey("locationHint")) {
                Edge.b(this.a, AdobeError.c);
                return;
            }
            try {
                this.a.b(td.b.e(mapO, "locationHint"));
            } catch (td.c e) {
                Edge.b(this.a, AdobeError.c);
                t.f("Edge", "Edge", "Failed to parse getLocationHint value to String. %s", e.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Edge$3, reason: invalid class name */
    class AnonymousClass3 extends HashMap<String, Object> {
        final /* synthetic */ String a;

        AnonymousClass3(String str) {
            this.a = str;
            put("locationHint", str);
        }
    }

    private Edge() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void b(AdobeCallback<T> adobeCallback, AdobeError adobeError) {
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.a(adobeError);
        }
    }

    public static void c(ExperienceEvent experienceEvent, EdgeCallback edgeCallback) {
        if (experienceEvent == null) {
            t.f("Edge", "Edge", "sendEvent API cannot make the request, the ExperienceEvent should not be null.", new Object[0]);
            return;
        }
        if (td.h.a(experienceEvent.e())) {
            t.f("Edge", "Edge", "sendEvent API cannot make the request with null/empty XDM data.", new Object[0]);
            return;
        }
        Map<String, Object> mapF = experienceEvent.f();
        if (td.h.a(mapF)) {
            t.f("Edge", "Edge", "sendEvent API cannot make the request with null/empty event data.", new Object[0]);
            return;
        }
        Event eventA = new Event.Builder("AEP Request Event", "com.adobe.eventType.edge", "com.adobe.eventSource.requestContent").d(mapF).a();
        CompletionCallbacksManager.b().c(eventA.x(), edgeCallback);
        MobileCore.d(eventA);
    }
}
