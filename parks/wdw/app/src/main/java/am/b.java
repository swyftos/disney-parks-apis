package am;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.j;

/* JADX INFO: loaded from: classes33.dex */
public enum b {
    TICKET_SALES_ENABLE_SCREENSHOT("pref_ticket_sales_enable_screenshot", "Enable screenshot for Ticket Sales", "To toggle enabling taking screenshots", false),
    PHOTOPASS_ENABLE("pref_enable_photopass", "Enable PhotoPass", "", true),
    MERCH_APP_ENABLE("pref_enable_merch_app", "Enable Merch App Integration", "Whether to enable or not Merch App Integration", false),
    ASYNC_MESSAGING_ENABLE("pref_async_messaging", "Enable Live Chat Feature", "Whether to enable or not the Live Chat Feature if allowlist is not available", false);

    private final boolean mDefaultActive;
    private final String mPreferenceKey;
    private final String mSummary;
    private final String mTitle;

    b(String str, String str2, String str3, boolean z) {
        this.mTitle = str2;
        this.mSummary = str3;
        this.mPreferenceKey = str;
        this.mDefaultActive = z;
    }

    public String getPreferenceKey() {
        return this.mPreferenceKey;
    }

    public String getSummary() {
        return this.mSummary;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public boolean isActive(Context context) {
        SharedPreferences sharedPreferencesB = j.b(context);
        return this.mDefaultActive || sharedPreferencesB.getBoolean("show_all_gated_features", false) || sharedPreferencesB.getBoolean(this.mPreferenceKey, false);
    }

    public boolean isDefaultActive() {
        return this.mDefaultActive;
    }
}
