package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\tH\u0000\u001a\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0013\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015\"\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"rememberPlatformOverscrollFactory", "Landroidx/compose/foundation/OverscrollFactory;", "glowColor", "Landroidx/compose/ui/graphics/Color;", "glowDrawPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "rememberPlatformOverscrollFactory-3J-VO9M", "(JLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/OverscrollFactory;", "defaultOverscrollFactory", "Landroidx/compose/runtime/CompositionLocalAccessorScope;", "rememberPlatformOverscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/OverscrollEffect;", "destretchMultiplier", "", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "destretchMultiplier-GyEprt8", "(I)F", "FlingDestretchFactor", "DefaultGlowColor", "J", "DefaultGlowPaddingValues", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidOverscroll_androidKt {
    private static final long DefaultGlowColor = 0;
    private static final PaddingValues DefaultGlowPaddingValues = null;
    private static final float FlingDestretchFactor = 4.0f;

    /* JADX INFO: renamed from: access$destretchMultiplier-GyEprt8, reason: not valid java name */
    public static final /* synthetic */ float m344access$destretchMultiplierGyEprt8(int r0) {
        return m345destretchMultiplierGyEprt8(r0);
    }

    public static final /* synthetic */ long access$getDefaultGlowColor$p() {
        return DefaultGlowColor;
    }

    public static final /* synthetic */ PaddingValues access$getDefaultGlowPaddingValues$p() {
        return DefaultGlowPaddingValues;
    }

    /* JADX INFO: renamed from: rememberPlatformOverscrollFactory-3J-VO9M, reason: not valid java name */
    public static final OverscrollFactory m346rememberPlatformOverscrollFactory3JVO9M(long r9, PaddingValues r11, Composer r12, int r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r12, -2017030679, "C(rememberPlatformOverscrollFactory)N(glowColor:c#ui.graphics.Color,glowDrawPadding)86@3975L7,87@4014L7:AndroidOverscroll.android.kt#71ulvw");
        if ((r14 & 1) == 0) goto L5;
        r9 = DefaultGlowColor;
    L5:
        long r5 = r9;
        if ((r14 & 2) == 0) goto L8;
        r11 = DefaultGlowPaddingValues;
    L8:
        PaddingValues r7 = r11;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-2017030679, r13, -1, "androidx.compose.foundation.rememberPlatformOverscrollFactory (AndroidOverscroll.android.kt:85)");
    L11:
        CompositionLocal r10 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r15 = r12.consume(r10);
        ComposerKt.sourceInformationMarkerEnd(r12);
        Context r3 = (Context) r15;
        CompositionLocal r16 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r17 = r12.consume(r16);
        ComposerKt.sourceInformationMarkerEnd(r12);
        AndroidEdgeEffectOverscrollFactory r2 = new AndroidEdgeEffectOverscrollFactory(r3, (Density) r17, r5, r7, null);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
    L14:
        ComposerKt.sourceInformationMarkerEnd(r12);
        return r2;
    }

    public static final OverscrollFactory defaultOverscrollFactory(CompositionLocalAccessorScope r8) {
        Context r2 = (Context) r8.getCurrentValue(AndroidCompositionLocals_androidKt.getLocalContext());
        Density r3 = (Density) r8.getCurrentValue(CompositionLocalsKt.getLocalDensity());
        OverscrollConfiguration r9 = (OverscrollConfiguration) r8.getCurrentValue(OverscrollConfiguration_androidKt.getLocalOverscrollConfiguration());
        if (r9 != null) goto L7;
        return null;
    L7:
        return new AndroidEdgeEffectOverscrollFactory(r2, r3, r9.m464getGlowColor0d7_KjU(), r9.getDrawPadding(), null);
    }

    public static final OverscrollEffect rememberPlatformOverscrollEffect(Composer r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r9, 1569526143, "C(rememberPlatformOverscrollEffect)108@4781L7,109@4820L7,110@4874L7:AndroidOverscroll.android.kt#71ulvw");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1569526143, r10, -1, "androidx.compose.foundation.rememberPlatformOverscrollEffect (AndroidOverscroll.android.kt:107)");
    L5:
        CompositionLocal r11 = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r12 = r9.consume(r11);
        ComposerKt.sourceInformationMarkerEnd(r9);
        Context r3 = (Context) r12;
        CompositionLocal r13 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r14 = r9.consume(r13);
        ComposerKt.sourceInformationMarkerEnd(r9);
        Density r4 = (Density) r14;
        CompositionLocal r15 = OverscrollConfiguration_androidKt.getLocalOverscrollConfiguration();
        ComposerKt.sourceInformationMarkerStart(r9, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r16 = r9.consume(r15);
        ComposerKt.sourceInformationMarkerEnd(r9);
        OverscrollConfiguration r17 = (OverscrollConfiguration) r16;
        if (r17 != null) goto L8;
        r9.startReplaceGroup(-1555310353);
        r9.endReplaceGroup();
        AndroidEdgeEffectOverscrollEffect r18 = null;
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
    L17:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r18;
    L8:
        r9.startReplaceGroup(-1555277648);
        ComposerKt.sourceInformation(r9, "114@4949L227");
        ComposerKt.sourceInformationMarkerStart(r9, 781114050, "CC(remember):AndroidOverscroll.android.kt#9igjgp");
        boolean r0 = (r9.changed(r3) | r9.changed(r4)) | r9.changed(r17);
        Object r1 = r9.rememberedValue();
        if (r0 == false) goto L11;
    L12:
        AndroidEdgeEffectOverscrollEffect r2 = new AndroidEdgeEffectOverscrollEffect(r3, r4, r17.m464getGlowColor0d7_KjU(), r17.getDrawPadding(), null);
        r9.updateRememberedValue(r2);
        r1 = r2;
    L13:
        ComposerKt.sourceInformationMarkerEnd(r9);
        r9.endReplaceGroup();
        r18 = (AndroidEdgeEffectOverscrollEffect) r1;
        goto L15
    L11:
        if (r1 != Composer.Companion.getEmpty()) goto L13;
        goto L12
    }

    /* JADX INFO: renamed from: destretchMultiplier-GyEprt8, reason: not valid java name */
    private static final float m345destretchMultiplierGyEprt8(int r1) {
        if (NestedScrollSource.equals-impl0(r1, NestedScrollSource.Companion.getSideEffect-WNlRxjI()) == false) goto L6;
        return FlingDestretchFactor;
    L6:
        return 1.0f;
    }

    static {
        DefaultGlowColor = ColorKt.Color(4284900966L);
        DefaultGlowPaddingValues = PaddingKt.m1019PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null);
    }
}
