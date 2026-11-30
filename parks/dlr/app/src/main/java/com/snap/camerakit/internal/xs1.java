package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class xs1 extends BroadcastReceiver {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ g61 b;
    public final /* synthetic */ String c;

    public xs1(Intent intent, g61 g61Var, String str) {
        this.a = intent;
        this.b = g61Var;
        this.c = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        vc0.j(context, "context");
        vc0.j(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            int i2 = -1;
            if (iHashCode == -2040898401) {
                if (action.equals("com.snap.camerakit.legal.coppa.pre.prompt.DONE")) {
                    int intExtra = intent.getIntExtra("pre_prompt_variant_g_result", -1);
                    if (intExtra == 0) {
                        this.b.a(0, Boolean.TRUE);
                        return;
                    }
                    if (intExtra == 1) {
                        context.startActivity(this.a);
                        return;
                    }
                    LogInstrumentation.w("LegalPrompts", "Unexpected variant G pre prompt result value: " + intExtra);
                    this.b.a(0, Boolean.TRUE);
                    return;
                }
                return;
            }
            if (iHashCode == 1947524515 && action.equals("com.snap.camerakit.legal.prompt.DONE")) {
                String stringExtra = intent.getStringExtra("prompt_id");
                int intExtra2 = intent.getIntExtra("prompt_result", -1);
                if (intExtra2 != 0) {
                    i = intExtra2 != 1 ? -1 : 1;
                } else {
                    i = 0;
                }
                if (i == -1) {
                    LogInstrumentation.w("LegalPrompts", "Unexpected prompt result value: " + i);
                }
                if (stringExtra != null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("camerakit_legal_prompt", 0);
                    if (sharedPreferences.contains(stringExtra)) {
                        i2 = sharedPreferences.getBoolean(stringExtra, false) ? 1 : 0;
                    }
                }
                if (i != i2) {
                    context.getSharedPreferences("camerakit_legal_prompt", 0).edit().putBoolean(stringExtra, i == 1).commit();
                }
                if (this.c.equals(stringExtra)) {
                    this.b.a(Integer.valueOf(i), Boolean.TRUE);
                }
            }
        }
    }
}
