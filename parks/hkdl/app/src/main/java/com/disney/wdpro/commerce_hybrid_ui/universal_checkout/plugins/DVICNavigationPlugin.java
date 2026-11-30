package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin;
import com.google.common.base.v;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import ho.DVICNavigationData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u0003:\u00029:B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u00122\u0010\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b-\u0010.R@\u00101\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0/j\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00105R\u001c\u00106\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "m", "()V", "Lho/a;", "dvicNavigationData", "y", "(Lho/a;)V", "o", "u", "s", "", "url", "q", "(Ljava/lang/String;)V", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$c;", "listener", "x", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$c;)V", "method", "", UXProxyConstants.FlowControl.PARAMS_KEY, "w", "(Ljava/lang/String;[Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getMessageSender", "()Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "messageSender", "setMessageSender", "(Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "webMessageHandlers", "Ljava/util/HashMap;", "webMessageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$c;", "callBackHandler", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Companion", "c", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DVICNavigationPlugin extends Plugin implements WebMessageSendable, WebMessageReceivable {
    private CallbackHandler<?> callBackHandler;
    private c listener;
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;
    private WebMessageSender webMessageSender;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$a", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class a extends CallbackHandler<String> {
        a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void onMessage(String commandName, String data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            DVICNavigationData dVICNavigationData = (DVICNavigationData) GsonInstrumentation.fromJson(new Gson(), data, DVICNavigationData.class);
            switch (commandName.hashCode()) {
                case -1408932036:
                    if (commandName.equals("DVICNavigationPlugin.showLoginModal")) {
                        DVICNavigationPlugin.this.u();
                        break;
                    }
                    break;
                case -1060144271:
                    if (commandName.equals("DVICNavigationPlugin.openInterstitial") && !v.b(dVICNavigationData.getInterstitialText()) && !v.b(dVICNavigationData.getUrl())) {
                        DVICNavigationPlugin dVICNavigationPlugin = DVICNavigationPlugin.this;
                        Intrinsics.checkNotNull(dVICNavigationData);
                        dVICNavigationPlugin.y(dVICNavigationData);
                    }
                    break;
                case -333979083:
                    if (commandName.equals("DVICNavigationPlugin.showDvicContent")) {
                        DVICNavigationPlugin.this.m();
                        break;
                    }
                    break;
                case -69171511:
                    if (commandName.equals("DVICNavigationPlugin.requestSecondaryLogin")) {
                        DVICNavigationPlugin.this.s();
                        break;
                    }
                    break;
                case 192796489:
                    if (commandName.equals("DVICNavigationPlugin.openChase") && !v.b(dVICNavigationData.getUrl())) {
                        DVICNavigationPlugin.this.q(dVICNavigationData.getUrl());
                    }
                    break;
                case 2012914529:
                    if (commandName.equals("DVICNavigationPlugin.dismissButton")) {
                        DVICNavigationPlugin.this.o();
                        break;
                    }
                    break;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bJ#\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$c;", "", "", "url", "", "c", "(Ljava/lang/String;)V", "navigateBack", "()V", "d", "hideLoader", "", "alertCopy", "b", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void a();

        void b(CharSequence alertCopy, String url);

        void c(String url);

        void d();

        void hideLoader();

        void navigateBack();
    }

    public DVICNavigationPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        a aVar = new a();
        this.callBackHandler = aVar;
        map.put("openChase", aVar);
        map.put("dismissButton", this.callBackHandler);
        map.put("showDvicContent", this.callBackHandler);
        map.put("showLoginModal", this.callBackHandler);
        map.put("openInterstitial", this.callBackHandler);
        map.put("requestSecondaryLogin", this.callBackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        runOnUIThread(new Runnable() { // from class: io.c
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.n(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(DVICNavigationPlugin dVICNavigationPlugin) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.hideLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        runOnUIThread(new Runnable() { // from class: io.d
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.p(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(DVICNavigationPlugin dVICNavigationPlugin) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.navigateBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(final String url) {
        runOnUIThread(new Runnable() { // from class: io.e
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.r(this.a, url);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(DVICNavigationPlugin dVICNavigationPlugin, String str) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.c(str);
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
        runOnUIThread(new Runnable() { // from class: io.f
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.t(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(DVICNavigationPlugin dVICNavigationPlugin) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        runOnUIThread(new Runnable() { // from class: io.a
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.v(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(DVICNavigationPlugin dVICNavigationPlugin) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(final DVICNavigationData dvicNavigationData) {
        runOnUIThread(new Runnable() { // from class: io.b
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.z(this.a, dvicNavigationData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(DVICNavigationPlugin dVICNavigationPlugin, DVICNavigationData dVICNavigationData) {
        c cVar = dVICNavigationPlugin.listener;
        if (cVar != null) {
            cVar.b(b0.j(dVICNavigationData.getInterstitialText()), dVICNavigationData.getUrl());
        }
    }

    public String getId() {
        return "DVICNavigationPlugin";
    }

    /* JADX INFO: renamed from: getMessageSender, reason: from getter */
    public WebMessageSender getWebMessageSender() {
        return this.webMessageSender;
    }

    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public void setMessageSender(WebMessageSender messageSender) {
        this.webMessageSender = messageSender;
    }

    public final void w(String method, String[] params) {
        WebMessageSender webMessageSender = this.webMessageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(method, params);
        }
    }

    public final void x(c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
