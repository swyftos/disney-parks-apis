package com.contentsquare.android.sdk;

import android.content.Context;
import android.provider.Settings;
import androidx.annotation.RequiresApi;
import androidx.work.impl.WorkManagerImpl;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@RequiresApi(api = WorkManagerImpl.MIN_JOB_SCHEDULER_API_LEVEL)
public final class C0235o0 {

    @NotNull
    public final Logger a = new Logger("CanDrawOverlaysWorkAround");

    @NotNull
    public final a b = new a();

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.o0$a */
    public static final class a {
        public static boolean a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
            return Settings.canDrawOverlays(context);
        }
    }

    public final boolean a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
        this.b.getClass();
        return a.a(context);
    }
}
