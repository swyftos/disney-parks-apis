package te;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
final class a {

    /* JADX INFO: renamed from: te.a$a, reason: collision with other inner class name */
    @FunctionalInterface
    interface InterfaceC0251a {
        void a(boolean z);
    }

    a() {
    }

    void a(Context context, InterfaceC0251a interfaceC0251a, b bVar) {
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
            intent.addFlags(BmLocated.ALIGN_RIGHT);
            context.startActivity(intent);
            interfaceC0251a.a(true);
        } catch (Exception unused) {
            interfaceC0251a.a(false);
        }
    }
}
