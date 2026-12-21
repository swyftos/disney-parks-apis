package com.contentsquare.android.sdk;

import com.contentsquare.android.api.bridge.xpf.BridgeManager;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nFilteredViewEventForFlutterProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n800#2,11:38\n*S KotlinDebug\n*F\n+ 1 FilteredViewEventForFlutterProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/FilteredViewEventForFlutterProvider\n*L\n28#1:38,11\n*E\n"})
public final class P1 implements InterfaceC0293q8, R6 {

    @NotNull
    public final C0168e3 a;

    @NotNull
    public final BridgeManager b;

    public P1(BridgeManager bridgeManager) {
        C0168e3 c0168e3 = new C0168e3();
        Intrinsics.checkNotNullParameter(c0168e3, "mutationDetector");
        Intrinsics.checkNotNullParameter(bridgeManager, "bridgeManager");
        this.a = c0168e3;
        this.b = bridgeManager;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0293q8
    @NotNull
    public final ArrayList a(@NotNull ViewLight viewLight, long j) {
        Intrinsics.checkNotNullParameter(viewLight, "viewLight");
        boolean zIsSessionReplayEnabled = this.b.isSessionReplayEnabled();
        C0168e3 c0168e3 = this.a;
        if (!zIsSessionReplayEnabled) {
            return c0168e3.a(viewLight, j);
        }
        ArrayList arrayListA = c0168e3.a(viewLight, j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            if (obj instanceof C0198h3) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.contentsquare.android.sdk.R6
    public final void a() {
        C0168e3 c0168e3 = this.a;
        synchronized (c0168e3) {
            try {
                ViewLight viewLight = c0168e3.a;
                if (viewLight != null) {
                    ViewLight.INSTANCE.recycleRecursive(viewLight);
                }
                c0168e3.a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
