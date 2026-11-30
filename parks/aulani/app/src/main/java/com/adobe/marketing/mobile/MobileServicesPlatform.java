package com.adobe.marketing.mobile;

import android.app.Activity;
import android.content.SharedPreferences;
import com.adobe.marketing.mobile.internal.migration.MigrationConstants;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MobileServicesPlatform {
    private static final String NO_SHARED_PREFERENCES_EDITOR_MESSAGE = "Config - Unable to create an instance of a SharedPreferences Editor";
    private static final String NO_SHARED_PREFERENCES_MESSAGE = "Config - No SharedPreferences available";
    private static final Object _sharedPreferencesMutex = new Object();
    private static SharedPreferences prefs;

    MobileServicesPlatform() {
    }

    static void trace(String str, String str2, Object... objArr) {
        Log.trace(str, String.format(str2, objArr), new Object[0]);
    }

    protected static void debug(String str, String str2, Object... objArr) {
        Log.debug(str, String.format(str2, objArr), new Object[0]);
    }

    protected static void warning(String str, String str2, Object... objArr) {
        Log.warning(str, String.format(str2, objArr), new Object[0]);
    }

    protected static void error(String str, String str2, Object... objArr) {
        Log.error(str, String.format(str2, objArr), new Object[0]);
    }

    protected static SharedPreferences getSharedPreferences() throws LegacyStaticMethods.NullContextException {
        SharedPreferences sharedPreferences;
        synchronized (_sharedPreferencesMutex) {
            if (prefs == null) {
                SharedPreferences sharedPreferences2 = LegacyStaticMethods.getSharedContext().getSharedPreferences(MigrationConstants.V5.MobileServices.DATASTORE_NAME, 0);
                prefs = sharedPreferences2;
                if (sharedPreferences2 == null) {
                    warning("Mobile Services Extension", NO_SHARED_PREFERENCES_MESSAGE, new Object[0]);
                }
            }
            sharedPreferences = prefs;
            if (sharedPreferences == null) {
                throw new LegacyStaticMethods.NullContextException(NO_SHARED_PREFERENCES_MESSAGE);
            }
        }
        return sharedPreferences;
    }

    protected static SharedPreferences.Editor getSharedPreferencesEditor() throws LegacyStaticMethods.NullContextException {
        SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
        if (editorEdit != null) {
            return editorEdit;
        }
        throw new LegacyStaticMethods.NullContextException(NO_SHARED_PREFERENCES_EDITOR_MESSAGE);
    }

    protected static int getLargeIconResourceID() {
        return App.getLargeIconResourceID();
    }

    protected static int getSmallIconResourceID() {
        return App.getSmallIconResourceID();
    }

    protected static Activity getCurrentActivity() {
        return App.getCurrentActivity();
    }
}
