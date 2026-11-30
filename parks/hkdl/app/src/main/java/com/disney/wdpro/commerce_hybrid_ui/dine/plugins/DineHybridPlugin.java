package com.disney.wdpro.commerce_hybrid_ui.dine.plugins;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002-.B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\r¢\u0006\u0004\b#\u0010$R&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "config", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "l", "()V", "q", "j", "", "facilityId", "entityType", "n", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "getWebMessageHandlers", "()Ljava/util/Map;", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "getMessageSender", "()Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "messageSender", "setMessageSender", "(Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;)V", "ageBand", "p", "(Ljava/lang/String;)V", "", "webMessageHandlers", "Ljava/util/Map;", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$b;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$b;", "Companion", "b", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineHybridPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {
    private b listener;
    private WebMessageSender messageSender;
    private Map<String, CallbackHandler<?>> webMessageHandlers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$b;", "", "", "navigateBack", "()V", "dismiss", "", "facilityId", "entityType", "g1", "(Ljava/lang/String;Ljava/lang/String;)V", "k", "j", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void dismiss();

        void g1(String facilityId, String entityType);

        void j();

        void k();

        void navigateBack();
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$c", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends CallbackHandler<String> {
        c() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public void onMessage(String commandName, String data) {
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            Intrinsics.checkNotNullParameter(data, "data");
            switch (commandName.hashCode()) {
                case -1170797373:
                    if (commandName.equals("DineHybridPlugin.detailPage")) {
                        try {
                            JsonObject string = JsonParser.parseString(data);
                            Intrinsics.checkNotNull(string, "null cannot be cast to non-null type com.google.gson.JsonObject");
                            JsonObject jsonObject = string;
                            String asString = jsonObject.get("facilityId").getAsString();
                            String asString2 = jsonObject.get("entityType").getAsString();
                            DineHybridPlugin dineHybridPlugin = DineHybridPlugin.this;
                            Intrinsics.checkNotNull(asString);
                            Intrinsics.checkNotNull(asString2);
                            dineHybridPlugin.n(asString, asString2);
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                    }
                    break;
                case -700251702:
                    if (commandName.equals("DineHybridPlugin.pageLoading")) {
                        DineHybridPlugin.this.q();
                        break;
                    }
                    break;
                case -401392327:
                    if (commandName.equals("DineHybridPlugin.dismissButton")) {
                        b bVar = DineHybridPlugin.this.listener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("listener");
                            bVar = null;
                        }
                        bVar.dismiss();
                        break;
                    }
                    break;
                case 1144178097:
                    if (commandName.equals("DineHybridPlugin.pageReady")) {
                        DineHybridPlugin.this.j();
                        break;
                    }
                    break;
                case 1772043580:
                    if (commandName.equals("DineHybridPlugin.backButton")) {
                        DineHybridPlugin.this.l();
                        break;
                    }
                    break;
            }
        }
    }

    public DineHybridPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.webMessageHandlers = new HashMap();
        c cVar = new c();
        this.webMessageHandlers.put("backButton", cVar);
        this.webMessageHandlers.put("dismissButton", cVar);
        this.webMessageHandlers.put("detailPage", cVar);
        this.webMessageHandlers.put("pageLoading", cVar);
        this.webMessageHandlers.put("pageReady", cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        runOnUIThread(new Runnable() { // from class: on.a
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.k(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(DineHybridPlugin dineHybridPlugin) {
        b bVar = dineHybridPlugin.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        runOnUIThread(new Runnable() { // from class: on.c
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.m(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(DineHybridPlugin dineHybridPlugin) {
        b bVar = dineHybridPlugin.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.navigateBack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(final String facilityId, final String entityType) {
        runOnUIThread(new Runnable() { // from class: on.b
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.o(this.a, facilityId, entityType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(DineHybridPlugin dineHybridPlugin, String str, String str2) {
        b bVar = dineHybridPlugin.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.g1(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        runOnUIThread(new Runnable() { // from class: on.d
            @Override // java.lang.Runnable
            public final void run() {
                DineHybridPlugin.r(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(DineHybridPlugin dineHybridPlugin) {
        b bVar = dineHybridPlugin.listener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            bVar = null;
        }
        bVar.k();
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public String getId() {
        return "DineHybridPlugin";
    }

    public WebMessageSender getMessageSender() {
        return this.messageSender;
    }

    public Map<String, CallbackHandler<?>> getWebMessageHandlers() {
        return this.webMessageHandlers;
    }

    public final void p(String ageBand) {
        Intrinsics.checkNotNullParameter(ageBand, "ageBand");
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send("sendGuestAgeBand", new String[]{ageBand});
        }
    }

    public void setMessageSender(WebMessageSender messageSender) {
        Intrinsics.checkNotNullParameter(messageSender, "messageSender");
        this.messageSender = messageSender;
    }
}
