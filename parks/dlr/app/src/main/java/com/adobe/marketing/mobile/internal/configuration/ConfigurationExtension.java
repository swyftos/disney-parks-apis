package com.adobe.marketing.mobile.internal.configuration;

import ae.b;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import bd.k;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xc.h;
import xc.i;
import xc.j;
import yc.q;
import yc.y;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 N2\u00020\u0001:\u0002>CB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB9\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0004\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0012H\u0002¢\u0006\u0004\b'\u0010\u0014J!\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b*\u0010+J1\u00100\u001a\u00020\u00122\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010-0,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\u00122\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010-0,H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u0002042\u0006\u00107\u001a\u00020\"2\u0006\u00108\u001a\u000204H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0014¢\u0006\u0004\b;\u0010\u0014J\u000f\u0010<\u001a\u00020\"H\u0014¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\"H\u0014¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\"H\u0014¢\u0006\u0004\b?\u0010=J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b@\u0010!J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\bA\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010%R\u001c\u0010M\u001a\b\u0012\u0002\b\u0003\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lxc/a;", "appIdManager", "Lbd/k;", "launchRulesEngine", "Ljava/util/concurrent/ScheduledExecutorService;", "retryWorker", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lxc/a;Lbd/k;Ljava/util/concurrent/ScheduledExecutorService;)V", "Lxc/i;", "configurationStateManager", "Lxc/h;", "configurationRulesManager", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lxc/a;Lbd/k;Ljava/util/concurrent/ScheduledExecutorService;Lxc/i;Lxc/h;)V", "", "C", "()V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "Lcom/adobe/marketing/mobile/SharedStateResolver;", "sharedStateResolver", "u", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "w", "v", "K", "t", "(Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "G", "(Lcom/adobe/marketing/mobile/Event;)V", "", "appId", "Ljava/util/concurrent/Future;", "I", "(Ljava/lang/String;)Ljava/util/concurrent/Future;", "s", "Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$c;", "rulesSource", "r", "(Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$c;Lcom/adobe/marketing/mobile/SharedStateResolver;)V", "", "", "eventData", "triggerEvent", "y", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)V", "x", "(Ljava/util/Map;)V", "", "F", "(Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$c;)Z", "newAppId", "isInternalEvent", "B", "(Ljava/lang/String;Z)Z", "g", "e", "()Ljava/lang/String;", "b", "f", "A", "H", "Lxc/a;", "c", "Lbd/k;", "d", "Lxc/i;", "Lxc/h;", "Ljava/util/concurrent/ScheduledExecutorService;", "", "retryConfigurationCounter", "h", "Ljava/util/concurrent/Future;", "retryConfigTaskHandle", "i", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConfigurationExtension extends Extension {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final xc.a appIdManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final k launchRulesEngine;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final i configurationStateManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final h configurationRulesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final ScheduledExecutorService retryWorker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int retryConfigurationCounter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private Future<?> retryConfigTaskHandle;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/adobe/marketing/mobile/Event;", "e"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a implements y {
        final /* synthetic */ k a;

        a(k kVar) {
            this.a = kVar;
        }

        @Override // yc.y
        @NotNull
        public final Event a(@NotNull Event event) {
            Intrinsics.checkNotNullParameter(event, "e");
            Event eventC = this.a.c(event);
            Intrinsics.checkNotNullExpressionValue(eventC, "launchRulesEngine.processEvent(e)");
            return eventC;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/internal/configuration/ConfigurationExtension$c;", "", "<init>", "(Ljava/lang/String;I)V", "CACHE", "BUNDLED", "REMOTE", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private enum c {
        CACHE,
        BUNDLED,
        REMOTE
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.BUNDLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.REMOTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "config", "", "", "", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class e extends Lambda implements Function1<Map<String, ? extends Object>, Unit> {
        final /* synthetic */ SharedStateResolver p;
        final /* synthetic */ String q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(SharedStateResolver sharedStateResolver, String str) {
            super(1);
            this.p = sharedStateResolver;
            this.q = str;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((Map<String, ? extends Object>) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(@Nullable Map<String, ? extends Object> map) throws NoWhenBranchMatchedException {
            if (map != null) {
                ConfigurationExtension.this.s();
                ConfigurationExtension.this.r(c.REMOTE, this.p);
            } else {
                t.e("Configuration", "Configuration", "Failed to download configuration. Applying Will retry download.", new Object[0]);
                SharedStateResolver sharedStateResolver = this.p;
                if (sharedStateResolver != null) {
                    sharedStateResolver.a(ConfigurationExtension.this.configurationStateManager.e());
                }
                ConfigurationExtension configurationExtension = ConfigurationExtension.this;
                configurationExtension.retryConfigTaskHandle = configurationExtension.I(this.q);
            }
            ConfigurationExtension.this.a().k();
        }
    }

    public ConfigurationExtension(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        xc.a aVar = new xc.a();
        k kVar = new k("Configuration", extensionApi);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this(extensionApi, aVar, kVar, scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }

    private final boolean B(String newAppId, boolean isInternalEvent) {
        String strB;
        return (!isInternalEvent || (strB = this.appIdManager.b()) == null || StringsKt.isBlank(strB) || Intrinsics.areEqual(newAppId, strB)) ? false : true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void C() throws NoWhenBranchMatchedException {
        String strC = this.appIdManager.c();
        if (strC != null && !StringsKt.isBlank(strC)) {
            x(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("config.appId", strC), TuplesKt.to("config.isinternalevent", Boolean.TRUE)}));
        }
        if (this.configurationStateManager.k().isEmpty()) {
            t.e("Configuration", "Configuration", "Initial configuration loaded is empty.", new Object[0]);
        } else {
            r(c.CACHE, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void D(ConfigurationExtension configurationExtension, Event event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(configurationExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        configurationExtension.A(event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(ConfigurationExtension configurationExtension, Event event) {
        Intrinsics.checkNotNullParameter(configurationExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        configurationExtension.H(event);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean F(c rulesSource) throws NoWhenBranchMatchedException {
        int i = d.a[rulesSource.ordinal()];
        if (i == 1) {
            h hVar = this.configurationRulesManager;
            ExtensionApi extensionApiA = a();
            Intrinsics.checkNotNullExpressionValue(extensionApiA, "api");
            return hVar.c(extensionApiA);
        }
        if (i == 2) {
            h hVar2 = this.configurationRulesManager;
            ExtensionApi extensionApiA2 = a();
            Intrinsics.checkNotNullExpressionValue(extensionApiA2, "api");
            return hVar2.b(extensionApiA2);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Object obj = this.configurationStateManager.e().get("rules.url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || StringsKt.isBlank(str)) {
            t.a("Configuration", "Configuration", "Rules URL is empty or null", new Object[0]);
            return false;
        }
        h hVar3 = this.configurationRulesManager;
        ExtensionApi extensionApiA3 = a();
        Intrinsics.checkNotNullExpressionValue(extensionApiA3, "api");
        return hVar3.d(str, extensionApiA3);
    }

    private final void G(Event event) {
        y(this.configurationStateManager.e(), event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Future<?> I(final String appId) {
        int i = this.retryConfigurationCounter + 1;
        this.retryConfigurationCounter = i;
        ScheduledFuture<?> scheduledFutureSchedule = this.retryWorker.schedule(new Runnable() { // from class: xc.f
            @Override // java.lang.Runnable
            public final void run() {
                ConfigurationExtension.J(this.a, appId);
            }
        }, ((long) i) * 5000, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(scheduledFutureSchedule, "retryWorker.schedule(\n  …it.MILLISECONDS\n        )");
        return scheduledFutureSchedule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ConfigurationExtension configurationExtension, String str) {
        Intrinsics.checkNotNullParameter(configurationExtension, "this$0");
        Intrinsics.checkNotNullParameter(str, "$appId");
        configurationExtension.x(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("config.appId", str), TuplesKt.to("config.isinternalevent", Boolean.TRUE)}));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void K(Event event, SharedStateResolver sharedStateResolver) throws NoWhenBranchMatchedException {
        Map<String, ? extends Object> mapV = b.v(Object.class, event.o(), "config.update", null);
        if (mapV != null) {
            this.configurationStateManager.q(mapV);
            r(c.REMOTE, sharedStateResolver);
        } else {
            t.a("Configuration", "Configuration", "Invalid configuration. Provided configuration is null or contains non string keys.", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r(c rulesSource, SharedStateResolver sharedStateResolver) throws NoWhenBranchMatchedException {
        Map<String, Object> mapE = this.configurationStateManager.e();
        if (sharedStateResolver != null) {
            sharedStateResolver.a(mapE);
        }
        z(this, mapE, null, 2, null);
        boolean zF = F(rulesSource);
        if (rulesSource != c.CACHE || zF) {
            return;
        }
        h hVar = this.configurationRulesManager;
        ExtensionApi extensionApiA = a();
        Intrinsics.checkNotNullExpressionValue(extensionApiA, "api");
        hVar.b(extensionApiA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        Future<?> future = this.retryConfigTaskHandle;
        if (future != null) {
            future.cancel(false);
        }
        this.retryConfigTaskHandle = null;
        this.retryConfigurationCounter = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void t(SharedStateResolver sharedStateResolver) throws NoWhenBranchMatchedException {
        this.configurationStateManager.b();
        r(c.REMOTE, sharedStateResolver);
    }

    private final void u(Event event, SharedStateResolver sharedStateResolver) {
        Map<String, Object> mapO = event.o();
        Object obj = mapO != null ? mapO.get("config.appId") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || StringsKt.isBlank(str)) {
            t.e("Configuration", "Configuration", "AppId in configureWithAppID event is null.", new Object[0]);
            this.appIdManager.d();
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
                return;
            }
            return;
        }
        if (!this.configurationStateManager.h(str)) {
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
            }
        } else if (!B(str, b.l(event.o(), "config.isinternalevent", false))) {
            a().l();
            this.configurationStateManager.n(str, new e(sharedStateResolver, str));
        } else {
            t.e("Configuration", "Configuration", "An explicit configure with AppId request has preceded this internal event.", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void v(Event event, SharedStateResolver sharedStateResolver) throws NoWhenBranchMatchedException {
        Map<String, Object> mapO = event.o();
        String str = (String) (mapO != null ? mapO.get("config.assetFile") : null);
        if (str == null || StringsKt.isBlank(str)) {
            t.a("Configuration", "Configuration", "Asset file name for configuration is null or empty.", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
                return;
            }
            return;
        }
        if (this.configurationStateManager.o(str)) {
            r(c.REMOTE, sharedStateResolver);
            return;
        }
        t.a("Configuration", "Configuration", "Could not update configuration from file asset: " + str, new Object[0]);
        if (sharedStateResolver != null) {
            sharedStateResolver.a(this.configurationStateManager.e());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void w(Event event, SharedStateResolver sharedStateResolver) throws NoWhenBranchMatchedException {
        Map<String, Object> mapO = event.o();
        String str = (String) (mapO != null ? mapO.get("config.filePath") : null);
        if (str == null || StringsKt.isBlank(str)) {
            t.f("Configuration", "Configuration", "Unable to read config from provided file (filePath: " + str + " is invalid)", new Object[0]);
            if (sharedStateResolver != null) {
                sharedStateResolver.a(this.configurationStateManager.e());
                return;
            }
            return;
        }
        if (this.configurationStateManager.p(str)) {
            r(c.REMOTE, sharedStateResolver);
            return;
        }
        t.a("Configuration", "Configuration", "Could not update configuration from file path: " + str, new Object[0]);
        if (sharedStateResolver != null) {
            sharedStateResolver.a(this.configurationStateManager.e());
        }
    }

    private final void x(Map<String, ? extends Object> eventData) {
        a().e(new Event.Builder("Configuration Request", "com.adobe.eventType.configuration", "com.adobe.eventSource.requestContent").d(eventData).a());
    }

    private final void y(Map<String, ? extends Object> eventData, Event triggerEvent) {
        Event eventA;
        Event.Builder builderD = new Event.Builder("Configuration Response", "com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent").d(eventData);
        if (triggerEvent == null) {
            eventA = builderD.a();
            Intrinsics.checkNotNullExpressionValue(eventA, "{\n            builder.build()\n        }");
        } else {
            eventA = builderD.c(triggerEvent).a();
            Intrinsics.checkNotNullExpressionValue(eventA, "{\n            builder.in…rEvent).build()\n        }");
        }
        a().e(eventA);
    }

    static /* synthetic */ void z(ConfigurationExtension configurationExtension, Map map, Event event, int i, Object obj) {
        if ((i & 2) != 0) {
            event = null;
        }
        configurationExtension.y(map, event);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void A(@NotNull Event event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (event.o() == null) {
            return;
        }
        if (event.o().containsKey("config.appId")) {
            u(event, a().a(event));
            return;
        }
        if (event.o().containsKey("config.assetFile")) {
            v(event, a().a(event));
            return;
        }
        if (event.o().containsKey("config.filePath")) {
            w(event, a().a(event));
            return;
        }
        if (event.o().containsKey("config.update")) {
            K(event, a().a(event));
        } else if (event.o().containsKey("config.clearUpdates")) {
            t(a().a(event));
        } else if (event.o().containsKey("config.getData")) {
            G(event);
        }
    }

    public final void H(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        j jVar = j.a;
        ExtensionApi extensionApiA = a();
        Intrinsics.checkNotNullExpressionValue(extensionApiA, "api");
        linkedHashMap.put("config.allIdentifiers", jVar.a(event, extensionApiA));
        a().e(new Event.Builder("Configuration Response Identity", "com.adobe.eventType.configuration", "com.adobe.eventSource.responseIdentity").d(linkedHashMap).c(event).a());
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String b() {
        return "Configuration";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String e() {
        return "com.adobe.module.configuration";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String f() {
        return "3.5.0";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        super.g();
        Map<String, Object> mapE = this.configurationStateManager.e();
        if (!mapE.isEmpty()) {
            a().c(mapE, null);
        }
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: xc.d
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) throws NoWhenBranchMatchedException {
                ConfigurationExtension.D(this.a, event);
            }
        });
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.requestIdentity", new ExtensionEventListener() { // from class: xc.e
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                ConfigurationExtension.E(this.a, event);
            }
        });
    }

    private ConfigurationExtension(ExtensionApi extensionApi, xc.a aVar, k kVar, ScheduledExecutorService scheduledExecutorService) {
        this(extensionApi, aVar, kVar, scheduledExecutorService, new i(aVar), new h(kVar));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurationExtension(@NotNull ExtensionApi extensionApi, @NotNull xc.a aVar, @NotNull k kVar, @NotNull ScheduledExecutorService scheduledExecutorService, @NotNull i iVar, @NotNull h hVar) throws NoWhenBranchMatchedException {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        Intrinsics.checkNotNullParameter(aVar, "appIdManager");
        Intrinsics.checkNotNullParameter(kVar, "launchRulesEngine");
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "retryWorker");
        Intrinsics.checkNotNullParameter(iVar, "configurationStateManager");
        Intrinsics.checkNotNullParameter(hVar, "configurationRulesManager");
        this.appIdManager = aVar;
        this.launchRulesEngine = kVar;
        this.retryWorker = scheduledExecutorService;
        this.configurationStateManager = iVar;
        this.configurationRulesManager = hVar;
        C();
        q.INSTANCE.a().X(new a(kVar));
    }
}
