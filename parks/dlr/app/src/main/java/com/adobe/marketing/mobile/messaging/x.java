package com.adobe.marketing.mobile.messaging;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class x implements vd.e {
    x() {
    }

    private Map<String, String> j(String str) {
        if (ae.m.a(str)) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            if (!ae.m.a(str2)) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    private static String k(pd.p pVar) {
        if (pVar instanceof pd.t) {
            return ((pd.t) pVar).getReason();
        }
        if (pVar instanceof pd.f) {
            return ((pd.f) pVar).getReason();
        }
        return null;
    }

    @Override // pd.q
    public void a(pd.m<pd.j> mVar, pd.p pVar) {
        c0.b bVar = (c0.b) c0.c().d(((pd.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            String strK = k(pVar);
            if (!ae.m.a(strK) && bVar.d()) {
                bVar.g(strK, MessagingEdgeEventType.SUPPRESS_DISPLAY);
            }
            bVar.e(strK, MessagingEdgeEventType.SUPPRESS_DISPLAY);
        }
        ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message failed to show.", new Object[0]);
    }

    @Override // vd.e
    public boolean c(pd.m<pd.j> mVar, String str) {
        ld.t.e("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen overrideUrlLoad callback received with url (%s)", str);
        if (ae.m.a(str)) {
            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Cannot process provided URL string, it is null or empty.", new Object[0]);
            return true;
        }
        try {
            URI uri = new URI(str);
            if (!"adbinapp".equals(uri.getScheme())) {
                ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Invalid message scheme found in URI. (%s)", str);
                return false;
            }
            try {
                Map<String, String> mapJ = j(URLDecoder.decode(uri.getQuery(), StandardCharsets.UTF_8.toString()));
                c0.b bVar = (c0.b) c0.c().d(((pd.j) mVar.getInAppMessage()).getId());
                if (!ae.h.a(mapJ)) {
                    String strRemove = mapJ.remove(TextModalViewModel.CODE_POINT_INTERACTION);
                    if (bVar != null && !ae.m.a(strRemove)) {
                        ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Tracking message interaction (%s)", strRemove);
                        MessagingEdgeEventType messagingEdgeEventType = MessagingEdgeEventType.INTERACT;
                        bVar.g(strRemove, messagingEdgeEventType);
                        bVar.e(strRemove, messagingEdgeEventType);
                    }
                    String strRemove2 = mapJ.remove("link");
                    if (!ae.m.a(strRemove2)) {
                        if (strRemove2.startsWith("js")) {
                            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Evaluating javascript (%s)", strRemove2);
                            ((pd.j) mVar.getInAppMessage()).c().a(strRemove2, new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.w
                                @Override // com.adobe.marketing.mobile.AdobeCallback
                                public final void b(Object obj) {
                                    ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Javascript evaluation completed with result: %s", (String) obj);
                                }
                            });
                        } else {
                            if (!mapJ.isEmpty()) {
                                for (Map.Entry<String, String> entry : mapJ.entrySet()) {
                                    strRemove2 = strRemove2.concat("&").concat(entry.getKey()).concat("=").concat(entry.getValue());
                                }
                            }
                            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Loading deeplink (%s)", strRemove2);
                            l(strRemove2);
                        }
                    }
                }
                String host = uri.getHost();
                if ((host.equals("dismiss") || host.equals("cancel")) && bVar != null) {
                    bVar.c();
                }
                return true;
            } catch (UnsupportedEncodingException | NullPointerException unused) {
                ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "UnsupportedEncodingException occurred when decoding query parameters %s.", uri.getQuery());
                return false;
            }
        } catch (URISyntaxException e) {
            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Invalid message URI found (%s), exception is: %s.", str, e.getMessage());
            return true;
        }
    }

    @Override // pd.q
    public void d(pd.m<pd.j> mVar) {
        c0.b bVar = (c0.b) c0.c().d(((pd.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g(null, MessagingEdgeEventType.DISMISS);
            }
            bVar.e(null, MessagingEdgeEventType.DISMISS);
        }
        ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message dismissed.", new Object[0]);
    }

    @Override // vd.e
    public void e(pd.m<pd.j> mVar) {
        c0.b bVar = (c0.b) y.c(mVar);
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g("backPress", MessagingEdgeEventType.INTERACT);
            }
            bVar.e("backPress", MessagingEdgeEventType.INTERACT);
        }
    }

    @Override // pd.q
    public void f(pd.m<pd.j> mVar) {
        c0.b bVar = (c0.b) c0.c().d(((pd.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g(null, MessagingEdgeEventType.DISPLAY);
            }
            bVar.e(null, MessagingEdgeEventType.DISPLAY);
        }
        ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message shown.", new Object[0]);
    }

    @Override // pd.q
    public void g(pd.m<pd.j> mVar) {
        ld.t.e("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message hidden.", new Object[0]);
    }

    void l(String str) {
        if (ae.m.a(str)) {
            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Will not openURL, url is null or empty.", new Object[0]);
            return;
        }
        yd.a aVarJ = ld.k0.f().j();
        if (aVarJ == null || !aVarJ.a(str)) {
            ld.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Could not open URL (%s)", str);
        }
    }
}
