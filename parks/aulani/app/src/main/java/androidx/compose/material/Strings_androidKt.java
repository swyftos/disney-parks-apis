package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: Strings.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"getString", "", "string", "Landroidx/compose/material/Strings;", "getString-4foXLRw", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class Strings_androidKt {
    /* JADX INFO: renamed from: getString-4foXLRw, reason: not valid java name */
    public static final String m2512getString4foXLRw(int r3, Composer r4, int r5) {
        ComposerKt.sourceInformationMarkerStart(r4, -726638443, "C(getString)N(string:c#material.Strings)26@969L7,27@1010L7:Strings.android.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-726638443, r5, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
    L5:
        CompositionLocal r6 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        r4.consume(r6);
        ComposerKt.sourceInformationMarkerEnd(r4);
        CompositionLocal r7 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r8 = r4.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r4);
        Resources r9 = ((Context) r8).getResources();
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2508getNavigationMenuUdPEhr4()) == false) goto L9;
        String r10 = r9.getString(androidx.compose.ui.R.string.navigation_menu);
    L31:
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventEnd();
    L33:
        ComposerKt.sourceInformationMarkerEnd(r4);
        return r10;
    L9:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2504getCloseDrawerUdPEhr4()) == false) goto L12;
        r10 = r9.getString(androidx.compose.ui.R.string.close_drawer);
        goto L31
    L12:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2505getCloseSheetUdPEhr4()) == false) goto L15;
        r10 = r9.getString(androidx.compose.ui.R.string.close_sheet);
        goto L31
    L15:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2506getDefaultErrorMessageUdPEhr4()) == false) goto L18;
        r10 = r9.getString(androidx.compose.ui.R.string.default_error_message);
        goto L31
    L18:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2507getExposedDropdownMenuUdPEhr4()) == false) goto L21;
        r10 = r9.getString(androidx.compose.ui.R.string.dropdown_menu);
        goto L31
    L21:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2510getSliderRangeStartUdPEhr4()) == false) goto L24;
        r10 = r9.getString(androidx.compose.ui.R.string.range_start);
        goto L31
    L24:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2509getSliderRangeEndUdPEhr4()) == false) goto L27;
        r10 = r9.getString(androidx.compose.ui.R.string.range_end);
        goto L31
    L27:
        if (Strings.m2500equalsimpl0(r3, Strings.Companion.m2511getSnackbarPaneTitleUdPEhr4()) == false) goto L29;
        r10 = r9.getString(R.string.mc2_snackbar_pane_title);
        goto L31
    L29:
        r10 = "";
        goto L31
    }
}
