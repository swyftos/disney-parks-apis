package com.disney.wdpro.photopass_plus.abtesting;

import android.app.Application;
import com.disney.wdpro.analytics.a;
import com.disney.wdpro.analytics.d;
import com.disney.wdpro.analytics.q;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceHelper;
import com.google.common.collect.q1;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class ExperienceHelper {
    private a adobeABTestingHelper = new d();
    private ExperienceType experienceType;
    private String host;
    private String swid;
    private int versionCode;

    public ExperienceHelper(String str, Application application, int i, ExperienceType experienceType) {
        this.swid = str;
        this.host = application.getPackageName();
        this.versionCode = i;
        this.experienceType = experienceType;
    }

    public static /* synthetic */ void a(String str) {
    }

    public static /* synthetic */ void b(String str) {
    }

    public static /* synthetic */ void c(String str) {
    }

    public void trackOrderConfirmationAction(String str, String str2, String str3, String str4) {
        HashMap mapT = q1.t();
        mapT.put(ExperienceConstants.SWID, this.swid);
        mapT.put(ExperienceConstants.HOST, this.host);
        mapT.put(ExperienceConstants.APP_VERSION, String.valueOf(this.versionCode));
        mapT.put("experience", this.experienceType.getExperience());
        this.adobeABTestingHelper.b(new q.a(str, str2, Double.parseDouble(str3)).d(Collections.singletonList(str4)).c(mapT).b(new a.a() { // from class: m40.a
            public final void processResponse(String str5) {
                ExperienceHelper.a(str5);
            }
        }).a());
    }

    public void trackOrderSummaryAction(String str) {
        HashMap mapT = q1.t();
        mapT.put(ExperienceConstants.SWID, this.swid);
        mapT.put(ExperienceConstants.HOST, this.host);
        mapT.put(ExperienceConstants.APP_VERSION, String.valueOf(this.versionCode));
        mapT.put("experience", this.experienceType.getExperience());
        this.adobeABTestingHelper.a(str, "", mapT, new a.a() { // from class: m40.b
            public final void processResponse(String str2) {
                ExperienceHelper.c(str2);
            }
        });
    }

    public void trackPaywallAction(String str) {
        HashMap mapT = q1.t();
        mapT.put(ExperienceConstants.SWID, this.swid);
        mapT.put(ExperienceConstants.HOST, this.host);
        mapT.put(ExperienceConstants.APP_VERSION, String.valueOf(this.versionCode));
        mapT.put("experience", this.experienceType.getExperience());
        this.adobeABTestingHelper.a(str, "", mapT, new a.a() { // from class: m40.c
            public final void processResponse(String str2) {
                ExperienceHelper.b(str2);
            }
        });
    }
}
