package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.DVICNavigationData;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.RememberMeCookie;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.support.util.e0;
import com.google.common.base.y;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002+,B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\nH\u0016J\u001e\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0018\u00010\u0014H\u0016J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u0010J'\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0016H\u0002J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0012\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020'H\u0002J\n\u0010(\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010)\u001a\u00020\u00162\b\u0010*\u001a\u0004\u0018\u00010\u000eH\u0016R:\u0010\b\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\tj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "Ljava/util/HashMap;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lkotlin/collections/HashMap;", "webMessageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$DVICNavigationPluginListener;", "callBackHandler", "getId", "getWebMessageHandlers", "", "setListener", "", "sendMessageToDvic", "method", "params", "", "(Ljava/lang/String;[Ljava/lang/String;)V", "hideLoader", "showDialog", "dvicNavigationData", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/DVICNavigationData;", "navigateBack", "navigateToNewLogin", "navigateToLoginNoRefresh", "navigateToChaseScreen", "url", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "getMessageSender", "setMessageSender", "messageSender", "DVICNavigationPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DVICNavigationPlugin extends Plugin implements WebMessageSendable, WebMessageReceivable {

    @NotNull
    public static final String Id = "DVICNavigationPlugin";

    @Nullable
    private CallbackHandler<?> callBackHandler;

    @Nullable
    private DVICNavigationPluginListener listener;

    @NotNull
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Nullable
    private WebMessageSender webMessageSender;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/DVICNavigationPlugin$DVICNavigationPluginListener;", "", "navigateToChaseScreen", "", "url", "", "navigateBack", "navigateToNewLogin", "hideLoader", "showDialog", "alertCopy", "", "sendContinueButtonEvent", "sendCancelButtonEvent", "navigateToLoginNoRefresh", "sendSecondaryLoginResult", "rememberMeCookie", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/models/RememberMeCookie;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DVICNavigationPluginListener {
        void hideLoader();

        void navigateBack();

        void navigateToChaseScreen(@Nullable String url);

        void navigateToLoginNoRefresh();

        void navigateToNewLogin();

        void sendCancelButtonEvent();

        void sendContinueButtonEvent();

        void sendSecondaryLoginResult(@Nullable RememberMeCookie rememberMeCookie);

        void showDialog(@Nullable CharSequence alertCopy, @Nullable String url);
    }

    public DVICNavigationPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.DVICNavigationPlugin.1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                DVICNavigationData dVICNavigationData = (DVICNavigationData) GsonInstrumentation.fromJson(new Gson(), data, DVICNavigationData.class);
                switch (commandName.hashCode()) {
                    case -1408932036:
                        if (commandName.equals(HybridUtilities.COMMAND_SHOW_DVIC_LOGIN)) {
                            DVICNavigationPlugin.this.navigateToNewLogin();
                            break;
                        }
                        break;
                    case -1060144271:
                        if (commandName.equals(HybridUtilities.COMMAND_OPEN_INTERSTITIAL) && !y.b(dVICNavigationData.getInterstitialText()) && !y.b(dVICNavigationData.getUrl())) {
                            DVICNavigationPlugin dVICNavigationPlugin = DVICNavigationPlugin.this;
                            Intrinsics.checkNotNull(dVICNavigationData);
                            dVICNavigationPlugin.showDialog(dVICNavigationData);
                        }
                        break;
                    case -333979083:
                        if (commandName.equals(HybridUtilities.COMMAND_SHOW_DVIC_CONTENT)) {
                            DVICNavigationPlugin.this.hideLoader();
                            break;
                        }
                        break;
                    case -69171511:
                        if (commandName.equals(HybridUtilities.COMMAND_REQUEST_SECONDARY_LOGIN)) {
                            DVICNavigationPlugin.this.navigateToLoginNoRefresh();
                            break;
                        }
                        break;
                    case 192796489:
                        if (commandName.equals(HybridUtilities.COMMAND_OPEN_CHASE) && !y.b(dVICNavigationData.getUrl())) {
                            DVICNavigationPlugin.this.navigateToChaseScreen(dVICNavigationData.getUrl());
                        }
                        break;
                    case 2012914529:
                        if (commandName.equals(HybridUtilities.COMMAND_CLOSE_CLP)) {
                            DVICNavigationPlugin.this.navigateBack();
                            break;
                        }
                        break;
                }
            }
        };
        this.callBackHandler = callbackHandler;
        map.put(HybridUtilities.KEY_NAME_OPEN_CHASE, callbackHandler);
        map.put("dismissButton", this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_SHOW_DVIC_CONTENT, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_SHOW_DVIC_LOGIN, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_OPEN_INTERSTITIAL, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_REQUEST_SECONDARY_LOGIN, this.callBackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.c
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.hideLoader$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideLoader$lambda$0(DVICNavigationPlugin dVICNavigationPlugin) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.hideLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.d
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.navigateBack$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateBack$lambda$0(DVICNavigationPlugin dVICNavigationPlugin) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.navigateBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToChaseScreen(final String url) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.e
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.navigateToChaseScreen$lambda$0(this.a, url);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToChaseScreen$lambda$0(DVICNavigationPlugin dVICNavigationPlugin, String str) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.navigateToChaseScreen(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToLoginNoRefresh() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.f
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.navigateToLoginNoRefresh$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToLoginNoRefresh$lambda$0(DVICNavigationPlugin dVICNavigationPlugin) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.navigateToLoginNoRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToNewLogin() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.a
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.navigateToNewLogin$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateToNewLogin$lambda$0(DVICNavigationPlugin dVICNavigationPlugin) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.navigateToNewLogin();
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
    public final void showDialog(final DVICNavigationData dvicNavigationData) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.b
            @Override // java.lang.Runnable
            public final void run() {
                DVICNavigationPlugin.showDialog$lambda$0(this.a, dvicNavigationData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$0(DVICNavigationPlugin dVICNavigationPlugin, DVICNavigationData dVICNavigationData) {
        DVICNavigationPluginListener dVICNavigationPluginListener = dVICNavigationPlugin.listener;
        if (dVICNavigationPluginListener != null) {
            dVICNavigationPluginListener.showDialog(e0.j(dVICNavigationData.getInterstitialText()), dVICNavigationData.getUrl());
        }
    }

    @NotNull
    public String getId() {
        return "DVICNavigationPlugin";
    }

    @Nullable
    /* JADX INFO: renamed from: getMessageSender, reason: from getter */
    public WebMessageSender getWebMessageSender() {
        return this.webMessageSender;
    }

    @Nullable
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void sendMessageToDvic(@Nullable String method, @Nullable String[] params) {
        WebMessageSender webMessageSender = this.webMessageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(method, params);
        }
    }

    public final void setListener(@NotNull DVICNavigationPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public void setMessageSender(@Nullable WebMessageSender messageSender) {
        this.webMessageSender = messageSender;
    }
}
