package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002%&B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\nH\u0016J\u001e\u0010\u0013\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0018\u00010\u0014H\u0016J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\b\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002J\n\u0010 \u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010!\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\"\u001a\u00020\u0016J\u0010\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010\nR:\u0010\b\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b0\tj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "Ljava/util/HashMap;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lkotlin/collections/HashMap;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$UCNavigationPluginListener;", "callBackHandler", "messageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getId", "getWebMessageHandlers", "", "setListener", "", "navigateBack", "dismiss", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", HybridUtilities.KEY_NAME_PAYMENT_SHEET_FINISH, "onConfirmationLoaded", "setShouldShowDismissModal", "retrieveRequestItems", "getMessageSender", "setMessageSender", "sendMessageToShowDismissModal", "sendRequestItems", HybridUtilities.PARAM_KEY_ITEMS, "UCNavigationPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UCNavigationPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {

    @NotNull
    public static final String Id = "UCNavigationPlugin";

    @Nullable
    private CallbackHandler<?> callBackHandler;

    @Nullable
    private UCNavigationPluginListener listener;

    @Nullable
    private WebMessageSender messageSender;

    @NotNull
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/plugins/UCNavigationPlugin$UCNavigationPluginListener;", "", "navigateBack", "", "dismiss", HybridUtilities.KEY_NAME_PAYMENT_SHEET_FINISH, "onConfirmationLoaded", "setShouldShowDismissModal", "onReadyForRequestItems", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface UCNavigationPluginListener {
        void dismiss();

        void navigateBack();

        void onConfirmationLoaded();

        void onReadyForRequestItems();

        void paymentSheetFinish();

        void setShouldShowDismissModal();
    }

    public UCNavigationPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.UCNavigationPlugin.1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                switch (commandName.hashCode()) {
                    case -31882495:
                        if (commandName.equals(HybridUtilities.COMMAND_CONFIRMATION_LOADED)) {
                            UCNavigationPlugin.this.onConfirmationLoaded();
                            break;
                        }
                        break;
                    case 83731826:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_BACK_BUTTON)) {
                            UCNavigationPlugin.this.navigateBack();
                        }
                        break;
                    case 192174320:
                        if (commandName.equals(HybridUtilities.COMMAND_READY_FOR_REQUEST_ITEMS)) {
                            UCNavigationPlugin.this.retrieveRequestItems();
                            break;
                        }
                        break;
                    case 1465147715:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_DISMISS_BUTTON)) {
                            UCNavigationPlugin.this.dismiss();
                            break;
                        }
                        break;
                    case 1712699052:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_SHOULD_SHOW_DISMISS_MODAL)) {
                            UCNavigationPlugin.this.setShouldShowDismissModal();
                            break;
                        }
                        break;
                    case 1739372133:
                        if (commandName.equals(HybridUtilities.COMMAND_PAYMENT_SHEET_FINISH)) {
                            UCNavigationPlugin.this.paymentSheetFinish();
                            break;
                        }
                        break;
                }
            }
        };
        this.callBackHandler = callbackHandler;
        map.put("backButton", callbackHandler);
        map.put("dismissButton", this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_PAYMENT_SHEET_FINISH, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_CONFIRMATION_LOADED, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_SHOULD_SHOW_DISMISS_MODAL, this.callBackHandler);
        map.put(HybridUtilities.KEY_NAME_READY_FOR_REQUEST_ITEMS, this.callBackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.j
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.dismiss$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.l
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.navigateBack$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateBack$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.navigateBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConfirmationLoaded() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.i
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.onConfirmationLoaded$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfirmationLoaded$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.onConfirmationLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void paymentSheetFinish() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.h
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.paymentSheetFinish$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paymentSheetFinish$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.paymentSheetFinish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveRequestItems() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.k
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.retrieveRequestItems$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retrieveRequestItems$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.onReadyForRequestItems();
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
    public final void setShouldShowDismissModal() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.plugins.g
            @Override // java.lang.Runnable
            public final void run() {
                UCNavigationPlugin.setShouldShowDismissModal$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setShouldShowDismissModal$lambda$0(UCNavigationPlugin uCNavigationPlugin) {
        UCNavigationPluginListener uCNavigationPluginListener = uCNavigationPlugin.listener;
        if (uCNavigationPluginListener != null) {
            uCNavigationPluginListener.setShouldShowDismissModal();
        }
    }

    @NotNull
    public String getId() {
        return "UCNavigationPlugin";
    }

    @Nullable
    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    @Nullable
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void sendMessageToShowDismissModal() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(HybridUtilities.KEY_CALL_BACK_UC, new String[]{"{\"callbackType\": \"showDismissModal\"}"});
        }
    }

    public final void sendRequestItems(@Nullable String items) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            Intrinsics.checkNotNull(webMessageSender);
            webMessageSender.send(HybridUtilities.KEY_CALL_BACK_UC, new String[]{"{\"callbackType\":\"checkoutRequestItems\", \"items\": " + items + "}"});
        }
    }

    public final void setListener(@NotNull UCNavigationPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public void setMessageSender(@Nullable WebMessageSender messageSender) {
        this.messageSender = messageSender;
    }
}
