package com.disney.wdpro.park.activities.hybrid;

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

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000O\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0005*\u0001%\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u001d\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R(\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageReceivable;", "Lcom/wdpr/ee/ra/rahybrid/plugin/capabilities/WebMessageSendable;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "pluginConfig", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "", "getId", "()Ljava/lang/String;", "", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "getWebMessageHandlers", "()Ljava/util/Map;", "data", "", "b", "(Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "messageSender", "setMessageSender", "(Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;)V", "getMessageSender", "()Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "contactUsPluginListener", "Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "a", "()Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "c", "(Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;)V", "webMessageSender", "Lcom/wdpr/ee/ra/rahybrid/WebMessageSender;", "webMessageReceiver", "Ljava/util/Map;", "com/disney/wdpro/park/activities/hybrid/ContactUsPlugin$c", "callbackHandler", "Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$c;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactUsPlugin extends Plugin implements WebMessageReceivable, WebMessageSendable {

    @NotNull
    public static final String ID = "ContactUsPlugin";

    @NotNull
    public static final String receiverCommandName = "getAppData";

    @NotNull
    public static final String senderCommandName = "setAppData";

    @NotNull
    private c callbackHandler;

    @Nullable
    private b contactUsPluginListener;

    @NotNull
    private Map<String, CallbackHandler<Object>> webMessageReceiver;

    @Nullable
    private WebMessageSender webMessageSender;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/park/activities/hybrid/ContactUsPlugin$b;", "", "", "g", "()Ljava/lang/String;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        @NotNull
        String g();
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/park/activities/hybrid/ContactUsPlugin$c", "Lcom/wdpr/ee/ra/rahybrid/CallbackHandler;", "", "", "commandName", "data", "", "onMessage", "(Ljava/lang/String;Ljava/lang/Object;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends CallbackHandler<Object> {
        c() {
        }

        public void onMessage(String commandName, Object data) {
            String strG;
            b contactUsPluginListener = ContactUsPlugin.this.getContactUsPluginListener();
            if (contactUsPluginListener == null || (strG = contactUsPluginListener.g()) == null) {
                return;
            }
            ContactUsPlugin.this.b(strG);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsPlugin(@NotNull PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        this.webMessageReceiver = new HashMap();
        c cVar = new c();
        this.callbackHandler = cVar;
        this.webMessageReceiver.put(receiverCommandName, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getContactUsPluginListener() {
        return this.contactUsPluginListener;
    }

    public final void b(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WebMessageSender webMessageSender = this.webMessageSender;
        if (webMessageSender != null) {
            webMessageSender.send(senderCommandName, new String[]{data});
        }
    }

    public final void c(@Nullable b bVar) {
        this.contactUsPluginListener = bVar;
    }

    @NotNull
    public String getId() {
        return ID;
    }

    @Nullable
    /* JADX INFO: renamed from: getMessageSender, reason: from getter */
    public WebMessageSender getWebMessageSender() {
        return this.webMessageSender;
    }

    @NotNull
    public Map<String, CallbackHandler<Object>> getWebMessageHandlers() {
        return this.webMessageReceiver;
    }

    public void setMessageSender(@Nullable WebMessageSender messageSender) {
        this.webMessageSender = messageSender;
    }
}
