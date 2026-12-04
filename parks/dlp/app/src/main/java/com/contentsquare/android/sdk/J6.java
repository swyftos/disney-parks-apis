package com.contentsquare.android.sdk;

import android.app.Application;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class J6 {

    @NotNull
    public final DeviceInfo a;

    @Nullable
    public final JsonConfig.ProjectConfiguration b;

    @NotNull
    public final C0106b1 c;

    @NotNull
    public final Context d;

    @NotNull
    public final HashMap<String, Object> e;

    @NotNull
    public final Logger f;

    public J6(@NotNull DeviceInfo deviceInfo, @Nullable JsonConfig.ProjectConfiguration projectConfiguration, @NotNull C0106b1 c0106b1, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(c0106b1, "dependenciesScanner");
        Intrinsics.checkNotNullParameter(application, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.a = deviceInfo;
        this.b = projectConfiguration;
        this.c = c0106b1;
        this.d = application;
        this.e = new HashMap<>();
        this.f = new Logger("StaticCollector");
    }
}
