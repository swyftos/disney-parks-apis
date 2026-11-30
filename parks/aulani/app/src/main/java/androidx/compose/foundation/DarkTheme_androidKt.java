package androidx.compose.foundation;

import android.content.res.Configuration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: DarkTheme.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"_isSystemInDarkTheme", "", "(Landroidx/compose/runtime/Composer;I)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DarkTheme_androidKt {
    public static final boolean _isSystemInDarkTheme(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -882615028, "C(_isSystemInDarkTheme)46@2138L7:DarkTheme.android.kt#71ulvw");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-882615028, r4, -1, "androidx.compose.foundation._isSystemInDarkTheme (DarkTheme.android.kt:45)");
    L5:
        CompositionLocal r5 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r6 = r3.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r3);
        if ((((Configuration) r6).uiMode & 48) != 32) goto L8;
        boolean r7 = true;
    L10:
        if (ComposerKt.isTraceInProgress() == false) goto L12;
        ComposerKt.traceEventEnd();
    L12:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r7;
    L8:
        r7 = false;
        goto L10
    }
}
