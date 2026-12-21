package com.contentsquare.android.sdk;

import android.net.Uri;
import androidx.annotation.AnyThread;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.proto.replayproperties.v1.ReplayPropertiesV1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0221j6 {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final G5 b;

    public C0221j6(@NotNull SystemInstantiable systemInstantiable, @NotNull G5 g5) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(g5, "sessionReplayProperties");
        this.a = systemInstantiable;
        this.b = g5;
    }

    @AnyThread
    @NotNull
    public final synchronized String a() {
        String string;
        ReplayPropertiesV1.ReplayProperties replayPropertiesA = this.b.a(this.a.currentTimeMillis());
        Uri.Builder builderBuildUpon = Uri.parse("https://app.contentsquare.com/quick-playback/index.html").buildUpon();
        builderBuildUpon.appendQueryParameter("uu", replayPropertiesA.getVisitorId());
        builderBuildUpon.appendQueryParameter("recordingType", "cs");
        builderBuildUpon.appendQueryParameter("pid", String.valueOf(replayPropertiesA.getProjectId()));
        builderBuildUpon.appendQueryParameter("sn", String.valueOf(replayPropertiesA.getSessionNumber()));
        string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "sessionReplayProperties.….build().toString()\n    }");
        return string;
    }
}
