package com.contentsquare.android.sdk;

import android.app.Activity;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.h5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0200h5 implements C0180f5.a {

    @NotNull
    public final C0214j a;

    @NotNull
    public final M2 b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final C0190g5 d;

    @Nullable
    public C0150c5.a e;

    public C0200h5(@NotNull L3 l3, @NotNull C0214j c0214j, @NotNull E1 e1, @NotNull InterfaceC0336v2 interfaceC0336v2, @NotNull M2 m2, @NotNull PreferencesStore preferencesStore) {
        C0180f5 c0180f5 = C0180f5.a;
        Intrinsics.checkNotNullParameter(l3, "pathGenerator");
        Intrinsics.checkNotNullParameter(c0214j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(c0180f5, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(interfaceC0336v2, "glassPane");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = c0214j;
        this.b = m2;
        this.c = preferencesStore;
        Logger logger = new Logger("ScreenView");
        C0180f5.c = this;
        this.d = new C0190g5(l3, interfaceC0336v2, e1, this, logger);
    }

    @Override // com.contentsquare.android.sdk.C0180f5.a
    public final void a(@NotNull ConcurrentLinkedQueue concurrentLinkedQueue) {
        Intrinsics.checkNotNullParameter(concurrentLinkedQueue, "queue");
        if (this.b.a.get() != null) {
            b(concurrentLinkedQueue);
        }
    }

    public final void b(@NotNull ConcurrentLinkedQueue concurrentLinkedQueue) {
        Intrinsics.checkNotNullParameter(concurrentLinkedQueue, "queue");
        Activity activity = this.b.a.get();
        if (activity == null) {
            return;
        }
        while (true) {
            C0140b5 c0140b5 = (C0140b5) concurrentLinkedQueue.poll();
            if (c0140b5 == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(c0140b5, "queue.poll() ?: break");
            C0190g5 c0190g5 = this.d;
            String str = c0140b5.a;
            CustomVar[] customVarArr = c0140b5.b;
            boolean z = c0140b5.c;
            Long l = c0140b5.d;
            c0190g5.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(customVarArr, "customVars");
            c0190g5.a(activity, new C0174f(activity, str, c0190g5.a), new R2(activity, str, 2), str, customVarArr, z, l);
        }
    }
}
