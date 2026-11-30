package com.disney.wdpro.park.adobe;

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

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class c {
    private final com.disney.wdpro.park.settings.u config;
    private final com.disney.wdpro.analytics.o crashHelper;

    public interface a {
        void onComplete();
    }

    @Inject
    public c(com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.analytics.o oVar) {
        this.config = uVar;
        this.crashHelper = oVar;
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

    public void b(Application application, final a aVar, com.disney.wdpro.park.adobe.a aVar2) {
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
            MobileCore.c(aVar2.getAnalyticsEnvironmentFileId());
            MobileCore.l(arrayList, new AdobeCallback() { // from class: com.disney.wdpro.park.adobe.b
                public final void b(Object obj) {
                    c.a(aVar, obj);
                }
            });
        } catch (Exception e) {
            c(e);
        }
    }
}
