package af;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
final class a {

    /* JADX INFO: renamed from: af.a$a, reason: collision with other inner class name */
    @FunctionalInterface
    interface InterfaceC0003a {
        void a(boolean z);
    }

    a() {
    }

    void a(Context context, InterfaceC0003a interfaceC0003a, b bVar) {
        if (context == null) {
            LogInstrumentation.d("permissions_handler", "Context cannot be null.");
            bVar.onError("PermissionHandler.AppSettingsManager", "Android context cannot be null.");
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
            intent.addFlags(268435456);
            intent.addFlags(1073741824);
            intent.addFlags(8388608);
            context.startActivity(intent);
            interfaceC0003a.a(true);
        } catch (Exception unused) {
            interfaceC0003a.a(false);
        }
    }
}
