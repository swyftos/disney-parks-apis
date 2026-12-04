package com.contentsquare.android.analytics.internal.features.deeplink;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.utils.UriBuilder;
import com.contentsquare.android.sdk.C0331y0;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class a {

    @NotNull
    public static final Logger e = new Logger(null, 1, null);

    @NotNull
    public final InterfaceC0029a a;

    @NotNull
    public final Configuration b;

    @NotNull
    public final C0331y0 c;

    @NotNull
    public final Context d;

    /* JADX INFO: renamed from: com.contentsquare.android.analytics.internal.features.deeplink.a$a, reason: collision with other inner class name */
    public interface InterfaceC0029a {
        void a();
    }

    public a(@NotNull Context context, @NotNull InterfaceC0029a interfaceC0029a, @NotNull Configuration configuration, @NotNull C0331y0 c0331y0) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(interfaceC0029a, UriBuilder.ANALYTICS_EVENT_ENDPOINT);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(c0331y0, "configureFromDeepLink");
        this.a = interfaceC0029a;
        this.b = configuration;
        this.c = c0331y0;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.d = applicationContext;
    }

    public final void a(@NotNull Uri uri) {
        JsonConfig.ProjectConfiguration projectConfig;
        JsonConfig.InAppConfig inAppConfig;
        Intrinsics.checkNotNullParameter(uri, "data");
        if (Intrinsics.areEqual("cs-" + this.d.getPackageName(), uri.getScheme())) {
            String queryParameter = uri.getQueryParameter("activationKey");
            String queryParameter2 = uri.getQueryParameter("userId");
            String queryParameter3 = uri.getQueryParameter("configure");
            if (queryParameter == null || queryParameter2 == null) {
                return;
            }
            C0331y0 c0331y0 = this.c;
            c0331y0.getClass();
            Intrinsics.checkNotNullParameter(queryParameter2, "userId");
            c0331y0.a.putString(PreferencesKey.INAPP_USER_ID, queryParameter2);
            if (queryParameter3 == null) {
                if (queryParameter.length() <= 0 || queryParameter2.length() <= 0 || (projectConfig = this.b.getProjectConfig()) == null || (inAppConfig = projectConfig.getInAppConfig()) == null) {
                    return;
                }
                String activationKey = inAppConfig.getActivationKey();
                if (activationKey.length() <= 0 || !Intrinsics.areEqual(activationKey, queryParameter)) {
                    return;
                }
                if (inAppConfig.getEnabled()) {
                    this.a.a();
                    return;
                } else {
                    e.i("Contentsquare in-app features is disabled in the project configuration");
                    return;
                }
            }
            if (Intrinsics.areEqual(queryParameter, "weballwin") && Intrinsics.areEqual(queryParameter2, "iamjenkins")) {
                C0331y0 c0331y1 = this.c;
                c0331y1.getClass();
                Intrinsics.checkNotNullParameter(queryParameter3, "configEntries");
                c0331y1.b.i("Configuration in progress...");
                for (String str : StringsKt.split$default(queryParameter3, new String[]{","}, false, 0, 6, (Object) null)) {
                    List listSplit$default = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, (Object) null);
                    Pair pair = null;
                    if (listSplit$default.size() != 2) {
                        c0331y1.b.e("Skipping invalid entry: " + str);
                    } else {
                        String str2 = (String) listSplit$default.get(0);
                        try {
                            pair = new Pair(PreferencesKey.valueOf(str2), (String) listSplit$default.get(1));
                        } catch (IllegalArgumentException e2) {
                            c0331y1.b.e(e2, "Skipping invalid key = " + str2 + " in " + str);
                        }
                    }
                    if (pair != null) {
                        PreferencesKey preferencesKey = (PreferencesKey) pair.component1();
                        String str3 = (String) pair.component2();
                        c0331y1.b.i("Applying: key = " + preferencesKey + ", value = " + str3);
                        if (StringsKt.toBooleanStrictOrNull(str3) != null) {
                            c0331y1.a.putBoolean(preferencesKey, Boolean.parseBoolean(str3));
                        } else if (StringsKt.toIntOrNull(str3) != null) {
                            c0331y1.a.putInt(preferencesKey, Integer.parseInt(str3));
                        } else {
                            c0331y1.a.putString(preferencesKey, str3);
                        }
                    }
                }
                c0331y1.b.i("Configuration is done.");
            }
        }
    }
}
