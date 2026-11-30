package com.snap.camerakit.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import com.snap.camerakit.LegalPrePromptVariantGActivity;
import com.snap.camerakit.LegalPromptActivity;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k32 {
    /* JADX WARN: Code duplicated, block: B:11:0x0044 A[PHI: r1
  0x0044: PHI (r1v2 android.content.Intent) = (r1v1 android.content.Intent), (r1v12 android.content.Intent) binds: [B:7:0x002f, B:9:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    public static final Closeable a(final Context context, String str, String str2, int i, boolean z, g61 g61Var) {
        Intent intent;
        ne.a();
        int i2 = LegalPromptActivity.c;
        String string = z ? context.getString(dk0.p.b) : Utils.Str.EMPTY_STRING;
        vc0.i(string, "if (childrenProtectionAc…\n            \"\"\n        }");
        Intent intent2 = new Intent(context, (Class<?>) LegalPromptActivity.class);
        int i3 = 0;
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 0);
        vc0.i(listQueryIntentActivities, "context.packageManager.q…tentActivities(intent, 0)");
        if (listQueryIntentActivities.isEmpty()) {
            intent2 = new Intent("com.snap.camerakit.legal.prompt.VIEW");
            if (intent2.resolveActivity(context.getPackageManager()) == null) {
                intent2 = null;
            } else {
                intent2.putExtra("prompt_id", str).putExtra("prompt_message", str2).putExtra("prompt_title", string);
            }
        } else {
            intent2.putExtra("prompt_id", str).putExtra("prompt_message", str2).putExtra("prompt_title", string);
        }
        Intent intentAddFlags = intent2 != null ? intent2.addFlags(335544320) : null;
        if (z) {
            int i4 = LegalPrePromptVariantGActivity.c;
            intent = new Intent(context, (Class<?>) LegalPrePromptVariantGActivity.class);
            List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 0);
            vc0.i(listQueryIntentActivities2, "context.packageManager.q…tentActivities(intent, 0)");
            if (listQueryIntentActivities2.isEmpty()) {
                intent = new Intent("com.snap.camerakit.legal.coppa.pre.prompt.VIEW");
                if (intent.resolveActivity(context.getPackageManager()) == null) {
                    intent = null;
                }
            }
        } else {
            intent = null;
        }
        Intent intentAddFlags2 = intent != null ? intent.addFlags(335544320) : null;
        if (intentAddFlags == null || (z && intentAddFlags2 == null)) {
            g61Var.a(-1, Boolean.FALSE);
            return ki1.a;
        }
        IntentFilter intentFilter = new IntentFilter("com.snap.camerakit.legal.prompt.DONE");
        if (z) {
            intentFilter.addAction("com.snap.camerakit.legal.coppa.pre.prompt.DONE");
        }
        final xs1 xs1Var = new xs1(intentAddFlags, g61Var, str);
        to2.a(context, xs1Var, intentFilter, 4);
        SharedPreferences sharedPreferences = context.getSharedPreferences("camerakit_legal_prompt", 0);
        if (!sharedPreferences.contains(str)) {
            i3 = -1;
        } else if (sharedPreferences.getBoolean(str, false)) {
            i3 = 1;
        }
        if (i != 1 && (i != 2 || i3 == 1)) {
            g61Var.a(Integer.valueOf(i3), Boolean.FALSE);
        } else if (z) {
            context.startActivity(intentAddFlags2);
        } else {
            context.startActivity(intentAddFlags);
        }
        return new Closeable() { // from class: com.snap.camerakit.internal.j32
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                k32.b(context, xs1Var);
            }
        };
    }

    public static final void b(Context context, xs1 xs1Var) {
        vc0.j(context, "$context");
        vc0.j(xs1Var, "$receiver");
        context.unregisterReceiver(xs1Var);
    }
}
