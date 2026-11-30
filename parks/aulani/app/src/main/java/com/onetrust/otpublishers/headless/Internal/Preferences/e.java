package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class e {
    public final SharedPreferences a;
    public final h b;
    public final a c;
    public final boolean d;
    public final Context e;

    public e(Context context, String str) {
        this.e = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str), 0);
        this.a = sharedPreferences;
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                this.d = true;
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                this.c = new a(context, sharedPreferences, string);
                return;
            }
        }
        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            this.d = true;
            this.b = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }

    public final void a() {
        if (!this.d) {
            this.a.edit().clear().apply();
            return;
        }
        try {
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.e);
            String string = dVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(string)) {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    dVar.a(jSONArray.getString(i));
                }
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error on clearing multi-profile files. Error = "), 6, "OneTrust");
        }
        this.a.edit().clear().apply();
    }

    public final SharedPreferences b() {
        if (com.onetrust.otpublishers.headless.cmp.g.a && this.d) {
            return this.c;
        }
        return this.d ? this.b : this.a;
    }

    public e(String str, Context context) {
        this.e = context;
        this.a = context.getSharedPreferences(str, 0);
        this.d = false;
    }

    public e(Context context, String str, int i) {
        this.e = context;
        this.a = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(str), 0);
    }

    public e(Context context, String str, Object obj) {
        e eVar;
        e eVar2;
        this.e = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        this.a = sharedPreferences;
        if (com.onetrust.otpublishers.headless.cmp.g.a && !com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                this.d = true;
                this.c = new a(context, sharedPreferences, str);
                return;
            }
        }
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            return;
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
            this.d = true;
            this.b = new h(context, sharedPreferences, str);
        }
    }
}
