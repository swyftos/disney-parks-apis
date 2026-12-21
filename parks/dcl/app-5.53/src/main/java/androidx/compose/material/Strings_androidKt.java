package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Strings.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"getString", "", "string", "Landroidx/compose/material/Strings;", "getString-4foXLRw", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,41:1\n75#2:42\n75#2:43\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:42\n28#1:43\n*E\n"})
public final class Strings_androidKt {
    /* JADX INFO: renamed from: getString-4foXLRw, reason: not valid java name */
    public static final String m832getString4foXLRw(int i, Composer composer, int i2) {
        String string;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-726638443, i2, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
        }
        composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration());
        Resources resources = ((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext())).getResources();
        Strings.Companion companion = Strings.INSTANCE;
        if (Strings.m823equalsimpl0(i, companion.m828getNavigationMenuUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.navigation_menu);
        } else if (Strings.m823equalsimpl0(i, companion.m824getCloseDrawerUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.close_drawer);
        } else if (Strings.m823equalsimpl0(i, companion.m825getCloseSheetUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.close_sheet);
        } else if (Strings.m823equalsimpl0(i, companion.m826getDefaultErrorMessageUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.default_error_message);
        } else if (Strings.m823equalsimpl0(i, companion.m827getExposedDropdownMenuUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.dropdown_menu);
        } else if (Strings.m823equalsimpl0(i, companion.m830getSliderRangeStartUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.range_start);
        } else if (Strings.m823equalsimpl0(i, companion.m829getSliderRangeEndUdPEhr4())) {
            string = resources.getString(androidx.compose.ui.R$string.range_end);
        } else {
            string = Strings.m823equalsimpl0(i, companion.m831getSnackbarPaneTitleUdPEhr4()) ? resources.getString(R$string.mc2_snackbar_pane_title) : "";
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return string;
    }
}
