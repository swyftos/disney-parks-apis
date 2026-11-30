package bi;

import android.webkit.WebView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.android.api.bridge.xpf.BridgeConfig;
import com.contentsquare.android.api.bridge.xpf.ExternalBridgeInterface;
import com.contentsquare.android.api.bridge.xpf.ExternalBridgeType;
import com.contentsquare.android.core.features.config.model.JsonConfig;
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
import yj.c8;
import yj.gd;
import yj.oe;
import yj.u4;
import yj.vj;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0014J#\u0010*\u001a\u00020)2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010\u0011J+\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\b\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u001b¢\u0006\u0004\b2\u0010\u001dJ\u0015\u00103\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b3\u0010\u0011J\u0015\u00104\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b4\u0010\u0011J\u0017\u00107\u001a\u00020\u000f2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u001b¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u000f¢\u0006\u0004\b<\u0010\u0014J\r\u0010=\u001a\u00020\u001b¢\u0006\u0004\b=\u0010\u001dJ\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u000f¢\u0006\u0004\bB\u0010\u0014J\r\u0010C\u001a\u00020\u000f¢\u0006\u0004\bC\u0010\u0014J\r\u0010D\u001a\u00020\u000f¢\u0006\u0004\bD\u0010\u0014J\r\u0010E\u001a\u00020\u000f¢\u0006\u0004\bE\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010HR&\u0010N\u001a\b\u0012\u0004\u0012\u00020\r0I8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010J\u0012\u0004\bM\u0010\u0014\u001a\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010QR\u0018\u0010T\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010Q¨\u0006V"}, d2 = {"Lbi/a;", "Lbj/d$b;", "Lxi/b;", "configuration", "Lbj/d;", "preferencesStore", "Lyj/u4;", "trackingState", "<init>", "(Lxi/b;Lbj/d;Lyj/u4;)V", "Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", com.baidu.mapsdkplatform.comapi.d.a, "()Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;", "externalBridge", "", "a", "(Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;)V", "k", "m", "()V", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;", "projectConfig", "Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "l", "(Lcom/contentsquare/android/core/features/config/model/JsonConfig$ProjectConfiguration;)Lcom/contentsquare/android/core/features/config/model/JsonConfig$FeatureFlag;", "", "f", "()Z", "g", "fromPreferenceStore", "e", "(Z)Z", "j", "i", "t", "u", "p", "isOptIn", "isTracking", "Lbi/c;", "h", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lbi/c;", "bridge", "x", "Lbi/d;", "type", "s", "(Lbi/d;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "n", "A", "C", "Lbi/b;", "capture", "B", "(Lbi/b;)V", "enable", "b", "(Z)V", "v", "o", "Lbj/c;", "key", "c", "(Lbj/c;)V", "r", "q", "y", "w", "Lxi/b;", "Lbj/d;", "Lyj/u4;", "", "Ljava/util/List;", "getRegisteredExternalBridges", "()Ljava/util/List;", "getRegisteredExternalBridges$annotations", "registeredExternalBridges", "Lcom/contentsquare/android/api/bridge/xpf/BridgeConfig;", "bridgeConfig", "Ljava/lang/Boolean;", "isSessionReplayEnabled", "isSessionReplayMaskingEnabled", "isSessionReplayMaskingIndicatorEnabled", "isCsInAppEnabled", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBridgeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeManager.kt\ncom/contentsquare/android/api/bridge/xpf/BridgeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 5 ModuleStarter.kt\ncom/contentsquare/android/internal/features/initialize/ModuleStarter\n*L\n1#1,367:1\n1747#2,3:368\n1855#2,2:374\n288#2,2:376\n1855#2,2:378\n800#2,11:381\n800#2,11:393\n1855#2,2:404\n1855#2,2:406\n1855#2,2:408\n1855#2,2:410\n1#3:371\n113#4:372\n113#4:373\n70#5:380\n70#5:392\n*S KotlinDebug\n*F\n+ 1 BridgeManager.kt\ncom/contentsquare/android/api/bridge/xpf/BridgeManager\n*L\n65#1:368,3\n136#1:374,2\n142#1:376,2\n155#1:378,2\n168#1:381,11\n178#1:393,11\n218#1:404,2\n231#1:406,2\n244#1:408,2\n297#1:410,2\n100#1:372\n135#1:373\n168#1:380\n178#1:392\n*E\n"})
public final class a implements bj.d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final xi.b configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final bj.d preferencesStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final u4 trackingState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<ExternalBridgeInterface> registeredExternalBridges;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private BridgeConfig bridgeConfig;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Boolean isSessionReplayEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Boolean isSessionReplayMaskingEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Boolean isSessionReplayMaskingIndicatorEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Boolean isCsInAppEnabled;

    public a(xi.b bVar, bj.d dVar, u4 u4Var) {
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
        BridgeConfig bridgeConfigD = d();
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        externalBridge.updateBridgeConfig(r1.encodeToString(BridgeConfig.INSTANCE.serializer(), bridgeConfigD));
        boolean zE = e(false);
        Boolean boolValueOf = Boolean.valueOf(zE);
        externalBridge.notifyCsInAppEnabled(zE);
        this.isCsInAppEnabled = boolValueOf;
    }

    private final BridgeConfig d() {
        BridgeConfig bridgeConfig = this.bridgeConfig;
        if (bridgeConfig != null) {
            return bridgeConfig;
        }
        BridgeConfig bridgeConfigK = k();
        this.bridgeConfig = bridgeConfigK;
        return bridgeConfigK;
    }

    private final boolean e(boolean fromPreferenceStore) {
        Boolean bool = this.isCsInAppEnabled;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!fromPreferenceStore) {
                return zBooleanValue;
            }
        }
        return this.preferencesStore.b(bj.c.CLIENT_MODE_ACTIVATION_STATE, false);
    }

    private final boolean f() {
        ArrayList arrayList = vj.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ti.a) {
                arrayList2.add(obj);
            }
        }
        ti.a aVar = (ti.a) CollectionsKt.firstOrNull(arrayList2);
        if (aVar != null) {
            return aVar.f();
        }
        return false;
    }

    private final boolean g() {
        ArrayList arrayList = vj.b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ti.a) {
                arrayList2.add(obj);
            }
        }
        ti.a aVar = (ti.a) CollectionsKt.firstOrNull(arrayList2);
        if (aVar != null) {
            return aVar.d();
        }
        return false;
    }

    private final c h(Boolean isOptIn, Boolean isTracking) {
        boolean zBooleanValue;
        if (isOptIn != null) {
            zBooleanValue = isOptIn.booleanValue();
        } else {
            zBooleanValue = (this.preferencesStore.b(bj.c.IS_OPT_OUT, false) || this.preferencesStore.b(bj.c.FORGET_ME, false)) ? false : true;
        }
        return new c(zBooleanValue, isTracking != null ? isTracking.booleanValue() : ((oe) this.trackingState).f);
    }

    private final boolean i() {
        return this.preferencesStore.b(bj.c.SESSION_REPLAY_SHOW_MASKING_INDICATOR, false);
    }

    private final boolean j() {
        return this.preferencesStore.b(bj.c.SESSION_REPLAY_DEFAULT_MASKING, true);
    }

    private final BridgeConfig k() {
        JsonConfig.SessionReplay sessionReplay;
        JsonConfig.WebView webView;
        boolean zF = f();
        boolean zG = g();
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
        return new BridgeConfig(zG, zF, tagId, list, maskingRules);
    }

    private final JsonConfig.FeatureFlag l(JsonConfig.ProjectConfiguration projectConfig) {
        Object next;
        Iterator<T> it = projectConfig.k().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((JsonConfig.FeatureFlag) next).getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String(), "webview_handle_data_assets")) {
                return (JsonConfig.FeatureFlag) next;
            }
        }
        next = null;
        return (JsonConfig.FeatureFlag) next;
    }

    private final void m() {
        JsonConfig.FeatureFlag featureFlagL;
        JsonConfig.ProjectConfiguration projectConfigurationB = this.configuration.b();
        if (projectConfigurationB == null || (featureFlagL = l(projectConfigurationB)) == null) {
            return;
        }
        gd.a.getClass();
        Intrinsics.checkNotNullParameter(featureFlagL, "featureFlag");
        boolean zA = xi.c.a(ni.a.INSTANCE.a(), featureFlagL.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String());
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
        boolean zE = e(true);
        if (Intrinsics.areEqual(Boolean.valueOf(zE), this.isCsInAppEnabled)) {
            return;
        }
        this.isCsInAppEnabled = Boolean.valueOf(zE);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifyCsInAppEnabled(zE);
        }
    }

    private final void s(d type, Boolean isOptIn, Boolean isTracking) {
        c cVarH = h(isOptIn, isTracking);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySDKStateChanges(type, cVarH);
        }
    }

    private final void t() {
        boolean zJ = j();
        if (Intrinsics.areEqual(Boolean.valueOf(zJ), this.isSessionReplayMaskingEnabled)) {
            return;
        }
        this.isSessionReplayMaskingEnabled = Boolean.valueOf(zJ);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySrMaskingHasChanged(zJ);
        }
    }

    private final void u() {
        boolean zI = i();
        if (Intrinsics.areEqual(Boolean.valueOf(zI), this.isSessionReplayMaskingIndicatorEnabled)) {
            return;
        }
        this.isSessionReplayMaskingIndicatorEnabled = Boolean.valueOf(zI);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).notifySrMaskingIndicatorHasChanged(zI);
        }
    }

    private final void x(ExternalBridgeInterface bridge) {
        bridge.notifySDKStateChanges(d.START, h(null, null));
    }

    private final void z() {
        BridgeConfig bridgeConfigK = k();
        this.bridgeConfig = bridgeConfigK;
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        String strEncodeToString = r1.encodeToString(BridgeConfig.INSTANCE.serializer(), bridgeConfigK);
        Iterator<T> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            ((ExternalBridgeInterface) it.next()).updateBridgeConfig(strEncodeToString);
        }
    }

    public final void A(ExternalBridgeInterface externalBridge) {
        Intrinsics.checkNotNullParameter(externalBridge, "externalBridge");
        if (this.registeredExternalBridges.contains(externalBridge)) {
            return;
        }
        this.registeredExternalBridges.add(externalBridge);
        a(externalBridge);
        x(externalBridge);
    }

    public final void B(b capture) {
        Iterator<ExternalBridgeInterface> it = this.registeredExternalBridges.iterator();
        while (it.hasNext()) {
            it.next().setSessionReplayCapture(capture);
        }
    }

    public final void C(ExternalBridgeInterface externalBridge) {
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
        ((aj.c) gd.b.getValue()).f("enableSessionReplay " + enable);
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

    @Override // bj.d.b
    public void c(bj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == bj.c.RAW_CONFIGURATION_AS_JSON) {
            z();
            m();
        }
        if (key == bj.c.CLIENT_MODE_ACTIVATION_STATE) {
            p();
        }
        if (key == bj.c.SESSION_REPLAY_DEFAULT_MASKING) {
            t();
        }
        if (key == bj.c.SESSION_REPLAY_SHOW_MASKING_INDICATOR) {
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
