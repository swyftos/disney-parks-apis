package com.disney.wdpro.photopass_plus.abtesting;

import android.app.Application;
import android.text.TextUtils;
import com.disney.wdpro.analytics.a;
import com.disney.wdpro.analytics.d;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.google.common.collect.q1;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class PhotoPassPlusExperience {
    private a abTestingHelper = new d();
    private k analyticsHelper;
    private String entryName;
    private String experience;
    private final String packageName;
    private String photoPassExperienceTrackEntry;

    public PhotoPassPlusExperience(Application application, k kVar, GuestGroup guestGroup) {
        this.packageName = application.getPackageName();
        this.analyticsHelper = kVar;
        if (guestGroup != GuestGroup.WDW) {
            throw new IllegalArgumentException("PhotoPassPlusExperience is only defined for WDW");
        }
        this.entryName = ExperienceConstants.MDX_ENTRY_STARTUP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getExperience$0(ExperienceCallback experienceCallback, String str) {
        parseExperienceValues(str);
        String str2 = this.experience;
        ExperienceType experienceType = ExperienceType.A_LA_CARTE;
        if (str2.equals(experienceType.getExperience())) {
            experienceCallback.onExperienceRetrieved(experienceType);
        } else {
            String str3 = this.experience;
            ExperienceType experienceType2 = ExperienceType.CONTROL;
            if (str3.equals(experienceType2.getExperience())) {
                experienceCallback.onExperienceRetrieved(experienceType2);
            } else {
                ExperienceType experienceType3 = ExperienceType.UNDEFINED;
                experienceCallback.onExperienceRetrieved(experienceType3);
                this.experience = experienceType3.getExperience();
            }
        }
        trackPhotoPassExperienceEntry(this.experience, this.photoPassExperienceTrackEntry);
    }

    private void parseExperienceValues(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            this.experience = "";
            return;
        }
        try {
            Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, Map.class);
            if (!map.get("experience").toString().isEmpty()) {
                this.experience = map.get("experience").toString();
            }
            this.photoPassExperienceTrackEntry = map.get("campaignId").toString() + ExperienceConstants.CONTENT_SEPARATOR + map.get(ExperienceConstants.RECIPE_ID).toString() + ExperienceConstants.CONTENT_SEPARATOR + map.get("experience") + ExperienceConstants.CONTENT_SEPARATOR + map.get(ExperienceConstants.PC_ID);
        } catch (JsonSyntaxException unused) {
            this.experience = "";
        }
    }

    private void trackPhotoPassExperienceEntry(String str, String str2) {
        if (str.equals(ExperienceType.UNDEFINED.getExperience())) {
            return;
        }
        Map mapR = this.analyticsHelper.r();
        mapR.put(ExperienceConstants.CONTEXT_DATA, str2);
        this.analyticsHelper.b(ExperienceConstants.CAMPAIGN_ID_ACTION, mapR);
    }

    public void getExperience(final ExperienceCallback experienceCallback) {
        HashMap mapT = q1.t();
        mapT.put(ExperienceConstants.HOST, this.packageName);
        this.abTestingHelper.a(this.entryName, "", mapT, new a.a() { // from class: m40.d
            public final void processResponse(String str) {
                this.a.lambda$getExperience$0(experienceCallback, str);
            }
        });
    }
}
