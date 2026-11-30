package com.disney.wdpro.park.braze;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import cl0.e;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import n60.a;
import s60.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/park/braze/BrazeBroadcastReceiver;", "Lcl0/e;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ln60/a;", "listener", "Ln60/a;", "a", "()Ln60/a;", "setListener", "(Ln60/a;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class BrazeBroadcastReceiver extends e {

    @Inject
    public a listener;

    public final a a() {
        a aVar = this.listener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    public void onReceive(Context context, Intent intent) {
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
        a().c(new b(bundleExtra));
    }
}
