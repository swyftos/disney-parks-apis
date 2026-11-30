package com.disney.wdpro.android.mdx.models.helpandsupport;

import com.disney.wdpro.park.model.LegalEntry;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum AboutThisAppLegalEntry implements LegalEntry {
    FREQUENTLY_ASKED_QUESTIONS(k.frequently_asked_questions, k.help_support_frequently_asked_questions_url, "FAQ"),
    PARK_RULES(k.view_park_rules, k.help_and_support_park_rules_url, "ParkRules"),
    CALL_WDW_RESORT(k.call_walt_disney_world_resort, k.help_and_support_call_WDW_url, "CallWDW"),
    SUBMISSION_POLICY(k.view_submission_policy, k.help_and_support_view_submission_policy_url, "ViewSubmissionPolicy");

    private String analyticsAction;
    private int titleResId;
    private int urlResourceId;

    AboutThisAppLegalEntry(int i, int i2, String str) {
        this.titleResId = i;
        this.urlResourceId = i2;
        this.analyticsAction = str;
    }

    public String getAnalyticsAction() {
        return this.analyticsAction;
    }

    public int getTitleResourceId() {
        return this.titleResId;
    }

    public int getUrlResourceId() {
        return this.urlResourceId;
    }
}
