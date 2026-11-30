package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.target.TargetExtension;
import com.adobe.marketing.mobile.target.o;
import com.adobe.marketing.mobile.target.v;
import ed.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Target {
    private static boolean b = false;
    public static final Class<? extends Extension> a = TargetExtension.class;
    private static final ConcurrentHashMap<String, v> c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Target$1, reason: invalid class name */
    class AnonymousClass1 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass1(AdobeCallbackWithError adobeCallbackWithError, AdobeCallback adobeCallback) {
            this.a = adobeCallbackWithError;
            this.b = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (!td.h.a(mapO)) {
                this.b.b(td.b.q(mapO, "prefetcherror", null));
            } else {
                AdobeCallbackWithError adobeCallbackWithError = this.a;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.a(AdobeError.c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Target$2, reason: invalid class name */
    class AnonymousClass2 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass2(AdobeCallbackWithError adobeCallbackWithError, AdobeCallback adobeCallback) {
            this.a = adobeCallbackWithError;
            this.b = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (!td.h.a(mapO)) {
                this.b.b((String) mapO.get("thirdpartyid"));
            } else {
                AdobeCallbackWithError adobeCallbackWithError = this.a;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.a(AdobeError.c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Target$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass3(AdobeCallbackWithError adobeCallbackWithError, AdobeCallback adobeCallback) {
            this.a = adobeCallbackWithError;
            this.b = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (!td.h.a(mapO)) {
                this.b.b((String) mapO.get("tntid"));
            } else {
                AdobeCallbackWithError adobeCallbackWithError = this.a;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.a(AdobeError.c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Target$4, reason: invalid class name */
    class AnonymousClass4 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass4(AdobeCallbackWithError adobeCallbackWithError, AdobeCallback adobeCallback) {
            this.a = adobeCallbackWithError;
            this.b = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (!td.h.a(mapO)) {
                this.b.b((String) mapO.get("sessionid"));
            } else {
                AdobeCallbackWithError adobeCallbackWithError = this.a;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.a(AdobeError.c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Target$5, reason: invalid class name */
    class AnonymousClass5 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallbackWithError a;
        final /* synthetic */ AdobeCallback b;

        AnonymousClass5(AdobeCallbackWithError adobeCallbackWithError, AdobeCallback adobeCallback) {
            this.a = adobeCallbackWithError;
            this.b = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            AdobeCallbackWithError adobeCallbackWithError = this.a;
            if (adobeCallbackWithError != null) {
                adobeCallbackWithError.a(adobeError);
            }
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            Map<String, Object> mapO = event.o();
            if (!td.h.a(mapO)) {
                this.b.b(td.b.v(Object.class, mapO, "responsedata", null));
            } else {
                AdobeCallbackWithError adobeCallbackWithError = this.a;
                if (adobeCallbackWithError != null) {
                    adobeCallbackWithError.a(AdobeError.c);
                }
            }
        }
    }

    static final class EventDataKeys {
        private EventDataKeys() {
        }
    }

    static final class EventName {
        private EventName() {
        }
    }

    static final class EventSource {
        private EventSource() {
        }
    }

    static final class EventType {
        private EventType() {
        }
    }

    private Target() {
    }

    public static /* synthetic */ void a(Event event) {
        String strE;
        if (event.q().equals("TargetRequestResponse")) {
            Map<String, Object> mapO = event.o();
            if (td.h.a(mapO)) {
                t.a("Target", "Target", "Cannot find target request, response event data is null or empty.", new Object[0]);
                return;
            }
            String strE2 = null;
            try {
                strE = td.b.e(mapO, "responseEventId");
            } catch (td.c e) {
                t.a("Target", "Target", "Cannot find target request, responseEventId is invalid (%s).", e.getLocalizedMessage());
                strE = null;
            }
            if (m.a(strE)) {
                t.a("Target", "Target", "Cannot find target request, responseEventId is not available.", new Object[0]);
                return;
            }
            try {
                strE2 = td.b.e(mapO, "responsePairId");
            } catch (td.c e2) {
                t.a("Target", "Target", "Cannot find target request, responsePairId is invalid (%s).", e2.getLocalizedMessage());
            }
            if (m.a(strE2)) {
                t.a("Target", "Target", "Cannot find target request, responsePairId is not available.", new Object[0]);
                return;
            }
            String str = strE + "-" + strE2;
            v vVar = c.get(str);
            if (vVar == null) {
                t.f("Target", "Target", "Missing target request for (%s)", str);
                return;
            }
            AdobeCallback<String> adobeCallbackB = vVar.b();
            vVar.c();
            if (adobeCallbackB != null) {
                try {
                    adobeCallbackB.b(td.b.q(mapO, "content", vVar.d()));
                } catch (Exception e3) {
                    t.f("Target", "Target", "Exception (%s) when calling provided AdobeCallback.", e3.getLocalizedMessage());
                }
            }
        }
    }

    public static String b() {
        return "3.0.2";
    }

    private static void c() {
        if (b) {
            return;
        }
        MobileCore.k("com.adobe.eventType.target", "com.adobe.eventSource.responseContent", new AdobeCallback() { // from class: com.adobe.marketing.mobile.j
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void b(Object obj) {
                Target.a((Event) obj);
            }
        });
        b = true;
    }

    public static void d(List<v> list, o oVar) {
        if (list == null || list.isEmpty()) {
            t.f("Target", "Target", "Failed to retrieve Target location content (%s).", "The provided request list for mboxes is empty or null");
            return;
        }
        ArrayList<v> arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        for (v vVar : arrayList) {
            if (vVar != null) {
                AdobeCallback<String> adobeCallbackB = vVar.b();
                vVar.c();
                if (m.a(vVar.e())) {
                    t.f("Target", "Target", "Failed to retrieve Target location content (%s), returning default content.", "Mbox name must not be empty or null");
                    String strD = vVar.d();
                    if (adobeCallbackB != null) {
                        adobeCallbackB.b(strD);
                    }
                } else {
                    String string = UUID.randomUUID().toString();
                    vVar.h(string);
                    map.put(string, vVar);
                    arrayList2.add(vVar.i());
                }
            }
        }
        if (arrayList2.isEmpty()) {
            t.f("Target", "Target", "Failed to retrieve Target location content (%s).", "The provided request list for mboxes does not contain valid requests");
            return;
        }
        c();
        HashMap map2 = new HashMap();
        map2.put("request", arrayList2);
        if (oVar != null) {
            map2.put("targetparams", oVar.g());
        }
        Event eventA = new Event.Builder("TargetLoadRequest", "com.adobe.eventType.target", "com.adobe.eventSource.requestContent").d(map2).a();
        for (Map.Entry entry : map.entrySet()) {
            c.put(eventA.x() + "-" + ((String) entry.getKey()), (v) entry.getValue());
        }
        MobileCore.d(eventA);
    }
}
