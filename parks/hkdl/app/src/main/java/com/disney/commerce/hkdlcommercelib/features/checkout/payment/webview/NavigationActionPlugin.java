package com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.responses.WebPaymentMessage;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u001eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00140\u0013H\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u000b\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/NavigationActionPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "getId", C4Constants.LogDomain.DEFAULT, "ON_PAYMENT_RESULT", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "webMessageHandlers", C4Constants.LogDomain.DEFAULT, "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "messageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getMessageSender", "setMessageSender", C4Constants.LogDomain.DEFAULT, "getWebMessageHandlers", "decidePolicy", C4Constants.LogDomain.DEFAULT, "url", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nWebPaymentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebPaymentActivity.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/payment/webview/NavigationActionPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
public final class NavigationActionPlugin extends Plugin implements NavigationActionDecidable, WebMessageReceivable, WebMessageSendable {
    public static final String ID = "HKDLCommercePlugin";
    private final String ON_PAYMENT_RESULT;
    private Activity activity;
    private WebMessageSender messageSender;
    private Map<String, CallbackHandler<String>> webMessageHandlers;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationActionPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
        this.ON_PAYMENT_RESULT = "onPaymentResult";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.webMessageHandlers = linkedHashMap;
        linkedHashMap.put("onPaymentResult", new CallbackHandler<String>() { // from class: com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.NavigationActionPlugin.1
            public void onError(String commandName, Throwable cause) {
                super.onError(commandName, cause);
                Objects.toString(cause);
            }

            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
                try {
                    WebPaymentMessage webPaymentMessage = (WebPaymentMessage) GsonInstrumentation.fromJson(new Gson(), data, WebPaymentMessage.class);
                    Intent intent = new Intent();
                    intent.putExtra(WebPaymentActivity.RESULT_INTENT, webPaymentMessage);
                    Activity activity = NavigationActionPlugin.this.getActivity();
                    if (activity != null) {
                        activity.setResult(-1, intent);
                    }
                    Activity activity2 = NavigationActionPlugin.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                } catch (Exception e) {
                    e.getLocalizedMessage();
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.equals("alipayhk") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r1.equals("upwrp") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        if (r1.equals("weixin") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        r0 = new android.content.Intent("android.intent.action.VIEW", r4);
        r3 = r3.activity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r3 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        r3.startActivity(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        r4.toString();
        r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int decidePolicy(String url) {
        Uri uri;
        String str;
        if (url == null || (uri = Uri.parse(url)) == null) {
            return 1;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            scheme = C4Constants.LogDomain.DEFAULT;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -791575966:
                break;
            case 3213448:
                str = "http";
                lowerCase.equals(str);
                return 1;
            case 92611469:
                str = "about";
                lowerCase.equals(str);
                return 1;
            case 99617003:
                str = "https";
                lowerCase.equals(str);
                return 1;
            case 111506554:
                break;
            case 1727532237:
                break;
            default:
                return 1;
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public String getId() {
        return ID;
    }

    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    public Map<String, CallbackHandler<String>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    public void setMessageSender(WebMessageSender messageSender) {
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.messageSender = messageSender;
    }
}
