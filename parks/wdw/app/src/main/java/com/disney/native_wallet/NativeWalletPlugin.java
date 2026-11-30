package com.disney.native_wallet;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformViewRegistry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J \u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J*\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00162\u0006\u0010\u001e\u001a\u00020\u00172\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000fH\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010!\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\rH\u0016J\b\u0010&\u001a\u00020\rH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/disney/native_wallet/NativeWalletPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "applicationContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "onAttachedToEngine", C4Constants.LogDomain.DEFAULT, "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", UXProxyConstants.Telemetry.RESULT_KEY, "Lio/flutter/plugin/common/MethodChannel$Result;", "saveToGoogleWallet", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "saveUrl", "intentForSaveUrl", "Landroid/content/Intent;", "uri", "Landroid/net/Uri;", "addToWalletResult", UXProxyConstants.SemanticAction.STATUS_KEY, "errorMessage", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onReattachedToActivityForConfigChanges", "onDetachedFromActivityForConfigChanges", "onDetachedFromActivity", "Companion", "native_wallet_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NativeWalletPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {

    @Deprecated
    @NotNull
    public static final String GOOGLE_WALLET_PACKAGE = "com.google.android.apps.walletnfcrel";

    @Deprecated
    @NotNull
    public static final String MISSING_SAVE_URL = "Missing Google Wallet save URL";

    @Deprecated
    @NotNull
    public static final String NO_LINK_HANDLER = "No app on this device can open the Google Wallet save link";

    @Nullable
    private Activity activity;
    private Context applicationContext;
    private MethodChannel channel;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/native_wallet/NativeWalletPlugin$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "GOOGLE_WALLET_PACKAGE", C4Constants.LogDomain.DEFAULT, "MISSING_SAVE_URL", "NO_LINK_HANDLER", "native_wallet_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Map<String, String> addToWalletResult(String status, String errorMessage) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(UXProxyConstants.SemanticAction.STATUS_KEY, status), TuplesKt.to("errorMessage", errorMessage)});
    }

    static /* synthetic */ Map addToWalletResult$default(NativeWalletPlugin nativeWalletPlugin, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return nativeWalletPlugin.addToWalletResult(str, str2);
    }

    private final Intent intentForSaveUrl(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri).setPackage(GOOGLE_WALLET_PACKAGE);
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        Context context = this.applicationContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            context = null;
        }
        return intent.resolveActivity(context.getPackageManager()) != null ? intent : new Intent("android.intent.action.VIEW", uri);
    }

    private final Map<String, String> saveToGoogleWallet(String saveUrl) {
        if (saveUrl == null || StringsKt.isBlank(saveUrl)) {
            return addToWalletResult("failure", MISSING_SAVE_URL);
        }
        Uri uri = Uri.parse(saveUrl);
        Intrinsics.checkNotNull(uri);
        Intent intentIntentForSaveUrl = intentForSaveUrl(uri);
        try {
            Activity activity = this.activity;
            if (activity != null) {
                activity.startActivity(intentIntentForSaveUrl);
            } else {
                Context context = this.applicationContext;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                    context = null;
                }
                context.startActivity(intentIntentForSaveUrl.addFlags(268435456));
            }
            return addToWalletResult$default(this, "success", null, 2, null);
        } catch (ActivityNotFoundException unused) {
            return addToWalletResult("failure", NO_LINK_HANDLER);
        }
    }

    public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activity = binding.getActivity();
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.applicationContext = applicationContext;
        PlatformViewRegistry platformViewRegistry = flutterPluginBinding.getPlatformViewRegistry();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        platformViewRegistry.registerViewFactory("google_wallet_button", new WalletButtonFactory(binaryMessenger));
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "native_wallet");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromActivity() {
        this.activity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            Context context = null;
            switch (str.hashCode()) {
                case -720068583:
                    if (str.equals("openPassInWallet")) {
                        result.success((Object) null);
                        return;
                    }
                    break;
                case -456039440:
                    if (str.equals("presentAddSecureElementPass")) {
                        result.success(saveToGoogleWallet((String) call.argument("saveUrl")));
                        return;
                    }
                    break;
                case -405424380:
                    if (str.equals("findPassByTicketVid")) {
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 295813384:
                    if (str.equals("findPassInWallet")) {
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 566799047:
                    if (str.equals("getNfcStatus")) {
                        NfcStatusResolver nfcStatusResolver = NfcStatusResolver.INSTANCE;
                        Context context2 = this.applicationContext;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                        } else {
                            context = context2;
                        }
                        result.success(nfcStatusResolver.resolve(context).getValue());
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activity = binding.getActivity();
    }
}
