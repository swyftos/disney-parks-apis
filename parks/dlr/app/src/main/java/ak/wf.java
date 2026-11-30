package ak;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.tutorial.ClientModeTutorialActivity;
import com.contentsquare.android.analytics.internal.features.deeplink.DeepLinkActivity;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class wf {

    @NotNull
    public static final cj.c e = new cj.c(null, 1, null);

    @NotNull
    public final DeepLinkActivity a;

    @NotNull
    public final zi.b b;

    @NotNull
    public final r0 c;

    @NotNull
    public final Context d;

    /* JADX WARN: Multi-variable type inference failed */
    public wf(@NotNull DeepLinkActivity deepLinkActivity, @NotNull DeepLinkActivity deepLinkActivity2, @NotNull zi.b bVar, @NotNull r0 r0Var) {
        Intrinsics.checkNotNullParameter(deepLinkActivity, "context");
        Intrinsics.checkNotNullParameter(deepLinkActivity2, "events");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(r0Var, "configureFromDeepLink");
        this.a = deepLinkActivity2;
        this.b = bVar;
        this.c = r0Var;
        Context applicationContext = deepLinkActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.d = applicationContext;
    }

    public final void a(@NotNull Uri uri) {
        JsonConfig.ProjectConfiguration projectConfigurationB;
        JsonConfig.InAppConfig inAppConfig;
        Intrinsics.checkNotNullParameter(uri, "data");
        if (Intrinsics.areEqual("cs-" + this.d.getPackageName(), uri.getScheme())) {
            String queryParameter = uri.getQueryParameter("activationKey");
            String queryParameter2 = uri.getQueryParameter("userId");
            String queryParameter3 = uri.getQueryParameter("configure");
            if (queryParameter == null || queryParameter2 == null) {
                return;
            }
            r0 r0Var = this.c;
            Intrinsics.checkNotNullParameter(queryParameter2, "userId");
            r0Var.a.l(dj.c.INAPP_USER_ID, queryParameter2);
            if (queryParameter3 == null) {
                if (queryParameter.length() <= 0 || queryParameter2.length() <= 0 || (projectConfigurationB = this.b.b()) == null || (inAppConfig = projectConfigurationB.getInAppConfig()) == null) {
                    return;
                }
                String activationKey = inAppConfig.getActivationKey();
                if (activationKey.length() <= 0 || !Intrinsics.areEqual(activationKey, queryParameter)) {
                    return;
                }
                if (!inAppConfig.getEnabled()) {
                    e.j("Contentsquare in-app features is disabled in the project configuration");
                    return;
                } else {
                    androidx.appcompat.app.d dVar = this.a;
                    dVar.startActivity(new Intent((Context) dVar, (Class<?>) ClientModeTutorialActivity.class));
                    return;
                }
            }
            if (Intrinsics.areEqual(queryParameter, "weballwin") && Intrinsics.areEqual(queryParameter2, "iamjenkins")) {
                r0 r0Var2 = this.c;
                Intrinsics.checkNotNullParameter(queryParameter3, "configEntries");
                r0Var2.b.j("Configuration in progress...");
                for (String str : StringsKt.split$default(queryParameter3, new String[]{","}, false, 0, 6, (Object) null)) {
                    List listSplit$default = StringsKt.split$default(str, new String[]{"="}, false, 0, 6, (Object) null);
                    Pair pair = null;
                    if (listSplit$default.size() != 2) {
                        r0Var2.b.h("Skipping invalid entry: " + str);
                    } else {
                        String str2 = (String) listSplit$default.get(0);
                        try {
                            pair = new Pair(dj.c.valueOf(str2), (String) listSplit$default.get(1));
                        } catch (IllegalArgumentException e2) {
                            r0Var2.b.i(e2, "Skipping invalid key = " + str2 + " in " + str);
                        }
                    }
                    if (pair != null) {
                        dj.c cVar = (dj.c) pair.component1();
                        String str3 = (String) pair.component2();
                        r0Var2.b.j("Applying: key = " + cVar + ", value = " + str3);
                        if (StringsKt.toBooleanStrictOrNull(str3) != null) {
                            r0Var2.a.h(cVar, Boolean.parseBoolean(str3));
                        } else if (StringsKt.toIntOrNull(str3) != null) {
                            r0Var2.a.j(cVar, Integer.parseInt(str3));
                        } else {
                            r0Var2.a.l(cVar, str3);
                        }
                    }
                }
                r0Var2.b.j("Configuration is done.");
            }
        }
    }
}
