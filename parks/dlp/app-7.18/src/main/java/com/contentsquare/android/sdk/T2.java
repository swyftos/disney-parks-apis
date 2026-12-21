package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nLongSnapshotComposeInterfaceProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSnapshotComposeInterfaceProvider.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/LongSnapshotComposeInterfaceProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n16#1:24\n1#2:25\n*S KotlinDebug\n*F\n+ 1 LongSnapshotComposeInterfaceProvider.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/compose/LongSnapshotComposeInterfaceProvider\n*L\n19#1:24\n*E\n"})
public final class T2 implements InterfaceC0169e4<ComposeInterface> {
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    @Override // com.contentsquare.android.sdk.InterfaceC0169e4
    public final ComposeInterface get() {
        boolean z;
        CoreModule companion = CoreModule.INSTANCE.getInstance();
        if (companion != null) {
            z = C0352x0.a(companion, JsonConfigFeatureFlagNames.LONG_SNAPSHOT_JETPACK_COMPOSE);
        }
        ComposeInterface composeInterface = (ComposeInterface) C0148c3.c.getValue();
        if (z) {
            return composeInterface;
        }
        return null;
    }
}
