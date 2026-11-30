package a40;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import bp.l;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import com.google.common.collect.v0;
import java.util.Map;
import qm.j;
import yo.b;
import z30.c;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class a {
    private final Activity activity;
    private final j analyticsHelper;

    /* JADX INFO: renamed from: a40.a$a, reason: collision with other inner class name */
    private static class DialogInterfaceOnClickListenerC0000a implements DialogInterface.OnClickListener {
        j analyticsHelper;

        DialogInterfaceOnClickListenerC0000a(j jVar) {
            this.analyticsHelper = jVar;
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
            this.analyticsHelper.e(str, new Map.Entry[]{v0.k("link.category", "Feedback Prompt")});
        }
    }

    private a(Activity activity, j jVar) {
        this.activity = activity;
        this.analyticsHelper = jVar;
    }

    private AlertDialog.Builder a() {
        GlueTextDataMap glueTextDataMapC = c();
        return new AlertDialog.Builder(this.activity).setTitle(d(c.rate_app_dialog_title, glueTextDataMapC)).setMessage(d(c.rate_app_message, glueTextDataMapC)).setPositiveButton(d(c.rate_app_positive_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null).setNeutralButton(d(c.rate_app_neutral_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null).setNegativeButton(d(c.rate_app_negative_btn, glueTextDataMapC), (DialogInterface.OnClickListener) null);
    }

    public static a b(Activity activity, j jVar) {
        return new a(activity, jVar);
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
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt("days_to_reset", i).commit();
        return this;
    }

    public a f(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt("interval_launches_to_show", i).commit();
        return this;
    }

    public a g(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt("max_ocurrences_before_reset", i).commit();
        return this;
    }

    public a h(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt("days_until_show", i).commit();
        return this;
    }

    public a i(int i) {
        PreferenceManager.getDefaultSharedPreferences(this.activity).edit().putInt("launches_until_show", i).commit();
        return this;
    }

    public void j() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.activity);
        new z30.a(this.activity).e(a()).l(false).j(defaultSharedPreferences.getInt("launches_until_show", 7)).i(defaultSharedPreferences.getInt("days_until_show", 0)).f(defaultSharedPreferences.getInt("days_to_reset", 365)).h(defaultSharedPreferences.getInt("max_ocurrences_before_reset", 3)).g(defaultSharedPreferences.getInt("interval_launches_to_show", 7)).k(new DialogInterfaceOnClickListenerC0000a(this.analyticsHelper)).b();
    }
}
