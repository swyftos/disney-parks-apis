package com.contentsquare.android.sdk;

import android.view.Window;
import androidx.annotation.MainThread;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractRunnableC0327u3 implements Runnable {

    @NotNull
    private WeakReference<Window> window = new WeakReference<>(null);

    @NotNull
    public final WeakReference<Window> getWindow() {
        return this.window;
    }

    public abstract void onDraw(@NotNull Window window);

    @Override // java.lang.Runnable
    @MainThread
    public void run() {
        Window window = this.window.get();
        if (window != null) {
            onDraw(window);
        }
    }

    public final void setWindow(@NotNull WeakReference<Window> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.window = weakReference;
    }
}
