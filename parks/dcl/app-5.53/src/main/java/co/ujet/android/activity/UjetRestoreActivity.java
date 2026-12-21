package co.ujet.android.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import co.ujet.android.R;
import co.ujet.android.app.call.inappivr.incall.UjetInAppIvrActivity;
import co.ujet.android.app.call.incall.UjetCallActivity;
import co.ujet.android.app.chat.UjetChatActivity;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.UjetLogger;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.UjetInAppIvrCallService;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Instrumented
public class UjetRestoreActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;

    public static void a(Context context, String str, Throwable th, int i) {
        Intent intent = new Intent(context, (Class<?>) UjetRestoreActivity.class);
        intent.putExtra("restore_type", i);
        intent.putExtra("restore_message", str);
        intent.putExtra("restore_throwable", th);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public final void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        Intent intent = getIntent();
        if (intent == null) {
            Logger.f("No intent in UjetRestoreActivity", new Object[0]);
            UjetInternal.startUjetActivity();
            finish();
            return;
        }
        Toast.makeText(this, R.string.ujet_error_call_unknown, 1).show();
        String stringExtra = intent.getStringExtra("restore_message");
        Throwable th = (Throwable) intent.getSerializableExtra("restore_throwable");
        if (stringExtra != null && th != null) {
            Logger.a(th, stringExtra, new Object[0]);
            UjetLogger ujetLogger = Logger.c;
            if (ujetLogger != null) {
                ujetLogger.a();
            }
        }
        int intExtra = intent.getIntExtra("restore_type", 0);
        if (intExtra == 1) {
            Logger.d("Restore the call", new Object[0]);
            int i = UjetCallActivity.j;
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent2 = new Intent(this, (Class<?>) UjetCallActivity.class);
            intent2.addFlags(268435456);
            intent2.addFlags(131072);
            startActivity(intent2);
        } else if (intExtra == 2) {
            Logger.d("Restore the chat", new Object[0]);
            int i2 = UjetChatActivity.i;
            UjetChatActivity.Companion.a(this);
        } else if (intExtra == 3) {
            Logger.d("Restore the in-app ivr", new Object[0]);
            int i3 = UjetInAppIvrActivity.g;
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent3 = new Intent(this, (Class<?>) UjetInAppIvrActivity.class);
            intent3.addFlags(268435456);
            intent3.addFlags(131072);
            startActivity(intent3);
        } else if (intExtra == 4) {
            Logger.d("Restore the host app", new Object[0]);
        } else if (intExtra == 5) {
            Logger.d("Restore the host app after stop all services", new Object[0]);
            a(UjetCallService.class);
            a(UjetChatService.class);
            a(UjetInAppIvrCallService.class);
        } else {
            Logger.d("Restore the entry", new Object[0]);
            UjetInternal.startUjetActivity();
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    public final void a(Class cls) {
        Logger.d("Kill the service ".concat(cls.getSimpleName()), new Object[0]);
        try {
            stopService(new Intent(this, (Class<?>) cls));
        } catch (Exception unused) {
        }
    }
}
