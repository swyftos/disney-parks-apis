package com.contentsquare.android.sdk;

import android.os.Build;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.sdk.C0250m5;
import com.contentsquare.android.sdk.C0270o5;
import com.contentsquare.android.sdk.H3;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class H3 {

    @NotNull
    public final G4 a;

    @NotNull
    public final C0270o5 b;

    @NotNull
    public final C0338v4 c;

    @NotNull
    public final Y7 d;

    @NotNull
    public final T7 e;

    @NotNull
    public final InterfaceC0336v2 f;

    @NotNull
    public final C0151c6 g;

    @NotNull
    public final C0228k3 h;

    @NotNull
    public final MutableStateFlow<Z4> i;

    @NotNull
    public final C0171e6 j;

    @NotNull
    public final CoroutineContext k;

    @NotNull
    public final Logger l;
    public final int m;

    @NotNull
    public final OverlayViewModel$currentSnapshotActivityLifecycleObserver$1 n;

    /* JADX WARN: Type inference failed for: r3v3, types: [com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1] */
    public H3(G4 g4, C0270o5 c0270o5, C0338v4 c0338v4, Y7 y7, T7 t7, InterfaceC0336v2 interfaceC0336v2, C0151c6 c0151c6, C0228k3 c0228k3, MutableStateFlow mutableStateFlow, C0171e6 c0171e6) {
        CoroutineContext coroutineContextPlus = JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault());
        Intrinsics.checkNotNullParameter(g4, "regularSnapshotCaptureUseCase");
        Intrinsics.checkNotNullParameter(c0270o5, "scrollViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(c0338v4, "recyclerViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(y7, "composeScrollUseCase");
        Intrinsics.checkNotNullParameter(t7, "verticalComposeLazyUseCase");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0151c6, "snapshotConfigCreator");
        Intrinsics.checkNotNullParameter(c0228k3, "navigator");
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(c0171e6, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(coroutineContextPlus, "coroutineContext");
        this.a = g4;
        this.b = c0270o5;
        this.c = c0338v4;
        this.d = y7;
        this.e = t7;
        this.f = interfaceC0336v2;
        this.g = c0151c6;
        this.h = c0228k3;
        this.i = mutableStateFlow;
        this.j = c0171e6;
        this.k = coroutineContextPlus;
        this.l = new Logger("OverlayViewModel");
        this.m = Build.VERSION.SDK_INT;
        this.n = new DefaultLifecycleObserver() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1
            public final void onStop(@NotNull LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                lifecycleOwner.getLifecycle().removeObserver(this);
                H3 h3 = this.a;
                JobKt.cancelChildren$default(h3.k, (CancellationException) null, 1, (Object) null);
                C0270o5 c0270o6 = h3.b;
                c0270o6.c.a.set(false);
                c0270o6.e = null;
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new C0250m5(c0270o6, null), 3, (Object) null);
            }
        };
    }
}
