package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.foundation.R;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0004\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002\"\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\n\n\u0002\u0010\u0007\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"rememberDefaultPrefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "RobolectricImpl", "androidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt$RobolectricImpl$1", "getRobolectricImpl$annotations", "()V", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler_androidKt$RobolectricImpl$1;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PrefetchScheduler_androidKt {
    private static final PrefetchScheduler_androidKt$RobolectricImpl$1 RobolectricImpl = null;

    private static /* synthetic */ void getRobolectricImpl$annotations() {
    }

    public static final PrefetchScheduler rememberDefaultPrefetchScheduler(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, 1141871251, "C(rememberDefaultPrefetchScheduler):PrefetchScheduler.android.kt#wow0x6");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1141871251, r4, -1, "androidx.compose.foundation.lazy.layout.rememberDefaultPrefetchScheduler (PrefetchScheduler.android.kt:36)");
    L5:
        PrefetchScheduler_androidKt$RobolectricImpl$1 r5 = RobolectricImpl;
        if (r5 == null) goto L8;
        r3.startReplaceGroup(1345648624);
        r3.endReplaceGroup();
        PrefetchScheduler_androidKt$RobolectricImpl$1 r6 = r5;
    L21:
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
    L23:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r6;
    L8:
        r3.startReplaceGroup(1345697697);
        ComposerKt.sourceInformation(r3, "40@1441L7,41@1457L377");
        CompositionLocal r7 = AndroidCompositionLocals_androidKt.getLocalView();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r8 = r3.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r3);
        View r9 = (View) r8;
        ComposerKt.sourceInformationMarkerStart(r3, 2121621036, "CC(remember):PrefetchScheduler.android.kt#9igjgp");
        boolean r0 = r3.changed(r9);
        Object r1 = r3.rememberedValue();
        if (r0 == false) goto L11;
    L12:
        Object r2 = r9.getTag(R.id.compose_prefetch_scheduler);
        if ((r2 instanceof PrefetchScheduler) == false) goto L15;
        AndroidPrefetchScheduler r10 = (PrefetchScheduler) r2;
    L16:
        if (r10 != null) goto L18;
        AndroidPrefetchScheduler r11 = new AndroidPrefetchScheduler(r9);
        r9.setTag(R.id.compose_prefetch_scheduler, r11);
        r10 = r11;
    L18:
        r1 = r10;
        r3.updateRememberedValue(r1);
    L19:
        r6 = (PrefetchScheduler) r1;
        ComposerKt.sourceInformationMarkerEnd(r3);
        r3.endReplaceGroup();
        goto L21
    L15:
        r10 = null;
        goto L16
    L11:
        if (r1 != Composer.Companion.getEmpty()) goto L19;
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String r0 = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r0, "toLowerCase(...)");
        if (Intrinsics.areEqual(r0, "robolectric") == false) goto L5;
        PrefetchScheduler_androidKt$RobolectricImpl$1 r1 = new PrefetchScheduler_androidKt$RobolectricImpl$1();
    L6:
        RobolectricImpl = r1;
        return;
    L5:
        r1 = 0;
        goto L6
    }
}
