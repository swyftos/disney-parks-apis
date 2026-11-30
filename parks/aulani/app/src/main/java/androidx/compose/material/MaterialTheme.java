package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import kotlin.Metadata;

/* JADX INFO: compiled from: MaterialTheme.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/material/MaterialTheme;", "", "<init>", "()V", "colors", "Landroidx/compose/material/Colors;", "getColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/Colors;", "typography", "Landroidx/compose/material/Typography;", "getTypography", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/Typography;", "shapes", "Landroidx/compose/material/Shapes;", "getShapes", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/Shapes;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MaterialTheme {
    public static final int $stable = 0;
    public static final MaterialTheme INSTANCE = null;

    static {
        INSTANCE = new MaterialTheme();
    }

    private MaterialTheme() {
    }

    public final Colors getColors(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -1462282791, "C(<get-colors>)97@4225L7:MaterialTheme.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1462282791, r4, -1, "androidx.compose.material.MaterialTheme.<get-colors> (MaterialTheme.kt:97)");
    L5:
        CompositionLocal r2 = ColorsKt.getLocalColors();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r3.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r3);
        Colors r6 = (Colors) r5;
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r6;
    }

    public final Typography getTypography(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -1630198856, "C(<get-typography>)105@4510L7:MaterialTheme.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1630198856, r4, -1, "androidx.compose.material.MaterialTheme.<get-typography> (MaterialTheme.kt:105)");
    L5:
        CompositionLocal r2 = TypographyKt.getLocalTypography();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r3.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r3);
        Typography r6 = (Typography) r5;
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r6;
    }

    public final Shapes getShapes(Composer r3, int r4) {
        ComposerKt.sourceInformationMarkerStart(r3, -1586253541, "C(<get-shapes>)109@4690L7:MaterialTheme.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1586253541, r4, -1, "androidx.compose.material.MaterialTheme.<get-shapes> (MaterialTheme.kt:109)");
    L5:
        CompositionLocal r2 = ShapesKt.getLocalShapes();
        ComposerKt.sourceInformationMarkerStart(r3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r5 = r3.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r3);
        Shapes r6 = (Shapes) r5;
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventEnd();
    L8:
        ComposerKt.sourceInformationMarkerEnd(r3);
        return r6;
    }
}
