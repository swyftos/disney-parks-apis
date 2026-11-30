package com.adobe.marketing.mobile;

import android.content.Intent;
import com.adobe.marketing.mobile.messaging.MessagingExtension;
import com.adobe.marketing.mobile.messaging.d0;
import com.adobe.marketing.mobile.messaging.l0;
import com.adobe.marketing.mobile.messaging.o0;
import com.adobe.marketing.mobile.messaging.y;
import ed.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import td.m;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class Messaging {
    public static final Class<? extends Extension> a = MessagingExtension.class;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Messaging$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String a;

        AnonymousClass1(String str) {
            this.a = str;
        }

        public static /* synthetic */ void a(String str, Boolean bool) {
            if (!bool.booleanValue()) {
                t.a("Messaging", "Messaging", "Failed to download updated in-app message definitions. Attempting to show the in-app message anyway.", new Object[0]);
            }
            HashMap map = new HashMap();
            map.put("adb_iam_id", str);
            MobileCore.d(new Event.Builder("Push to in-app", "com.adobe.eventType.rulesEngine", "com.adobe.eventSource.requestContent").d(map).a());
        }

        @Override // java.lang.Runnable
        public void run() {
            t.e("Messaging", "Messaging", "Found an in-app message to show based on user interaction with a push notification. Downloading updated message definitions to ensure availability of the desired in-app message.", new Object[0]);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new o0());
            final String str = this.a;
            Messaging.m(arrayList, new AdobeCallback() { // from class: com.adobe.marketing.mobile.i
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void b(Object obj) {
                    Messaging.AnonymousClass1.a(str, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Messaging$3, reason: invalid class name */
    class AnonymousClass3 implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;

        AnonymousClass3(AdobeCallback adobeCallback) {
            this.a = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            Messaging.h(this.a, adobeError);
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            try {
                Map<String, Object> mapO = event.o();
                if (td.h.a(mapO)) {
                    Messaging.h(this.a, AdobeError.c);
                    return;
                }
                if (mapO.containsKey("responseerror")) {
                    Messaging.h(this.a, Messaging.f(td.b.d(mapO, "responseerror")));
                    return;
                }
                Map<o0, List<d0>> map = new HashMap<>();
                List listU = td.b.u(Object.class, mapO, "propositions", Collections.EMPTY_LIST);
                if (listU != null && !listU.isEmpty()) {
                    Iterator it = listU.iterator();
                    while (it.hasNext()) {
                        d0 d0VarA = d0.a((Map) it.next());
                        if (d0VarA != null) {
                            map = y.f(y.e(d0VarA.f()), d0VarA, map);
                        }
                    }
                    this.a.b(map);
                    return;
                }
                Messaging.h(this.a, AdobeError.c);
            } catch (td.c unused) {
                Messaging.h(this.a, AdobeError.c);
            }
        }
    }

    private static class ExecutorHolder {
        static final ExecutorService a = Executors.newSingleThreadExecutor();

        private ExecutorHolder() {
        }
    }

    private Messaging() {
    }

    public static boolean d(Intent intent, String str, Map<String, String> map) {
        if (intent == null) {
            t.f("Messaging", "Messaging", "Failed to add push tracking details as intent is null.", new Object[0]);
            return false;
        }
        if (m.a(str)) {
            t.f("Messaging", "Messaging", "Failed to add push tracking details as MessageId is null.", new Object[0]);
            return false;
        }
        if (td.h.a(map)) {
            t.f("Messaging", "Messaging", "Failed to add push tracking details as data is null or empty.", new Object[0]);
            return false;
        }
        intent.putExtra("messageId", str);
        String str2 = map.get("_xdm");
        if (str2 == null || str2.isEmpty()) {
            t.f("Messaging", "Messaging", "XDM data is not added as push tracking details to the intent, XDM data is null or empty", new Object[0]);
            return true;
        }
        intent.putExtra("adobe_xdm", str2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(l0 l0Var, AdobeCallback<l0> adobeCallback) {
        if (adobeCallback != null) {
            adobeCallback.b(l0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AdobeError f(int i) {
        if (i == 0) {
            return AdobeError.c;
        }
        if (i == 1) {
            return AdobeError.d;
        }
        if (i != 2) {
            return i != 11 ? AdobeError.c : AdobeError.k;
        }
        return AdobeError.e;
    }

    public static String g() {
        return "3.5.1";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(AdobeCallback<?> adobeCallback, AdobeError adobeError) {
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.a(adobeError);
        }
    }

    private static ExecutorService i() {
        return ExecutorHolder.a;
    }

    public static void j(Intent intent, boolean z, String str) {
        k(intent, z, str, null);
    }

    public static void k(Intent intent, boolean z, String str, final AdobeCallback<l0> adobeCallback) {
        if (intent == null) {
            t.f("Messaging", "Messaging", "Failed to track notification interactions, intent provided is null", new Object[0]);
            e(l0.INVALID_INTENT, adobeCallback);
            return;
        }
        String stringExtra = intent.getStringExtra("messageId");
        if (m.a(stringExtra)) {
            stringExtra = intent.getStringExtra("google.message_id");
            if (m.a(stringExtra)) {
                t.f("Messaging", "Messaging", "Failed to track notification interactions, message id provided is null", new Object[0]);
                e(l0.INVALID_MESSAGE_ID, adobeCallback);
                return;
            }
        }
        String stringExtra2 = intent.getStringExtra("adobe_xdm");
        if (m.a(stringExtra2)) {
            t.f("Messaging", "Messaging", "No tracking data found in the intent, Ignoring to track AJO notification interactions.", new Object[0]);
            e(l0.NO_TRACKING_DATA, adobeCallback);
            return;
        }
        String stringExtra3 = intent.getStringExtra("adb_iam_id");
        if (!m.a(stringExtra3)) {
            i().submit(new AnonymousClass1(stringExtra3));
        }
        HashMap map = new HashMap();
        map.put("messageId", stringExtra);
        map.put("applicationOpened", Boolean.valueOf(z));
        map.put("adobe_xdm", stringExtra2);
        if (m.a(str)) {
            map.put("eventType", "pushTracking.applicationOpened");
        } else {
            map.put("actionId", str);
            map.put("eventType", "pushTracking.customAction");
        }
        MobileCore.e(new Event.Builder("Push notification interaction event", "com.adobe.eventType.messaging", "com.adobe.eventSource.requestContent").d(map).a(), 5000L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Messaging.2
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void a(AdobeError adobeError) {
                Messaging.e(l0.UNKNOWN_ERROR, adobeCallback);
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(Event event) {
                Map<String, Object> mapO = event.o();
                if (td.h.a(mapO)) {
                    Messaging.e(l0.UNKNOWN_ERROR, adobeCallback);
                    return;
                }
                try {
                    Messaging.e(l0.fromInt(td.b.d(mapO, "pushTrackingStatus")), adobeCallback);
                } catch (td.c unused) {
                    Messaging.e(l0.UNKNOWN_ERROR, adobeCallback);
                }
            }
        });
    }

    public static void l() {
        HashMap map = new HashMap();
        map.put("refreshmessages", Boolean.TRUE);
        MobileCore.d(new Event.Builder("Refresh in-app messages", "com.adobe.eventType.messaging", "com.adobe.eventSource.requestContent").d(map).a());
    }

    public static void m(List<o0> list, AdobeCallback<Boolean> adobeCallback) {
        if (list == null || list.isEmpty()) {
            t.f("Messaging", "Messaging", "Cannot update propositions as the provided list of surfaces is empty", new Object[0]);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : list) {
            if (o0Var.d()) {
                arrayList.add(o0Var.e());
            }
        }
        if (arrayList.isEmpty()) {
            t.f("Messaging", "Messaging", "Cannot update propositions as the provided list of surfaces has no valid items.", new Object[0]);
            return;
        }
        HashMap map = new HashMap();
        map.put("updatepropositions", Boolean.TRUE);
        map.put("surfaces", arrayList);
        Event eventA = new Event.Builder("Update propositions", "com.adobe.eventType.messaging", "com.adobe.eventSource.requestContent").d(map).a();
        if (adobeCallback != null) {
            MessagingExtension.l(new com.adobe.marketing.mobile.messaging.b(eventA.x(), adobeCallback));
        }
        MobileCore.d(eventA);
    }
}
