package com.braintreepayments.browserswitch;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
class ActivityFinder {
    private ActivityFinder() {
    }

    static ActivityFinder newInstance() {
        return new ActivityFinder();
    }

    boolean canResolveActivityForIntent(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }

    boolean deviceHasBrowser(Context context) {
        return canResolveActivityForIntent(context, new Intent("android.intent.action.VIEW", Uri.parse("https://")));
    }
}
