package com.disney.wdpro.commerce_hybrid_ui.calendar.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.calendar.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u0018\u0019B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\tH\u0016J\u001e\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R:\u0010\u0007\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n0\bj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/TnpSpaNavigationPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "webMessageHandlers", "Ljava/util/HashMap;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "Lkotlin/collections/HashMap;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/TnpSpaNavigationPlugin$TnpSpaNavigationPluginListener;", "getId", "getWebMessageHandlers", "", "setListener", "", "navigateBack", "dismiss", "runOnUIThread", "runnable", "Ljava/lang/Runnable;", "TnpSpaNavigationPluginListener", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TnpSpaNavigationPlugin extends Plugin implements WebMessageReceivable {

    @NotNull
    public static final String ID = "TNPSpaPlugin";

    @Nullable
    private TnpSpaNavigationPluginListener listener;

    @NotNull
    private final HashMap<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/TnpSpaNavigationPlugin$TnpSpaNavigationPluginListener;", "", "navigateBack", "", "finish", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TnpSpaNavigationPluginListener {
        void finish();

        void navigateBack();
    }

    public TnpSpaNavigationPlugin(@Nullable PluginConfig pluginConfig) {
        super(pluginConfig);
        HashMap<String, CallbackHandler<?>> map = new HashMap<>();
        this.webMessageHandlers = map;
        map.put(HybridUtilities.KEY_NAME_BACK_TO_PASSPORT, new CallbackHandler<String>() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.TnpSpaNavigationPlugin$callbackHandler$1
            public void onMessage(String commandName, String data) {
                super.onMessage(commandName, data);
                if (Intrinsics.areEqual(HybridUtilities.COMMAND_NAME_BACK_TO_PASSPORT, commandName)) {
                    this.this$0.dismiss();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.g
            @Override // java.lang.Runnable
            public final void run() {
                TnpSpaNavigationPlugin.dismiss$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismiss$lambda$0(TnpSpaNavigationPlugin tnpSpaNavigationPlugin) {
        TnpSpaNavigationPluginListener tnpSpaNavigationPluginListener = tnpSpaNavigationPlugin.listener;
        if (tnpSpaNavigationPluginListener != null) {
            tnpSpaNavigationPluginListener.finish();
        }
    }

    private final void navigateBack() {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.f
            @Override // java.lang.Runnable
            public final void run() {
                TnpSpaNavigationPlugin.navigateBack$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void navigateBack$lambda$0(TnpSpaNavigationPlugin tnpSpaNavigationPlugin) {
        TnpSpaNavigationPluginListener tnpSpaNavigationPluginListener = tnpSpaNavigationPlugin.listener;
        if (tnpSpaNavigationPluginListener != null) {
            tnpSpaNavigationPluginListener.navigateBack();
        }
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    @NotNull
    public String getId() {
        return "TNPSpaPlugin";
    }

    @Nullable
    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void setListener(@NotNull TnpSpaNavigationPluginListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
