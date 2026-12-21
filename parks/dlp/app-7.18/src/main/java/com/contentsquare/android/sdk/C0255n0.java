package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0255n0 {

    @NotNull
    public static final C0341v7 a = new C0341v7(1);

    @NotNull
    public static final Logger b = new Logger("CPUThreadPool");

    public static void a(@NotNull InterfaceRunnableC0245m0 interfaceRunnableC0245m0) {
        boolean z;
        Intrinsics.checkNotNullParameter(interfaceRunnableC0245m0, "task");
        C0341v7 c0341v7 = a;
        synchronized (c0341v7) {
            try {
                Intrinsics.checkNotNullParameter(interfaceRunnableC0245m0, "task");
                try {
                    c0341v7.a.execute(interfaceRunnableC0245m0);
                    z = true;
                } catch (RejectedExecutionException e) {
                    c0341v7.b.d(e, "addTask failed");
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        b.e("the CPUThreadPool is full, a task was skipped");
    }
}
