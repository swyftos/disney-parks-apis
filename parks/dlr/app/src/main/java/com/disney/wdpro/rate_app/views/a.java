package com.disney.wdpro.rate_app.views;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.repository.b;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import com.disney.wdpro.rate_app.c;
import com.google.common.collect.q1;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class a {
    private static final String DAYS_TO_RESET = "days_to_reset";
    public static final int DEFAULT_DAYS_TO_RESET = 365;
    public static final int DEFAULT_INTERVAL_LAUNCHES = 7;
    public static final int DEFAULT_MAX_OCURRENCES = 3;
    public static final int DEFAULT_MIN_DAYS = 0;
    public static final int DEFAULT_MIN_LAUNCHES = 7;
    public static final int DEFAULT_VERSION_CODE = 0;
    private static final String INTERVAL_LAUNCHES_TO_SHOW = "interval_launches_to_show";
    private static final String MAX_OCURRENCES = "max_ocurrences_before_reset";
    private static final String MIN_DAYS = "days_until_show";
    private static final String MIN_LAUNCHES = "launches_until_show";
    private static final String VERSION_CODE = "version_code";
    private final Activity activity;
    private final k analyticsHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.rate_app.views.a$a, reason: collision with other inner class name */
    private static class DialogInterfaceOnClickListenerC0041a implements DialogInterface.OnClickListener {
        k analyticsHelper;

        DialogInterfaceOnClickListenerC0041a(k kVar) {
            this.analyticsHelper = kVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            String str;
            if (i == -3) {
                str = "Remind me later";
            } else if (i != -2) {
                str = i != -1 ? "" : "Send feedback now";
            } else {
                str = "No, Thanks";
            }
            this.analyticsHelper.e(str, new Map.Entry[]{q1.m("link.category", "Feedback Prompt")});
        }
    }

    private a(Activity activity, k kVar) {
        this.activity = activity;
        this.analyticsHelper = kVar;
    }

    private AlertDialog.Builder a() {
        GlueTextDataMap glueTextDataMapC = c();
        return new AlertDialog.Builder(this.activity).setTitle(d(c.rate_app_dialog_title, glueTextDataMapC)).setMessage(d(c.rate_app_message, glueTextDataMapC)).setPositiveButton(d(c.rate_app_positive_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null).setNeutralButton(d(c.rate_app_neutral_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null).setNegativeButton(d(c.rate_app_negative_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null);
    }

    public static a b(Activity activity, k kVar) {
        return new a(activity, kVar);
    }

    private GlueTextDataMap c() {
        try {
            return b.Companion.f();
        } catch (Exception unused) {
            return null;
        }
    }

    private String d(int i, GlueTextDataMap glueTextDataMap) {
        String strH;
        String string = this.activity.getString(i);
        return (glueTextDataMap == null || (strH = l.h(string, glueTextDataMap)) == null || strH.isEmpty()) ? string : strH;
    }

    public a e(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt(DAYS_TO_RESET, i).commit();
        return this;
    }

    public a f(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt(INTERVAL_LAUNCHES_TO_SHOW, i).commit();
        return this;
    }

    public a g(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt(MAX_OCURRENCES, i).commit();
        return this;
    }

    public a h(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt(MIN_DAYS, i).commit();
        return this;
    }

    public a i(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt(MIN_LAUNCHES, i).commit();
        return this;
    }

    public void j() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.activity);
        new com.disney.wdpro.rate_app.a(this.activity).e(a()).l(false).j(defaultSharedPreferences.getInt(MIN_LAUNCHES, 7)).i(defaultSharedPreferences.getInt(MIN_DAYS, 0)).f(defaultSharedPreferences.getInt(DAYS_TO_RESET, DEFAULT_DAYS_TO_RESET)).h(defaultSharedPreferences.getInt(MAX_OCURRENCES, 3)).g(defaultSharedPreferences.getInt(INTERVAL_LAUNCHES_TO_SHOW, 7)).k(new DialogInterfaceOnClickListenerC0041a(this.analyticsHelper)).b();
    }
}
