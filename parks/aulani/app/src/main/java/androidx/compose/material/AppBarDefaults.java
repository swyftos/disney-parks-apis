package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/compose/material/AppBarDefaults;", "", "<init>", "()V", "TopAppBarElevation", "Landroidx/compose/ui/unit/Dp;", "getTopAppBarElevation-D9Ej5fM", "()F", "F", "BottomAppBarElevation", "getBottomAppBarElevation-D9Ej5fM", "ContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "topAppBarWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getTopAppBarWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "bottomAppBarWindowInsets", "getBottomAppBarWindowInsets", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppBarDefaults {
    public static final int $stable = 0;
    private static final float BottomAppBarElevation = 0.0f;
    private static final PaddingValues ContentPadding = null;
    public static final AppBarDefaults INSTANCE = null;
    private static final float TopAppBarElevation = 0.0f;

    private AppBarDefaults() {
    }

    /* JADX INFO: renamed from: getTopAppBarElevation-D9Ej5fM, reason: not valid java name */
    public final float m2175getTopAppBarElevationD9Ej5fM() {
        return TopAppBarElevation;
    }

    /* JADX INFO: renamed from: getBottomAppBarElevation-D9Ej5fM, reason: not valid java name */
    public final float m2174getBottomAppBarElevationD9Ej5fM() {
        return BottomAppBarElevation;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final WindowInsets getTopAppBarWindowInsets(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -427176825, "C(<get-topAppBarWindowInsets>)443@19751L29:AppBar.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-427176825, r4, -1, "androidx.compose.material.AppBarDefaults.<get-topAppBarWindowInsets> (AppBar.kt:443)");
    L5:
        WindowInsets r2 = WindowInsetsKt.m1117onlybOOhFvg(SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(WindowInsets.Companion, r3, 6), WindowInsetsSides.m1133plusgK_yJZ4(WindowInsetsSides.Companion.m1143getHorizontalJoeWqyM(), WindowInsetsSides.Companion.m1147getTopJoeWqyM()));
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r2;
    }

    public final WindowInsets getBottomAppBarWindowInsets(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, 1469837023, "C(<get-bottomAppBarWindowInsets>)451@20063L29:AppBar.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1469837023, r4, -1, "androidx.compose.material.AppBarDefaults.<get-bottomAppBarWindowInsets> (AppBar.kt:450)");
    L5:
        WindowInsets r2 = WindowInsetsKt.m1117onlybOOhFvg(SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(WindowInsets.Companion, r3, 6), WindowInsetsSides.m1133plusgK_yJZ4(WindowInsetsSides.Companion.m1143getHorizontalJoeWqyM(), WindowInsetsSides.Companion.m1141getBottomJoeWqyM()));
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r2;
    }

    static {
        INSTANCE = new AppBarDefaults();
        TopAppBarElevation = Dp.constructor-impl(4);
        BottomAppBarElevation = Dp.constructor-impl(8);
        ContentPadding = PaddingKt.m1021PaddingValuesa9UjIt4$default(AppBarKt.access$getAppBarHorizontalPadding$p(), 0.0f, AppBarKt.access$getAppBarHorizontalPadding$p(), 0.0f, 10, null);
    }
}
