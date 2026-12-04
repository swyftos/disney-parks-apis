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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0170h5 implements C0150f5.a {

    @NotNull
    public final C0184j a;

    @NotNull
    public final M2 b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final C0160g5 d;

    @Nullable
    public C0120c5.a e;

    public C0170h5(@NotNull L3 l3, @NotNull C0184j c0184j, @NotNull E1 e1, @NotNull InterfaceC0306v2 interfaceC0306v2, @NotNull M2 m2, @NotNull PreferencesStore preferencesStore) {
        C0150f5 c0150f5 = C0150f5.a;
        Intrinsics.checkNotNullParameter(l3, "pathGenerator");
        Intrinsics.checkNotNullParameter(c0184j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(c0150f5, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(e1, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(interfaceC0306v2, "glassPane");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = c0184j;
        this.b = m2;
        this.c = preferencesStore;
        Logger logger = new Logger("ScreenView");
        C0150f5.c = this;
        this.d = new C0160g5(l3, interfaceC0306v2, e1, this, logger);
    }

    @Override // com.contentsquare.android.sdk.C0150f5.a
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
            C0110b5 c0110b5 = (C0110b5) concurrentLinkedQueue.poll();
            if (c0110b5 == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(c0110b5, "queue.poll() ?: break");
            C0160g5 c0160g5 = this.d;
            String str = c0110b5.a;
            CustomVar[] customVarArr = c0110b5.b;
            boolean z = c0110b5.c;
            Long l = c0110b5.d;
            c0160g5.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(customVarArr, "customVars");
            c0160g5.a(activity, new C0144f(activity, str, c0160g5.a), new R2(activity, str, 2), str, customVarArr, z, l);
        }
    }
}
