package com.disney.wdpro.rate_app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.widget.Toast;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public class a implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {
    private static final String TAG = "AppRater";
    private DialogInterface.OnClickListener clickListener;
    private Activity hostActivity;
    private SharedPreferences preferences;
    private long versionCode;
    private AlertDialog.Builder dialogBuilder = null;
    private long minLaunchesUntilPrompt = 0;
    private long minDaysUntilPrompt = 0;
    private long daysToReset = -1;
    private long maxOccurrences = -1;
    private long intervalBetweenOccurrences = 0;
    private boolean showIfHasCrashed = true;
    private boolean showAgainIfPositive = true;
    private boolean showAgainIfNegative = true;

    public a(Activity activity) {
        this.hostActivity = activity;
        this.preferences = activity.getSharedPreferences("apprate_prefs", 0);
    }

    private static final String a(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "(unknown)");
    }

    private void c() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof b) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new b(defaultUncaughtExceptionHandler, this.hostActivity));
    }

    private void d() {
        this.preferences.edit().clear().commit();
    }

    private void m() {
        new AlertDialog.Builder(this.hostActivity).setTitle("Rate " + a(this.hostActivity.getApplicationContext())).setMessage("If you enjoy using " + a(this.hostActivity.getApplicationContext()) + ", please take a moment to rate it. Thanks for your support!").setPositiveButton("Rate it !", this).setNegativeButton("No thanks", this).setNeutralButton("Remind me later", this).setOnCancelListener(this).create().show();
    }

    private void n(AlertDialog.Builder builder) {
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.show();
        String str = (String) alertDialogCreate.getButton(-1).getText();
        String str2 = (String) alertDialogCreate.getButton(-3).getText();
        String str3 = (String) alertDialogCreate.getButton(-2).getText();
        alertDialogCreate.setButton(-1, str, this);
        alertDialogCreate.setButton(-3, str2, this);
        alertDialogCreate.setButton(-2, str3, this);
        alertDialogCreate.setOnCancelListener(this);
    }

    public void b() {
        long j = this.preferences.getLong("date_firstlaunch", 0L);
        Long lValueOf = Long.valueOf(j);
        if (this.daysToReset >= 0 && System.currentTimeMillis() >= (this.daysToReset * 86400000) + j) {
            d();
        }
        if (this.preferences.getBoolean("dont_show_again", false)) {
            return;
        }
        if (!this.preferences.getBoolean("pref_app_has_crashed", false) || this.showIfHasCrashed) {
            if (!this.showIfHasCrashed) {
                c();
            }
            SharedPreferences.Editor editorEdit = this.preferences.edit();
            long j2 = this.preferences.getLong("launch_count", 0L) + 1;
            editorEdit.putLong("launch_count", j2);
            if (j == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                lValueOf = Long.valueOf(jCurrentTimeMillis);
                editorEdit.putLong("date_firstlaunch", jCurrentTimeMillis);
            }
            if (j2 >= this.minLaunchesUntilPrompt && System.currentTimeMillis() >= lValueOf.longValue() + (this.minDaysUntilPrompt * 86400000)) {
                long j3 = j2 - this.minLaunchesUntilPrompt;
                long j4 = this.intervalBetweenOccurrences;
                if (j4 == 0 || j3 % j4 == 0) {
                    long j5 = this.preferences.getLong("occurrence_count", 0L) + 1;
                    long j6 = this.maxOccurrences;
                    if (j6 == -1 || j5 <= j6) {
                        editorEdit.putLong("occurrence_count", j5);
                        AlertDialog.Builder builder = this.dialogBuilder;
                        if (builder != null) {
                            n(builder);
                        } else {
                            m();
                        }
                    }
                }
            }
            editorEdit.commit();
        }
    }

    public a e(AlertDialog.Builder builder) {
        this.dialogBuilder = builder;
        return this;
    }

    public a f(long j) {
        s.e(j >= -1, "daysToReset must be -1 or greater");
        this.daysToReset = j;
        return this;
    }

    public a g(long j) {
        s.e(j >= 0, "intervalBetweenOccurrences must be 0 or greater");
        this.intervalBetweenOccurrences = j;
        return this;
    }

    public a h(long j) {
        s.e(j >= -1, "maxOcurrences must be -1 or greater");
        this.maxOccurrences = j;
        return this;
    }

    public a i(long j) {
        s.e(j >= 0, "minDaysUntilPrompt must be 0 or greater");
        this.minDaysUntilPrompt = j;
        return this;
    }

    public a j(long j) {
        s.e(j >= 0, "minLaunchesUntilPrompt must be 0 or greater");
        this.minLaunchesUntilPrompt = j;
        return this;
    }

    public a k(DialogInterface.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
        return this;
    }

    public a l(boolean z) {
        this.showIfHasCrashed = z;
        return this;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (i == -3) {
            editorEdit.putLong("date_firstlaunch", System.currentTimeMillis());
            editorEdit.putLong("launch_count", 0L);
        } else if (i != -2) {
            if (i == -1) {
                try {
                    this.hostActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + this.hostActivity.getPackageName())));
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(this.hostActivity, "No Play Store installed on device", 0).show();
                }
                if (!this.showAgainIfPositive) {
                    editorEdit.putBoolean("dont_show_again", true);
                }
            }
        } else if (!this.showAgainIfNegative) {
            editorEdit.putBoolean("dont_show_again", true);
        }
        editorEdit.commit();
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = this.clickListener;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }
}
