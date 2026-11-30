package com.onetrust.otpublishers.headless.cmp.preference;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.d;
import java.time.Instant;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a {

    @NotNull
    public final e a;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.preference.a$a, reason: collision with other inner class name */
    public static final class C0024a {
        @JvmStatic
        public static long a(@NotNull e eVar) {
            Intrinsics.checkNotNullParameter(eVar, "profileSharedPreference");
            String string = eVar.b().getString("OT_CMP_LAST_CONSENTED_DATE", null);
            if (string == null || d.v(string)) {
                return 0L;
            }
            Intrinsics.checkNotNullParameter(string, "dateString");
            return Instant.parse(string).toEpochMilli();
        }
    }

    public a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new e(context, ".OT_CMP_DEFAULT_USER");
    }

    public final int a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesB = this.a.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        int i = sharedPreferencesB.getInt("OT_CMP_DATA_DOWNLOAD_STATUS", -1);
        OTLogger.c("OTCMP", "Data download status: " + i);
        return i;
    }

    @NotNull
    public final JSONObject b() {
        String string = this.a.b().getString("OT_CMP_SDKS_ID_NAME_MAP", "{}");
        if (string == null || string.length() == 0) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (Exception e) {
            OTLogger.g("OTCMP", "Error parsing SDK IDs: " + e.getMessage());
            return new JSONObject();
        }
    }

    public final void c(int i, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        OTLogger.c("OTCMP", "Saving data download status: " + i);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = -1;
                }
            }
        }
        SharedPreferences sharedPreferencesB = this.a.b();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesB, "getSharedPreferences(...)");
        OTLogger.c("OTCMP", "Saving data download status 11: " + i2);
        sharedPreferencesB.edit().putInt("OT_CMP_DATA_DOWNLOAD_STATUS", i2).apply();
    }

    public final void d(boolean z) {
        this.a.b().edit().putBoolean("OT_CMP_ADD_RENAME_HEADER", z).apply();
    }

    @Nullable
    public final String e() {
        return this.a.b().getString("OT_CMP_PURPOSE_LIST_FOR_VENDOR_DETAILS", "");
    }

    public final void f(boolean z) {
        this.a.b().edit().putBoolean("OT_CMP_USE_RTL", z).apply();
        OTLogger.c("OTCMP", "setRTLFlag: " + z);
    }
}
