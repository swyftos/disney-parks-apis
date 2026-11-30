package com.disney.wdpro.commerce_hybrid_ui.dine.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\"#B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\n\u0010\u001e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\nR\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "messageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$DineHybridPluginListener;", "getId", "getWebMessageHandlers", "", "setListener", "", "navigateBack", "showLoader", "hideLoader", "navigateFinderDetail", "facilityId", "entityType", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "getMessageSender", "setMessageSender", HybridUtilities.KEY_NAME_SEND_GUEST_AGE_BAND, "ageBand", "DineHybridPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {

    @NotNull
    public static final String Id = "DineHybridPlugin";
    private DineHybridPluginListener listener;

    @Nullable
    private WebMessageSender messageSender;

    @NotNull
    private Map<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$DineHybridPluginListener;", "", "navigateBack", "", "dismiss", "navigateToLogin", "navigateFinderDetail", "facilityId", "", "entityType", "onStartLoadingScreen", "onFinishLoadingScreen", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DineHybridPluginListener {
        void dismiss();

        void navigateBack();

        void navigateFinderDetail(@NotNull String facilityId, @NotNull String entityType);

        void navigateToLogin();

        void onFinishLoadingScreen();

        void onStartLoadingScreen();
    }

    public DineHybridPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        this.webMessageHandlers = new HashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin$callBackHandler$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                switch (commandName.hashCode()) {
                    case -1170797373:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_DETAIL_PAGE)) {
                            try {
                                JsonObject string = JsonParser.parseString(data);
                                Intrinsics.checkNotNull(string, "null cannot be cast to non-null type com.google.gson.JsonObject");
                                JsonObject jsonObject = string;
                                String asString = jsonObject.get("facilityId").getAsString();
                                String asString2 = jsonObject.get("entityType").getAsString();
                                DineHybridPlugin dineHybridPlugin = this.this$0;
                                Intrinsics.checkNotNull(asString);
                                Intrinsics.checkNotNull(asString2);
                                dineHybridPlugin.navigateFinderDetail(asString, asString2);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                            break;
                        }
                        break;
                    case -700251702:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_PAGE_LOADING)) {
                            this.this$0.showLoader();
                            break;
                        }
                        break;
                    case -401392327:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_DISMISS_BUTTON)) {
                            DineHybridPlugin.DineHybridPluginListener dineHybridPluginListener = this.this$0.listener;
                            if (dineHybridPluginListener == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("listener");
                                dineHybridPluginListener = null;
                            }
                            dineHybridPluginListener.dismiss();
                            break;
                        }
                        break;
                    case 1144178097:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_PAGE_READY)) {
                            this.this$0.hideLoader();
                            break;
                        }
                        break;
                    case 1772043580:
                        if (commandName.equals(HybridUtilities.COMMAND_NAME_BACK_BUTTON)) {
                            this.this$0.navigateBack();
                            break;
                        }
                        break;
                }
            }
        };
        this.webMessageHandlers.put("backButton", callbackHandler);
        this.webMessageHandlers.put("dismissButton", callbackHandler);
        this.webMessageHandlers.put(HybridUtilities.KEY_NAME_DETAIL_PAGE, callbackHandler);
        this.webMessageHandlers.put(HybridUtilities.KEY_NAME_PAGE_LOADING, callbackHandler);
        this.webMessageHandlers.put(HybridUtilities.KEY_NAME_PAGE_READY, callbackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.plugins.a
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.hideLoader$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideLoader$lambda$0(DineHybridPlugin dineHybridPlugin) {
        DineHybridPluginListener dineHybridPluginListener = dineHybridPlugin.listener;
        if (dineHybridPluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridPluginListener = null;
        }
        dineHybridPluginListener.onFinishLoadingScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.plugins.c
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.navigateBack$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateBack$lambda$0(DineHybridPlugin dineHybridPlugin) {
        DineHybridPluginListener dineHybridPluginListener = dineHybridPlugin.listener;
        if (dineHybridPluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridPluginListener = null;
        }
        dineHybridPluginListener.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateFinderDetail(final String facilityId, final String entityType) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.plugins.b
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.navigateFinderDetail$lambda$0(this.a, facilityId, entityType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateFinderDetail$lambda$0(DineHybridPlugin dineHybridPlugin, String str, String str2) {
        DineHybridPluginListener dineHybridPluginListener = dineHybridPlugin.listener;
        if (dineHybridPluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridPluginListener = null;
        }
        dineHybridPluginListener.navigateFinderDetail(str, str2);
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoader() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.plugins.d
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.showLoader$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLoader$lambda$0(DineHybridPlugin dineHybridPlugin) {
        DineHybridPluginListener dineHybridPluginListener = dineHybridPlugin.listener;
        if (dineHybridPluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            dineHybridPluginListener = null;
        }
        dineHybridPluginListener.onStartLoadingScreen();
    }

    @NotNull
    public String getId() {
        return "DineHybridPlugin";
    }

    @Nullable
    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    @NotNull
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void sendGuestAgeBand(@NotNull String ageBand) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(HybridUtilities.KEY_NAME_SEND_GUEST_AGE_BAND, new String[]{ageBand});
        }
    }

    public final void setListener(@NotNull DineHybridPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public void setMessageSender(@NotNull WebMessageSender messageSender) {
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.messageSender = messageSender;
    }
}
