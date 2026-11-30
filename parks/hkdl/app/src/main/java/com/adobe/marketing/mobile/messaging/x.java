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

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class x implements od.e {
    x() {
    }

    private Map<String, String> j(String str) {
        if (td.m.a(str)) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            if (!td.m.a(str2)) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return map;
    }

    private static String k(id.p pVar) {
        if (pVar instanceof id.t) {
            return ((id.t) pVar).getReason();
        }
        if (pVar instanceof id.f) {
            return ((id.f) pVar).getReason();
        }
        return null;
    }

    @Override // id.q
    public void a(id.m<id.j> mVar) {
        c0.b bVar = (c0.b) c0.c().d(((id.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g(null, MessagingEdgeEventType.DISMISS);
            }
            bVar.e(null, MessagingEdgeEventType.DISMISS);
        }
        ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message dismissed.", new Object[0]);
    }

    @Override // id.q
    public void b(id.m<id.j> mVar) {
        ed.t.e("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message hidden.", new Object[0]);
    }

    @Override // od.e
    public boolean c(id.m<id.j> mVar, String str) {
        ed.t.e("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen overrideUrlLoad callback received with url (%s)", str);
        if (td.m.a(str)) {
            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Cannot process provided URL string, it is null or empty.", new Object[0]);
            return true;
        }
        try {
            URI uri = new URI(str);
            if (!"adbinapp".equals(uri.getScheme())) {
                ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Invalid message scheme found in URI. (%s)", str);
                return false;
            }
            try {
                Map<String, String> mapJ = j(URLDecoder.decode(uri.getQuery(), StandardCharsets.UTF_8.toString()));
                c0.b bVar = (c0.b) c0.c().d(((id.j) mVar.getInAppMessage()).getId());
                if (!td.h.a(mapJ)) {
                    String strRemove = mapJ.remove(TextModalViewModel.CODE_POINT_INTERACTION);
                    if (bVar != null && !td.m.a(strRemove)) {
                        ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Tracking message interaction (%s)", strRemove);
                        MessagingEdgeEventType messagingEdgeEventType = MessagingEdgeEventType.INTERACT;
                        bVar.g(strRemove, messagingEdgeEventType);
                        bVar.e(strRemove, messagingEdgeEventType);
                    }
                    String strRemove2 = mapJ.remove("link");
                    if (!td.m.a(strRemove2)) {
                        if (strRemove2.startsWith("js")) {
                            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Evaluating javascript (%s)", strRemove2);
                            ((id.j) mVar.getInAppMessage()).c().a(strRemove2, new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.w
                                @Override // com.adobe.marketing.mobile.AdobeCallback
                                public final void b(Object obj) {
                                    ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Javascript evaluation completed with result: %s", (String) obj);
                                }
                            });
                        } else {
                            if (!mapJ.isEmpty()) {
                                for (Map.Entry<String, String> entry : mapJ.entrySet()) {
                                    strRemove2 = strRemove2.concat("&").concat(entry.getKey()).concat("=").concat(entry.getValue());
                                }
                            }
                            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Loading deeplink (%s)", strRemove2);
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
                ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "UnsupportedEncodingException occurred when decoding query parameters %s.", uri.getQuery());
                return false;
            }
        } catch (URISyntaxException e) {
            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Invalid message URI found (%s), exception is: %s.", str, e.getMessage());
            return true;
        }
    }

    @Override // id.q
    public void d(id.m<id.j> mVar) {
        c0.b bVar = (c0.b) c0.c().d(((id.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g(null, MessagingEdgeEventType.DISPLAY);
            }
            bVar.e(null, MessagingEdgeEventType.DISPLAY);
        }
        ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message shown.", new Object[0]);
    }

    @Override // id.q
    public void f(id.m<id.j> mVar, id.p pVar) {
        c0.b bVar = (c0.b) c0.c().d(((id.j) mVar.getInAppMessage()).getId());
        if (bVar != null) {
            String strK = k(pVar);
            if (!td.m.a(strK) && bVar.d()) {
                bVar.g(strK, MessagingEdgeEventType.SUPPRESS_DISPLAY);
            }
            bVar.e(strK, MessagingEdgeEventType.SUPPRESS_DISPLAY);
        }
        ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Fullscreen message failed to show.", new Object[0]);
    }

    @Override // od.e
    public void g(id.m<id.j> mVar) {
        c0.b bVar = (c0.b) y.c(mVar);
        if (bVar != null) {
            if (bVar.d()) {
                bVar.g("backPress", MessagingEdgeEventType.INTERACT);
            }
            bVar.e("backPress", MessagingEdgeEventType.INTERACT);
        }
    }

    void l(String str) {
        if (td.m.a(str)) {
            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Will not openURL, url is null or empty.", new Object[0]);
            return;
        }
        rd.a aVarJ = ed.k0.f().j();
        if (aVarJ == null || !aVarJ.a(str)) {
            ed.t.a("Messaging", "MessagingFullscreenMessageDelegate", "Could not open URL (%s)", str);
        }
    }
}
