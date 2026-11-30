package a10;

import android.app.Application;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Analytics;
import com.adobe.marketing.mobile.Assurance;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.Edge;
import com.adobe.marketing.mobile.Identity;
import com.adobe.marketing.mobile.Lifecycle;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.Places;
import com.adobe.marketing.mobile.Signal;
import com.adobe.marketing.mobile.Target;
import com.adobe.marketing.mobile.UserProfile;
import java.util.ArrayList;
import javax.inject.Inject;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class c {
    private final u config;
    private final qm.n crashHelper;

    public interface a {
        void onComplete();
    }

    @Inject
    public c(u uVar, qm.n nVar) {
        this.config = uVar;
        this.crashHelper = nVar;
    }

    public static /* synthetic */ void a(a aVar, Object obj) {
        if (aVar != null) {
            aVar.onComplete();
        }
    }

    private void c(Exception exc) {
        this.crashHelper.recordHandledException(exc);
        exc.getMessage();
    }

    public void b(Application application, final a aVar, a10.a aVar2) {
        MobileCore.n(application);
        MobileCore.o(this.config.getAepLogsEnabled() ? LoggingMode.VERBOSE : LoggingMode.ERROR);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Places.a);
            arrayList.add(CampaignClassic.a);
            arrayList.add(Identity.a);
            arrayList.add(UserProfile.a);
            arrayList.add(Signal.a);
            arrayList.add(Lifecycle.a);
            arrayList.add(Analytics.a);
            arrayList.add(Target.a);
            arrayList.add(Edge.a);
            arrayList.add(com.adobe.marketing.mobile.edge.consent.a.a);
            arrayList.add(com.adobe.marketing.mobile.edge.identity.d.a);
            arrayList.add(Messaging.a);
            arrayList.add(com.adobe.marketing.mobile.edge.bridge.a.a);
            if (this.config.getAdobeAssuranceEnabled()) {
                arrayList.add(Assurance.a);
            }
            MobileCore.c(aVar2.b());
            MobileCore.l(arrayList, new AdobeCallback() { // from class: a10.b
                public final void b(Object obj) {
                    c.a(aVar, obj);
                }
            });
        } catch (Exception e) {
            c(e);
        }
    }
}
