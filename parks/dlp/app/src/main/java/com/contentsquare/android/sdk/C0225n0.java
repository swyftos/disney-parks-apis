package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0225n0 {

    @NotNull
    public static final C0311v7 a = new C0311v7(1);

    @NotNull
    public static final Logger b = new Logger("CPUThreadPool");

    public static void a(@NotNull InterfaceRunnableC0215m0 interfaceRunnableC0215m0) {
        boolean z;
        Intrinsics.checkNotNullParameter(interfaceRunnableC0215m0, "task");
        C0311v7 c0311v7 = a;
        synchronized (c0311v7) {
            try {
                Intrinsics.checkNotNullParameter(interfaceRunnableC0215m0, "task");
                try {
                    c0311v7.a.execute(interfaceRunnableC0215m0);
                    z = true;
                } catch (RejectedExecutionException e) {
                    c0311v7.b.d(e, "addTask failed");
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
