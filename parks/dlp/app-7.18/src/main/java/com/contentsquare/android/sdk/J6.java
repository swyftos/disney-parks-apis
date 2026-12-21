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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class J6 {

    @NotNull
    public final DeviceInfo a;

    @Nullable
    public final JsonConfig.ProjectConfiguration b;

    @NotNull
    public final C0136b1 c;

    @NotNull
    public final Context d;

    @NotNull
    public final HashMap<String, Object> e;

    @NotNull
    public final Logger f;

    public J6(@NotNull DeviceInfo deviceInfo, @Nullable JsonConfig.ProjectConfiguration projectConfiguration, @NotNull C0136b1 c0136b1, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(c0136b1, "dependenciesScanner");
        Intrinsics.checkNotNullParameter(application, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.a = deviceInfo;
        this.b = projectConfiguration;
        this.c = c0136b1;
        this.d = application;
        this.e = new HashMap<>();
        this.f = new Logger("StaticCollector");
    }
}
