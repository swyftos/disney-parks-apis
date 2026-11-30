package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.identity.IdentityExtension;
import ed.t;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class Identity {
    public static final Class<? extends Extension> a = IdentityExtension.class;

    private static final class IdentityEventDataKeys {
        private IdentityEventDataKeys() {
        }
    }

    private Identity() {
    }

    private static <T> void b(Map<String, Object> map, final AdobeCallback<T> adobeCallback, final AdobeCallback<Event> adobeCallback2) {
        Event eventA = map == null ? new Event.Builder("IdentityRequestIdentity", "com.adobe.eventType.identity", "com.adobe.eventSource.requestIdentity").a() : new Event.Builder("IdentityRequestIdentity", "com.adobe.eventType.identity", "com.adobe.eventSource.requestIdentity").d(map).a();
        MobileCore.e(eventA, 500L, new AdobeCallbackWithError<Event>() { // from class: com.adobe.marketing.mobile.Identity.1
            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void a(AdobeError adobeError) {
                AdobeCallback adobeCallback3 = adobeCallback;
                if (adobeCallback3 instanceof AdobeCallbackWithError) {
                    ((AdobeCallbackWithError) adobeCallback3).a(adobeError);
                }
            }

            @Override // com.adobe.marketing.mobile.AdobeCallback
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(Event event) {
                adobeCallback2.b(event);
            }
        });
        t.e("Identity", "Identity", "createIdentityRequestWithOneTimeCallbackWithCallbackParam : Identity request event has been added to the event hub : %s", eventA);
    }

    public static String c() {
        return "3.0.2";
    }

    public static void d(final AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            t.f("Identity", "Identity", "getIdentifiers : callback shouldn't be null.", new Object[0]);
        } else {
            t.e("Identity", "Identity", "getExperienceCloudId : Processing the request to get ECID.", new Object[0]);
            b(null, adobeCallback, new AdobeCallback() { // from class: com.adobe.marketing.mobile.h
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void b(Object obj) {
                    adobeCallback.b(td.b.q(((Event) obj).o(), "mid", ""));
                }
            });
        }
    }
}
