package com.disney.wdpro.eservices_ui.key.utils;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/AndroidUtils;", "", "<init>", "()V", "requestBluetooth", "", "activity", "Landroid/app/Activity;", "isIntentSupported", "", "intent", "Landroid/content/Intent;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidUtils {

    @NotNull
    public static final AndroidUtils INSTANCE = new AndroidUtils();

    private AndroidUtils() {
    }

    private final boolean isIntentSupported(Activity activity, Intent intent) {
        return intent.resolveActivity(activity.getPackageManager()) != null;
    }

    @JvmStatic
    public static final void requestBluetooth(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
        if (INSTANCE.isIntentSupported(activity, intent)) {
            activity.startActivityForResult(intent, 1);
        }
    }
}
