package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.UriBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Z0 implements N0 {

    @NotNull
    public final DeviceInfo a;

    @NotNull
    public final S4 b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final Configuration d;

    @NotNull
    public final Logger e;

    public Z0(@NotNull DeviceInfo deviceInfo, @NotNull S4 s4, @NotNull PreferencesStore preferencesStore, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(s4, "screenCaptureProcessor");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = deviceInfo;
        this.b = s4;
        this.c = preferencesStore;
        this.d = configuration;
        this.e = new Logger("DefaultCsScreenGraphCallback");
    }

    @Override // com.contentsquare.android.sdk.N0
    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "screenName");
        S4 s4 = this.b;
        Z4.b.e eVar = Z4.b.e.a;
        s4.getClass();
        Intrinsics.checkNotNullParameter(eVar, "reason");
        Intrinsics.checkNotNullParameter(str, "screenName");
        s4.b.tryEmit(new Z4.a(eVar, str));
    }

    @Override // com.contentsquare.android.sdk.N0
    public final void a(@NotNull U4 u4, @NotNull String str, boolean z) {
        JsonConfig.ClientMode clientMode;
        Intrinsics.checkNotNullParameter(u4, "screenGraph");
        Intrinsics.checkNotNullParameter(str, "encodedScreenshot");
        JsonConfig.ProjectConfiguration projectConfig = this.d.getProjectConfig();
        if (projectConfig != null) {
            Q4 q4 = new Q4();
            q4.n = u4;
            q4.d = projectConfig.getCsProjectId();
            q4.c = this.a.getDeviceType().getValue();
            Q4.a aVar = z ? Q4.a.c : Q4.a.b;
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            q4.p = aVar;
            q4.b = this.a.getDeviceHeight();
            q4.a = this.a.getDeviceWidth();
            q4.e = this.a.getDeviceScale();
            q4.h = this.a.getBuildInformation().getSdkVersion();
            q4.i = "2";
            q4.j = this.a.getBuildInformation().getApplicationVersion();
            q4.k = this.a.getDeviceOs();
            String snapshotEndpoint = null;
            q4.l = this.c.getString(PreferencesKey.INAPP_USER_ID, null);
            q4.f = this.a.getDeviceModel();
            q4.g = this.a.getDeviceManufacturer();
            q4.m = u4.a;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            q4.o = str;
            JsonConfig.ProjectConfiguration projectConfig2 = this.d.getProjectConfig();
            if (projectConfig2 != null && (clientMode = projectConfig2.getClientMode()) != null) {
                snapshotEndpoint = clientMode.getSnapshotEndpoint();
            }
            if (snapshotEndpoint == null) {
                snapshotEndpoint = "";
            }
            String strBuildScreengraphUrl = UriBuilder.INSTANCE.buildScreengraphUrl(snapshotEndpoint);
            S4 s4 = this.b;
            s4.getClass();
            Intrinsics.checkNotNullParameter(q4, "screenCapture");
            Intrinsics.checkNotNullParameter(strBuildScreengraphUrl, "servicePath");
            if (s4.a.submit(new S4.b(s4, new S4.a(q4, strBuildScreengraphUrl), s4.e, s4.c)) != null) {
                return;
            }
        }
        this.e.w("The raw configuration living in configuration shouldn't be null");
    }
}
