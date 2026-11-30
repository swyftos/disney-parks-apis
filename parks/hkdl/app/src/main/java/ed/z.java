package ed;

import android.net.ConnectivityManager;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class z implements a0 {
    private static final String b = "z";
    private final ExecutorService a = new ThreadPoolExecutor(0, 32, 60, TimeUnit.SECONDS, new SynchronousQueue());

    z() {
    }

    public static /* synthetic */ void b(z zVar, x xVar, w wVar) {
        o oVarC = zVar.c(xVar);
        if (wVar != null) {
            wVar.a(oVarC);
        } else if (oVarC != null) {
            oVarC.close();
        }
    }

    private o c(x xVar) {
        o oVarA = null;
        if (xVar.f() == null || !xVar.f().contains("https")) {
            t.f("Services", b, String.format("Invalid URL (%s), only HTTPS protocol is supported", xVar.f()), new Object[0]);
            return null;
        }
        Map<String, String> mapD = d();
        if (xVar.c() != null) {
            mapD.putAll(xVar.c());
        }
        try {
            URL url = new URL(xVar.f());
            String protocol = url.getProtocol();
            if (protocol == null || !"https".equalsIgnoreCase(protocol)) {
                return null;
            }
            try {
                q qVar = new q(url);
                if (!qVar.b(xVar.d())) {
                    return null;
                }
                qVar.e(mapD);
                qVar.c(xVar.b() * TextModalViewModel.MAX_IMAGE_WIDTH);
                qVar.d(xVar.e() * TextModalViewModel.MAX_IMAGE_WIDTH);
                oVarA = qVar.a(xVar.a());
                return oVarA;
            } catch (IOException | SecurityException e) {
                t.f("Services", b, String.format("Could not create a connection to URL (%s) [%s]", xVar.f(), e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage()), new Object[0]);
                return null;
            }
            t.f("Services", b, String.format("Could not connect, invalid URL (%s) [%s]!!", xVar.f(), e), new Object[0]);
            return oVarA;
        } catch (MalformedURLException e2) {
            t.f("Services", b, String.format("Could not connect, invalid URL (%s) [%s]!!", xVar.f(), e2), new Object[0]);
            return oVarA;
        }
    }

    private Map<String, String> d() {
        HashMap map = new HashMap();
        j jVarE = k0.f().e();
        if (jVarE != null) {
            String strM = jVarE.m();
            if (!e(strM)) {
                map.put("User-Agent", strM);
            }
            String strG = jVarE.g();
            if (!e(strG)) {
                map.put("Accept-Language", strG);
            }
        }
        return map;
    }

    private boolean e(String str) {
        return str == null || str.trim().isEmpty();
    }

    @Override // ed.a0
    public void a(final x xVar, final w wVar) {
        ConnectivityManager connectivityManagerE = k0.f().a().e();
        if (connectivityManagerE == null) {
            t.a("Services", b, "ConnectivityManager instance is null. Unable to the check the network condition.", new Object[0]);
        } else if (!com.adobe.marketing.mobile.internal.util.l.a(connectivityManagerE)) {
            t.e("Services", b, "The Android device is offline.", new Object[0]);
            wVar.a(null);
            return;
        }
        try {
            this.a.submit(new Runnable() { // from class: ed.y
                @Override // java.lang.Runnable
                public final void run() {
                    z.b(this.a, xVar, wVar);
                }
            });
        } catch (Exception e) {
            t.f("Services", b, String.format("Failed to send request for (%s) [%s]", xVar.f(), e.getLocalizedMessage() != null ? e.getLocalizedMessage() : e.getMessage()), new Object[0]);
            if (wVar != null) {
                wVar.a(null);
            }
        }
    }
}
