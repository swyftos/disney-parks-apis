package com.disney.wdpro.sag.find_merchandise.hybrid;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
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

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001&B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\nH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\tH\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\nJ\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\nJ\b\u0010 \u001a\u00020\u0014H\u0002J\b\u0010!\u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%H\u0014R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/hybrid/FindMerchHybridPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "messageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "listener", "Lcom/disney/wdpro/sag/find_merchandise/hybrid/FindMerchHybridPluginListener;", "getId", "getMessageSender", "getWebMessageHandlers", "setMessageSender", "", "setListener", "notifyOnBackButtonPressed", "notifyGuestIsOnProperty", "isGuestOnProperty", "", "notifyAppVersion", FindMerchHybridPlugin.KEY_MESSAGE_APP_VERSION, "notifyOsVersion", FindMerchHybridPlugin.KEY_MESSAGE_OS_VERSION, "notifyGeolocation", FindMerchHybridPlugin.KEY_MESSAGE_GEOLOCATION, "checkIfGuestIsOnProperty", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "navigateBack", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public class FindMerchHybridPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {

    @NotNull
    public static final String COMMAND_NAME_BACK_BUTTON = "FindMerchHybridPlugin.backButton";

    @NotNull
    public static final String COMMAND_NAME_DISMISS_BUTTON = "FindMerchHybridPlugin.dismiss";

    @NotNull
    public static final String COMMAND_NAME_GET_APP_VERSION = "FindMerchHybridPlugin.getAppVersion";

    @NotNull
    public static final String COMMAND_NAME_IS_ON_PROPERTY_ACTION = "FindMerchHybridPlugin.isOnPropertyAction";

    @NotNull
    public static final String COMMAND_NAME_REQUEST_GEOLOCATION = "FindMerchHybridPlugin.requestGeolocation";

    @NotNull
    public static final String COMMAND_NAME_REQUEST_OS_VERSION = "FindMerchHybridPlugin.requestOSVersion";

    @NotNull
    public static final String COMMAND_NAME_SHOW_ERROR_BANNER = "FindMerchHybridPlugin.showErrorBanner";

    @NotNull
    public static final String ID = "FindMerchHybridPlugin";

    @NotNull
    public static final String KEY_MESSAGE_APP_VERSION = "appVersion";

    @NotNull
    public static final String KEY_MESSAGE_GEOLOCATION = "geolocation";

    @NotNull
    public static final String KEY_MESSAGE_IS_ON_PROPERTY = "isOnProperty";

    @NotNull
    public static final String KEY_MESSAGE_ON_BACK_BUTTON_PRESSED = "onBackButtonPressed";

    @NotNull
    public static final String KEY_MESSAGE_OS_VERSION = "osVersion";

    @NotNull
    public static final String KEY_NAME_BACK_BUTTON = "backButton";

    @NotNull
    public static final String KEY_NAME_DISMISS_BUTTON = "dismiss";

    @NotNull
    public static final String KEY_NAME_GET_APP_VERSION = "getAppVersion";

    @NotNull
    public static final String KEY_NAME_IS_ON_PROPERTY_ACTION = "isOnPropertyAction";

    @NotNull
    public static final String KEY_NAME_REQUEST_GEOLOCATION = "requestGeolocation";

    @NotNull
    public static final String KEY_NAME_REQUEST_OS_VERSION = "requestOSVersion";

    @NotNull
    public static final String KEY_NAME_SHOW_ERROR_BANNER = "showErrorBanner";

    @Nullable
    private FindMerchHybridPluginListener listener;

    @Nullable
    private WebMessageSender messageSender;

    @NotNull
    private Map<String, CallbackHandler<?>> webMessageHandlers;
    public static final int $stable = 8;

    public FindMerchHybridPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        this.webMessageHandlers = new HashMap();
        CallbackHandler<String> callbackHandler = new CallbackHandler<String>() { // from class: com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin$callbackHandler$1
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public void onMessage(String commandName, String data) {
                FindMerchHybridPluginListener findMerchHybridPluginListener;
                FindMerchHybridPluginListener findMerchHybridPluginListener2;
                FindMerchHybridPluginListener findMerchHybridPluginListener3;
                FindMerchHybridPluginListener findMerchHybridPluginListener4;
                Intrinsics.checkNotNullParameter(commandName, "commandName");
                Intrinsics.checkNotNullParameter(data, "data");
                switch (commandName.hashCode()) {
                    case -2082315663:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_DISMISS_BUTTON) && (findMerchHybridPluginListener = this.this$0.listener) != null) {
                            findMerchHybridPluginListener.dismiss();
                        }
                        break;
                    case -1754766547:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_IS_ON_PROPERTY_ACTION)) {
                            this.this$0.checkIfGuestIsOnProperty();
                            break;
                        }
                        break;
                    case -1307349762:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_SHOW_ERROR_BANNER)) {
                            this.this$0.showErrorBanner();
                            break;
                        }
                        break;
                    case -795246158:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_BACK_BUTTON)) {
                            this.this$0.navigateBack();
                            break;
                        }
                        break;
                    case -558538220:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_GET_APP_VERSION) && (findMerchHybridPluginListener2 = this.this$0.listener) != null) {
                            findMerchHybridPluginListener2.getAppVersion();
                        }
                        break;
                    case 131089566:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_REQUEST_OS_VERSION) && (findMerchHybridPluginListener3 = this.this$0.listener) != null) {
                            findMerchHybridPluginListener3.getOsVersion();
                        }
                        break;
                    case 1916685744:
                        if (commandName.equals(FindMerchHybridPlugin.COMMAND_NAME_REQUEST_GEOLOCATION) && (findMerchHybridPluginListener4 = this.this$0.listener) != null) {
                            findMerchHybridPluginListener4.getGeolocation();
                        }
                        break;
                }
            }
        };
        this.webMessageHandlers.put(KEY_NAME_BACK_BUTTON, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_DISMISS_BUTTON, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_IS_ON_PROPERTY_ACTION, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_GET_APP_VERSION, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_REQUEST_OS_VERSION, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_REQUEST_GEOLOCATION, callbackHandler);
        this.webMessageHandlers.put(KEY_NAME_SHOW_ERROR_BANNER, callbackHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfGuestIsOnProperty() {
        FindMerchHybridPluginListener findMerchHybridPluginListener = this.listener;
        if (findMerchHybridPluginListener != null) {
            findMerchHybridPluginListener.checkIfGuestIsOnProperty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.sag.find_merchandise.hybrid.b
            @Override // java.lang.Runnable
            public final void run() {
                FindMerchHybridPlugin.navigateBack$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateBack$lambda$0(FindMerchHybridPlugin findMerchHybridPlugin) {
        FindMerchHybridPluginListener findMerchHybridPluginListener = findMerchHybridPlugin.listener;
        if (findMerchHybridPluginListener != null) {
            findMerchHybridPluginListener.navigateBack();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorBanner() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.sag.find_merchandise.hybrid.a
            @Override // java.lang.Runnable
            public final void run() {
                FindMerchHybridPlugin.showErrorBanner$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorBanner$lambda$0(FindMerchHybridPlugin findMerchHybridPlugin) {
        FindMerchHybridPluginListener findMerchHybridPluginListener = findMerchHybridPlugin.listener;
        if (findMerchHybridPluginListener != null) {
            findMerchHybridPluginListener.showErrorBanner();
        }
    }

    @NotNull
    public String getId() {
        return ID;
    }

    @Nullable
    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    @NotNull
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void notifyAppVersion(@NotNull String appVersion) {
        Intrinsics.checkNotNullParameter(appVersion, KEY_MESSAGE_APP_VERSION);
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(KEY_MESSAGE_APP_VERSION, new String[]{appVersion});
        }
    }

    public final void notifyGeolocation(@NotNull String geolocation) {
        Intrinsics.checkNotNullParameter(geolocation, KEY_MESSAGE_GEOLOCATION);
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(KEY_MESSAGE_GEOLOCATION, new String[]{geolocation});
        }
    }

    public final void notifyGuestIsOnProperty(boolean isGuestOnProperty) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(KEY_MESSAGE_IS_ON_PROPERTY, new String[]{String.valueOf(isGuestOnProperty)});
        }
    }

    public final void notifyOnBackButtonPressed() {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(KEY_MESSAGE_ON_BACK_BUTTON_PRESSED, (String[]) null);
        }
    }

    public final void notifyOsVersion(@NotNull String osVersion) {
        Intrinsics.checkNotNullParameter(osVersion, KEY_MESSAGE_OS_VERSION);
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send(KEY_MESSAGE_OS_VERSION, new String[]{osVersion});
        }
    }

    protected void runOnUIThread(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public final void setListener(@Nullable FindMerchHybridPluginListener listener) {
        this.listener = listener;
    }

    public void setMessageSender(@Nullable WebMessageSender messageSender) {
        this.messageSender = messageSender;
    }
}
