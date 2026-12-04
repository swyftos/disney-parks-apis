package com.contentsquare.android.sdk;

import android.os.Build;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.sdk.C0220m5;
import com.contentsquare.android.sdk.C0240o5;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class H3 {

    @NotNull
    public final G4 a;

    @NotNull
    public final C0240o5 b;

    @NotNull
    public final C0308v4 c;

    @NotNull
    public final Y7 d;

    @NotNull
    public final T7 e;

    @NotNull
    public final InterfaceC0306v2 f;

    @NotNull
    public final C0121c6 g;

    @NotNull
    public final C0198k3 h;

    @NotNull
    public final MutableStateFlow<Z4> i;

    @NotNull
    public final C0141e6 j;

    @NotNull
    public final CoroutineContext k;

    @NotNull
    public final Logger l;
    public final int m;

    @NotNull
    public final OverlayViewModel$currentSnapshotActivityLifecycleObserver$1 n;

    /* JADX WARN: Type inference failed for: r3v3, types: [com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1] */
    public H3(G4 g4, C0240o5 c0240o5, C0308v4 c0308v4, Y7 y7, T7 t7, InterfaceC0306v2 interfaceC0306v2, C0121c6 c0121c6, C0198k3 c0198k3, MutableStateFlow mutableStateFlow, C0141e6 c0141e6) {
        CoroutineContext coroutineContextPlus = JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault());
        Intrinsics.checkNotNullParameter(g4, "regularSnapshotCaptureUseCase");
        Intrinsics.checkNotNullParameter(c0240o5, "scrollViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(c0308v4, "recyclerViewCaptureUseCase");
        Intrinsics.checkNotNullParameter(y7, "composeScrollUseCase");
        Intrinsics.checkNotNullParameter(t7, "verticalComposeLazyUseCase");
        Intrinsics.checkNotNullParameter(interfaceC0306v2, "glassPane");
        Intrinsics.checkNotNullParameter(c0121c6, "snapshotConfigCreator");
        Intrinsics.checkNotNullParameter(c0198k3, "navigator");
        Intrinsics.checkNotNullParameter(mutableStateFlow, "snapshotStateFlow");
        Intrinsics.checkNotNullParameter(c0141e6, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(coroutineContextPlus, "coroutineContext");
        this.a = g4;
        this.b = c0240o5;
        this.c = c0308v4;
        this.d = y7;
        this.e = t7;
        this.f = interfaceC0306v2;
        this.g = c0121c6;
        this.h = c0198k3;
        this.i = mutableStateFlow;
        this.j = c0141e6;
        this.k = coroutineContextPlus;
        this.l = new Logger("OverlayViewModel");
        this.m = Build.VERSION.SDK_INT;
        this.n = new DefaultLifecycleObserver() { // from class: com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$currentSnapshotActivityLifecycleObserver$1
            public final void onStop(@NotNull LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                lifecycleOwner.getLifecycle().removeObserver(this);
                H3 h3 = this.a;
                JobKt.cancelChildren$default(h3.k, (CancellationException) null, 1, (Object) null);
                C0240o5 c0240o6 = h3.b;
                c0240o6.c.a.set(false);
                c0240o6.e = null;
                BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new C0220m5(c0240o6, null), 3, (Object) null);
            }
        };
    }
}
