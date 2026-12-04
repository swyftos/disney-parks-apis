package com.contentsquare.android.sdk;

import androidx.media3.ui.DefaultTimeBar;
import androidx.work.impl.WorkDatabaseVersions;
import androidx.work.impl.WorkManagerImpl;
import ch.qos.logback.core.CoreConstants;
import com.allegion.accesssdk.BuildConfig;
import com.amazonaws.services.s3.internal.Constants;
import com.bumptech.glide.integration.webp.WebpHeaderParser;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.system.ConnectionType;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class E1 {

    @NotNull
    public final DeviceInfo a;

    @NotNull
    public final A5 b;

    @NotNull
    public final M7 c;

    @NotNull
    public final Configuration d;

    @Nullable
    public InterfaceC0306v2 e;

    public E1(@NotNull DeviceInfo deviceInfo, @NotNull A5 a5, @NotNull M7 m7, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(a5, BuildConfig.SESSION_KEY_REFERENCE);
        Intrinsics.checkNotNullParameter(m7, "userIdRestoreHelper");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = deviceInfo;
        this.b = a5;
        this.c = m7;
        this.d = configuration;
    }

    @JvmOverloads
    @NotNull
    public final <T extends AbstractC0134e.a<? extends AbstractC0134e>> T a(int i, @Nullable String str) {
        T aVar;
        switch (i) {
            case -2:
                aVar = new C0296u2.a();
                break;
            case -1:
            case 3:
            case 7:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case WorkDatabaseVersions.VERSION_17 /* 17 */:
            case 20:
            case 27:
            default:
                aVar = new C0287t3.a();
                break;
            case 0:
                aVar = new H.a();
                break;
            case 1:
                aVar = new G.a();
                break;
            case 2:
                aVar = new C.a();
                break;
            case 4:
                aVar = new C0120c5.a();
                break;
            case 5:
                aVar = new H4.a();
                break;
            case 6:
                aVar = new X6.a();
                break;
            case 8:
                aVar = new S2.a();
                break;
            case 9:
                aVar = new C0146f1.a();
                break;
            case 10:
                aVar = new R1.a();
                break;
            case 16:
                aVar = new G7.a();
                break;
            case WorkDatabaseVersions.VERSION_18 /* 18 */:
                aVar = new C0176i1.a();
                break;
            case 19:
                aVar = new C0166h1.a();
                break;
            case WebpHeaderParser.MAX_WEBP_HEADER_SIZE /* 21 */:
                aVar = new C0267r3.a();
                break;
            case WorkManagerImpl.MAX_PRE_JOB_SCHEDULER_API_LEVEL /* 22 */:
                aVar = new N7.a();
                break;
            case WorkManagerImpl.MIN_JOB_SCHEDULER_API_LEVEL /* 23 */:
                aVar = new C0210l5.a();
                break;
            case 24:
                aVar = new C0196k1.a();
                break;
            case 25:
                aVar = new T0.a();
                break;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                aVar = new A2.a();
                break;
            case 28:
                aVar = new C0275s1.a();
                break;
            case 29:
                aVar = new C0226n1.a();
                break;
            case CoreConstants.SECONDS_TO_WAIT_FOR_COMPRESSION_JOBS /* 30 */:
                aVar = new C0154g.a();
                break;
        }
        String networkOperator = this.a.getNetworkOperator();
        Intrinsics.checkNotNullParameter(networkOperator, "carrierId");
        aVar.e = networkOperator;
        ConnectionType activeConnectionType = this.a.getActiveConnectionType();
        Intrinsics.checkNotNullParameter(activeConnectionType, "connectionType");
        aVar.d = activeConnectionType;
        DeviceInfo.Orientation screenOrientation = this.a.getScreenOrientation();
        Intrinsics.checkNotNullParameter(screenOrientation, "orientation");
        aVar.f = screenOrientation;
        DeviceInfo deviceInfo = this.a;
        JSONObject versionOrigin = deviceInfo.getVersionOrigin(deviceInfo.getBuildInformation());
        Intrinsics.checkNotNullParameter(versionOrigin, "originVersion");
        aVar.g = versionOrigin;
        A5 a5 = this.b;
        aVar.h = a5.k;
        aVar.c = a5.j;
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNullParameter(str, Constants.URL_ENCODING);
            aVar.b = str;
        }
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type T of com.contentsquare.android.analytics.internal.model.EventsBuildersFactory.builderFor");
        return aVar;
    }

    public static AbstractC0134e.a a(E1 e1, int i) {
        InterfaceC0306v2 interfaceC0306v2 = e1.e;
        return e1.a(i, interfaceC0306v2 != null ? ((C0197k2) interfaceC0306v2).d : null);
    }
}
