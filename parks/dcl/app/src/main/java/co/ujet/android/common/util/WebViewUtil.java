package co.ujet.android.common.util;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.webkit.WebViewCompat;
import co.ujet.android.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewUtil {
    public static boolean a;

    public static void a(Context context) {
        if (a) {
            return;
        }
        Toast.makeText(context, context.getString(R.string.ujet_error_web_view_message), 1).show();
        Intrinsics.checkNotNullParameter(context, "context");
        LocalBroadcastManager.getInstance(context).sendBroadcast(new Intent("co.ujet.broadcast.close_sdk"));
        a = true;
    }

    public static boolean b(Context context) {
        return WebViewCompat.getCurrentWebViewPackage(context) == null;
    }
}
