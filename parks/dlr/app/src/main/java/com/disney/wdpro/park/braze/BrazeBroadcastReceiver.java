package com.disney.wdpro.park.braze;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/braze/BrazeBroadcastReceiver;", "Ldagger/android/e;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lz50/c;", "listener", "Lz50/c;", "a", "()Lz50/c;", "setListener", "(Lz50/c;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BrazeBroadcastReceiver extends dagger.android.e {
    public static final int $stable = 8;

    @Inject
    public z50.c listener;

    @NotNull
    public final z50.c a() {
        z50.c cVar = this.listener;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        super.onReceive(context, intent);
        String action = intent != null ? intent.getAction() : null;
        if (Intrinsics.areEqual(action, "com.braze.push.intent.NOTIFICATION_RECEIVED")) {
            return;
        }
        if (!Intrinsics.areEqual(action, "com.braze.push.intent.NOTIFICATION_OPENED")) {
            if (Intrinsics.areEqual(action, "com.braze.push.intent.NOTIFICATION_DELETED")) {
                return;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(String.format("Ignoring intent with unsupported action %s", Arrays.copyOf(new Object[]{intent != null ? intent.getAction() : null}, 1)), "format(...)");
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("extra");
        String stringExtra = intent.getStringExtra("uri");
        if (stringExtra != null && !StringsKt.isBlank(stringExtra) && bundleExtra != null) {
            bundleExtra.putString("deeplink-url", stringExtra);
        }
        a().c(new com.disney.wdpro.ref_unify_messaging.model.b(bundleExtra));
    }
}
