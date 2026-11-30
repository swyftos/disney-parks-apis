package com.snap.camerakit.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import com.snap.camerakit.diagnostics.DiagnosticsExportActivity;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ie3 {
    public static Closeable a(final Context context, String str, ca6 ca6Var) throws IllegalAccessException, IOException, InvocationTargetException {
        vc0.j(context, "context");
        vc0.j(str, "fileName");
        Intent intent = new Intent(context, (Class<?>) DiagnosticsExportActivity.class);
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        vc0.i(listQueryIntentActivities, "context.packageManager.q…tentActivities(intent, 0)");
        if (listQueryIntentActivities.isEmpty()) {
            intent = new Intent("com.snap.camerakit.diagnostics.export.uri.REQUEST");
            if (intent.resolveActivity(context.getPackageManager()) == null) {
                ca6Var.a(null);
                return ki1.a;
            }
        }
        final f43 f43Var = new f43(ca6Var);
        to2.a(context, f43Var, new IntentFilter("com.snap.camerakit.diagnostics.export.uri.RECEIVE", "application/zip"), 4);
        intent.addFlags(335544320).putExtra("file_name", str).putExtra("mime_type", "application/zip");
        context.startActivity(intent);
        return new Closeable() { // from class: com.snap.camerakit.internal.he3
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                ie3.b(context, f43Var);
            }
        };
    }

    public static final void b(Context context, f43 f43Var) {
        vc0.j(context, "$context");
        vc0.j(f43Var, "$receiver");
        context.unregisterReceiver(f43Var);
    }
}
