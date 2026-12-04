package com.contentsquare.android.sdk;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.core.util.Consumer;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.contentsquare.android.api.bridge.xpf.BridgeManager;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.BuildInformation;
import com.contentsquare.android.internal.features.sessionreplay.processing.SessionReplayProcessor;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@MainThread
public final class C5 {

    @Nullable
    public static C5 k;

    @NotNull
    public static final Z2 l;

    @NotNull
    public static final Logger m;

    @Nullable
    public static Consumer<String> n;

    @Nullable
    public static D5 o;

    @NotNull
    public final C0238o3 a;

    @NotNull
    public final B2 b;

    @NotNull
    public final U0 c;

    @NotNull
    public final I8 d;

    @NotNull
    public final B8 e;

    @NotNull
    public final S1 f;

    @NotNull
    public final C0246p1 g;

    @NotNull
    public final C0295u1 h;

    @NotNull
    public final C0191j6 i;

    @NotNull
    public final SessionReplayProcessor j;

    public static final class a {
        public static void a(@NotNull Application application, @NotNull CoreModule coreModule) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(coreModule, "module");
            D5 d5 = new D5(coreModule.getPreferencesStore(), coreModule.getConfiguration(), new BuildInformation(application));
            C5 c5 = C5.k;
            new J5(application, coreModule.getPreferencesStore(), new H5(application, coreModule.getPreferencesStore(), d5));
            C5.o = d5;
        }

        public static SessionReplayProcessor a(N4 n4, H1 h1, DeviceInfo deviceInfo, Application application, ViewTreeObserverOnPreDrawListenerC0307v3 viewTreeObserverOnPreDrawListenerC0307v3, Z2 z2, M2 m2, V v, C0191j6 c0191j6, D5 d5, List list, BridgeManager bridgeManager, InterfaceC0263q8 interfaceC0263q8) {
            CoreModule coreModuleSafeInstance = CoreModule.INSTANCE.safeInstance(application);
            C0169h4 c0169h4 = new C0169h4(deviceInfo, h1);
            I i = new I(h1);
            return new SessionReplayProcessor(application, d5, n4, z2, deviceInfo, viewTreeObserverOnPreDrawListenerC0307v3, m2, ProcessLifecycleOwner.Companion.get(), new C0189j4(coreModuleSafeInstance.getPreferencesStore(), coreModuleSafeInstance.getConfiguration(), deviceInfo, c0169h4), new U(v), h1, list, interfaceC0263q8, new I6(h1, coreModuleSafeInstance.getPreferencesStore()), i, new P5(coreModuleSafeInstance.getPreferencesStore()), null, null, null, c0191j6, null, null, null, null, null, null, bridgeManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -67698688, 1023, null);
        }

        @JvmStatic
        @MainThread
        public static void a() {
            try {
                C5 c5 = C5.k;
                if (c5 != null) {
                    c5.j.stopProcess();
                    C5.k = null;
                    C5.m.i("Session Replay stopped");
                }
            } catch (Exception e) {
                Q2.a(C5.m, "Something went wrong. Session Replay couldn't be stopped.", e);
            }
        }
    }

    static {
        PreferencesStore preferencesStore;
        CoreModule companion = CoreModule.INSTANCE.getInstance();
        if (companion == null || (preferencesStore = companion.getPreferencesStore()) == null) {
            throw new IllegalStateException("PreferencesStore should not be null!");
        }
        l = new Z2(preferencesStore);
        m = new Logger("SessionReplay");
    }

    public C5(@NotNull C0238o3 c0238o3, @NotNull B2 b2, @NotNull U0 u0, @NotNull I8 i8, @NotNull B8 b8, @NotNull S1 s1, @NotNull C0246p1 c0246p1, @NotNull C0295u1 c0295u1, @NotNull C0191j6 c0191j6, @NotNull SessionReplayProcessor sessionReplayProcessor) {
        Intrinsics.checkNotNullParameter(c0238o3, "networkEventPublisher");
        Intrinsics.checkNotNullParameter(b2, "jsErrorEventPublisher");
        Intrinsics.checkNotNullParameter(u0, "customErrorEventPublisher");
        Intrinsics.checkNotNullParameter(i8, "webViewEventPublisher");
        Intrinsics.checkNotNullParameter(b8, "webViewAssetHashesPublisher");
        Intrinsics.checkNotNullParameter(s1, "flutterSrEventPublisher");
        Intrinsics.checkNotNullParameter(c0246p1, "etrScreenEventPublisher");
        Intrinsics.checkNotNullParameter(c0295u1, "etrSessionEventPublisher");
        Intrinsics.checkNotNullParameter(c0191j6, "srQuickLink");
        Intrinsics.checkNotNullParameter(sessionReplayProcessor, "sessionReplayProcessor");
        this.a = c0238o3;
        this.b = b2;
        this.c = u0;
        this.d = i8;
        this.e = b8;
        this.f = s1;
        this.g = c0246p1;
        this.h = c0295u1;
        this.i = c0191j6;
        this.j = sessionReplayProcessor;
    }
}
