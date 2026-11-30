package di;

import ak.c8;
import ak.gd;
import ak.oe;
import ak.u4;
import ak.vj;
import android.webkit.WebView;
import com.contentsquare.android.api.bridge.xpf.BridgeConfig;
import com.contentsquare.android.api.bridge.xpf.ExternalBridgeInterface;
import com.contentsquare.android.api.bridge.xpf.ExternalBridgeType;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0014J#\u0010*\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u0011J+\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001b¢\u0006\u0004\b2\u0010\u001dJ\u0015\u00103\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b3\u0010\u0011J\u0015\u00104\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b4\u0010\u0011J\u0017\u00107\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001b¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u000f¢\u0006\u0004\b<\u0010\u0014J\r\u0010=\u001a\u00020\u001b¢\u0006\u0004\b=\u0010\u001dJ\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u000f¢\u0006\u0004\bB\u0010\u0014J\r\u0010C\u001a\u00020\u000f¢\u0006\u0004\bC\u0010\u0014J\r\u0010D\u001a\u00020\u000f¢\u0006\u0004\bD\u0010\u0014J\r\u0010E\u001a\u00020\u000f¢\u0006\u0004\bE\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010HR&\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0I8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010J\u0012\u0004\bM\u0010\u0014\u001a\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010Q¨\u0006V"}, d2 = {"Ldi/a;", "Ldj/d$b;", "Lzi/b;", "configuration", "Ldj/d;", "preferencesStore", "Lak/u4;", "trackingState", "<init>", "(Lzi/b;Ldj/d;Lak/u4;)V", "Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "c", "()Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;", "externalBridge", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;)V", "j", "m", "()V", "z", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "projectConfig", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "k", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;)Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", ResidentOffersDataFactory.EMPTY_STRING, "e", "()Z", "f", "fromPreferenceStore", "d", "(Z)Z", "i", "h", "t", "u", "p", "isOptIn", "isTracking", "Ldi/c;", "g", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Ldi/c;", "bridge", "x", "Ldi/d;", "type", "s", "(Ldi/d;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "n", "A", "C", "Ldi/b;", "capture", "B", "(Ldi/b;)V", "enable", "b", "(Z)V", "v", "o", "Ldj/c;", "key", "l", "(Ldj/c;)V", "r", "q", "y", "w", "Lzi/b;", "Ldj/d;", "Lak/u4;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/List;", "getRegisteredExternalBridges", "()Ljava/util/List;", "getRegisteredExternalBridges$annotations", "registeredExternalBridges", "Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "bridgeConfig", "Ljava/lang/Boolean;", "isSessionReplayEnabled", "isSessionReplayMaskingEnabled", "isSessionReplayMaskingIndicatorEnabled", "isCsInAppEnabled", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBridgeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeManager.kt\ncom/contentsquare/android/api/bridge/xpf/BridgeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 5 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n*L\n1#1,367:1\n1747#2,3:368\n1855#2,2:374\n288#2,2:376\n1855#2,2:378\n800#2,11:381\n800#2,11:393\n1855#2,2:404\n1855#2,2:406\n1855#2,2:408\n1855#2,2:410\n1#3:371\n113#4:372\n113#4:373\n70#5:380\n70#5:392\n*S KotlinDebug\n*F\n+ 1 BridgeManager.kt\ncom/contentsquare/android/api/bridge/xpf/BridgeManager\n*L\n65#1:368,3\n136#1:374,2\n142#1:376,2\n155#1:378,2\n168#1:381,11\n178#1:393,11\n218#1:404,2\n231#1:406,2\n244#1:408,2\n297#1:410,2\n100#1:372\n135#1:373\n168#1:380\n178#1:392\n*E\n"})
public final class a implements dj.d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final zi.b configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final dj.d preferencesStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final u4 trackingState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<ExternalBridgeInterface> registeredExternalBridges;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private BridgeConfig bridgeConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Boolean isSessionReplayEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private Boolean isSessionReplayMaskingEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private Boolean isSessionReplayMaskingIndicatorEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private Boolean isCsInAppEnabled;

    public a(@NotNull zi.b bVar, @NotNull dj.d dVar, @NotNull u4 u4Var) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(u4Var, "trackingState");
        this.configuration = bVar;
        this.preferencesStore = dVar;
        this.trackingState = u4Var;
        dVar.n(this);
        m();
        this.registeredExternalBridges = new ArrayList();
    }

    private final void a(ExternalBridgeInterface externalBridge) {
        BridgeConfig bridgeConfigC = c();
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        externalBridge.updateBridgeConfig(r1.encodeToString(BridgeConfig.INSTANCE.serializer(), bridgeConfigC));
        boolean zD = d(false);
        Boolean boolValueOf = Boolean.valueOf(zD);
        externalBridge.notifyCsInAppEnabled(zD);
        this.isCsInAppEnabled = boolValueOf;
    }

    private final BridgeConfig c() {
        BridgeConfig bridgeConfig = this.bridgeConfig;
        if (bridgeConfig != null) {
            return bridgeConfig;
        }
        BridgeConfig bridgeConfigJ = j();
        this.bridgeConfig = bridgeConfigJ;
        return bridgeConfigJ;
    }

    private final boolean d(boolean fromPreferenceStore) {
        Boolean bool = this.isCsInAppEnabled;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!fromPreferenceStore) {
                return zBooleanValue;
            }
        }
        return this.preferencesStore.b(dj.c.CLIENT_MODE_ACTIVATION_STATE, false);
    }

    private final boolean e() {
        ArrayList arrayList = vj.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof vi.a) {
                arrayList2.add(obj);
            }
        }
        vi.a aVar = (vi.a) CollectionsKt.firstOrNull(arrayList2);
        if (aVar != null) {
            return aVar.d();
        }
        return false;
    }

    private final boolean f() {
        ArrayList arrayList = vj.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof vi.a) {
                arrayList2.add(obj);
            }
        }
        vi.a aVar = (vi.a) CollectionsKt.firstOrNull(arrayList2);
        if (aVar != null) {
            return aVar.b();
        }
        return false;
    }

    private final c g(Boolean isOptIn, Boolean isTracking) {
        boolean zBooleanValue;
        if (isOptIn != null) {
            zBooleanValue = isOptIn.booleanValue();
        } else {
            zBooleanValue = (this.preferencesStore.b(dj.c.IS_OPT_OUT, false) || this.preferencesStore.b(dj.c.FORGET_ME, false)) ? false : true;
        }
        return new c(zBooleanValue, isTracking != null ? isTracking.booleanValue() : ((oe) this.trackingState).f);
    }

    private final boolean h() {
        return this.preferencesStore.b(dj.c.SESSION_REPLAY_SHOW_MASKING_INDICATOR, false);
    }

    private final boolean i() {
        return this.preferencesStore.b(dj.c.SESSION_REPLAY_DEFAULT_MASKING, true);
    }

    private final BridgeConfig j() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.WebView webView;
        boolean zE = e();
        boolean zF = f();
        JsonConfig.ProjectConfiguration projectConfigurationB = this.configuration.b();
        JsonConfig.MaskingRules maskingRules = null;
        List<JsonConfig.FeatureFlag> listK = projectConfigurationB != null ? projectConfigurationB.k() : null;
        if (listK == null) {
            listK = CollectionsKt.emptyList();
        }
        List<JsonConfig.FeatureFlag> list = listK;
        JsonConfig.ProjectConfiguration projectConfigurationB2 = this.configuration.b();
        String tagId = (projectConfigurationB2 == null || (webView = projectConfigurationB2.getWebView()) == null) ? null : webView.getTagId();
        JsonConfig.ProjectConfiguration projectConfigurationB3 = this.configuration.b();
        if (projectConfigurationB3 != null && (sessionReplay = projectConfigurationB3.getSessionReplay()) != null) {
            maskingRules = sessionReplay.getMaskingRules();
        }
        return new BridgeConfig(zF, zE, tagId, list, maskingRules);
    }

    private final JsonConfig.FeatureFlag k(JsonConfig.ProjectConfiguration projectConfig) {
        Object next;
        Iterator<T> it = projectConfig.k().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((JsonConfig.FeatureFlag) next).getName(), "webview_handle_data_assets")) {
                return (JsonConfig.FeatureFlag) next;
            }
        }
        next = null;
        return (JsonConfig.FeatureFlag) next;
    }

    private final void m() {
        JsonConfig.FeatureFlag featureFlagK;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.configuration.b();
        if (projectConfigurationB == null || (featureFlagK = k(projectConfigurationB)) == null) {
            return;
        }
        gd.a.getClass();
        Intrinsics.checkNotNullParameter(featureFlagK, "featureFlag");
        boolean zA = zi.c.a(pi.a.INSTANCE.a(), featureFlagK.getName());
        if (gd.f != zA) {
            gd.f = zA;
            Iterator<Map.Entry<WebView, c8>> it = gd.g.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().g.b = zA;
            }
            gd.a();
        }
    }

    private final void p() {
        boolean zD = d(true);
        if (Intrinsics.areEqual(Boolean.valueOf(zD), this.isCsInAppEnabled)) {
            return;
        }
        this.isCsInAppEnabled = Boolean.valueOf(zD);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifyCsInAppEnabled(zD);
        }
    }

    private final void s(d type, Boolean isOptIn, Boolean isTracking) {
        c cVarG = g(isOptIn, isTracking);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySDKStateChanges(type, cVarG);
        }
    }

    private final void t() {
        boolean zI = i();
        if (Intrinsics.areEqual(Boolean.valueOf(zI), this.isSessionReplayMaskingEnabled)) {
            return;
        }
        this.isSessionReplayMaskingEnabled = Boolean.valueOf(zI);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySrMaskingHasChanged(zI);
        }
    }

    private final void u() {
        boolean zH = h();
        if (Intrinsics.areEqual(Boolean.valueOf(zH), this.isSessionReplayMaskingIndicatorEnabled)) {
            return;
        }
        this.isSessionReplayMaskingIndicatorEnabled = Boolean.valueOf(zH);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySrMaskingIndicatorHasChanged(zH);
        }
    }

    private final void x(ExternalBridgeInterface bridge) {
        bridge.notifySDKStateChanges(d.START, g(null, null));
    }

    private final void z() {
        BridgeConfig bridgeConfigJ = j();
        this.bridgeConfig = bridgeConfigJ;
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        String strEncodeToString = r1.encodeToString(BridgeConfig.INSTANCE.serializer(), bridgeConfigJ);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).updateBridgeConfig(strEncodeToString);
        }
    }

    public final void A(@NotNull ExternalBridgeInterface externalBridge) {
        Intrinsics.checkNotNullParameter(externalBridge, "externalBridge");
        if (this.registeredExternalBridges.contains(externalBridge)) {
            return;
        }
        this.registeredExternalBridges.add(externalBridge);
        a(externalBridge);
        x(externalBridge);
    }

    public final void B(@Nullable b capture) {
        Iterator<ExternalBridgeInterface> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            it.next().setSessionReplayCapture(capture);
        }
    }

    public final void C(@NotNull ExternalBridgeInterface externalBridge) {
        Intrinsics.checkNotNullParameter(externalBridge, "externalBridge");
        this.registeredExternalBridges.remove(externalBridge);
    }

    public final void b(boolean enable) {
        Iterator<ExternalBridgeInterface> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            it.next().notifySessionReplayEnabled(enable);
        }
        this.isSessionReplayEnabled = Boolean.valueOf(enable);
        gd.a.getClass();
        ((cj.c) gd.b.getValue()).f("enableSessionReplay " + enable);
        for (c8 c8Var : gd.g.values()) {
            if (enable) {
                c8Var.getClass();
                if (c8.b()) {
                    c8Var.g.f();
                }
            } else {
                c8Var.g.i();
            }
        }
    }

    @Override // dj.d.b
    public void l(@NotNull dj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == dj.c.RAW_CONFIGURATION_AS_JSON) {
            z();
            m();
        }
        if (key == dj.c.CLIENT_MODE_ACTIVATION_STATE) {
            p();
        }
        if (key == dj.c.SESSION_REPLAY_DEFAULT_MASKING) {
            t();
        }
        if (key == dj.c.SESSION_REPLAY_SHOW_MASKING_INDICATOR) {
            u();
        }
    }

    public final boolean n() {
        List<ExternalBridgeInterface> list = this.registeredExternalBridges;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ExternalBridgeInterface) it.next()).getBridgeType() == ExternalBridgeType.FLUTTER) {
                return true;
            }
        }
        return false;
    }

    public final boolean o() {
        Boolean bool = this.isSessionReplayEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void q() {
        s(d.OPT_IN, Boolean.TRUE, null);
    }

    public final void r() {
        s(d.OPT_OUT, Boolean.FALSE, null);
    }

    public final void v() {
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifyShouldSendInitialInsertion();
        }
    }

    public final void w() {
        s(d.START, null, null);
    }

    public final void y() {
        s(d.TRACKING_STOP, null, Boolean.FALSE);
    }
}
