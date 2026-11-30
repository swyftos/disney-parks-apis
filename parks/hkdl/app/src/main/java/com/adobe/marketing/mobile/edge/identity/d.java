package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.MobileCore;
import ed.t;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class d {
    public static final Class<? extends Extension> a = IdentityExtension.class;

    class a implements AdobeCallbackWithError<Event> {
        final /* synthetic */ AdobeCallback a;

        a(AdobeCallback adobeCallback) {
            this.a = adobeCallback;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(AdobeError adobeError) {
            d.c(this.a, adobeError);
            t.a("EdgeIdentity", "Identity", String.format("Failed to dispatch %s event: Error : %s.", "Edge Identity Request ECID", adobeError.a()), new Object[0]);
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Event event) {
            if (event == null || event.o() == null) {
                d.c(this.a, AdobeError.c);
                return;
            }
            l lVarF = l.f(event.o());
            if (lVarF == null) {
                t.a("EdgeIdentity", "Identity", "Failed to read IdentityMap from response event, invoking error callback with AdobeError.UNEXPECTED_ERROR", new Object[0]);
                d.c(this.a, AdobeError.c);
                return;
            }
            List<k> listG = lVarF.g("ECID");
            if (listG == null || listG.isEmpty() || listG.get(0).b() == null) {
                this.a.b("");
            } else {
                this.a.b(listG.get(0).b());
            }
        }
    }

    public static void b(AdobeCallback<String> adobeCallback) {
        if (adobeCallback == null) {
            t.a("EdgeIdentity", "Identity", "Unexpected null callback, provide a callback to retrieve current ECID.", new Object[0]);
        } else {
            MobileCore.e(new Event.Builder("Edge Identity Request ECID", "com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.requestIdentity").a(), 500L, new a(adobeCallback));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void c(AdobeCallback<T> adobeCallback, AdobeError adobeError) {
        if (adobeCallback == null) {
            return;
        }
        AdobeCallbackWithError adobeCallbackWithError = adobeCallback instanceof AdobeCallbackWithError ? (AdobeCallbackWithError) adobeCallback : null;
        if (adobeCallbackWithError != null) {
            adobeCallbackWithError.a(adobeError);
        }
    }

    public static void d(l lVar) {
        if (lVar == null || lVar.h()) {
            t.a("EdgeIdentity", "Identity", "Unable to updateIdentities, IdentityMap is null or empty", new Object[0]);
        } else {
            MobileCore.d(new Event.Builder("Edge Identity Update Identities", "com.adobe.eventType.edgeIdentity", "com.adobe.eventSource.updateIdentity").d(lVar.d(false)).a());
        }
    }
}
