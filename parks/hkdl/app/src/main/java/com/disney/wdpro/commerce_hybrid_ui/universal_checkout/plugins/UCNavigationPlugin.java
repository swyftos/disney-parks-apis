package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u0003:\u000223B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nJ\u0017\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b'\u0010(R@\u0010+\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00180)j\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0018`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u001c\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00100¨\u00064"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "o", "()V", "m", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "s", "q", "z", "u", "", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$c;", "listener", "y", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$c;)V", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getMessageSender", "()Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "messageSender", "setMessageSender", "(Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;)V", "w", "items", "x", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "webMessageHandlers", "Ljava/util/HashMap;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$c;", "callBackHandler", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "Companion", "c", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UCNavigationPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {
    private CallbackHandler<?> callBackHandler;
    private c listener;
    private WebMessageSender messageSender;
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$a", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends CallbackHandler<String> {
        a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void onMessage(String commandName, String data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            switch (commandName.hashCode()) {
                case -31882495:
                    if (commandName.equals("UCNavigationPlugin.ucConfirmationLoaded")) {
                        UCNavigationPlugin.this.q();
                        break;
                    }
                    break;
                case 83731826:
                    if (commandName.equals("UCNavigationPlugin.backButton")) {
                        UCNavigationPlugin.this.o();
                    }
                    break;
                case 192174320:
                    if (commandName.equals("UCNavigationPlugin.readyForRequestItems")) {
                        UCNavigationPlugin.this.u();
                        break;
                    }
                    break;
                case 1465147715:
                    if (commandName.equals("UCNavigationPlugin.dismissButton")) {
                        UCNavigationPlugin.this.m();
                        break;
                    }
                    break;
                case 1712699052:
                    if (commandName.equals("UCNavigationPlugin.shouldShowDismissModal")) {
                        UCNavigationPlugin.this.z();
                        break;
                    }
                    break;
                case 1739372133:
                    if (commandName.equals("UCNavigationPlugin.paymentSheetFinish")) {
                        UCNavigationPlugin.this.s();
                        break;
                    }
                    break;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$c;", "", "", "navigateBack", "()V", "dismiss", "L", "N", "M", "K", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void K();

        void L();

        void M();

        void N();

        void dismiss();

        void navigateBack();
    }

    public UCNavigationPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        a aVar = new a();
        this.callBackHandler = aVar;
        map.put("backButton", aVar);
        map.put("dismissButton", this.callBackHandler);
        map.put("paymentSheetFinish", this.callBackHandler);
        map.put("ucConfirmationLoaded", this.callBackHandler);
        map.put("shouldShowDismissModal", this.callBackHandler);
        map.put("readyForRequestItems", this.callBackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.M();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        runOnUIThread(new Runnable() { // from class: io.j
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.n(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        runOnUIThread(new Runnable() { // from class: io.l
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.p(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.navigateBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        runOnUIThread(new Runnable() { // from class: io.i
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.r(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.N();
        }
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        runOnUIThread(new Runnable() { // from class: io.h
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.t(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        runOnUIThread(new Runnable() { // from class: io.k
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.v(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(UCNavigationPlugin uCNavigationPlugin) {
        c cVar = uCNavigationPlugin.listener;
        if (cVar != null) {
            cVar.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        runOnUIThread(new Runnable() { // from class: io.g
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.A(this.a);
            }
        });
    }

    public String getId() {
        return "UCNavigationPlugin";
    }

    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public void setMessageSender(WebMessageSender messageSender) {
        this.messageSender = messageSender;
    }

    public final void w() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send("callbackUC", new String[]{"{\"callbackType\": \"showDismissModal\"}"});
        }
    }

    public final void x(String items) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send("callbackUC", new String[]{"{\"callbackType\":\"checkoutRequestItems\", \"items\": " + items + "}"});
        }
    }

    public final void y(c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
