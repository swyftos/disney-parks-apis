package com.disney.hkdlprofile.weblogin;

import android.content.Intent;
import android.net.Uri;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/hkdlprofile/weblogin/WebLoginPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/disney/hkdlprofile/weblogin/WebLoginActivity;", "isDemoFlow", "", "getId", "", "decidePolicy", "", "url", "initAssignWebActivityReferenceInPlugin", "", "handleLoginDeeplinkUri", "uri", "Landroid/net/Uri;", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebLoginPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebLoginPlugin.kt\ncom/disney/hkdlprofile/weblogin/WebLoginPlugin\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,68:1\n29#2:69\n*S KotlinDebug\n*F\n+ 1 WebLoginPlugin.kt\ncom/disney/hkdlprofile/weblogin/WebLoginPlugin\n*L\n27#1:69\n*E\n"})
public final class WebLoginPlugin extends Plugin implements NavigationActionDecidable {
    public static final String ID = "WebLoginPlugin";
    public static final String WHITELIST_SCHEME_HKDL = "hkdl";
    private WeakReference<WebLoginActivity> activity;
    private boolean isDemoFlow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [android.content.Context, android.content.ContextWrapper, com.disney.hkdlprofile.weblogin.WebLoginActivity] */
    private final int handleLoginDeeplinkUri(Uri uri) {
        try {
            Result.Companion companion = Result.Companion;
            WeakReference<WebLoginActivity> weakReference = this.activity;
            if (weakReference == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                weakReference = null;
            }
            WebLoginActivity webLoginActivity = weakReference.get();
            if (webLoginActivity == 0) {
                return 1;
            }
            if (!this.isDemoFlow) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.appendQueryParameter("signature", webLoginActivity.getSignature());
                webLoginActivity.startActivity(new Intent("android.intent.action.VIEW", builderBuildUpon.build()));
                return 0;
            }
            Intent intent = new Intent(webLoginActivity.getBaseContext(), (Class<?>) WebLoginActivity.class);
            intent.putExtra(WebLoginActivity.KEY_JWT, uri.getQueryParameter(HKDLProfileConstants.A2S_AUTH_CODE_JWT));
            intent.putExtra("signature", webLoginActivity.getSignature());
            webLoginActivity.startActivity(intent);
            return 0;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th)));
            if (th2 != null) {
                Objects.toString(uri);
                th2.toString();
            }
            return 1;
        }
    }

    public int decidePolicy(String url) {
        Uri uri;
        if (url != null && (uri = Uri.parse(url)) != null) {
            String scheme = uri.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "hkdl")) {
                return handleLoginDeeplinkUri(uri);
            }
        }
        return 1;
    }

    public String getId() {
        return ID;
    }

    public final void initAssignWebActivityReferenceInPlugin(WebLoginActivity activity, boolean isDemoFlow) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = new WeakReference<>(activity);
        this.isDemoFlow = isDemoFlow;
    }
}
