package com.contentsquare.android.sdk;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.core.util.Consumer;
import com.contentsquare.android.api.bridge.xpf.BridgeManager;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.BuildInformation;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class H5 {

    @NotNull
    public final Application a;

    @NotNull
    public final a b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final D5 d;

    @NotNull
    public final C0249m4 e;

    @NotNull
    public final BuildInformation f;

    @NotNull
    public final O4 g;

    @NotNull
    public final Logger h;

    public static final class a {
    }

    public H5(@NotNull Application application, @NotNull PreferencesStore preferencesStore, @NotNull D5 d5) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(d5, "configuration");
        a aVar = new a();
        C0249m4 c0249m4 = new C0249m4();
        BuildInformation buildInformation = new BuildInformation(application);
        O4 o4 = new O4();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(aVar, "sessionReplayNonStatic");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(d5, "configuration");
        Intrinsics.checkNotNullParameter(c0249m4, "randomGenerator");
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        Intrinsics.checkNotNullParameter(o4, "samplingModeTracker");
        this.a = application;
        this.b = aVar;
        this.c = preferencesStore;
        this.d = d5;
        this.e = c0249m4;
        this.f = buildInformation;
        this.g = o4;
        this.h = new Logger("SessionReplayRulesCoordinator");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(boolean z, boolean z2, boolean z3) throws NoWhenBranchMatchedException {
        int i;
        String str;
        H1 h1;
        List listListOf;
        this.h.d("Starting evaluate with canRestartSessionReplay = " + z + " and newSession = " + z2 + "and isLowMemoryTriggered = " + z3);
        L4 l4 = L4.EVALUATE;
        Intrinsics.checkNotNullParameter(l4, "<this>");
        L4 l4A = I5.a(l4, "LowMemoryRule", new C0296r2(z3));
        PreferencesStore preferencesStore = this.c;
        Intrinsics.checkNotNullParameter(l4A, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferenceStore");
        L4 l4A2 = I5.a(l4A, "FirstScreenViewRule", new C0257n2(preferencesStore));
        PreferencesStore preferencesStore2 = this.c;
        Intrinsics.checkNotNullParameter(l4A2, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore2, "preferenceStore");
        L4 l4A3 = I5.a(l4A2, "FirstScreenViewAfterPauseRule", new C0247m2(preferencesStore2));
        PreferencesStore preferencesStore3 = this.c;
        Intrinsics.checkNotNullParameter(l4A3, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore3, "preferenceStore");
        L4 l4A4 = I5.a(l4A3, "ForceStartRule", new C0277p2(preferencesStore3));
        D5 d5 = this.d;
        Intrinsics.checkNotNullParameter(l4A4, "<this>");
        Intrinsics.checkNotNullParameter(d5, "configuration");
        L4 l4A5 = I5.a(l4A4, "WaitingForConfigurationRule", new w8(d5));
        PreferencesStore preferencesStore4 = this.c;
        Intrinsics.checkNotNullParameter(l4A5, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore4, "preferenceStore");
        L4 l4A6 = I5.a(l4A5, "TrackingEnableRule", new C0316t2(preferencesStore4));
        PreferencesStore preferencesStore5 = this.c;
        Intrinsics.checkNotNullParameter(l4A6, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore5, "preferenceStore");
        L4 l4A7 = I5.a(l4A6, "ForgetMeRule", new C0287q2(preferencesStore5));
        PreferencesStore preferencesStore6 = this.c;
        Intrinsics.checkNotNullParameter(l4A7, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore6, "preferenceStore");
        L4 l4A8 = I5.a(l4A7, "PauseTrackingRule", new C0306s2(preferencesStore6));
        PreferencesStore preferencesStore7 = this.c;
        Intrinsics.checkNotNullParameter(l4A8, "<this>");
        Intrinsics.checkNotNullParameter(preferencesStore7, "preferenceStore");
        L4 l4A9 = I5.a(l4A8, "ForceStartRule", new C0267o2(preferencesStore7));
        D5 d6 = this.d;
        BuildInformation buildInformation = this.f;
        Intrinsics.checkNotNullParameter(l4A9, "<this>");
        Intrinsics.checkNotNullParameter(d6, "configuration");
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        L4 l4A10 = I5.a(l4A9, "BlockedAppRule", new C0175f0(d6, buildInformation));
        D5 d7 = this.d;
        Intrinsics.checkNotNullParameter(l4A10, "<this>");
        Intrinsics.checkNotNullParameter(d7, "configuration");
        L4 l4A11 = I5.a(l4A10, "FeatureFlagRule", new M1(d7));
        Intrinsics.checkNotNullParameter(l4A11, "<this>");
        L4 l4A12 = I5.a(l4A11, "CanRestartRule", new C0237l2(z));
        D5 d8 = this.d;
        PreferencesStore preferencesStore8 = this.c;
        C0249m4 c0249m4 = this.e;
        O4 o4 = this.g;
        Logger logger = C0269o4.a;
        Intrinsics.checkNotNullParameter(l4A12, "<this>");
        Intrinsics.checkNotNullParameter(d8, "configuration");
        Intrinsics.checkNotNullParameter(preferencesStore8, "preferenceStore");
        Intrinsics.checkNotNullParameter(c0249m4, "randomGenerator");
        Intrinsics.checkNotNullParameter(o4, "samplingModeTracker");
        int iOrdinal = I5.a(l4A12, "RecordingRateRule", new C0259n4(preferencesStore8, d8, c0249m4, o4, z2)).ordinal();
        if (iOrdinal == 0) {
            i = 1;
        } else if (iOrdinal == 1) {
            i = 2;
        } else {
            if (iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = 3;
        }
        Logger logger2 = this.h;
        int iA = z8.a(i);
        if (iA == 0) {
            str = "start the session replay";
        } else if (iA == 1) {
            str = "stop the session replay";
        } else {
            if (iA != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "do nothing";
        }
        logger2.d("Evaluation done, will ".concat(str));
        if (i != 1) {
            if (i == 2) {
                this.g.a = N4.RANDOM_SAMPLING;
                this.b.getClass();
                C5 c5 = C5.k;
                C5.a.a();
                return;
            }
            return;
        }
        a aVar = this.b;
        Application application = this.a;
        N4 n4 = this.g.a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(n4, "samplingMode");
        C5 c6 = C5.k;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(n4, "samplingMode");
        if (C5.o == null) {
            C5.m.e("SessionReplay.init need to be called before start.");
            return;
        }
        try {
            if (C5.k == null) {
                ContentsquareModule contentsquareModule = ContentsquareModule.getInstance(application);
                Intrinsics.checkNotNullExpressionValue(contentsquareModule, "getInstance(application)");
                CoreModule coreModuleSafeInstance = CoreModule.INSTANCE.safeInstance(application);
                SystemInstantiable systemInstantiable = new SystemInstantiable();
                G5 sessionReplayProperties = contentsquareModule.getSessionReplayProperties();
                Intrinsics.checkNotNullExpressionValue(sessionReplayProperties, "csModule.sessionReplayProperties");
                C0221j6 c0221j6 = new C0221j6(systemInstantiable, sessionReplayProperties);
                H1 h2 = new H1();
                C0268o3 c0268o3 = new C0268o3(h2);
                B2 b2 = new B2(h2);
                U0 u0 = new U0(h2);
                I8 i8 = new I8(h2);
                S1 s1 = new S1(h2);
                B8 b8 = new B8(h2);
                D5 d9 = C5.o;
                Intrinsics.checkNotNull(d9);
                C0276p1 c0276p1 = new C0276p1(h2, systemInstantiable, d9);
                D5 d10 = C5.o;
                Intrinsics.checkNotNull(d10);
                C0325u1 c0325u1 = new C0325u1(h2, systemInstantiable, d10);
                BridgeManager bridgeManager = CsApplicationModule.getInstance(application).getBridgeManager();
                Intrinsics.checkNotNullExpressionValue(bridgeManager, "getInstance(application).bridgeManager");
                C0359x7 c0359x7 = new C0359x7(systemInstantiable, new Handler(Looper.getMainLooper()), 50L);
                C0275p0 captureTouchEvent = contentsquareModule.getCaptureTouchEvent();
                Intrinsics.checkNotNullExpressionValue(captureTouchEvent, "csModule.captureTouchEvent");
                C7 c7 = new C7(application, systemInstantiable, c0359x7, captureTouchEvent, new D7(coreModuleSafeInstance.getDeviceInfo()), h2);
                InterfaceC0293q8 p1 = bridgeManager.isFlutterRegistered() ? new P1(bridgeManager) : new C0233k8(coreModuleSafeInstance.getDeviceInfo());
                if (bridgeManager.isFlutterRegistered()) {
                    listListOf = CollectionsKt.listOf(new R6[]{p1, c7});
                    h1 = h2;
                } else {
                    C0275p0 captureTouchEvent2 = contentsquareModule.getCaptureTouchEvent();
                    Intrinsics.checkNotNullExpressionValue(captureTouchEvent2, "csModule.captureTouchEvent");
                    h1 = h2;
                    listListOf = CollectionsKt.listOf(new R6[]{p1, c7, new C0127a2(application, captureTouchEvent2, h1)});
                }
                List list = listListOf;
                DeviceInfo deviceInfo = coreModuleSafeInstance.getDeviceInfo();
                ViewTreeObserverOnPreDrawListenerC0337v3 viewTreeObserverOnPreDrawListenerC0337v3 = new ViewTreeObserverOnPreDrawListenerC0337v3();
                Z2 z4 = C5.l;
                M2 liveActivityProvider = contentsquareModule.getLiveActivityProvider();
                Intrinsics.checkNotNullExpressionValue(liveActivityProvider, "csModule.liveActivityProvider");
                String absolutePath = application.getApplicationContext().getFilesDir().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "application.applicationC…ext.filesDir.absolutePath");
                V v = new V(absolutePath);
                D5 d11 = C5.o;
                Intrinsics.checkNotNull(d11);
                SessionReplayProcessor sessionReplayProcessorA = C5.a.a(n4, h1, deviceInfo, application, viewTreeObserverOnPreDrawListenerC0337v3, z4, liveActivityProvider, v, c0221j6, d11, list, bridgeManager, p1);
                G5 sessionReplayProperties2 = contentsquareModule.getSessionReplayProperties();
                Intrinsics.checkNotNullExpressionValue(sessionReplayProperties2, "csModule.sessionReplayProperties");
                C5.k = new C5(c0268o3, b2, u0, i8, b8, s1, c0276p1, c0325u1, new C0221j6(systemInstantiable, sessionReplayProperties2), sessionReplayProcessorA);
                sessionReplayProcessorA.startProcess(z2);
                Logger logger3 = C5.m;
                logger3.i("Session Replay is starting");
                C5 c8 = C5.k;
                Intrinsics.checkNotNull(c8);
                String strA = c8.i.a();
                Consumer<String> consumer = C5.n;
                if (consumer != null) {
                    consumer.accept(strA);
                }
                logger3.i("SessionReplay link updated: " + strA);
            }
            C5.m.d("Session Replay already started.");
        } catch (Exception e) {
            Q2.a(C5.m, "Something went wrong, Session Replay couldn't be started.", e);
        }
    }
}
