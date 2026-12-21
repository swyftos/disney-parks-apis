package com.urbanairship.android.framework.proxy;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class ExtenderProvider {
    private static final Companion Companion = new Companion(null);
    private boolean created;
    private AirshipPluginExtender extender;

    public final AirshipPluginExtender get(Context context) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        if (!this.created) {
            this.extender = createExtender(context);
        }
        return this.extender;
    }

    public final void reset() {
        this.created = false;
        this.extender = null;
    }

    private final AirshipPluginExtender createExtender(Context context) {
        String string;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || (string = bundle.getString("com.urbanairship.plugin.extender")) == null) {
                return null;
            }
            try {
                Object objNewInstance = Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.urbanairship.android.framework.proxy.AirshipPluginExtender");
                return (AirshipPluginExtender) objNewInstance;
            } catch (Exception e) {
                ProxyLogger.error(e, "Unable to create extender: " + string, new Object[0]);
                return null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
